package com.bytedance.android.live.ui;

import X.C0C67;
import X.C0XNL;
import X.C1EG6;
import X.C918140ZtJ;
import X.InterfaceC918150ZtK;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_ROOM_MICSEAT_UNIFIED_ICON;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class LinkGuestSendGiftView extends FrameLayout {
    public boolean a;
    public String b;
    public final InterfaceC918150ZtK<String, View> c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;

    @Deprecated(message = "Please use 'setVisibility' to set visibility")
    public static /* synthetic */ void getAllowSendGift$annotations() {
    }

    public final boolean getAllowSendGift() {
        return this.f;
    }

    private final HSImageView getFansTicketIcon() {
        return (HSImageView) this.d.getValue();
    }

    private final ConstraintLayout getGuestSendGiftContainer() {
        return (ConstraintLayout) this.e.getValue();
    }

    public boolean LIZ() {
        Integer value = new SettingKey<Integer>() { // from class: X.0ZtH
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if ((value.intValue() & 4) == 4) {
            return true;
        }
        return false;
    }

    public final void setBackground(int i) {
        getGuestSendGiftContainer().setBackgroundResource(i);
    }

    public final void LIZJ(int i) {
        UIUtils.updateLayout(getFansTicketIcon(), i, i);
        this.c.LIZ();
    }

    public final void setAllowSendGift(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
        this.f = z;
    }

    public final void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            if (this.a || !Intrinsics.areEqual(this.b, str)) {
                this.a = false;
                this.c.update(str);
                this.b = str;
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ui.LinkGuestSendGiftView", "com_bytedance_android_live_ui_LinkGuestSendGiftView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkGuestSendGiftView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkGuestSendGiftView(Context context, AttributeSet attributeSet, int i) {
        String strLIZ;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = "0";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 355));
        if (LIZ()) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ef8, this);
            this.c = new C1EG6(this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ef7, this);
            this.c = new InterfaceC918150ZtK<String, View>(this) { // from class: X.0ZtI
                public final TextView LIZ;

                @Override // X.InterfaceC918150ZtK
                public final void LIZ() {
                    this.LIZ.setTextSize(1, 8.0f);
                }

                @Override // X.InterfaceC918150ZtK
                public final void update(String str) {
                    String data = str;
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.LIZ.setText(data);
                }

                {
                    Intrinsics.checkNotNullParameter(this, "parentContext");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h___res_0x7f0a3992);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.LIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
            };
        }
        C918140ZtJ value = LIVE_ROOM_MICSEAT_UNIFIED_ICON.INSTANCE.getValue();
        if (value != null) {
            if (new SettingKey<Boolean>() { // from class: X.0ZtC
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                strLIZ = value.LIZIZ();
            } else {
                strLIZ = value.LIZ();
            }
            if (strLIZ != null && strLIZ.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(C0C67.LJ);
                sb.append('/');
                sb.append(strLIZ);
                LiveImageUtils.loadImage(getFansTicketIcon(), StringBuilderCache.release(sb));
            } else {
                ImageLoader.LIZIZ(getFansTicketIcon(), R.drawable.__res_0x7f086e66);
            }
        } else {
            ImageLoader.LIZIZ(getFansTicketIcon(), R.drawable.__res_0x7f086e66);
        }
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 356));
    }
}
