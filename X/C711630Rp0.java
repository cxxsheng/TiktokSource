package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711630Rp0 implements InterfaceC711640Rp1 {
    public final /* synthetic */ Function1<NLEModel, List<NLETrackSlot>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C711630Rp0(Function1<? super NLEModel, ? extends List<? extends NLETrackSlot>> function1) {
        this.LIZ = function1;
    }

    @Override // X.InterfaceC711640Rp1
    public final List<NLETrackSlot> LIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        return this.LIZ.invoke(nleModel);
    }
}
