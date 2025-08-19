package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import leakcanary.internal.LeakCanaryFileProvider;

/* renamed from: X.0HtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459480HtH {
    public static C638002Ud LIZ(Context context, String str) throws IOException {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        C638002Ud c638002Ud = new C638002Ud();
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider == null) {
            Intrinsics.throwNpe();
        }
        PackageManager packageManager = context.getPackageManager();
        String str2 = LeakCanaryFileProvider.META_DATA_FILE_PROVIDER_PATHS;
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(packageManager, str2);
        if (xmlResourceParserLoadXmlMetaData != null) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            while (((Number) new ALambdaS535S0200000_10(intRef, xmlResourceParserLoadXmlMetaData, 16).invoke()).intValue() != 1) {
                if (intRef.element == 2) {
                    String name = xmlResourceParserLoadXmlMetaData.getName();
                    String name2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, LeakCanaryFileProvider.ATTR_NAME);
                    String path = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, LeakCanaryFileProvider.ATTR_PATH);
                    if (Intrinsics.areEqual(LeakCanaryFileProvider.TAG_ROOT_PATH, name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = LeakCanaryFileProvider.DEVICE_ROOT;
                    } else if (Intrinsics.areEqual(LeakCanaryFileProvider.TAG_FILES_PATH, name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                    } else if (Intrinsics.areEqual(LeakCanaryFileProvider.TAG_CACHE_PATH, name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
                    } else if (!Intrinsics.areEqual(LeakCanaryFileProvider.TAG_EXTERNAL, name) && !Intrinsics.areEqual(LeakCanaryFileProvider.TAG_EXTERNAL_FILES, name)) {
                        if (Intrinsics.areEqual(LeakCanaryFileProvider.TAG_EXTERNAL_CACHE, name)) {
                            File[] externalCacheDirs = context.getExternalCacheDirs();
                            Intrinsics.checkExpressionValueIsNotNull(externalCacheDirs, "context.externalCacheDirs");
                            if (externalCacheDirs.length != 0) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalCacheDirs[0];
                            } else {
                                continue;
                            }
                        } else if (Intrinsics.areEqual(LeakCanaryFileProvider.TAG_EXTERNAL_MEDIA, name)) {
                            File[] externalMediaDirs = context.getExternalMediaDirs();
                            Intrinsics.checkExpressionValueIsNotNull(externalMediaDirs, "externalMediaDirs");
                            if (externalMediaDirs.length != 0) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalMediaDirs[0];
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        File[] externalFilesDirs = context.getExternalFilesDirs(null);
                        Intrinsics.checkExpressionValueIsNotNull(externalFilesDirs, "context.getExternalFilesDirs(type)");
                        if (externalFilesDirs.length != 0) {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalFilesDirs[0];
                        } else {
                            continue;
                        }
                    }
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                        Intrinsics.checkExpressionValueIsNotNull(name2, "name");
                        Intrinsics.checkExpressionValueIsNotNull(path, "path");
                        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, path);
                        if (!TextUtils.isEmpty(name2)) {
                            HashMap<String, File> map = c638002Ud.LIZ;
                            try {
                                File canonicalFile = file.getCanonicalFile();
                                Intrinsics.checkExpressionValueIsNotNull(canonicalFile, "try {\n        // Resolve…oot\", e\n        )\n      }");
                                map.put(name2, canonicalFile);
                            } catch (IOException e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Failed to resolve canonical path for ");
                                sb.append(file);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
                            }
                        } else {
                            throw new IllegalArgumentException("Name must not be empty");
                        }
                    } else {
                        continue;
                    }
                }
            }
            return c638002Ud;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Missing ");
        sb2.append(str2);
        sb2.append(" meta-data");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
