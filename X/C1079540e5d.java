package X;

import com.ss.ugc.aweme.IMShareRecordStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079540e5d {
    public static final boolean LIZ(IMShareRecordStruct iMShareRecordStruct) {
        String str = iMShareRecordStruct.convId;
        if (str != null && Intrinsics.areEqual(str, String.valueOf(iMShareRecordStruct.convShortId))) {
            return true;
        }
        return false;
    }
}
