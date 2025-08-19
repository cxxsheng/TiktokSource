package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565010Lz6 extends C1B9D {
    public int c;

    @Override // X.C1B9D
    public final int hashCode() {
        Aweme aweme = this.b;
        if (aweme != null) {
            return aweme.hashCode();
        }
        return 0;
    }

    @Override // X.C1B9D
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C565010Lz6)) {
            return false;
        }
        C565010Lz6 c565010Lz6 = (C565010Lz6) obj;
        if (Intrinsics.areEqual(this.b, c565010Lz6.b) && this.c == c565010Lz6.c) {
            return true;
        }
        return false;
    }

    @Override // X.C1B9D, com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        C565010Lz6 c565010Lz6;
        C565010Lz6 c565010Lz62 = null;
        if (c2Model instanceof C565010Lz6) {
            c565010Lz6 = (C565010Lz6) c2Model;
        } else {
            c565010Lz6 = null;
        }
        if (c2Model2 instanceof C565010Lz6) {
            c565010Lz62 = (C565010Lz6) c2Model2;
        }
        if (c565010Lz6 == null || c565010Lz62 == null || !Intrinsics.areEqual(c565010Lz6.b, c565010Lz62.b) || c565010Lz6.c != c565010Lz62.c) {
            return false;
        }
        return true;
    }
}
