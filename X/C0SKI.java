package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SKI, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SKI {
    public final Function2<CreationData, InfiniComposer, Unit> LIZ;
    public final Function2<CreationData, InfiniComposer, Unit> LIZIZ;
    public final Function1<CreationData, Unit> LIZJ;
    public final Function1<CreationData, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SKI)) {
            return false;
        }
        C0SKI c0ski = (C0SKI) obj;
        return Intrinsics.areEqual(this.LIZ, c0ski.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ski.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ski.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ski.LIZLLL);
    }

    public final int hashCode() {
        Function2<CreationData, InfiniComposer, Unit> function2 = this.LIZ;
        int iHashCode = (function2 == null ? 0 : function2.hashCode()) * 31;
        Function2<CreationData, InfiniComposer, Unit> function22 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function22 == null ? 0 : function22.hashCode())) * 31;
        Function1<CreationData, Unit> function1 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<CreationData, Unit> function12 = this.LIZLLL;
        return iHashCode3 + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniRestoreLifecycle(onComposerRestoreBegin=");
        sb.append(this.LIZ);
        sb.append(", onComposerRestoreEnd=");
        sb.append(this.LIZIZ);
        sb.append(", onDraftRestoreBegin=");
        sb.append(this.LIZJ);
        sb.append(", onDraftRestoreEnd=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SKI() {
        this(null, null, null, null);
    }

    public C0SKI(Function1 function1, Function1 function12, Function2 function2, Function2 function22) {
        this.LIZ = function2;
        this.LIZIZ = function22;
        this.LIZJ = function1;
        this.LIZLLL = function12;
    }
}
