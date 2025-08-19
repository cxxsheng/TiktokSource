package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16gY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20880316gY {
    public static final long LIZ(IRoomBase iRoomBase) {
        Intrinsics.checkNotNullParameter(iRoomBase, "<this>");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(iRoomBase.getIdStr());
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }
}
