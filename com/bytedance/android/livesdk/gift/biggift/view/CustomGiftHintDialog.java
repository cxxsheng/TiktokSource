package com.bytedance.android.livesdk.gift.biggift.view;

import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1638160scd;
import X.C1650630swk;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC823890WDo;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CustomGiftHintDialog extends FrameLayout {
    public TextView a;
    public TextView b;
    public View c;
    public TextView d;
    public View e;
    public long f;
    public InterfaceC823890WDo g;

    public final InterfaceC823890WDo getOnCustomGiftDialogListener() {
        return this.g;
    }

    private final InterfaceC1642330sjM getRoomDataService() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    public final void setOnCustomGiftDialogListener(InterfaceC823890WDo interfaceC823890WDo) {
        this.g = interfaceC823890WDo;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.biggift.v.CustomGiftHintDialog", "com_bytedance_android_livesdk_gift_biggift_view_CustomGiftHintDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        HashMap map = new HashMap();
        map.put("special_effect_id", String.valueOf(this.f));
        map.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        InterfaceC1642330sjM roomDataService = getRoomDataService();
        if (roomDataService != null) {
            map.put("room_id", String.valueOf(roomDataService.k6().getId()));
            String anchorId = roomDataService.k6().getAnchorId();
            anchorId.toString();
            map.put("anchor_id", anchorId);
        }
        map.put("button_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_nabob_special_runout_popup", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setData(SubscribeGiftPackInfo info) {
        Object objLJFF;
        long jLongValue;
        Long lLJIIJJI;
        Intrinsics.checkNotNullParameter(info, "info");
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        View view = null;
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
        } else {
            objLJFF = null;
        }
        GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
        if (giftExtraRepo != null && (lLJIIJJI = giftExtraRepo.LJIIJJI(info.getRelatedGiftId())) != null) {
            jLongValue = lLJIIJJI.longValue();
        } else {
            jLongValue = 0;
        }
        long relatedGiftId = info.getRelatedGiftId();
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(jLongValue, null);
        IGift iGiftLJIIIIZZ2 = GiftManagerKt.LJIIIIZZ(relatedGiftId, null);
        if (iGiftLJIIIIZZ != null && iGiftLJIIIIZZ2 != null) {
            C1638160scd.LJ(this);
            this.f = iGiftLJIIIIZZ2.getId();
            String string = getContext().getString(R.string.__res_0x7f1194e2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{iGiftLJIIIIZZ2.getName(), iGiftLJIIIIZZ.getName()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCustomGiftDialogHint");
                textView = null;
            }
            textView.setText(str);
            String string2 = getContext().getString(R.string.__res_0x7f1194e1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{iGiftLJIIIIZZ2.getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCustomGiftDialogBuy");
                textView2 = null;
            }
            textView2.setText(str2);
            String string3 = getContext().getString(R.string.__res_0x7f1194e3, LiveCoinConfigUtils.INSTANCE.getCurrency());
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(iGiftLJIIIIZZ.getDiamondCount())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            TextView textView3 = this.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCustomGiftDialogSendPrice");
                textView3 = null;
            }
            textView3.setText(str3);
            TextView textView4 = this.b;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCustomGiftDialogBuy");
                textView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS33S0200000_20(this, info, 10));
            View view2 = this.c;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCustomGiftDialogSendLayout");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS57S0100000_20(this, 31));
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCustomGiftDialogClose");
            } else {
                view = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 32));
            return;
        }
        C1638160scd.LIZLLL(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomGiftHintDialog(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d38fc, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fh__res_0x7f0a27ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fh8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fh_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fh__res_0x7f0a27fe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fh9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
