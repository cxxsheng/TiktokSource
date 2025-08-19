package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C1645650soi;
import X.C1650630swk;
import X.C21198317qk;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class NewGiftSwitchImageView extends ConstraintLayout {
    public Map<Integer, View> a;
    public String b;
    public String c;
    public long d;

    private final EffectSwitchStatus getState() {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
        } else {
            objLJFF = null;
        }
        GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
        if (giftRoomEffectSwitchService != null && !giftRoomEffectSwitchService.LIZ()) {
            return EffectSwitchStatus.CLOSE;
        }
        return EffectSwitchStatus.OPEN;
    }

    public final void E1() {
        HSImageView hSImageView = (HSImageView) D1(R.id.zn1);
        Object objLJFF = null;
        if (getState() == EffectSwitchStatus.OPEN) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
            }
            GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
            if (giftRoomEffectSwitchService != null) {
                giftRoomEffectSwitchService.d = Boolean.FALSE;
            }
            C21198317qk.LIZ(R.string.__res_0x7f11996f, 0);
            ImageLoader.LJ(getWidth(), getHeight(), hSImageView, this.c);
            C1645650soi.LJIILLIIL(this.d, false);
            return;
        }
        if (getState() != EffectSwitchStatus.CLOSE) {
            return;
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, GiftRoomEffectSwitchService.class);
        }
        GiftRoomEffectSwitchService giftRoomEffectSwitchService2 = (GiftRoomEffectSwitchService) objLJFF;
        if (giftRoomEffectSwitchService2 != null) {
            giftRoomEffectSwitchService2.d = Boolean.TRUE;
        }
        C21198317qk.LIZ(R.string.__res_0x7f119970, 0);
        ImageLoader.LJ(getWidth(), getHeight(), hSImageView, this.b);
        C1645650soi.LJIILLIIL(this.d, true);
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.zn1));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zn1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.zn1), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.NewGiftSwitchImageView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_NewGiftSwitchImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewGiftSwitchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewGiftSwitchImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3822, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.zn1), new ACListenerS40S0100000_2(this, 705));
        this.b = "";
        this.c = "";
        C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
        C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
    }

    public final void H1(int i, long j, boolean z, int i2, String str, String str2) {
        String str3;
        String str4 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        this.b = str3;
        if (str2 != null) {
            str4 = str2;
        }
        this.c = str4;
        this.d = j;
        HSImageView hSImageView = (HSImageView) D1(R.id.zn1);
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
        if (getState() == EffectSwitchStatus.CLOSE && str2 != null && str2.length() > 0) {
            hSImageView.setVisibility(0);
            ImageLoader.LJ(i, i, hSImageView, str2);
            if (z) {
                C1645650soi.LJIIZILJ(j, false);
                return;
            }
            return;
        }
        if (str != null && str.length() > 0) {
            hSImageView.setVisibility(0);
            ImageLoader.LJ(i, i, hSImageView, str);
            if (!z) {
                return;
            }
            C1645650soi.LJIIZILJ(j, true);
            return;
        }
        hSImageView.setVisibility(8);
    }
}
