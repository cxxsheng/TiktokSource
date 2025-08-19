package X;

import com.bytedance.locallife.tempo2.TempoView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ygN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871120ygN extends AbstractC1870190yes {
    public final List<WeakReference<TempoView>> LJIJI;

    public C1871120ygN() {
        this(null, false, 3);
    }

    @Override // com.bytedance.locallife.tempo2.engine.TempoEngine
    public final void LJ() {
        super.LJ();
        ((ArrayList) this.LJIJI).clear();
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBulletBroadCastEvent(C1225040hsJ bulletBroadCastEvent) throws JSONException {
        Map<String, Object> mapLIZLLL;
        Intrinsics.checkNotNullParameter(bulletBroadCastEvent, "bulletBroadCastEvent");
        Iterator it = ((ArrayList) this.LJIJI).iterator();
        while (it.hasNext()) {
            TempoView tempoView = (TempoView) ((Reference) it.next()).get();
            if (tempoView != null) {
                String str = bulletBroadCastEvent.LIZ;
                JSONObject jSONObject = bulletBroadCastEvent.LIZIZ;
                if (jSONObject != null) {
                    mapLIZLLL = C02A7.LIZLLL(jSONObject);
                } else {
                    mapLIZLLL = null;
                }
                tempoView.LJIJI(new C639130OvM(mapLIZLLL, str, false, false));
            } else {
                it.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1871120ygN(android.content.Context r20, boolean r21, int r22) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1871120ygN.<init>(android.content.Context, boolean, int):void");
    }
}
