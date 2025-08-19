package X;

import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import java.util.ArrayList;

/* renamed from: X.0Ij3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478620Ij3 {
    public static final ArrayList<ErrorCode> LIZ;
    public static final ErrorCode LIZIZ;
    public static final ErrorCode LIZJ;
    public static final ErrorCode LIZLLL;

    static {
        ArrayList<ErrorCode> arrayList = new ArrayList<>();
        LIZ = arrayList;
        ErrorCode errorCode = new ErrorCode(28005165, "认证用户不是C号用户");
        LIZIZ = errorCode;
        ErrorCode errorCode2 = new ErrorCode(28005166, "实名能力未授权");
        LIZJ = errorCode2;
        ErrorCode errorCode3 = new ErrorCode(28005167, "用户未进行实名认证");
        LIZLLL = errorCode3;
        arrayList.add(errorCode);
        arrayList.add(errorCode2);
        arrayList.add(errorCode3);
    }
}
