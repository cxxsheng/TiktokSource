package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.CellMsgTypeBlackeListNormal;
import com.ss.android.ugc.aweme.im.sdk.abtest.CellMsgTypeBlackeListPrecise;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12p2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19913712p2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String[] strArr = CellMsgTypeBlackeListPrecise.LIZ;
        if (!ArraysKt___ArraysKt.contains((String[]) CellMsgTypeBlackeListPrecise.LIZIZ.getValue(), type)) {
            String[] strArr2 = CellMsgTypeBlackeListNormal.LIZ;
            if (!ArraysKt___ArraysKt.contains((String[]) CellMsgTypeBlackeListNormal.LIZIZ.getValue(), type)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
