package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854720XYd extends C10TV {
    public final String d = "PandaFunctionAreaMyNew";
    public ViewGroup e;
    public View f;
    public DuxTextView g;

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    public C854720XYd() {
        ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // X.C10TV
    public final void LJJJZ(User user) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(user, "user");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (user.cardEntriesInfoV3 == null) {
            View view = this.f;
            if (view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvu)) != null) {
                textView2.setText(R.string.__res_0x7f112a13);
            }
        } else {
            View view2 = this.f;
            if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uvu)) != null) {
                textView.setText(R.string.__res_0x7f112a14);
            }
        }
        if (UserProfileTaskManager.LIZ.LIZ()) {
            if (UserProfileTaskManager.LJIIL()) {
                LJJLJ(1);
            } else {
                LJJLJ(-1);
            }
        }
    }

    public final void LJJLJ(int i) {
        int i2;
        int i3 = 0;
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int iLJIIIZ = UserProfileTaskManager.LJIIIZ(i);
        if (iLJIIIZ == 0) {
            i2 = 0;
        }
        DuxTextView duxTextView = this.g;
        if (duxTextView == null) {
            return;
        }
        if (i == 1) {
            duxTextView.setText(Integer.toString(iLJIIIZ));
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 != null) {
            if (i2 == 0) {
                i3 = 8;
            }
            duxTextView2.setVisibility(i3);
        }
        UserProfileTaskManager.LJIILIIL(i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_gold_coin_show", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_edit_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaFunctionAreaMyNew", "com.ss.android.ugc.aweme.profile.panda.PandaFunctionAreaMyNew", "showUserProfileRewardTaskCoin", "(I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJJJZI(android.view.ViewGroup r9, androidx.fragment.app.FragmentActivity r10) {
        /*
            r8 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8.e = r9
            androidx.fragment.app.FragmentActivity r2 = r8.LJJIJIIJI()
            r1 = 2131569267(0x7f0d2a73, float:1.8764156E38)
            boolean r0 = r8.LJJJLIIL()
            android.view.View r3 = com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils.LJII(r2, r1, r0)
            r1 = 0
            r7 = 2
            r4 = 1
            r6 = 0
            if (r3 == 0) goto Lc7
            float r5 = (float) r7
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r5, r0)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r5, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r3.setPadding(r2, r6, r0, r6)
        L40:
            androidx.fragment.app.FragmentActivity r2 = r8.LJJIJIIJI()
            if (r2 == 0) goto Lc2
            r0 = 2131099692(0x7f06002c, float:1.7811744E38)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r0 = 1082130432(0x40800000, float:4.0)
            android.graphics.drawable.Drawable r0 = com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils.LJIIJJI(r0, r2)
            if (r3 == 0) goto Lc5
            r3.setBackground(r0)
        L58:
            r0 = 2131396848(0x7f0a88f0, float:1.8414448E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L71
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            r5.setTypeface(r0, r6)
            android.text.TextPaint r0 = r5.getPaint()
            if (r0 == 0) goto L71
            r0.setFakeBoldText(r4)
        L71:
            boolean r0 = com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp.LIZ()
            r4 = 15
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r2 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            r0 = 3
            int r0 = r2.LIZIZ(r4, r7, r0)
        L80:
            if (r5 == 0) goto L86
            float r0 = (float) r0
            r5.setTextSize(r6, r0)
        L86:
            android.view.ViewGroup r2 = r8.e
            if (r2 == 0) goto L8e
            r0 = -1
            r2.addView(r3, r0, r0)
        L8e:
            r8.f = r3
            if (r3 == 0) goto L9c
            Y.ACListenerS49S0100000_12 r2 = new Y.ACListenerS49S0100000_12
            r0 = 48
            r2.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
        L9c:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.experiment.ProfileEditBtnCoinOptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb7
            if (r3 == 0) goto Lb5
            r0 = 2131397077(0x7f0a89d5, float:1.8414913E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            com.bytedance.dux.text.DuxTextView r1 = (com.bytedance.dux.text.DuxTextView) r1
        Lb5:
            r8.g = r1
        Lb7:
            return r9
        Lb8:
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            r0.getClass()
            int r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LJIIZILJ(r4)
            goto L80
        Lc2:
            if (r3 == 0) goto Lc5
            goto L58
        Lc5:
            r5 = r1
            goto L71
        Lc7:
            r3 = r1
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C854720XYd.LJJJJZI(android.view.ViewGroup, androidx.fragment.app.FragmentActivity):android.view.View");
    }
}
