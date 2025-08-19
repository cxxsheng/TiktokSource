package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.BufferedSink;

/* renamed from: X.0FCT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCT extends AbstractC395670FWo {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public String LIZJ = "";

    @Override // X.AbstractC395670FWo
    public final String LIZIZ() {
        return "application/x-www-form-urlencoded";
    }

    @Override // X.AbstractC395670FWo
    public final long LIZ() {
        LIZLLL();
        return this.LIZJ.length();
    }

    public final void LIZLLL() {
        if (this.LIZJ.length() > 0) {
            return;
        }
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ);
                sb.append('&');
                this.LIZJ = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(this.LIZ.get(i));
            this.LIZJ = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZJ);
            sb3.append('=');
            this.LIZJ = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LIZJ);
            sb4.append(this.LIZIZ.get(i));
            this.LIZJ = StringBuilderCache.release(sb4);
        }
    }

    @Override // X.AbstractC395670FWo
    public final void LIZJ(BufferedSink bufferedSink) {
        if (bufferedSink == null) {
            return;
        }
        LIZLLL();
        bufferedSink.writeUtf8(this.LIZJ);
    }

    public C0FCT(List list, List list2) {
        this.LIZ = CollectionsKt___CollectionsKt.toList(list);
        this.LIZIZ = CollectionsKt___CollectionsKt.toList(list2);
    }
}
