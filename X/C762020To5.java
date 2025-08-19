package X;

import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0To5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762020To5 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function1<AspectRatio, Unit> LJIIIZ;
    public final Function1<CoverTemplateExpandState, Unit> LJIIJ;

    public C762020To5(Function0 save, Function1 changeRatio, Function0 back, Function0 preview, Function0 change, Function0 coverGuide, Function0 coverReDiagnose, Function0 undo, Function0 redo, Function0 isVideoTextPanel, Function1 updateCoverTemplateExpandState) {
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(back, "back");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(change, "change");
        Intrinsics.checkNotNullParameter(coverGuide, "coverGuide");
        Intrinsics.checkNotNullParameter(coverReDiagnose, "coverReDiagnose");
        Intrinsics.checkNotNullParameter(undo, "undo");
        Intrinsics.checkNotNullParameter(redo, "redo");
        Intrinsics.checkNotNullParameter(isVideoTextPanel, "isVideoTextPanel");
        Intrinsics.checkNotNullParameter(changeRatio, "changeRatio");
        Intrinsics.checkNotNullParameter(updateCoverTemplateExpandState, "updateCoverTemplateExpandState");
        this.LIZ = save;
        this.LIZIZ = back;
        this.LIZJ = preview;
        this.LIZLLL = change;
        this.LJ = coverGuide;
        this.LJFF = coverReDiagnose;
        this.LJI = undo;
        this.LJII = redo;
        this.LJIIIIZZ = isVideoTextPanel;
        this.LJIIIZ = changeRatio;
        this.LJIIJ = updateCoverTemplateExpandState;
    }
}
