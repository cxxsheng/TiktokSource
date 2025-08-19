package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766440vxX {
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db A[Catch: all -> 0x018f, TryCatch #5 {all -> 0x018f, blocks: (B:12:0x0026, B:14:0x0039, B:18:0x0041, B:20:0x0047, B:22:0x0050, B:24:0x005a, B:26:0x0068, B:28:0x0075, B:32:0x007e, B:33:0x0085, B:35:0x008b, B:37:0x0091, B:39:0x0097, B:42:0x00a3, B:44:0x00ad, B:45:0x00b6, B:47:0x00bc, B:49:0x00c9, B:55:0x00d3, B:59:0x00db, B:60:0x00df, B:62:0x00e5, B:64:0x00ed, B:66:0x00f3, B:67:0x00f7, B:69:0x00fd, B:72:0x0112, B:74:0x0117, B:76:0x011d, B:77:0x0121, B:79:0x0127, B:81:0x012f, B:82:0x0133, B:84:0x0139, B:86:0x014e, B:89:0x0155, B:92:0x016e, B:94:0x0185, B:96:0x018a, B:30:0x007a), top: B:111:0x0026, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011d A[Catch: all -> 0x018f, TryCatch #5 {all -> 0x018f, blocks: (B:12:0x0026, B:14:0x0039, B:18:0x0041, B:20:0x0047, B:22:0x0050, B:24:0x005a, B:26:0x0068, B:28:0x0075, B:32:0x007e, B:33:0x0085, B:35:0x008b, B:37:0x0091, B:39:0x0097, B:42:0x00a3, B:44:0x00ad, B:45:0x00b6, B:47:0x00bc, B:49:0x00c9, B:55:0x00d3, B:59:0x00db, B:60:0x00df, B:62:0x00e5, B:64:0x00ed, B:66:0x00f3, B:67:0x00f7, B:69:0x00fd, B:72:0x0112, B:74:0x0117, B:76:0x011d, B:77:0x0121, B:79:0x0127, B:81:0x012f, B:82:0x0133, B:84:0x0139, B:86:0x014e, B:89:0x0155, B:92:0x016e, B:94:0x0185, B:96:0x018a, B:30:0x007a), top: B:111:0x0026, inners: #1, #2, #3 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1766440vxX.LIZJ():boolean");
    }

    @JvmStatic
    public static String LIZ(Context context, String str) {
        if (StringsKt__StringsKt.isBlank(str) || context == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lib");
        sb.append(str);
        sb.append(".so");
        String absolutePath = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "temp_ve_libs"), StringBuilderCache.release(sb)).getAbsolutePath();
        if (!new File(absolutePath).exists()) {
            return null;
        }
        return absolutePath;
    }

    @JvmStatic
    public final synchronized boolean LIZIZ(List<String> libs, Function1<? super List<String>, Boolean> fallbackLoader) {
        Boolean bool;
        Context context;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(libs, "libs");
        Intrinsics.checkNotNullParameter(fallbackLoader, "fallbackLoader");
        C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
        if (MultiMediaEnv.LIZJ != 1 ? (bool = C1757360vit.LIZIZ) == null || !Intrinsics.areEqual(bool, Boolean.TRUE) : !C1766490vxc.LIZIZ().LIZ) {
            return fallbackLoader.invoke(libs).booleanValue();
        }
        if (!LIZJ()) {
            return fallbackLoader.invoke(libs).booleanValue();
        }
        for (String str : libs) {
            if (!((ArrayList) C1757360vit.LIZJ).contains(str)) {
                C1766440vxX c1766440vxX = C1757360vit.LIZ;
                C1766490vxc c1766490vxc2 = MultiMediaEnv.LIZ;
                WeakReference<Context> weakReference = MultiMediaEnv.LJ;
                if (weakReference == null) {
                    context = null;
                } else {
                    context = weakReference.get();
                }
                String strLIZ = LIZ(context, str);
                if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(strLIZ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tecommonenvinitializer.diagnosis.LoadLibraryWrapper$Companion", "lolib", "java/lang/Exception", ProfileManager.VERSION);
                        zBooleanValue = fallbackLoader.invoke(CollectionsKt__CollectionsJVMKt.listOf(str)).booleanValue();
                    }
                    ((ArrayList) C1757360vit.LIZJ).add(str);
                } else {
                    zBooleanValue = fallbackLoader.invoke(CollectionsKt__CollectionsJVMKt.listOf(str)).booleanValue();
                }
                if (!zBooleanValue) {
                    return false;
                }
                ((ArrayList) C1757360vit.LIZJ).add(str);
            }
        }
        return true;
    }
}
