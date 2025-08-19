package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0PZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651200PZj implements Iterator<Pair<? extends String, ? extends Class<? extends AbstractC650230PVq>>>, KMappedMarker {
    public int a;
    public final /* synthetic */ C651190PZi b;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < ((ArrayList) this.b.a).size()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Pair<? extends java.lang.String, ? extends java.lang.Class<? extends X.0PVq>>] */
    @Override // java.util.Iterator
    public final Pair<? extends String, ? extends Class<? extends AbstractC650230PVq>> next() {
        List<Pair<String, Class<? extends AbstractC650230PVq>>> list = this.b.a;
        int i = this.a;
        this.a = i + 1;
        return ((ArrayList) list).get(i);
    }

    public C651200PZj(C651190PZi c651190PZi) {
        this.b = c651190PZi;
    }
}
