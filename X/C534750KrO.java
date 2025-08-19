package X;

import O.O;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.TryFixLiveEncode;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534750KrO {
    public static final InterfaceC534770KrQ LIZ() {
        if (!((Boolean) TryFixLiveEncode.LIZ.getValue()).booleanValue()) {
            return new InterfaceC534770KrQ() { // from class: X.0KrP
                @Override // X.InterfaceC534770KrQ
                public final String convert(String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    return null;
                }
            };
        }
        if (C19865312hE.LIZJ()) {
            return new InterfaceC534770KrQ() { // from class: X.0KdV
                public static final Set<String> LIZIZ = SetsKt__SetsKt.mutableSetOf("image/jpg", "image/jpeg");

                @Override // X.InterfaceC534770KrQ
                public final String convert(String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    try {
                        return LIZ(path);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.DefaultEncodeImageConvertor", "con1", "java/lang/Exception", ProfileManager.VERSION);
                        C1868270ybm.LIZJ.LJIIJJI("album_livephoto", O.C("[DefaultEncodeImageConvertor#convert] ", e.getMessage()));
                        C1868270ybm.LIZJ.LJI("album_livephoto", e);
                        return null;
                    }
                }

                public static String LIZ(String str) {
                    String lowerCase;
                    C1898770zOy.LIZ(str, false);
                    String strLJIIL = FileAdapterUtils.LJIIL(str);
                    if (strLJIIL != null) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        lowerCase = strLJIIL.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = "";
                    }
                    if (!LIZIZ.contains(lowerCase)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(".jpg");
                        String strRelease = StringBuilderCache.release(sb);
                        C1120920fAN.LIZLLL(100, Bitmap.CompressFormat.JPEG, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str), C1898770zOy.LIZ(strRelease, false));
                        return strRelease;
                    }
                    return str;
                }
            };
        }
        return new InterfaceC534770KrQ() { // from class: X.0KdV
            public static final Set<String> LIZIZ = SetsKt__SetsKt.mutableSetOf("image/jpg", "image/jpeg");

            @Override // X.InterfaceC534770KrQ
            public final String convert(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                try {
                    return LIZ(path);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.DefaultEncodeImageConvertor", "con1", "java/lang/Exception", ProfileManager.VERSION);
                    C1868270ybm.LIZJ.LJIIJJI("album_livephoto", O.C("[DefaultEncodeImageConvertor#convert] ", e.getMessage()));
                    C1868270ybm.LIZJ.LJI("album_livephoto", e);
                    return null;
                }
            }

            public static String LIZ(String str) {
                String lowerCase;
                C1898770zOy.LIZ(str, false);
                String strLJIIL = FileAdapterUtils.LJIIL(str);
                if (strLJIIL != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    lowerCase = strLJIIL.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = "";
                }
                if (!LIZIZ.contains(lowerCase)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".jpg");
                    String strRelease = StringBuilderCache.release(sb);
                    C1120920fAN.LIZLLL(100, Bitmap.CompressFormat.JPEG, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str), C1898770zOy.LIZ(strRelease, false));
                    return strRelease;
                }
                return str;
            }
        };
    }
}
