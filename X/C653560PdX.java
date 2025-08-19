package X;

import O.O;
import Y.ACListenerS60S1200000_15;
import Y.ADListenerS427S0200000_15;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.net.URLConnection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653560PdX {
    public static final C653560PdX LIZ = new C653560PdX();

    public static boolean LJIIIIZZ() {
        C653580PdZ.G.getClass();
        C0PDC c0pdcLIZIZ = C652510Pbq.LIZIZ();
        if (c0pdcLIZIZ != null) {
            return c0pdcLIZIZ.LIZIZ;
        }
        return false;
    }

    public static String LJ() {
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "musicPack", str, "mv", str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static boolean LJIIIZ() {
        if (((Number) C668970Q5s.LJJIIJ.getValue(null, C668970Q5s.LIZ[27])).intValue() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(MusicPanel musicPanel) {
        if (musicPanel != null) {
            if (KtvUtilsKt.LJJIIZI(musicPanel)) {
                return LIZIZ(musicPanel, false);
            }
            if (KtvUtilsKt.LJJIJIIJI(musicPanel)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(String str) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (strGuessContentTypeFromName == null || !StringsKt__StringsJVMKt.startsWith$default(strGuessContentTypeFromName, "image", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ(String str) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (strGuessContentTypeFromName == null || !StringsKt__StringsJVMKt.startsWith$default(strGuessContentTypeFromName, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) url, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            String strSubstring = url.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    public static long LJFF(C653900Pe5 c653900Pe5) {
        if (c653900Pe5 == null) {
            return 0L;
        }
        long jLIZJ = c653900Pe5.LIZLLL().LIZJ();
        String strLIZLLL = c653900Pe5.LIZLLL().LIZLLL();
        if (strLIZLLL == null) {
            return 0L;
        }
        if (jLIZJ <= 0) {
            return C658210Pl2.LIZJ(strLIZLLL);
        }
        return jLIZJ;
    }

    public static boolean LJII(Activity activity) {
        if (activity == null) {
            return false;
        }
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
            String localClassName2 = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public static Bitmap LIZJ(C653900Pe5 c653900Pe5) {
        C660000Pnv c660000Pnv;
        C653550PdW c653550PdWLIZLLL;
        String strLIZLLL;
        List<C660000Pnv> listLIZLLL;
        if (c653900Pe5 == null) {
            return null;
        }
        C653890Pe4 c653890Pe4LIZIZ = c653900Pe5.LIZIZ();
        if (c653890Pe4LIZIZ != null && (listLIZLLL = c653890Pe4LIZIZ.LIZLLL()) != null) {
            c660000Pnv = (C660000Pnv) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL);
        } else {
            c660000Pnv = null;
        }
        if (c660000Pnv != null) {
            if (c660000Pnv.LIZIZ() == 1) {
                String strLIZ = c660000Pnv.LIZ();
                if (strLIZ == null) {
                    return null;
                }
                return ThumbnailUtils.createVideoThumbnail(strLIZ, 2);
            }
            String strLIZ2 = c660000Pnv.LIZ();
            if (strLIZ2 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZ2);
        }
        if (c653900Pe5 == null || (c653550PdWLIZLLL = c653900Pe5.LIZLLL()) == null || (strLIZLLL = c653550PdWLIZLLL.LIZLLL()) == null) {
            return null;
        }
        return ThumbnailUtils.createVideoThumbnail(strLIZLLL, 2);
    }

    public static boolean LIZIZ(MusicPanel musicPanel, boolean z) {
        boolean z2;
        if (!z ? !(musicPanel == null || !KtvUtilsKt.LJJIJIIJI(musicPanel)) : !(musicPanel == null || !KtvUtilsKt.LJJIJIIJIL(musicPanel))) {
            z2 = true;
        } else {
            z2 = false;
            if (musicPanel != null) {
            }
            return z2;
        }
        if (KtvUtilsKt.LJJIJ(musicPanel)) {
            if (C0C07.LJJJLIIL.LIZ().booleanValue() && z2) {
                return true;
            }
            return false;
        }
        return z2;
    }

    public static void LJIIJJI(Context context, String content, String cancelText, String confirmText, String clickType, Function0 function0, Function0 confirmFunc) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(confirmFunc, "confirmFunc");
        if (context == null) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openDialog error,context is null");
            sb.append(", invoke class :");
            sb.append(C653560PdX.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && !activityLIZ.isFinishing()) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LiveDialog.Builder builder = new LiveDialog.Builder(activityLIZ, 8);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJ = true;
            c297850BfA.LJIIJJI = true;
            c297850BfA.LIZLLL = content;
            builder.LIZJ(0, confirmText, new ACListenerS60S1200000_15(booleanRef, confirmFunc, clickType, 0));
            builder.LIZ.LJIIIIZZ = new ADListenerS427S0200000_15(booleanRef, function0, 0);
            builder.LIZJ(1, cancelText, new ACListenerS60S1200000_15(booleanRef, function0, clickType, 1));
            builder.LJII();
            return;
        }
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openDialog error,activity is null or isFinishing");
        sb2.append(", invoke class :");
        sb2.append(C653560PdX.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
    }
}
