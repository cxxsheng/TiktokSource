package X;

import Y.ACListenerS57S0100000_20;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X7F, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0X7F implements View.OnTouchListener {
    public final PointF a;
    public long b;

    public C0X7F(C2141208Kh view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = new PointF();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 58));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.set(event.getRawX(), event.getRawY());
        return false;
    }
}
