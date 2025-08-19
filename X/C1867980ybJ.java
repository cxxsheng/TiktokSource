package X;

import com.bytedance.ilasdk.jni.AssetCmpDelegate;
import com.bytedance.ilasdk.jni.AssetTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867980ybJ extends AssetCmpDelegate implements InterfaceC1867990ybK {
    public final InterfaceC1867990ybK LIZ = null;

    @Override // com.bytedance.ilasdk.jni.AssetCmpDelegate
    public final boolean Cmp(AssetTask lhs, AssetTask rhs) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        InterfaceC1867990ybK interfaceC1867990ybK = this.LIZ;
        if (interfaceC1867990ybK != null && (boolValueOf = Boolean.valueOf(((C1867980ybJ) interfaceC1867990ybK).LIZ(lhs, rhs))) != null) {
            return boolValueOf.booleanValue();
        }
        return LIZ(lhs, rhs);
    }

    public final boolean LIZ(AssetTask l, AssetTask r) {
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(r, "r");
        if (l.getAsset_().getCreate_time_ms_() - r.getAsset_().getCreate_time_ms_() < 0) {
            return true;
        }
        return false;
    }
}
