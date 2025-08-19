package X;

import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B53, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B53 extends C1B52 {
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

    public C1B53() {
        MLVideoChannelType type = MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE;
        this.h = type;
        this.i = CollectionsKt__CollectionsKt.listOf((Object[]) new QReducerDelegate[]{new QReducerDelegate(new C1686850ttA()), new QReducerDelegate(new C1686880ttD()), new QReducerDelegate(new C1686870ttC()), new QReducerDelegate(new C1B3R()), new QReducerDelegate(new C1687190tti()), new QReducerDelegate(new C1700600uFL())});
        Intrinsics.checkNotNullParameter(type, "type");
        this.j = CollectionsKt__CollectionsKt.mutableListOf(new C934030aIw(new LoadDataMiddlewareKt$LoadDataMiddleware$1(type)), new C934030aIw(new C23657098q()), new C934030aIw(new C2202131B0m(type)), new C934030aIw(new C2202111B0k(type)));
    }
}
