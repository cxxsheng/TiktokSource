package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061610dci {
    public final FragmentActivity LIZ;
    public final InterfaceC1061670dco LIZIZ;
    public final CompletionBlock<InterfaceC1061780dcz> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1061610dci) {
            return CheckNpe.checkEqual(((C1061610dci) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsJsbInputPanelParam:%s,%s,%s", LIZ());
    }

    public C1061610dci(FragmentActivity activity, InterfaceC1061670dco model, CompletionBlock<InterfaceC1061780dcz> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = model;
        this.LIZJ = callback;
    }
}
