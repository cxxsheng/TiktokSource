package X;

import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0IMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469480IMl implements InterfaceC469490IMm {
    public final ArrayList<String> LIZ = new ArrayList<>();
    public final C0IO8 LIZIZ;
    public volatile long LIZJ;

    public C469480IMl(C0IO8 c0io8) {
        this.LIZIZ = c0io8;
    }

    @Override // X.InterfaceC469490IMm
    public final void LIZ(boolean z, boolean z2) {
        this.LIZJ = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("t", Long.valueOf(System.currentTimeMillis()));
        map.put("bt", Integer.valueOf(z2 ? 1 : 0));
        map.put("con", Integer.valueOf(z ? 1 : 0));
        this.LIZ.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
    }
}
