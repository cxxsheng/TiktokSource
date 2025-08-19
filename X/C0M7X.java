package X;

import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7X, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7X extends AbstractC567390M7a {
    public final ConcurrentHashMap<MediaType, Integer> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<MediaType, Integer> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Pair<MediaType, Integer>, Integer> LIZJ = new ConcurrentHashMap<>();
    public final AtomicInteger LIZLLL = new AtomicInteger(0);
    public final String LJ = "im_query_tag";

    @Override // X.AbstractC567390M7a, X.C0I31
    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" observeParseStaleDataException");
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC567390M7a, X.C0I31
    public final void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" observeParseIllegalStateException");
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC567390M7a, X.C0M9F
    public final void LIZJ(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" observeCombineFetch isStart ");
        sb.append(z);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        if (!z) {
            this.LIZLLL.addAndGet(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        r1 = 0;
     */
    @Override // X.AbstractC567390M7a, X.C0I31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.creativex.mediaimport.repository.api.MediaType r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "mediaType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r5, r0)
            java.util.concurrent.ConcurrentHashMap<kotlin.Pair<com.bytedance.creativex.mediaimport.repository.api.MediaType, java.lang.Integer>, java.lang.Integer> r2 = r4.LIZJ
            java.lang.Object r1 = r2.get(r3)
            if (r1 != 0) goto L21
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r2.putIfAbsent(r3, r1)
            if (r0 == 0) goto L21
            r1 = r0
        L21:
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M7X.LJFF(com.bytedance.creativex.mediaimport.repository.api.MediaType, int):void");
    }

    @Override // X.AbstractC567390M7a, X.InterfaceC567510M7m
    public final void LJI(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" observeGroupMaterialList listSize ");
        sb.append(i);
        sb.append(" isStart ");
        sb.append(z);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.C0M9I
    public final void LIZIZ(boolean z, MediaType mediaType, C567770M8m range, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(range, "range");
        if (i > 0) {
            Integer num = this.LIZ.get(mediaType);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.LIZ.put(mediaType, Integer.valueOf(iIntValue + i));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" observeCursorQuery start cursorCount ");
        sb.append(i);
        sb.append(" cursorQueryCnt mediaType ");
        sb.append(mediaType);
        sb.append(' ');
        sb.append(this.LIZ.get(mediaType));
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC567390M7a, X.C0I31
    public final void LIZLLL(boolean z, MediaType mediaType, int i, int i2, long j) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        if (i2 > 0) {
            Integer num = this.LIZIZ.get(mediaType);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.LIZIZ.put(mediaType, Integer.valueOf(iIntValue + i2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" observeParseMediaList start  requestCount ");
        sb.append(i);
        sb.append(" actualCount ");
        sb.append(i2);
        sb.append(" mediaType ");
        sb.append(mediaType);
        sb.append(" parseRecordMap ");
        sb.append(this.LIZIZ.get(mediaType));
        sb.append(" filterTimeCost ");
        sb.append(j);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }
}
