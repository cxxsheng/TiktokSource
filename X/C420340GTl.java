package X;

import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420340GTl {
    public final Function1<Boolean, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function1<InspireCategory, Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;

    public C420340GTl(Function0 fetchPanels, Function1 backToRecord, Function0 isShootSame, Function0 isEnterDetail, Function0 clearEnterLoraPortraitState, Function0 onEnterLoraPortrait, Function0 goToSearchPage, Function0 getUnreadRecordList, Function0 cancelGetUnreadRecordList, Function0 jumpToAiFusionArchivesPage, Function1 onTabSelect) {
        Intrinsics.checkNotNullParameter(backToRecord, "backToRecord");
        Intrinsics.checkNotNullParameter(fetchPanels, "fetchPanels");
        Intrinsics.checkNotNullParameter(isShootSame, "isShootSame");
        Intrinsics.checkNotNullParameter(isEnterDetail, "isEnterDetail");
        Intrinsics.checkNotNullParameter(clearEnterLoraPortraitState, "clearEnterLoraPortraitState");
        Intrinsics.checkNotNullParameter(onEnterLoraPortrait, "onEnterLoraPortrait");
        Intrinsics.checkNotNullParameter(goToSearchPage, "goToSearchPage");
        Intrinsics.checkNotNullParameter(onTabSelect, "onTabSelect");
        Intrinsics.checkNotNullParameter(getUnreadRecordList, "getUnreadRecordList");
        Intrinsics.checkNotNullParameter(cancelGetUnreadRecordList, "cancelGetUnreadRecordList");
        Intrinsics.checkNotNullParameter(jumpToAiFusionArchivesPage, "jumpToAiFusionArchivesPage");
        this.LIZ = backToRecord;
        this.LIZIZ = fetchPanels;
        this.LIZJ = isShootSame;
        this.LIZLLL = isEnterDetail;
        this.LJ = clearEnterLoraPortraitState;
        this.LJFF = onEnterLoraPortrait;
        this.LJI = goToSearchPage;
        this.LJII = onTabSelect;
        this.LJIIIIZZ = getUnreadRecordList;
        this.LJIIIZ = cancelGetUnreadRecordList;
        this.LJIIJ = jumpToAiFusionArchivesPage;
    }
}
