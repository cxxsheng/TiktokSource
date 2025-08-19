package X;

import com.bytedance.ies.sdk.widgets.KVData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1536305t8 {
    public static final boolean LIZ(KVData kVData) {
        Intrinsics.checkNotNullParameter(kVData, "<this>");
        if (kVData.getData() instanceof C04OP) {
            Object data = kVData.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.WidgetLoadedEvent");
            if (((C04OP) data).LIZ) {
                return false;
            }
            return true;
        }
        return true;
    }
}
