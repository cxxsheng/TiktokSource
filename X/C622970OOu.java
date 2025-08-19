package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPingGroup;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.view.RemoteGroupHeadImageOptView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622970OOu extends FrameLayout implements InterfaceC622950OOs {
    public final LivePromotionCardArgs a;
    public ECUIPromotion b;
    public final RelativeLayout c;
    public final ImageView d;
    public final TextView e;
    public View f;
    public View g;
    public StringBuilder h;
    public final C622980OOv i;

    @Override // X.InterfaceC622950OOs
    public String getType() {
        return "ping_group_widget";
    }

    @Override // X.InterfaceC622950OOs
    public final boolean LIZ() {
        return C617580O4b.LIZIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public InterfaceC623140OPl getParentContainer() {
        return C617580O4b.LIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public String getCurrentContentDescription() {
        StringBuilder sb = this.h;
        if (sb != null) {
            return String.valueOf(sb);
        }
        return "";
    }

    @Override // X.InterfaceC622950OOs
    public final void release() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager = this.a.getContainerHandler().tickManager();
        if (iPromotionCardTickManagerTickManager == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(this.i);
    }

    @Override // X.InterfaceC622950OOs
    public final void LIZIZ(C621580OJl data) throws Throwable {
        ECUIPingGroup eCUIPingGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = data.a;
        this.h = new StringBuilder();
        ECUIPromotion eCUIPromotion = this.b;
        if (eCUIPromotion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotion");
            eCUIPromotion = null;
        }
        ECUICampaign campaign = eCUIPromotion.getCampaign();
        if (campaign != null && (eCUIPingGroup = campaign.groupData) != null) {
            setText(eCUIPingGroup);
            setImageOpt(eCUIPingGroup);
            IPromotionCardTickManager iPromotionCardTickManagerTickManager = this.a.getContainerHandler().tickManager();
            if (iPromotionCardTickManagerTickManager == null) {
                iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
            }
            iPromotionCardTickManagerTickManager.registerTickListener(this.i);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECIronPingGroupWidget", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECIronPingGroupWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setText(com.bytedance.android.ec.model.promotion.ECUIPingGroup r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            int r0 = r9.getJoined()
            float r1 = (float) r0
            int r0 = r9.getGroupSize()
            float r0 = (float) r0
            float r1 = r1 / r0
            r7 = 100
            float r0 = (float) r7
            float r1 = r1 * r0
            int r6 = (int) r1
            int r0 = r9.getJoined()
            r2 = 2131830775(0x7f1127f7, float:1.9294557E38)
            java.lang.String r3 = ""
            r4 = 1
            r5 = 0
            r1 = 2
            if (r0 > r1) goto L60
            if (r6 < r7) goto L42
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r3 = r0.getString(r2)
        L2c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r0 = r3.length()
            if (r0 <= 0) goto L41
            android.widget.TextView r0 = r8.e
            r0.setText(r3)
            java.lang.StringBuilder r0 = r8.h
            if (r0 == 0) goto L41
            r0.append(r3)
        L41:
            return
        L42:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            int r0 = r9.getGroupSize()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1[r5] = r0
            r1[r4] = r3
            r0 = 2131830781(0x7f1127fd, float:1.929457E38)
            java.lang.String r3 = r2.getString(r0, r1)
            goto L2c
        L60:
            int r0 = r9.getJoined()
            if (r0 <= r1) goto L90
            r0 = 80
            if (r6 > r0) goto L94
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            int r0 = r9.getJoined()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1[r5] = r0
            int r0 = r9.getGroupSize()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1[r4] = r0
            r0 = 2131830780(0x7f1127fc, float:1.9294567E38)
            java.lang.String r3 = r2.getString(r0, r1)
            goto L2c
        L90:
            r0 = 81
            if (r0 > r6) goto L2c
        L94:
            if (r6 >= r7) goto Lc2
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r3 = r0.getResources()
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int r0 = r9.getJoined()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2[r5] = r0
            int r1 = r9.getGroupSize()
            int r0 = r9.getJoined()
            int r1 = r1 - r0
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r2[r4] = r0
            r0 = 2131830777(0x7f1127f9, float:1.929456E38)
            java.lang.String r3 = r3.getString(r0, r2)
            goto L2c
        Lc2:
            java.lang.String r0 = r9.getTime()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Leb
            boolean r0 = r9.isShowTime()
            if (r0 == 0) goto Leb
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = r9.getTime()
            r1[r5] = r0
            r0 = 2131830776(0x7f1127f8, float:1.9294559E38)
            java.lang.String r3 = r2.getString(r0, r1)
            goto L2c
        Leb:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r3 = r0.getString(r2)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C622970OOu.setText(com.bytedance.android.ec.model.promotion.ECUIPingGroup):void");
    }

    public final void LIZJ(long j) throws Resources.NotFoundException {
        String string;
        ECUIPromotion eCUIPromotion = this.b;
        ECUIPingGroup eCUIPingGroup = null;
        if (eCUIPromotion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotion");
            eCUIPromotion = null;
        }
        ECUICampaign campaign = eCUIPromotion.getCampaign();
        ECUIPromotion eCUIPromotion2 = this.b;
        if (eCUIPromotion2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotion");
            eCUIPromotion2 = null;
        }
        ECUICampaign campaign2 = eCUIPromotion2.getCampaign();
        if (campaign2 != null) {
            eCUIPingGroup = campaign2.groupData;
        }
        if (campaign != null && eCUIPingGroup != null) {
            long j2 = campaign.endTime - j;
            if (j2 <= 0) {
                string = "00:00:00";
            } else {
                StringBuilder sb = new StringBuilder();
                long j3 = j2 / 86400000;
                if (j3 > 0) {
                    j2 -= 86400000 * j3;
                    sb.append(j3);
                    sb.append("天");
                }
                long j4 = j2 / 3600000;
                long j5 = j2 - (3600000 * j4);
                if (j4 <= 9) {
                    sb.append(0);
                }
                sb.append(j4);
                sb.append(Constants.COLON_SEPARATOR);
                long j6 = j5 / 60000;
                long j7 = j5 - (60000 * j6);
                if (j6 <= 9) {
                    sb.append(0);
                }
                sb.append(j6);
                sb.append(Constants.COLON_SEPARATOR);
                long j8 = j7 / 1000;
                if (j8 <= 9) {
                    sb.append(0);
                }
                sb.append(j8);
                string = sb.toString();
            }
            eCUIPingGroup.setTime(string);
            setText(eCUIPingGroup);
        }
    }

    private final void setImageOpt(ECUIPingGroup eCUIPingGroup) throws Throwable {
        int size;
        SimpleDraweeView simpleDraweeView;
        int joined = (int) ((eCUIPingGroup.getJoined() / eCUIPingGroup.getGroupSize()) * 100);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        List<String> avatarList = eCUIPingGroup.getAvatarList();
        if (avatarList != null) {
            size = avatarList.size();
        } else {
            size = 0;
        }
        if (size == 0) {
            this.d.setVisibility(0);
            this.c.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(17.0f));
            return;
        }
        SimpleDraweeView simpleDraweeView2 = null;
        if (size <= 2) {
            if (joined != 100) {
                this.d.setVisibility(0);
                this.c.setVisibility(0);
                List<String> avatarList2 = eCUIPingGroup.getAvatarList();
                if (avatarList2 != null && (!avatarList2.isEmpty())) {
                    this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d348f, this, false);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(14.0f)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(14.0f)));
                    View view = this.f;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                    }
                    View view2 = this.f;
                    if (view2 != null) {
                        view2.setTranslationX(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(10.0f)));
                    }
                    this.c.addView(this.f);
                    View view3 = this.f;
                    if (view3 instanceof RemoteGroupHeadImageOptView) {
                        simpleDraweeView2 = (SimpleDraweeView) view3;
                    }
                    ECLiveImageUtils.loadSimpleImage(simpleDraweeView2, avatarList2.get(0));
                }
                ViewGroup.LayoutParams layoutParams3 = this.e.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(27.0f));
                return;
            }
            if (size < 2) {
                return;
            }
        }
        this.d.setVisibility(8);
        this.c.setVisibility(0);
        List<String> avatarList3 = eCUIPingGroup.getAvatarList();
        if (avatarList3 != null && (!avatarList3.isEmpty())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d348f, this, false);
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.view.RemoteGroupHeadImageOptView");
            ((RemoteGroupHeadImageOptView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).setClip(false);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(14.0f)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(14.0f)));
            View view4 = this.f;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams4);
            }
            this.c.addView(this.f);
            View view5 = this.f;
            if (view5 instanceof RemoteGroupHeadImageOptView) {
                simpleDraweeView = (SimpleDraweeView) view5;
            } else {
                simpleDraweeView = null;
            }
            ECLiveImageUtils.loadSimpleImage(simpleDraweeView, avatarList3.get(0));
        }
        List<String> avatarList4 = eCUIPingGroup.getAvatarList();
        if (avatarList4 != null && avatarList4.size() > 1) {
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d348f, this, false);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(14.0f)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(14.0f)));
            View view6 = this.g;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams5);
            }
            View view7 = this.g;
            if (view7 != null) {
                view7.setTranslationX(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(10.0f)));
            }
            this.c.addView(this.g);
            View view8 = this.g;
            if (view8 instanceof RemoteGroupHeadImageOptView) {
                simpleDraweeView2 = (SimpleDraweeView) view8;
            }
            ECLiveImageUtils.loadSimpleImage(simpleDraweeView2, avatarList4.get(1));
        }
        ViewGroup.LayoutParams layoutParams6 = this.e.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(27.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0OOv] */
    public C622970OOu(Context context, LivePromotionCardArgs argument) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        this.i = new TickListener() { // from class: X.0OOv
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) throws Resources.NotFoundException {
                ECUIPromotion eCUIPromotion = this.a.b;
                if (eCUIPromotion == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotion");
                    eCUIPromotion = null;
                }
                ECUICampaign campaign = eCUIPromotion.getCampaign();
                if (campaign != null && campaign.inCampaignTime()) {
                    this.a.LIZJ(j);
                    return true;
                }
                return false;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d348e, this, true);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r5__res_0x7f0a77b2), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2dr_res_0x7f0ab8a0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
