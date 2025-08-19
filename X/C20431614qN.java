package X;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14qN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20431614qN {
    public static final int LIZIZ(ICursor iCursor, IMSdkContext imSdkContext, String columnName) {
        Intrinsics.checkNotNullParameter(iCursor, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return imSdkContext.getIIMUtilService().getCommonUtil().i3(iCursor, columnName);
    }

    public static final long LIZLLL(ICursor iCursor, IMSdkContext imSdkContext, String columnName) {
        Intrinsics.checkNotNullParameter(iCursor, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return imSdkContext.getIIMUtilService().getCommonUtil().getCursorLongValue(iCursor, columnName);
    }

    public static final int LIZ(ICursor iCursor, IMSdkContext imSdkContext, int i, String columnName) {
        Intrinsics.checkNotNullParameter(iCursor, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return imSdkContext.getIIMUtilService().getCommonUtil().getCursorIntValue(iCursor, i, columnName);
    }

    public static final long LIZJ(ICursor iCursor, IMSdkContext imSdkContext, int i, String columnName) {
        Intrinsics.checkNotNullParameter(iCursor, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return imSdkContext.getIIMUtilService().getCommonUtil().getCursorLongValue(iCursor, i, columnName);
    }
}
