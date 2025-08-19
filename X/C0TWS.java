package X;

import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWS {
    public final InterfaceC429180GlV LIZ;
    public final Function1<File, String> LIZIZ;
    public final File LIZJ;

    public final File LIZ(File sourceFile) {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        return new File(this.LIZJ, this.LIZIZ.invoke(sourceFile));
    }

    public final String LIZIZ(String sourceFilePath) {
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        String absolutePath = LIZ(new File(sourceFilePath)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0TWS(InterfaceC429180GlV draftPathService, DraftResourceType targetDraftDic, Function1<? super File, String> fileNameMapper) {
        Intrinsics.checkNotNullParameter(draftPathService, "draftPathService");
        Intrinsics.checkNotNullParameter(targetDraftDic, "targetDraftDic");
        Intrinsics.checkNotNullParameter(fileNameMapper, "fileNameMapper");
        this.LIZ = draftPathService;
        this.LIZIZ = fileNameMapper;
        this.LIZJ = draftPathService.LIZLLL(targetDraftDic);
    }
}
