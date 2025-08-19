package X;

import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import java.util.ArrayList;

/* renamed from: X.0Ii0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477970Ii0 {
    public static final ArrayList<ErrorCode> LIZ;

    static {
        ArrayList<ErrorCode> arrayList = new ArrayList<>();
        LIZ = arrayList;
        ErrorCode errorCode = new ErrorCode(28005061, "awemeId not exist");
        ErrorCode errorCode2 = new ErrorCode(28005063, "awemeId not support");
        arrayList.add(errorCode);
        arrayList.add(errorCode2);
    }
}
