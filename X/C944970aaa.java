package X;

import android.util.LruCache;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944970aaa extends LruCache<Long, Pair<? extends Integer, ? extends String>> {
    public int LIZ;

    public C944970aaa(int i) {
        super(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    @Override // android.util.LruCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void trimToSize(int r7) {
        /*
            r6 = this;
            int r5 = r6.size()
            int r0 = r6.LIZ
            int r4 = r5 - r0
            java.util.Map r0 = r6.snapshot()
            java.util.Set r2 = r0.entrySet()
            boolean r0 = r2.isEmpty()
            r1 = r0 ^ 1
            r0 = 0
            if (r1 == 0) goto L6c
            java.lang.Object r3 = kotlin.collections.CollectionsKt.last(r2)
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L6d
            java.lang.Object r1 = r3.getValue()
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r1.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        L33:
            if (r4 >= r1) goto L37
            int r4 = r1 + 1
        L37:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "trimToSize : currentSize: "
            r2.append(r1)
            r2.append(r5)
            java.lang.String r1 = " cleanSize: "
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " maxSize: "
            r2.append(r1)
            r2.append(r7)
            java.lang.String r1 = " head: "
            r2.append(r1)
            if (r3 == 0) goto L5e
            java.lang.Object r0 = r3.getKey()
        L5e:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r5 <= r7) goto L6f
            if (r4 > r7) goto L6f
            super.trimToSize(r4)
            return
        L6c:
            r3 = r0
        L6d:
            r1 = 0
            goto L33
        L6f:
            super.trimToSize(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C944970aaa.trimToSize(int):void");
    }

    @Override // android.util.LruCache
    public final int sizeOf(Long l, Pair<? extends Integer, ? extends String> pair) {
        l.longValue();
        Pair<? extends Integer, ? extends String> value = pair;
        Intrinsics.checkNotNullParameter(value, "value");
        return value.getFirst().intValue();
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Long l, Pair<? extends Integer, ? extends String> pair, Pair<? extends Integer, ? extends String> pair2) throws Throwable {
        final Long l2 = l;
        final Pair<? extends Integer, ? extends String> pair3 = pair;
        if (pair3 != null && z) {
            Single.create(new SingleOnSubscribe() { // from class: X.0sYL
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Object> it) {
                    long jLongValue;
                    Intrinsics.checkNotNullParameter(it, "it");
                    File file = new File(pair3.getSecond());
                    if (file.exists() && C0PPS.LIZIZ(file)) {
                        Long l3 = l2;
                        if (l3 != null) {
                            jLongValue = l3.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        C1635470sYI.LIZ(jLongValue, 0L, pair3.getSecond(), "ai_lru_cache", null, null, null, 112);
                    }
                }
            }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
        }
    }
}
