package com.bytedance.android.livesdk.announcement.viewholder;

import X.C0XNL;
import X.C1671806Zt;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorDynamicCardView extends LinearLayout {
    public final boolean a;
    public final Function0<Unit> b;
    public Map<Integer, View> c;
    public final Lazy d;

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.vie.AnchorDynamicCardView", "com_bytedance_android_livesdk_announcement_viewholder_AnchorDynamicCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorDynamicCardView(Context ctx, boolean z, String anchorId, Function0<Unit> announcementSwitchChangeAction) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(announcementSwitchChangeAction, "announcementSwitchChangeAction");
        this.a = z;
        this.b = announcementSwitchChangeAction;
        this.c = new LinkedHashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 57));
        this.d = lazy;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d41f6, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        ((TextView) LIZ(R.id.qc5)).setTextColor(((C1671806Zt) lazy.getValue()).LIZIZ);
        ((TextView) LIZ(R.id.qcb)).setTextColor(((C1671806Zt) lazy.getValue()).LIZ);
        ((TextView) LIZ(R.id.qc6)).setTextColor(((C1671806Zt) lazy.getValue()).LIZJ);
    }
}
