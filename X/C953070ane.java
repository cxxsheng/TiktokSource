package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ane, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953070ane implements ByteXGenericLifecycleObserver {
    public final Context a;
    public C953060and b;
    public final IRoomState c;
    public View d;
    public FrameLayout e;
    public final C953000anX f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZIZ() {
        if (this.d != null) {
            return;
        }
        FrameLayout frameLayout = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2974, null, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y29);
        }
        this.e = frameLayout;
        if (frameLayout != null) {
            int iLIZIZ = (int) C1FZO.LIZIZ(C2342311Gfi.LJIIJ());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            frameLayout.addView(this.f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C953060and r16, int r17) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C953070ane.LIZ(X.0and, int):void");
    }

    public C953070ane(Context context, C953060and c953060and, IRoomState iRoomState) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = c953060and;
        this.c = iRoomState;
        this.f = new C953000anX(context);
        C953060and c953060and2 = this.b;
        if (c953060and2 != null) {
            LIZ(c953060and2, 0);
        }
    }
}
