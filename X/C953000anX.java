package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0anX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953000anX extends FrameLayout {
    public final SimpleDraweeView a;
    public final SimpleDraweeView b;
    public final DuxImageView c;
    public final LinearLayout d;
    public boolean e;
    public final int f;
    public C953060and g;
    public boolean h;
    public Function0<Unit> i;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = true;
        Function0<Unit> function0 = this.i;
        if (function0 != null) {
            function0.invoke();
            this.i = null;
        }
    }

    public final void LIZIZ() {
        String str;
        Map<String, String> mapLIZLLL;
        this.e = !this.e;
        LJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C953060and c953060and = this.g;
        if (c953060and != null && (mapLIZLLL = c953060and.LIZLLL()) != null) {
            linkedHashMap.putAll(mapLIZLLL);
        }
        if (this.e) {
            str = "unfold";
        } else {
            str = "fold";
        }
        linkedHashMap.put("status", str);
        C2340401Gcd.LIZ("live_life_project_feature_click", linkedHashMap, false);
    }

    public final void LJ() {
        if (this.e) {
            DuxImageView duxImageView = this.c;
            if (duxImageView != null) {
                duxImageView.setRotation(0.0f);
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.c;
        if (duxImageView2 != null) {
            duxImageView2.setRotation(180.0f);
        }
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    public final void LIZLLL(int i) {
        Map<String, String> mapLIZLLL;
        if (1 != i) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C953060and c953060and = this.g;
            if (c953060and != null && (mapLIZLLL = c953060and.LIZLLL()) != null) {
                linkedHashMap.putAll(mapLIZLLL);
            }
            C2340401Gcd.LIZ("live_life_project_feature_show", linkedHashMap, false);
        }
    }

    public final void LIZJ(int i) {
        String str;
        Map<String, String> mapLIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C953060and c953060and = this.g;
        if (c953060and != null && (mapLIZLLL = c953060and.LIZLLL()) != null) {
            linkedHashMap.putAll(mapLIZLLL);
        }
        if (1 == i) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_update", str);
        linkedHashMap.put("update_type", String.valueOf(i));
        C2340401Gcd.LIZ("live_life_sticker_show", linkedHashMap, false);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.st.LiveLocalLifeStickerCardView", "com_ss_android_ugc_aweme_live_card_sticker_LiveLocalLifeStickerCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C953000anX(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2975, this);
        if (getLayoutParams() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 8388661;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        } else {
            LayoutParamExtensionsKt.LJIIIZ(this, 8388661);
        }
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_4);
        this.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kgt);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jb1);
        this.c = duxImageView;
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kzj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lc2), new ACListenerS40S0100000_2(this, 3033));
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 3034));
        }
        LJ();
    }

    public final DuxTextView LIZ(String str, Integer num, int i, ViewGroup.LayoutParams layoutParams) {
        int iIntValue;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        duxTextView.setTextColor(iIntValue);
        duxTextView.setTextSize(2, 11.0f);
        duxTextView.setText(str);
        duxTextView.setSingleLine();
        duxTextView.setLineHeight(18);
        duxTextView.setGravity(i);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        return duxTextView;
    }
}
