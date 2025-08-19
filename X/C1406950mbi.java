package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406950mbi {
    public final NotesInfo LIZ;
    public final Function0<Unit> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1406950mbi)) {
            return false;
        }
        C1406950mbi c1406950mbi = (C1406950mbi) obj;
        return Intrinsics.areEqual(this.LIZ, c1406950mbi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1406950mbi.LIZIZ);
    }

    public final int hashCode() {
        NotesInfo notesInfo = this.LIZ;
        return ((notesInfo == null ? 0 : notesInfo.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelConfig(notesInfo=");
        sb.append(this.LIZ);
        sb.append(", primaryAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1406950mbi() {
        this(null, AFLambdaS327S0000000_29.get$arr$(213));
    }

    public C1406950mbi(NotesInfo notesInfo, Function0<Unit> primaryAction) {
        Intrinsics.checkNotNullParameter(primaryAction, "primaryAction");
        this.LIZ = notesInfo;
        this.LIZIZ = primaryAction;
    }
}
