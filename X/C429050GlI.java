package X;

import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0GlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429050GlI {
    public static final C429050GlI LIZ = new C429050GlI();

    public static long LIZ(InfiniPackData infiniPackData) {
        String originResourcePath;
        if (infiniPackData == null) {
            return -1L;
        }
        try {
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList());
            Unit unit = null;
            if (infiniClipOriginalData != null) {
                if (StringExtKt.isNotNullOrEmpty(infiniClipOriginalData.getDraftDirFilePath())) {
                    originResourcePath = infiniClipOriginalData.getDraftDirFilePath();
                } else {
                    originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                }
                if (originResourcePath != null) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(originResourcePath, "/", false, 2, null)) {
                        originResourcePath = BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(originResourcePath));
                    }
                    Intrinsics.checkNotNull(originResourcePath);
                    File fileLIZ = C1898770zOy.LIZ(originResourcePath, true);
                    if (fileLIZ.isFile() && fileLIZ.exists()) {
                        return fileLIZ.length() / 1024;
                    }
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
            return -1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.ut.InfiniBigFileUploadConfigCenter", "gpac1ddrfisikb", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return -1L;
        }
    }
}
