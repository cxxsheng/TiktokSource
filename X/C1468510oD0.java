package X;

import android.view.ViewConfiguration;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;

/* renamed from: X.0oD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468510oD0 {
    public final int LIZ;
    public C1478970oTs LIZIZ = new C1478970oTs(0.0f, 0.0f);
    public C1478970oTs LIZJ = new C1478970oTs(0.0f, 0.0f);
    public final /* synthetic */ XplayFloatWindowView LIZLLL;

    public C1468510oD0(XplayFloatWindowView xplayFloatWindowView) {
        this.LIZLLL = xplayFloatWindowView;
        this.LIZ = ViewConfiguration.get(xplayFloatWindowView.getContext()).getScaledTouchSlop();
    }
}
