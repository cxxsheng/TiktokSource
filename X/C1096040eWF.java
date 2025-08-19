package X;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nlemediajava.constant.NodeChangeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096040eWF {
    public final NodeChangeType LIZ;
    public final NLENode LIZIZ;
    public final NLENode LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1096040eWF) {
            return CheckNpe.checkEqual(((C1096040eWF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NodeChangeInfo:%s,%s,%s", LIZ());
    }

    public C1096040eWF(NodeChangeType changeType, NLENode oriNode, NLENode newNode) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Intrinsics.checkNotNullParameter(oriNode, "oriNode");
        Intrinsics.checkNotNullParameter(newNode, "newNode");
        this.LIZ = changeType;
        this.LIZIZ = oriNode;
        this.LIZJ = newNode;
    }
}
