package X;

import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import java.util.ArrayList;

/* renamed from: X.0J0A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0A {
    public static final ArrayList<ErrorCode> LIZ;

    static {
        ArrayList<ErrorCode> arrayList = new ArrayList<>();
        LIZ = arrayList;
        ErrorCode errorCode = new ErrorCode(40014, "param error!");
        ErrorCode errorCode2 = new ErrorCode(50000, "");
        arrayList.add(errorCode);
        arrayList.add(errorCode2);
    }
}
