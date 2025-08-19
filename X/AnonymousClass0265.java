package X;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0265, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0265 extends AnonymousClass0268<AnonymousClass0265> {
    public final Set<String> LJFF;
    public String LJI;
    public String LJII;
    public final String LJIIIIZZ;

    @Override // X.AnonymousClass0268
    public final void LIZIZ(AnonymousClass0268 anonymousClass0268) {
        CollectionsKt__MutableCollectionsKt.addAll(this.LJFF, ((AnonymousClass0265) anonymousClass0268).LJFF);
    }

    @Override // X.AnonymousClass0268
    public final boolean LIZ(AnonymousClass0268 anonymousClass0268) {
        if (Intrinsics.areEqual(this.LJ, anonymousClass0268.LJ) && this.LIZJ == anonymousClass0268.LIZJ) {
            return true;
        }
        return false;
    }

    public AnonymousClass0265(String str, Uri uri, String str2, long j, long j2) {
        super(str, j, j2, uri, str2);
        this.LJIIIIZZ = "router";
        this.LJFF = new LinkedHashSet();
    }
}
