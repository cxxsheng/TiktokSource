package X;

import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383670m0A extends BaseBarrageItemView<C1384110m0s> {
    public final View q;
    public final AvatarImageView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DuxTextView f3296t;
    public final DmtTextView u;
    public final DmtTextView v;
    public final View w;
    public Comment x;

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public int getContentResId() {
        return R.layout.__res_0x7f0d107c;
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LJII() {
        super.LJII();
        View mRootView = this.q;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        LJI(mRootView);
        View mContentView = this.w;
        Intrinsics.checkNotNullExpressionValue(mContentView, "mContentView");
        LJFF(mContentView);
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LIZ() {
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
        AvatarImageView avatarImageView = this.r;
        LargeFontRule largeFontRule = LargeFontRule.MAX_130;
        interfaceC1383690m0CLIZIZ.LIZLLL(avatarImageView, 40, 40, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.s, 13, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.f3296t, 13, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.u, 13, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.v, 14, largeFontRule);
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LIZLLL() {
        View view = this.q;
        if (view != null) {
            view.setBackground(getContext().getDrawable(R.drawable.__res_0x7f085f4e));
        }
        View view2 = this.w;
        if (view2 != null) {
            view2.setBackground(getContext().getDrawable(R.drawable.__res_0x7f081cf7));
        }
        DmtTextView dmtTextView = this.v;
        if (dmtTextView != null) {
            dmtTextView.setEllipsize(null);
        }
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 4.0f);
        View view3 = this.w;
        if (view3 != null) {
            view3.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.CommentBarrageItemView", "com_ss_android_ugc_aweme_interaction_barrage_widget_CommentBarrageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383670m0A(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMItemView(), R.id.root);
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iv_avatar);
        this.r = avatarImageView;
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.si5);
        this.f3296t = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.v2u);
        this.u = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.v2i);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.desc);
        this.v = dmtTextView;
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnLongClickListener() { // from class: X.0RvT
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC715640RvT.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC715640RvT viewOnLongClickListenerC715640RvT, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC715640RvT.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.CommentBarrageItemView$1", "com_ss_android_ugc_aweme_interaction_barrage_widget_CommentBarrageItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<C715600RvP, Unit> mActionListener = viewOnLongClickListenerC715640RvT.a.getMActionListener();
                if (mActionListener != null) {
                    mActionListener.invoke(new C715600RvP("long_click_item", (User) null, 6));
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS54S0100000_17(this, 23));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS54S0100000_17(this, 24));
        dmtTextView.setMaxWidth(getMaxTextWidth());
    }
}
