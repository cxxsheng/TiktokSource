package X;

import android.content.Context;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.ShowEcomPopupEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FuH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325861FuH {
    public static final int LIZ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
        if (z) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ViewUtilKt", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }

    public static final Integer LIZIZ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (z) {
            return null;
        }
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            return numValueOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ViewUtilKt", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return numValueOf;
        }
    }

    public static final void LIZJ(ShoppingGuideViewModel shoppingGuideViewModel, Context context, int i, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (context == null) {
            return;
        }
        DuxToast.showText(context, i);
        String string = context.getString(i);
        ShowEcomPopupEvent showEcomPopupEvent = new ShowEcomPopupEvent();
        showEcomPopupEvent.LIZLLL = string;
        showEcomPopupEvent.LJ = sessionId;
        showEcomPopupEvent.LIZJ(shoppingGuideViewModel, null, null);
    }
}
