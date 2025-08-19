package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06IR {
    public static final IRoom LIZ(C06IF c06if) {
        Intrinsics.checkNotNullParameter(c06if, "<this>");
        DataCenter dataCenter = c06if.LIZLLL;
        if (dataCenter == null) {
            return null;
        }
        return (IRoom) dataCenter.get("data_room", (String) null);
    }
}
