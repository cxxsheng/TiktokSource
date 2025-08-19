package X;

import com.bytedance.android.livesdk.message.model.InteractControlMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267450ATk implements InterfaceC1390105Pk {
    public final InteractControlMessage LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformControlMessageReceiver$OpenPlatformControlMessage:%s", this.LIZ);
    }

    public C267450ATk(InteractControlMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C267450ATk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C267450ATk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
