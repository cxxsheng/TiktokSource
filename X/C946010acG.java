package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0acG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946010acG extends FrameLayout implements InterfaceC953320ao3<C951280akl> {
    public final TextView a;
    public int b;
    public boolean c;

    public final boolean getCanClick() {
        return this.c;
    }

    public final TextView getTextView() {
        return this.a;
    }

    public final void setCanClick(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC953320ao3
    public final void LJI(C951280akl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.c) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946010acG(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 2;
        this.c = true;
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_TEXT_INFO;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4072, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfileTextView", "com_bytedance_android_live_profile_ui_component_view_ProfileTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJII(SpannableStringBuilder spannableStringBuilder, String str) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str, 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            return;
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(C1621630sBy.LIZJ(8.0f)), iIndexOf$default - 1, iIndexOf$default, 33);
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final void LJFF(C951280akl data, ProfileSkin skin) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null) {
            int i = this.b;
            if (i != 0 && 1 != i) {
                str = profileCustomSkin.signatureColor;
            } else {
                str = profileCustomSkin.followInfoColor;
            }
            C953670aoc.LJ(this.a, str);
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C951280akl c951280akl, NewProfileUser user) {
        C951280akl data = c951280akl;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        this.a.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        LIZIZ(data, user);
        ProfileSkin profileSkin = user.mProfileSkin;
        if (profileSkin != null) {
            LJFF(data, profileSkin);
        }
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C951280akl data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        int i = data.LIZ;
        this.b = i;
        if (i != 2 && i != 3) {
            if (i == 4) {
                this.a.setTextSize(2, 13.0f);
                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062111));
                this.a.setSingleLine(false);
                this.a.setMaxLines(10);
            }
        } else {
            this.a.setTextSize(2, 13.0f);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062111));
        }
        if (data.LIZIZ.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(data.LIZIZ);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3d1);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            LJII(spannableStringBuilder, strLJJIII);
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a3d0);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            LJII(spannableStringBuilder, strLJJIII2);
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a799);
            Intrinsics.checkNotNull(strLJJIII3);
            LJII(spannableStringBuilder, strLJJIII3);
            this.a.setText(spannableStringBuilder);
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C951280akl c951280akl, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }
}
