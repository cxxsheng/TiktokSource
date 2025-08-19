package X;

import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897780zNN {
    public final Function1<InterfaceC1897890zNY, Unit> LIZ;
    public final Function1<ChapterDetail, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1897780zNN(Function1<? super InterfaceC1897890zNY, Unit> registerChapterListenerAction, Function1<? super ChapterDetail, Unit> updateChapterAction, Function0<Unit> draggedAction, Function0<Unit> beginDragAction) {
        Intrinsics.checkNotNullParameter(registerChapterListenerAction, "registerChapterListenerAction");
        Intrinsics.checkNotNullParameter(updateChapterAction, "updateChapterAction");
        Intrinsics.checkNotNullParameter(draggedAction, "draggedAction");
        Intrinsics.checkNotNullParameter(beginDragAction, "beginDragAction");
        this.LIZ = registerChapterListenerAction;
        this.LIZIZ = updateChapterAction;
        this.LIZJ = draggedAction;
        this.LIZLLL = beginDragAction;
    }
}
