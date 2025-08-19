package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.TimeCommentExp;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049320dIt {
    public static final int LIZ = UnitUtils.dp2px(12.0d);
    public static final int LIZIZ = UnitUtils.dp2px(72.0d);

    @JvmStatic
    public static final int LIZ(boolean z) {
        if (z) {
            return LIZIZ;
        }
        return LIZ;
    }

    @JvmStatic
    public static final void LIZIZ(MentionEditText mentionEditText, int i) {
        if (mentionEditText == null) {
            return;
        }
        mentionEditText.LIZIZ(i);
        if (TimeCommentExp.LIZ()) {
            mentionEditText.LIZJ(i);
        }
    }

    @JvmStatic
    public static final void LIZJ(ViewGroup container, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ebz);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ct1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(z);
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (z) {
                i = LIZIZ;
            } else {
                i = LIZ;
            }
            marginLayoutParams.rightMargin = i;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
        }
    }
}
