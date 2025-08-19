package X;

import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import org.json.JSONException;

/* renamed from: X.0CIR, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0CIR extends C18567078w {
    public boolean a;

    @Override // X.C18567078w, X.InterfaceC1269100j1N
    public final void LJ(boolean z, boolean z2) throws JSONException {
        this.a = z;
        if (z) {
            String str = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LLLIILIL();
            C04OI.LIZ().hideFloatWindow();
        } else {
            String str2 = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LLLIL();
            C04OI.LIZ().showFloatWindow();
        }
    }
}
