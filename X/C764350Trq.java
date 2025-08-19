package X;

import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Trq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764350Trq {
    public final UnifyEditorApi.Function LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764350Trq) {
            return CheckNpe.checkEqual(((C764350Trq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorApi$FunctionSwitch:%s,%s", LIZ());
    }

    public C764350Trq(UnifyEditorApi.Function function, String switchFrom) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(switchFrom, "switchFrom");
        this.LIZ = function;
        this.LIZIZ = switchFrom;
    }
}
