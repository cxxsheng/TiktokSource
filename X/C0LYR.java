package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYR implements C0LVP {
    public final MultiTrackLayout a;
    public Map<NLETrackSlot, Set<C0LVS>> b;
    public List<? extends NLETrackSlot> c;
    public float d;
    public int e;
    public int f;
    public final String g;

    @Override // X.C0LVP
    public final String getTag() {
        return this.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0259, code lost:
    
        r5 = (r14.LJIIJJI() / 1000) + (r34.d / X.C726000STb.LIZIZ());
        r9 = 1000;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0252 A[PHI: r9
      0x0252: PHI (r9v4 float) = (r9v3 float), (r9v10 float) binds: [B:23:0x00ba, B:85:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r33v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.Set] */
    @Override // X.C0LVP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0LVZ LJIILL() {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LYR.LJIILL():X.0LVZ");
    }

    public C0LYR(MultiTrackLayout multiTrack) {
        Intrinsics.checkNotNullParameter(multiTrack, "multiTrack");
        this.a = multiTrack;
        this.b = new LinkedHashMap();
        this.c = new ArrayList();
        this.e = -1;
        this.f = -1;
        this.g = "MainVideoFrameRequest";
    }

    @Override // X.C0LVP
    public final void LLJJJIL(C548150LVa key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (Map.Entry<NLETrackSlot, Set<C0LVS>> entry : this.b.entrySet()) {
            NLETrackSlot key2 = entry.getKey();
            Iterator<T> it = entry.getValue().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    C0LVS c0lvs = (C0LVS) next;
                    if (Intrinsics.areEqual(c0lvs.LIZ, key.LIZ) && c0lvs.LIZIZ == key.LIZIZ) {
                        if (next != null) {
                            this.a.LIZLLL(this.c.indexOf(key2));
                        }
                    }
                }
            }
        }
    }
}
