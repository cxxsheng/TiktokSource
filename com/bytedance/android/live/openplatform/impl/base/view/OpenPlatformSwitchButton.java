package com.bytedance.android.live.openplatform.impl.base.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C857260XdJ;
import X.InterfaceC1473960oLn;
import X.InterfaceC21230217vt;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformSwitchButton extends RelativeLayout {
    public Map<Integer, View> a;
    public InterfaceC1473960oLn b;
    public boolean c;

    public final void setOnCheckedChangeListener(InterfaceC1473960oLn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final void setChecked(boolean z) {
        ((LiveSwitchButton) LIZ(R.id.zny)).setChecked(z);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.v.OpenPlatformSwitchButton", "com_bytedance_android_live_openplatform_impl_base_view_OpenPlatformSwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPlatformSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d42b3, this);
        C857260XdJ c857260XdJ = new C857260XdJ(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fbf));
        DrawableCompat.setTint(c857260XdJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D161823"));
        ((ImageView) LIZ(R.id.px__res_0x7f0a69df)).setImageDrawable(c857260XdJ);
        ((LiveSwitchButton) LIZ(R.id.zny)).setEnableDrag(false);
        ((LiveSwitchButton) LIZ(R.id.zny)).setToggleEventInterceptor(new InterfaceC21230217vt() { // from class: X.0oLl
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v9, types: [X.0oLm] */
            @Override // X.InterfaceC21230217vt
            public final Boolean LIZ(boolean z) {
                final OpenPlatformSwitchButton openPlatformSwitchButton = this.LIZ;
                final InterfaceC1473960oLn interfaceC1473960oLn = openPlatformSwitchButton.b;
                if (interfaceC1473960oLn != 0) {
                    if (openPlatformSwitchButton.c) {
                        return Boolean.TRUE;
                    }
                    interfaceC1473960oLn.LIZIZ();
                    openPlatformSwitchButton.c = true;
                    openPlatformSwitchButton.LIZ(R.id.zny).setVisibility(4);
                    ((ImageView) openPlatformSwitchButton.LIZ(R.id.px__res_0x7f0a69df)).setVisibility(0);
                    Drawable drawable = ((ImageView) openPlatformSwitchButton.LIZ(R.id.px__res_0x7f0a69df)).getDrawable();
                    Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.base.view.RotatingDrawable");
                    ((C857260XdJ) drawable).start();
                    interfaceC1473960oLn.LIZ(openPlatformSwitchButton, z, new InterfaceC1472540oJV() { // from class: X.0oLm
                        @Override // X.InterfaceC1472540oJV
                        public final void LIZ(boolean z2) {
                            interfaceC1473960oLn.LIZIZ();
                            OpenPlatformSwitchButton openPlatformSwitchButton2 = openPlatformSwitchButton;
                            openPlatformSwitchButton2.c = false;
                            openPlatformSwitchButton2.LIZ(R.id.zny).setVisibility(0);
                            ((ImageView) openPlatformSwitchButton.LIZ(R.id.px__res_0x7f0a69df)).setVisibility(8);
                            Drawable drawable2 = ((ImageView) openPlatformSwitchButton.LIZ(R.id.px__res_0x7f0a69df)).getDrawable();
                            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.base.view.RotatingDrawable");
                            ((C857260XdJ) drawable2).stop();
                            if (z2) {
                                ((LiveSwitchButton) openPlatformSwitchButton.LIZ(R.id.zny)).LJ(true, false);
                            }
                        }
                    });
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        });
    }
}
