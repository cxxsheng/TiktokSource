package X;

import android.view.SurfaceView;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767710TxG {
    public final Function1<SurfaceView, Unit> LIZ;
    public final Function1<Boolean, Unit> LIZIZ;
    public final Function1<Integer, Unit> LIZJ;
    public final Function2<C767610Tx6, UnifyEditorCropPreviewApi.SaveCropInfoFrom, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function1<Pair<Integer, Integer>, Unit> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C767710TxG(Function1<? super SurfaceView, Unit> onSurfaceInflate, Function1<? super Boolean, Unit> onUserTouchProgress, Function1<? super Integer, Unit> onProgressChanged, Function2<? super C767610Tx6, ? super UnifyEditorCropPreviewApi.SaveCropInfoFrom, Unit> onSaveCropAreaState, Function0<Unit> onStartCropAction, Function0<Unit> onEndCropAction, Function1<? super Pair<Integer, Integer>, Unit> onRatioChanged) {
        Intrinsics.checkNotNullParameter(onSurfaceInflate, "onSurfaceInflate");
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        Intrinsics.checkNotNullParameter(onSaveCropAreaState, "onSaveCropAreaState");
        Intrinsics.checkNotNullParameter(onStartCropAction, "onStartCropAction");
        Intrinsics.checkNotNullParameter(onEndCropAction, "onEndCropAction");
        Intrinsics.checkNotNullParameter(onRatioChanged, "onRatioChanged");
        this.LIZ = onSurfaceInflate;
        this.LIZIZ = onUserTouchProgress;
        this.LIZJ = onProgressChanged;
        this.LIZLLL = onSaveCropAreaState;
        this.LJ = onStartCropAction;
        this.LJFF = onEndCropAction;
        this.LJI = onRatioChanged;
    }
}
