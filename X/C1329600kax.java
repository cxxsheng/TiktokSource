package X;

import Y.ARunnableS0S0800000_2;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.text.Bidi;
import t.TimonTransmit;

/* renamed from: X.0kax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329600kax {
    public static String LIZ(String str, boolean z) {
        C1CN7 c1cn7 = C1CN9.LIZLLL;
        String strLIZLLL = new C1CAN(!z).LIZ().LIZLLL(str);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8237);
            sb.append(strLIZLLL);
            sb.append((char) 8237);
            return StringBuilderCache.release(sb);
        }
        return strLIZLLL.replaceAll("(?<!^)(#)([a-zA-Z0-9])", "\u200e$1\u200e$2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(DmtTextView dmtTextView, ViewGroup viewGroup, boolean z) {
        int i;
        boolean zLIZ = C1069280dp5.LIZ(viewGroup.getContext());
        ViewCompat.setLayoutDirection((View) dmtTextView.getParent(), !z ? 1 : 0);
        int i2 = 3;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        dmtTextView.setGravity(i);
        if (!z) {
            i2 = 2;
        }
        dmtTextView.setTextDirection(i2);
        viewGroup.setLayoutDirection(zLIZ ? 1 : 0);
    }

    public static void LIZIZ(ChallengeDetailParam challengeDetailParam, Challenge challenge, DmtTextView dmtTextView, ViewGroup viewGroup, DmtTextView dmtTextView2, ImageView imageView, View view) {
        int i;
        int i2;
        int iDp2px;
        String string;
        int i3;
        int i4;
        if (challenge == null) {
            return;
        }
        if (C1330020kbd.LJII(challenge, challengeDetailParam)) {
            i = 3;
        } else {
            i = 4;
        }
        SharePrefCache.inst().getShowHashTagBg().getCache();
        String desc = challenge.getDesc();
        String challengeName = challenge.getChallengeName();
        String cid = challenge.getCid();
        if (TextUtils.isEmpty(desc)) {
            return;
        }
        if (C1069280dp5.LIZ(dmtTextView.getContext())) {
            i2 = -1;
        } else {
            i2 = -2;
        }
        boolean zBaseIsLeftToRight = new Bidi(desc, i2).baseIsLeftToRight();
        LIZJ(dmtTextView, viewGroup, zBaseIsLeftToRight);
        String strLIZ = LIZ(desc, zBaseIsLeftToRight);
        if (TextUtils.equals(dmtTextView.getText(), strLIZ)) {
            return;
        }
        if (!TextUtils.isEmpty(dmtTextView.getText())) {
            imageView.setSelected(false);
            if (dmtTextView2 != null) {
                dmtTextView2.setText(C817760Vvn.LJFF(R.string.__res_0x7f112c77));
            }
            imageView.setRotation(0.0f);
            dmtTextView.getLayoutParams().height = -2;
            int dimension = (int) imageView.getResources().getDimension(R.dimen.__res_0x7f070257);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
            marginLayoutParams.topMargin = dimension;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
        if (C1330020kbd.LJII(challenge, challengeDetailParam)) {
            iDp2px = 0;
        } else {
            iDp2px = UnitUtils.dp2px(14.0d) * 2;
        }
        int screenWidth = ((int) (UIUtils.getScreenWidth(dmtTextView.getContext()) - UIUtils.dip2Px(dmtTextView.getContext(), 32))) - iDp2px;
        SpannableString spannableString = new SpannableString(strLIZ);
        if (dmtTextView2 == null) {
            string = "";
        } else {
            string = dmtTextView2.getText().toString();
        }
        C0XWM c0xwm = new C0XWM(dmtTextView, dmtTextView.getPaint(), screenWidth, string, i);
        C0XWH c0xwh = new C0XWH(cid, challengeName);
        c0xwh.LIZ = c0xwm;
        SpannableString spannableStringLIZ = c0xwh.LIZ(spannableString);
        boolean z = c0xwm.LJ;
        if (c0xwh.LIZLLL) {
            dmtTextView.setText(C0XWC.LIZ(dmtTextView.getContext(), spannableStringLIZ.toString(), challenge.getCid(), challenge.getChallengeName()));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, ViewOnTouchListenerC1212490hY4.LIZ());
        } else {
            dmtTextView.setText(spannableStringLIZ);
        }
        if (z) {
            if (!TextUtils.isEmpty(strLIZ)) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            dmtTextView2.setVisibility(i3);
            if (!TextUtils.isEmpty(strLIZ)) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            imageView.setVisibility(i4);
            TimonTransmit.android_view_View_post(dmtTextView, new ARunnableS0S0800000_2(spannableString, spannableStringLIZ, view, viewGroup, imageView, dmtTextView, dmtTextView2, challenge, 0));
            return;
        }
        imageView.setVisibility(8);
        dmtTextView2.setVisibility(8);
    }
}
