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

/* renamed from: X.0anb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953040anb implements ByteXGenericLifecycleObserver {
    public final Context a;
    public C953050anc b;
    public final IRoomState c;
    public View d;
    public FrameLayout e;
    public final C953020anZ f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZIZ() {
        int iIntValue;
        C2335211GMi c2335211GMiLJJJIL;
        Integer numLIZIZ;
        if (this.d != null) {
            return;
        }
        FrameLayout frameLayout = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2d42, null, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y29);
        }
        this.e = frameLayout;
        if (frameLayout != null) {
            C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
            if (c2343681GhvLJFF != null && (c2335211GMiLJJJIL = c2343681GhvLJFF.LJJJIL()) != null && (numLIZIZ = c2335211GMiLJJJIL.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 26;
            }
            int iLIZIZ = (int) C2321321Fmx.LIZIZ(iIntValue);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            frameLayout.addView(this.f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C953050anc r16, int r17) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C953040anb.LIZ(X.0anc, int):void");
    }

    public C953040anb(Context context, C953050anc c953050anc, IRoomState iRoomState) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = c953050anc;
        this.c = iRoomState;
        this.f = new C953020anZ(context);
        C953050anc c953050anc2 = this.b;
        if (c953050anc2 != null) {
            LIZ(c953050anc2, 0);
        }
    }
}
