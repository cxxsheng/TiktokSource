package X;

import com.bytedance.sync.v4.protocal.ConsumeType;

/* renamed from: X.14bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20340114bc {
    public static ConsumeType LIZ(int i) {
        ConsumeType consumeTypeFromValue = ConsumeType.fromValue(i);
        if (consumeTypeFromValue == null) {
            return ConsumeType.Increment;
        }
        return consumeTypeFromValue;
    }
}
