package X;

import com.bytedance.common.jato.gc.GCListener;
import java.util.HashMap;

/* renamed from: X.0j0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268420j0H extends GCListener {
    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCEnd(int i, int i2, int i3, long j, boolean z, long j2, long j3, long j4, long j5, long j6) {
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onWaitGc(int i, int i2, int i3) {
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCStart(int i, int i2, int i3) {
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(i2));
        map.put("cause", Integer.valueOf(i3));
        C1268490j0O.LIZ.getClass();
        C1268490j0O.LIZIZ.LJ("on_gc_start", map);
    }
}
