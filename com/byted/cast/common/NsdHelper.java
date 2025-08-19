package com.byted.cast.common;

import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.config.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class NsdHelper {
    public static volatile NsdHelper sInstance;
    public static Boolean sIsDNSSDClassExists;
    public static Boolean sIsJmDNSClassExists;
    public final ContextManager.CastContext mCastContext;

    public enum NsdType {
        TypeNsdManager,
        TypeDnssd,
        TypeJmDNS
    }

    public boolean isEnableDnssd() {
        if (getNsdType() == NsdType.TypeDnssd) {
            return true;
        }
        return false;
    }

    public boolean isEnableJmdns() {
        if (getNsdType() == NsdType.TypeJmDNS) {
            return true;
        }
        return false;
    }

    public static NsdHelper getInstance() {
        if (sInstance == null) {
            synchronized (CastLogger.class) {
                if (sInstance == null) {
                    sInstance = new NsdHelper(null);
                }
            }
        }
        return sInstance;
    }

    public NsdType getNsdType() {
        if (isConfigEnableJmdns()) {
            return NsdType.TypeJmDNS;
        }
        if (isConfigEnableDnssd()) {
            return NsdType.TypeDnssd;
        }
        return NsdType.TypeNsdManager;
    }

    private boolean isConfigEnableDnssd() {
        boolean z;
        ConfigManager configManager = ContextManager.getConfigManager(this.mCastContext);
        boolean localGrayConfigByBoolean = configManager.getLocalGrayConfigByBoolean("ByteCast.EnableDnssd", false);
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(configManager.getInitConfig().isForceDnssd()) && !configManager.getOptionByBoolean(10033, false)) {
            z = false;
        } else {
            z = true;
        }
        if (sIsDNSSDClassExists == null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.dnssd.DNSSD");
                sIsDNSSDClassExists = bool;
            } catch (Exception e) {
                CastLogger logger = ContextManager.getLogger(this.mCastContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can't find class DNSSD: ");
                sb.append(e.getMessage());
                logger.w("NsdHelper", StringBuilderCache.release(sb));
                sIsDNSSDClassExists = Boolean.FALSE;
            }
        }
        if (!sIsDNSSDClassExists.booleanValue()) {
            return false;
        }
        if (!localGrayConfigByBoolean && !z) {
            return false;
        }
        return true;
    }

    private boolean isConfigEnableJmdns() {
        boolean z;
        ConfigManager configManager = ContextManager.getConfigManager(this.mCastContext);
        boolean localGrayConfigByBoolean = configManager.getLocalGrayConfigByBoolean("ByteCast.EnableJmDNS", false);
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(configManager.getInitConfig().isForceJmDNS()) && !configManager.getOptionByBoolean(10074, false)) {
            z = false;
        } else {
            z = true;
        }
        if (sIsJmDNSClassExists == null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("javax.jmdns.JmDNS");
                ContextManager.getLogger(this.mCastContext).i("NsdHelper", "JmDNS exists");
                sIsJmDNSClassExists = bool;
            } catch (Exception e) {
                CastLogger logger = ContextManager.getLogger(this.mCastContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can't find class JmDNS: ");
                sb.append(e.getMessage());
                logger.w("NsdHelper", StringBuilderCache.release(sb));
                sIsJmDNSClassExists = Boolean.FALSE;
            }
        }
        if (!sIsJmDNSClassExists.booleanValue()) {
            return false;
        }
        if (!localGrayConfigByBoolean && !z) {
            return false;
        }
        return true;
    }

    public NsdHelper(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
    }

    public static NsdHelper createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new NsdHelper(castContext);
    }
}
