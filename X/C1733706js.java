package X;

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
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1733706js extends LinearLayout {
    public final boolean a;
    public Map<Integer, View> b;
    public final Lazy c;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.vie.AudienceDynamicCardView", "com_bytedance_android_livesdk_announcement_viewholder_AudienceDynamicCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1733706js(Context ctx, String secUid, String requestPage, String anchorId, boolean z) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.a = z;
        this.b = new LinkedHashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 58));
        this.c = lazy;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d41fc, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(R.id.qc7));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qc7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(R.id.qc7), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setTextColor(((C1733806jt) lazy.getValue()).LIZ);
    }
}
