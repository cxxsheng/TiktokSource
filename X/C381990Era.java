package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Era, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C381990Era {
    public final String LIZ = "mutual_follow";

    public final Object LIZ() {
        boolean zLJIILL;
        Object objCreateFailure;
        List listEmptyList;
        File fileLJIIL = C19362310iI.LIZIZ.LJIIL(this.LIZ);
        if (fileLJIIL == null) {
            fileLJIIL = null;
        }
        if (fileLJIIL == null) {
            zLJIILL = false;
        } else if (fileLJIIL.exists()) {
            zLJIILL = true;
        } else {
            zLJIILL = C0HQ8.LJIILL(fileLJIIL.getAbsolutePath());
        }
        if (!zLJIILL) {
            Object objCreateFailure2 = ResultKt.createFailure(new RuntimeException("loadUid file not exist"));
            Result.m1866constructorimpl(objCreateFailure2);
            return objCreateFailure2;
        }
        try {
            objCreateFailure = FileUtils.LJ(fileLJIIL, "UTF-8");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rel1.fo.lis.IdListFileCache", "loadUidListSync-d1pmJ48", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            String str = (String) objCreateFailure;
            if (StringExtKt.isNotNullOrEmpty(str)) {
                Intrinsics.checkNotNull(str);
                listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(listEmptyList);
            return listEmptyList;
        }
        Object objCreateFailure3 = ResultKt.createFailure(new RuntimeException("loadUid file error"));
        Result.m1866constructorimpl(objCreateFailure3);
        return objCreateFailure3;
    }
}
