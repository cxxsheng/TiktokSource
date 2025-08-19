package X;

import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B55, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B55 extends C1B52 {
    public final MLVideoChannelType h;
    public final List<InterfaceC934040aIx<C1701930uHU>> i;
    public final List<InterfaceC934040aIx<C1701930uHU>> j;

    @Override // X.C1B52, com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public final List<InterfaceC934040aIx<C1701930uHU>> Yk1() {
        return this.j;
    }

    @Override // X.C1B52, com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public final List<InterfaceC934040aIx<C1701930uHU>> Zk1() {
        return this.i;
    }

    @Override // X.C1B52
    public final MLVideoChannelType bl1() {
        return this.h;
    }

    public C1B55() {
        MLVideoChannelType type = MLVideoChannelType.PAD_HISTORY_SECOND_PAGE;
        this.h = type;
        this.i = CollectionsKt__CollectionsKt.mutableListOf(new QReducerDelegate(new C1686850ttA()), new QReducerDelegate(new C1686880ttD()), new QReducerDelegate(new C1686870ttC()), new QReducerDelegate(new C1B3R()), new QReducerDelegate(new C1687190tti()));
        Intrinsics.checkNotNullParameter(type, "type");
        this.j = CollectionsKt__CollectionsKt.mutableListOf(new C934030aIw(new PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1(type)));
    }
}
