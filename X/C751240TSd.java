package X;

import android.database.Cursor;
import android.database.CursorWindow;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.lang.reflect.Field;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751240TSd {
    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(681922811);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static final void LJI() {
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("database_ext", "数据库-ext", "游标窗口");
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue == 8388608) {
                c426560GhHLIZ.LIZ("Resize cursor window size is equal to original size.");
                return;
            }
            declaredField.set(null, 8388608);
            c426560GhHLIZ.LIZ("Resize cursor window size successful! Resize form :" + iIntValue + "to 8388608");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dat5", "res6curwisi", "java/lang/Throwable", ProfileManager.VERSION);
            c426560GhHLIZ.LIZIZ(Log.getStackTraceString(th));
            c426560GhHLIZ.LIZ("refect resize cursor error:" + th.getMessage());
        }
    }

    public static final int LIZIZ(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        try {
            return cursor.getCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.co.dat5", "gcousaf1", "java/lang/Exception", ProfileManager.VERSION);
            LJI();
            return cursor.getCount();
        }
    }

    public static final boolean LIZJ(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        try {
            return cursor.moveToFirst();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dat5", "movtfirsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            LJI();
            return cursor.moveToFirst();
        }
    }

    public static final boolean LIZLLL(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        try {
            return cursor.moveToNext();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dat5", "movtnexsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            LJI();
            return cursor.moveToNext();
        }
    }

    public static final boolean LJFF(C425890GgC c425890GgC) {
        if (c425890GgC != null) {
            if (!Intrinsics.areEqual(c425890GgC.LJ(), Boolean.TRUE)) {
                if (!FileUtils.LIZJ(c425890GgC.LIZ()) && !FileUtils.LIZJ(DraftCoverExtKt.LIZLLL(c425890GgC))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final String LJII(Object obj) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            objCreateFailure = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(obj);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dat5", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            DraftMobUtils.LJ("brief_toJson", thM1869exceptionOrNullimpl, null);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0217 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0123 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0134 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0150 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a3 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:3:0x0021, B:11:0x0059, B:13:0x005f, B:14:0x0067, B:17:0x006e, B:20:0x0080, B:22:0x0088, B:24:0x0090, B:26:0x009a, B:27:0x009f, B:38:0x00d7, B:40:0x00dc, B:42:0x00e4, B:46:0x00ef, B:65:0x0156, B:67:0x016d, B:69:0x0175, B:71:0x017d, B:73:0x0187, B:74:0x018c, B:83:0x01c0, B:85:0x01cd, B:87:0x01d5, B:89:0x01dd, B:91:0x01e7, B:105:0x0229, B:106:0x022d, B:108:0x0238, B:110:0x023e, B:111:0x0246, B:92:0x01ea, B:93:0x01f1, B:94:0x01f2, B:96:0x01fa, B:98:0x0202, B:99:0x0207, B:100:0x0208, B:101:0x0217, B:75:0x018d, B:77:0x0195, B:79:0x019d, B:80:0x01a2, B:82:0x01b2, B:81:0x01a3, B:58:0x0123, B:60:0x0134, B:61:0x0149, B:63:0x0150, B:49:0x00fb, B:51:0x00ff, B:28:0x00a0, B:30:0x00a8, B:32:0x00b0, B:33:0x00b5, B:34:0x00b6, B:35:0x00c5, B:10:0x004f, B:4:0x003c, B:8:0x004a, B:7:0x0044), top: B:124:0x0021, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r7v7, types: [T, X.0GgC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft LJ(android.database.Cursor r16, boolean r17, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751240TSd.LJ(android.database.Cursor, boolean, kotlin.jvm.functions.Function1):com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft");
    }
}
