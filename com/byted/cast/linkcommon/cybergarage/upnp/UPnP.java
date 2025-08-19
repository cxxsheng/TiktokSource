package com.byted.cast.linkcommon.cybergarage.upnp;

import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.soap.SOAP;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDP;
import com.byted.cast.linkcommon.cybergarage.xml.Parser;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class UPnP {
    public static final String VERSION = "3.0";
    public static int timeToLive = 4;
    public static Parser xmlParser;

    public static final void initialize() {
    }

    public static final int getTimeToLive() {
        return timeToLive;
    }

    static {
        setTimeToLive(4);
    }

    public static final int createBootId() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public static final String getServerName() {
        String property = System.getProperty("os.name");
        String property2 = System.getProperty("os.version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(property);
        sb.append("/");
        sb.append(property2);
        sb.append(" UPnP/1.0 ");
        sb.append("CyberLinkJava");
        sb.append("/");
        sb.append(VERSION);
        sb.append(" BDLE+DLNA");
        return StringBuilderCache.release(sb);
    }

    public static final String createUUID() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = (long) (System.currentTimeMillis() * Math.random());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toUUID((int) (jCurrentTimeMillis & EnvExperiment.INTERVAL_MASK)));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(toUUID(((int) ((jCurrentTimeMillis >> 32) | 40960)) & 65535));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(toUUID((int) (EnvExperiment.INTERVAL_MASK & jCurrentTimeMillis2)));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(toUUID(((int) ((jCurrentTimeMillis2 >> 32) | 57344)) & 65535));
        return StringBuilderCache.release(sb);
    }

    public static final void setTimeToLive(int i) {
        timeToLive = i;
    }

    public static final void setXMLParser(Parser parser) {
        xmlParser = parser;
        SOAP.setXMLParser(parser);
    }

    public static final int caluculateConfigId(String str) {
        if (str == null) {
            return 0;
        }
        int length = str.length();
        int iCodePointAt = 0;
        for (int i = 0; i < length; i++) {
            iCodePointAt += str.codePointAt(i);
            if (iCodePointAt >= 16777215) {
                iCodePointAt %= ViewCompat.MEASURED_SIZE_MASK;
            }
        }
        return iCodePointAt;
    }

    public static final Parser getXMLParser(ContextManager.CastContext castContext) {
        if (xmlParser == null) {
            Parser parserLoadDefaultXMLParser = loadDefaultXMLParser(castContext);
            xmlParser = parserLoadDefaultXMLParser;
            if (parserLoadDefaultXMLParser != null) {
                SOAP.setXMLParser(parserLoadDefaultXMLParser);
            } else {
                throw new RuntimeException("No XML parser defined. And unable to laod any. \nTry to invoke UPnP.setXMLParser before UPnP.getXMLParser");
            }
        }
        return xmlParser;
    }

    public static final boolean isEnabled(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 9) {
                    return false;
                }
                return HostInterface.USE_ONLY_IPV4_ADDR;
            }
            return HostInterface.USE_LOOPBACK_ADDR;
        }
        return HostInterface.USE_ONLY_IPV6_ADDR;
    }

    public static final void setDisable(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 9) {
                    HostInterface.USE_ONLY_IPV4_ADDR = false;
                    return;
                }
                return;
            }
            HostInterface.USE_LOOPBACK_ADDR = false;
            return;
        }
        HostInterface.USE_ONLY_IPV6_ADDR = false;
    }

    public static final String toUUID(int i) {
        String string = Integer.toString(i & 65535, 16);
        int length = string.length();
        String strRelease = "";
        for (int i2 = 0; i2 < 4 - length; i2++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("0");
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(string);
        return StringBuilderCache.release(sb2);
    }

    public static Parser loadDefaultXMLParser(ContextManager.CastContext castContext) {
        String[] strArr = {System.getProperty("cyberlink.upnp.xml.parser"), "com.byted.cast.linkcommon.cybergarage.xml.parser.XmlPullParser", "com.byted.cast.linkcommon.cybergarage.xml.parser.JaxpParser", "com.byted.cast.linkcommon.cybergarage.xml.parser.kXML2Parser", "com.byted.cast.linkcommon.cybergarage.xml.parser.XercesParser"};
        int i = 0;
        do {
            String str = strArr[i];
            if (str != null) {
                try {
                    return (Parser) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredConstructor(ContextManager.CastContext.class).newInstance(castContext);
                } catch (Throwable unused) {
                }
            }
            i++;
        } while (i < 5);
        return null;
    }

    public static final void setEnable(int i) {
        switch (i) {
            case 1:
                HostInterface.USE_ONLY_IPV6_ADDR = true;
                break;
            case 2:
                HostInterface.USE_LOOPBACK_ADDR = true;
                break;
            case 3:
                SSDP.setIPv6Address("FF02::C");
                break;
            case 4:
                SSDP.setIPv6Address("FF03::C");
                break;
            case 5:
                SSDP.setIPv6Address("FF04::C");
                break;
            case 6:
                SSDP.setIPv6Address("FF05::C");
                break;
            case 7:
                SSDP.setIPv6Address("FF0E::C");
                break;
            case 9:
                HostInterface.USE_ONLY_IPV4_ADDR = true;
                break;
        }
    }
}
