package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0PZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651190PZi implements Iterable<Pair<? extends String, ? extends Class<? extends AbstractC650230PVq>>>, KMappedMarker {
    public final List<Pair<String, Class<? extends AbstractC650230PVq>>> a = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator<Pair<? extends String, ? extends Class<? extends AbstractC650230PVq>>> iterator() {
        return new C651200PZj(this);
    }

    public final <T extends AbstractC650230PVq> void LIZ(String tag, Class<T> model) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(model, "model");
        ((ArrayList) this.a).add(TuplesKt.to(tag, model));
    }
}
