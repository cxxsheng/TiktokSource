package X;

import android.graphics.RectF;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736810SoW {
    public final Function0<InterfaceC733950Sju> LIZ;
    public final Function0<InterfaceC733950Sju> LIZIZ;
    public final Function0<InterfaceC728350Sas> LIZJ;
    public final Function0<IEditPageEventsDelegate> LIZLLL;
    public final Function0<C736370Sno> LJ;
    public final Function1<Boolean, RectF> LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<Boolean> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Function0<Function2<Integer, Integer, Boolean>> LJIIJ;
    public final Function1<BaseSticker, RectF> LJIIJJI;
    public final Function1<ArrayList<InterfaceC734820SlJ>, Unit> LJIIL;
    public final Function0<EditStickerAdaptApi> LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C736810SoW(Function0<? extends InterfaceC733950Sju> stickerService, Function0<? extends InterfaceC733950Sju> projectStickerService, Function0<? extends InterfaceC728350Sas> onDeleteListener, Function0<? extends IEditPageEventsDelegate> eventsDelegate, Function0<C736370Sno> defaultStickerContainerConfig, Function1<? super Boolean, ? extends RectF> curImageRectF, Function0<Boolean> canPlay, Function0<Boolean> isNoteStructUpdateWithoutSkip, Function0<Boolean> isRealNoteStructUpdateWithoutSkip, Function0<Boolean> canPause, Function0<? extends Function2<? super Integer, ? super Integer, Boolean>> addDeleteAreaHandler, Function1<? super BaseSticker, ? extends RectF> stickerRectF, Function1<? super ArrayList<InterfaceC734820SlJ>, Unit> onCreateStickerGestureInterceptors, Function0<? extends EditStickerAdaptApi> editStickerAdaptApi) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(projectStickerService, "projectStickerService");
        Intrinsics.checkNotNullParameter(onDeleteListener, "onDeleteListener");
        Intrinsics.checkNotNullParameter(eventsDelegate, "eventsDelegate");
        Intrinsics.checkNotNullParameter(defaultStickerContainerConfig, "defaultStickerContainerConfig");
        Intrinsics.checkNotNullParameter(curImageRectF, "curImageRectF");
        Intrinsics.checkNotNullParameter(canPlay, "canPlay");
        Intrinsics.checkNotNullParameter(isNoteStructUpdateWithoutSkip, "isNoteStructUpdateWithoutSkip");
        Intrinsics.checkNotNullParameter(isRealNoteStructUpdateWithoutSkip, "isRealNoteStructUpdateWithoutSkip");
        Intrinsics.checkNotNullParameter(canPause, "canPause");
        Intrinsics.checkNotNullParameter(addDeleteAreaHandler, "addDeleteAreaHandler");
        Intrinsics.checkNotNullParameter(stickerRectF, "stickerRectF");
        Intrinsics.checkNotNullParameter(onCreateStickerGestureInterceptors, "onCreateStickerGestureInterceptors");
        Intrinsics.checkNotNullParameter(editStickerAdaptApi, "editStickerAdaptApi");
        this.LIZ = stickerService;
        this.LIZIZ = projectStickerService;
        this.LIZJ = onDeleteListener;
        this.LIZLLL = eventsDelegate;
        this.LJ = defaultStickerContainerConfig;
        this.LJFF = curImageRectF;
        this.LJI = canPlay;
        this.LJII = isNoteStructUpdateWithoutSkip;
        this.LJIIIIZZ = isRealNoteStructUpdateWithoutSkip;
        this.LJIIIZ = canPause;
        this.LJIIJ = addDeleteAreaHandler;
        this.LJIIJJI = stickerRectF;
        this.LJIIL = onCreateStickerGestureInterceptors;
        this.LJIILIIL = editStickerAdaptApi;
    }
}
