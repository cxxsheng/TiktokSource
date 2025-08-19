package X;

import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchHistoryOperation;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchPageStatus;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424490Gdw {
    public final Function0<Unit> LIZ;
    public final Function1<InspireSearchPageStatus, Unit> LIZIZ;
    public final Function2<InspireSearchHistoryOperation, List<String>, Unit> LIZJ;
    public final Function1<String, Unit> LIZLLL;

    public C424490Gdw(Function0 doBack, Function1 changePageStatus, Function1 refreshSugList, Function2 updateHistoryList) {
        Intrinsics.checkNotNullParameter(doBack, "doBack");
        Intrinsics.checkNotNullParameter(changePageStatus, "changePageStatus");
        Intrinsics.checkNotNullParameter(updateHistoryList, "updateHistoryList");
        Intrinsics.checkNotNullParameter(refreshSugList, "refreshSugList");
        this.LIZ = doBack;
        this.LIZIZ = changePageStatus;
        this.LIZJ = updateHistoryList;
        this.LIZLLL = refreshSugList;
    }
}
