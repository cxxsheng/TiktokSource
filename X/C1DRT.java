package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRT, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DRT {
    public final ConcurrentHashMap<String, C1DRY> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1DRY> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZJ() {
        for (Map.Entry<String, C1DRY> entry : this.LIZ.entrySet()) {
            entry.getKey();
            entry.getValue().release();
        }
        for (Map.Entry<String, C1DRY> entry2 : this.LIZIZ.entrySet()) {
            entry2.getKey();
            entry2.getValue().release();
        }
        this.LIZ.clear();
        this.LIZIZ.clear();
    }

    public final void LIZIZ(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        C1DRY c1dryRemove = this.LIZ.remove(musicId);
        if (c1dryRemove != null) {
            c1dryRemove.cancel();
        }
        C1DRY c1dryRemove2 = this.LIZIZ.remove(musicId);
        if (c1dryRemove2 != null) {
            c1dryRemove2.cancel();
        }
    }

    public final void LIZ(String musicId, C1DRY task) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(task, "task");
        if (task instanceof C1DRR) {
            this.LIZ.put(musicId, task);
        } else {
            this.LIZIZ.put(musicId, task);
        }
    }

    public final void LIZLLL(String musicId, C1DRY task) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(task, "task");
        if (task instanceof C1DRR) {
            this.LIZ.remove(musicId);
        } else {
            this.LIZIZ.remove(musicId);
        }
    }
}
