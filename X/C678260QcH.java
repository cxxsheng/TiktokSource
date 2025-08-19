package X;

import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678260QcH {
    public final Function1<String, Unit> LIZ;
    public final Function1<ChapterDetail, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function1<ChapterDetail, Unit> LJ;
    public final Function1<ChapterDetail, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C678260QcH(Function1<? super String, Unit> modifyAbstractAction, Function1<? super ChapterDetail, Unit> modifyDetailAction, Function0<Unit> softInputHideAction, Function0<Boolean> isKnowledgeVideo, Function1<? super ChapterDetail, Unit> addKnowledgeAction, Function1<? super ChapterDetail, Unit> deleteKnowledgeAction) {
        Intrinsics.checkNotNullParameter(modifyAbstractAction, "modifyAbstractAction");
        Intrinsics.checkNotNullParameter(modifyDetailAction, "modifyDetailAction");
        Intrinsics.checkNotNullParameter(softInputHideAction, "softInputHideAction");
        Intrinsics.checkNotNullParameter(isKnowledgeVideo, "isKnowledgeVideo");
        Intrinsics.checkNotNullParameter(addKnowledgeAction, "addKnowledgeAction");
        Intrinsics.checkNotNullParameter(deleteKnowledgeAction, "deleteKnowledgeAction");
        this.LIZ = modifyAbstractAction;
        this.LIZIZ = modifyDetailAction;
        this.LIZJ = softInputHideAction;
        this.LIZLLL = isKnowledgeVideo;
        this.LJ = addKnowledgeAction;
        this.LJFF = deleteKnowledgeAction;
    }
}
