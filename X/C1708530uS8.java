package X;

import Y.ACListenerS71S0100000_34;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708530uS8 extends BaseReplyMsgViewRightLayout {
    public static final /* synthetic */ int h = 0;
    public final SessionInfo d;
    public DmtTextView e;
    public ImImageView f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d16b8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void onShow() {
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r6 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting.LIZ()
            if (r0 == 0) goto L8a
            com.bytedance.im.core.model.Message r2 = r6.a
            r5 = 1
            r4 = 0
            if (r2 == 0) goto Lbe
            java.lang.Object r1 = r2.getContentObj()
            if (r1 != 0) goto L1a
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r2, r5)
        L1a:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            if (r0 != 0) goto L1f
            r1 = r4
        L1f:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r1
            if (r1 == 0) goto Lbe
            boolean r0 = r1.isExchangeLocation()
            if (r0 != r5) goto Lbe
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r6.e
            if (r2 == 0) goto L3d
            android.content.Context r1 = r2.getContext()
            if (r1 == 0) goto Lbb
            r0 = 2131835965(0x7f113c3d, float:1.9305083E38)
            java.lang.String r0 = r1.getString(r0)
        L3a:
            r2.setText(r0)
        L3d:
            com.ss.android.ugc.exview.ImImageView r3 = r6.f
            if (r3 == 0) goto L67
            r0 = 20
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r2, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIJ(r1, r0, r3)
        L67:
            com.ss.android.ugc.exview.ImImageView r1 = r6.f
            if (r1 == 0) goto L71
            r0 = 2131245087(0x7f08381f, float:1.810664E38)
            r1.setImageResource(r0)
        L71:
            boolean r2 = r6.g
            android.view.View r1 = r6.getParentView()
            if (r1 == 0) goto L80
            r0 = 2131381084(0x7f0a4b5c, float:1.8382475E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L80:
            if (r2 == 0) goto L8b
            if (r4 == 0) goto L8a
            r0 = 2131244305(0x7f083511, float:1.8105054E38)
            r4.setBackgroundResource(r0)
        L8a:
            return
        L8b:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIILJJIL()
            if (r0 == 0) goto Lb2
            if (r4 == 0) goto L8a
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            int r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJIIIZ()
            r1.setColor(r0)
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 1101004800(0x41a00000, float:20.0)
            int r0 = X.C1865690yXc.LIZ(r0)
            float r0 = (float) r0
            r1.setCornerRadius(r0)
            r4.setBackground(r1)
            return
        Lb2:
            if (r4 == 0) goto L8a
            r0 = 2131244304(0x7f083510, float:1.8105052E38)
            r4.setBackgroundResource(r0)
            return
        Lbb:
            r0 = r4
            goto L3a
        Lbe:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r6.e
            if (r2 == 0) goto Ld2
            android.content.Context r1 = r2.getContext()
            if (r1 == 0) goto L108
            r0 = 2131835986(0x7f113c52, float:1.9305126E38)
            java.lang.String r0 = r1.getString(r0)
        Lcf:
            r2.setText(r0)
        Ld2:
            com.ss.android.ugc.exview.ImImageView r3 = r6.f
            if (r3 == 0) goto Lfc
            r0 = 26
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r2, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIJ(r1, r0, r3)
        Lfc:
            com.ss.android.ugc.exview.ImImageView r1 = r6.f
            if (r1 == 0) goto L71
            r0 = 2131245088(0x7f083820, float:1.8106643E38)
            r1.setImageResource(r0)
            goto L71
        L108:
            r0 = r4
            goto Lcf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1708530uS8.LJI():void");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout, com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        super.init(parentView);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.bkt);
        this.f = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.v1__res_0x7f0a9042);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k5g), new ACListenerS71S0100000_34(this, 23));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1708530uS8(ViewStub viewStub, SessionInfo sessionInfo) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.d = sessionInfo;
    }
}
