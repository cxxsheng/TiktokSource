package X;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.0HtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459490HtI {
    public static final File LIZ = new File("/");
    public static final HashMap<String, InterfaceC640202Uz> LIZIZ = new HashMap<>();

    public static InterfaceC640202Uz LIZ(Context context, String str) {
        InterfaceC640202Uz interfaceC640202UzLIZIZ;
        HashMap<String, InterfaceC640202Uz> map = LIZIZ;
        synchronized (map) {
            interfaceC640202UzLIZIZ = map.get(str);
            if (interfaceC640202UzLIZIZ == null) {
                try {
                    interfaceC640202UzLIZIZ = LIZIZ(context, str);
                    map.put(str, interfaceC640202UzLIZIZ);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.uti.dyg2", "gpatstr3", "java/io/IOException", ProfileManager.VERSION);
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                } catch (XmlPullParserException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.uti.dyg2", "gpatstr3", "org/xmlpull/v1/XmlPullParserException", ProfileManager.VERSION);
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                }
            }
        }
        return interfaceC640202UzLIZIZ;
    }

    public static C637902Uc LIZIZ(Context context, String str) throws IOException {
        File file;
        C637902Uc c637902Uc = new C637902Uc(str);
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider != null) {
            XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if (xmlResourceParserLoadXmlMetaData == null) {
                throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
            }
            while (true) {
                int next = xmlResourceParserLoadXmlMetaData.next();
                if (next != 1) {
                    if (next == 2) {
                        String name = xmlResourceParserLoadXmlMetaData.getName();
                        String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                        String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                        if ("root-path".equals(name)) {
                            file = LIZ;
                        } else if ("files-path".equals(name)) {
                            file = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                        } else if ("cache-path".equals(name)) {
                            file = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
                        } else if ("external-path".equals(name)) {
                            file = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
                        } else if ("external-files-path".equals(name)) {
                            File[] externalFilesDirs = ContextCompat.getExternalFilesDirs(context, null);
                            if (externalFilesDirs.length > 0) {
                                file = externalFilesDirs[0];
                            } else {
                                continue;
                            }
                        } else if ("external-cache-path".equals(name)) {
                            File[] externalCacheDirs = ContextCompat.getExternalCacheDirs(context);
                            if (externalCacheDirs.length > 0) {
                                file = externalCacheDirs[0];
                            } else {
                                continue;
                            }
                        } else if ("external-media-path".equals(name)) {
                            File[] externalMediaDirs = context.getExternalMediaDirs();
                            if (externalMediaDirs.length > 0) {
                                file = externalMediaDirs[0];
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                        if (file == null) {
                            continue;
                        } else {
                            if (attributeValue2 != null) {
                                file = new File(file, attributeValue2);
                            }
                            if (!TextUtils.isEmpty(attributeValue)) {
                                try {
                                    c637902Uc.LIZIZ.put(attributeValue, file.getCanonicalFile());
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.uti.dyg1", "aroo", "java/io/IOException", ProfileManager.VERSION);
                                    throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
                                }
                            } else {
                                throw new IllegalArgumentException("Name must not be empty");
                            }
                        }
                    }
                } else {
                    return c637902Uc;
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Couldn't find meta-data for provider with authority ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
