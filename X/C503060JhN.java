package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503060JhN {
    public final FragmentActivity LIZ;
    public final InterfaceC1062530deC LIZIZ;
    public final CompletionBlock<Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C503060JhN) {
            return CheckNpe.checkEqual(((C503060JhN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsJsbEvaluationInputPanelParam:%s,%s,%s", LIZ());
    }

    public C503060JhN(FragmentActivity activity, InterfaceC1062530deC model, CompletionBlock<Object> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = model;
        this.LIZJ = callback;
    }
}
