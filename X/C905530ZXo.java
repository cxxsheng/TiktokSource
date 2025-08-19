package X;

import Y.AObjectS160S0100000_22;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905530ZXo {
    public final CopyOnWriteArrayList<IPlayerFeature<? extends Object>> LIZ;
    public final WeakReference<LivePlayerClient> LIZIZ;
    public final AObjectS160S0100000_22 LIZJ;
    public final AObjectS160S0100000_22 LIZLLL;

    public final void LIZ() {
        Iterator<IPlayerFeature<? extends Object>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            IPlayerFeature<? extends Object> next = it.next();
            if (next.LIZ() == 1) {
                this.LIZ.remove(next);
            }
        }
    }

    public final Map<String, String> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<IPlayerFeature<? extends Object>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            IPlayerFeature<? extends Object> next = it.next();
            linkedHashMap.put(next.LIZIZ(), next.LIZJ().toString());
        }
        return linkedHashMap;
    }

    public C905530ZXo(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = new CopyOnWriteArrayList<>();
        this.LIZIZ = new WeakReference<>(client);
        this.LIZJ = new AObjectS160S0100000_22(this, 274);
        this.LIZLLL = new AObjectS160S0100000_22(this, 273);
    }
}
