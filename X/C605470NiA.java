package X;

import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605470NiA {
    public static SliceActionType LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        for (SliceActionType sliceActionType : SliceActionType.values()) {
            if (Intrinsics.areEqual(sliceActionType.getType(), type)) {
                return sliceActionType;
            }
        }
        return null;
    }
}
