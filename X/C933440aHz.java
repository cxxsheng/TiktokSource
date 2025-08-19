package X;

import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabRequestSplitOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933440aHz extends QStateViewModel<C933160aHX> {
    public static final /* synthetic */ int g = 0;
    public final List<InterfaceC934040aIx<C933160aHX>> e;
    public final List<InterfaceC934040aIx<C933160aHX>> f;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public final List<InterfaceC934040aIx<C933160aHX>> Yk1() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel
    public final List<InterfaceC934040aIx<C933160aHX>> Zk1() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C933440aHz() {
        C933160aHX c933160aHX;
        boolean z = true;
        boolean z2 = false;
        if (LiveTabRequestSplitOptSetting.LIZ()) {
            C0APH c0aph = new C0APH();
            C932220aG1 c932220aG1 = C932210aG0.LJIIIZ;
            c0aph.LIZ = c932220aG1.LIZ;
            c0aph.LIZJ = c932220aG1.LIZIZ;
            c0aph.LJFF = c932220aG1.LIZJ;
            c933160aHX = new C933160aHX(c0aph, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 65488);
        } else {
            C0APH c0aph2 = new C0APH();
            C932220aG1 c932220aG12 = C932210aG0.LJIIIZ;
            c0aph2.LIZ = c932220aG12.LIZ;
            c0aph2.LIZJ = c932220aG12.LIZIZ;
            c0aph2.LJFF = c932220aG12.LIZJ;
            c933160aHX = new C933160aHX(c0aph2, new C932890aH6(null, 0 == true ? 1 : 0, z2, z, z2, z2, 0 == true ? 1 : 0, 119), new C932910aH8(null, false, true, 3), new C932900aH7(null, false, true, 3), 64592);
        }
        super(c933160aHX);
        this.e = CollectionsKt__CollectionsKt.listOf((Object[]) new QReducerDelegate[]{new QReducerDelegate(new InterfaceC934060aIz<C933160aHX, InterfaceC933540aI9>() { // from class: X.0aHy
            @Override // X.InterfaceC934060aIz
            public final Class<InterfaceC933540aI9> LIZ() {
                return InterfaceC933540aI9.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C933160aHX LIZIZ(C0M4N dispatcher, C933160aHX c933160aHX2, InterfaceC933540aI9 interfaceC933540aI9) {
                C933160aHX data = c933160aHX2;
                InterfaceC933540aI9 action = interfaceC933540aI9;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof C933660aIL) {
                    C933660aIL c933660aIL = (C933660aIL) action;
                    boolean z3 = c933660aIL.LIZ;
                    C933140aHV c933140aHV = data.LJIIJ;
                    RefreshMethod refreshMethod = c933660aIL.LIZIZ;
                    RefreshType refreshType = c933660aIL.LIZJ;
                    c933140aHV.getClass();
                    return C933160aHX.LIZ(data, z3, false, false, false, false, null, null, null, null, null, new C933140aHV(refreshMethod, refreshType), null, 0, null, false, null, 64508);
                }
                if (action instanceof C933530aI8) {
                    C933530aI8 c933530aI8 = (C933530aI8) action;
                    int i = C933020aHJ.LIZ[c933530aI8.LIZIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return data;
                            }
                            return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, c933530aI8.LIZ.LIZLLL, null, null, 0, null, false, null, 65023);
                        }
                        C933170aHY c933170aHY = c933530aI8.LIZ;
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, null, c933170aHY.LIZIZ, c933170aHY.LIZJ, null, null, null, c933170aHY.LJFF, c933170aHY.LJI, c933170aHY.LJII, c933170aHY.LJIIIIZZ, 3711);
                    }
                    RequestSourceType requestSourceType = c933530aI8.LIZJ;
                    if (requestSourceType == RequestSourceType.BOTH) {
                        C933170aHY c933170aHY2 = c933530aI8.LIZ;
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, c933170aHY2.LIZ, c933170aHY2.LIZIZ, c933170aHY2.LIZJ, c933170aHY2.LIZLLL, null, null, c933170aHY2.LJFF, c933170aHY2.LJI, c933170aHY2.LJII, c933170aHY2.LJIIIIZZ, 3132);
                    }
                    if (requestSourceType == RequestSourceType.SPLIT_FEED) {
                        C933170aHY c933170aHY3 = c933530aI8.LIZ;
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, c933170aHY3.LIZ, null, null, null, null, null, c933170aHY3.LJFF, null, false, null, 61375);
                    }
                    if (requestSourceType != RequestSourceType.SPLIT_REVISIT) {
                        return data;
                    }
                    C933170aHY c933170aHY4 = c933530aI8.LIZ;
                    return C933160aHX.LIZ(data, false, false, false, false, false, null, null, c933170aHY4.LIZIZ, c933170aHY4.LIZJ, c933170aHY4.LIZLLL, null, null, c933170aHY4.LJFF, c933170aHY4.LJI, c933170aHY4.LJII, c933170aHY4.LJIIIIZZ, 3199);
                }
                if (action instanceof C933670aIM) {
                    C933670aIM c933670aIM = (C933670aIM) action;
                    C932900aH7 c932900aH7 = c933670aIM.LIZIZ;
                    if (c932900aH7 != null) {
                        return C933160aHX.LIZ(data, false, false, false, false, false, c933670aIM.LIZ, null, null, null, c932900aH7, null, null, 0, null, false, null, 64991);
                    }
                    C932530aGW.LIZIZ("ChangePageUIStateAction", "tab data changed");
                    return C933160aHX.LIZ(data, false, false, false, false, false, c933670aIM.LIZ, null, null, null, null, null, null, 0, null, false, null, 65503);
                }
                if (action instanceof C933760aIV) {
                    return C933160aHX.LIZ(data, false, true, false, false, false, null, null, null, null, null, null, null, 0, null, false, null, 65528);
                }
                if (action instanceof C933750aIU) {
                    return C933160aHX.LIZ(data, false, true, true, false, false, null, null, null, null, null, null, null, 0, null, false, null, 65528);
                }
                if (action instanceof C933770aIW) {
                    return C933160aHX.LIZ(data, false, false, false, true, false, null, null, null, null, null, null, null, 0, null, false, null, 65527);
                }
                if (action instanceof C933780aIX) {
                    return C933160aHX.LIZ(data, false, false, false, false, true, null, null, null, null, null, null, null, 0, null, false, null, 65519);
                }
                if (action instanceof C933730aIS) {
                    InterfaceC932940aHB interfaceC932940aHB = ((C933730aIS) action).LIZ;
                    if (interfaceC932940aHB instanceof C932890aH6) {
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, null, (C932890aH6) interfaceC932940aHB, null, null, null, null, 0, null, false, null, 65407);
                    }
                    if (interfaceC932940aHB instanceof C932910aH8) {
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, (C932910aH8) interfaceC932940aHB, null, null, null, 0, null, false, null, 65279);
                    }
                    if (interfaceC932940aHB instanceof C932900aH7) {
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, (C932900aH7) interfaceC932940aHB, null, null, 0, null, false, null, 65023);
                    }
                    if (interfaceC932940aHB instanceof C932920aH9) {
                        return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, null, null, null, 0, (C932920aH9) interfaceC932940aHB, false, null, 57343);
                    }
                    if (!(interfaceC932940aHB instanceof C932930aHA)) {
                        return data;
                    }
                    return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, null, null, null, 0, null, false, (C932930aHA) interfaceC932940aHB, 32767);
                }
                if (action instanceof C933650aIK) {
                    C933650aIK c933650aIK = (C933650aIK) action;
                    return C933160aHX.LIZ(data, false, false, false, false, false, null, null, c933650aIK.LIZ, null, null, new C933140aHV(c933650aIK.LIZIZ, c933650aIK.LIZJ), null, 0, null, false, null, 64383);
                }
                if (!(action instanceof C933640aIJ)) {
                    return data;
                }
                C933640aIJ c933640aIJ = (C933640aIJ) action;
                return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, null, new C933140aHV(c933640aIJ.LIZIZ, c933640aIJ.LIZJ), null, 0, c933640aIJ.LIZ, false, null, 56319);
            }
        }), new QReducerDelegate(new InterfaceC934060aIz<C933160aHX, C933090aHQ>() { // from class: X.0aI3
            @Override // X.InterfaceC934060aIz
            public final Class<C933090aHQ> LIZ() {
                return C933090aHQ.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C933160aHX LIZIZ(C0M4N dispatcher, C933160aHX c933160aHX2, C933090aHQ action) {
                C933160aHX data = c933160aHX2;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, null, null, null, 0, null, false, null, 65471);
            }
        }), new QReducerDelegate(new InterfaceC934060aIz<C933160aHX, AbstractC933120aHT>() { // from class: X.0aI1
            @Override // X.InterfaceC934060aIz
            public final Class<AbstractC933120aHT> LIZ() {
                return AbstractC933120aHT.class;
            }

            @Override // X.InterfaceC934060aIz
            public final C933160aHX LIZIZ(C0M4N dispatcher, C933160aHX c933160aHX2, AbstractC933120aHT abstractC933120aHT) {
                C933160aHX data = c933160aHX2;
                AbstractC933120aHT action = abstractC933120aHT;
                Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof C933130aHU) {
                    return C933160aHX.LIZ(data, false, false, false, false, false, null, null, null, null, null, null, ((C933130aHU) action).LIZ, 0, null, false, null, 63487);
                }
                return data;
            }
        })});
        this.f = CollectionsKt__CollectionsKt.listOf((Object[]) new C934030aIw[]{new C934030aIw(new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1()), new C934030aIw(new C933490aI4())});
    }

    public final void bl1(int i) {
        wM(new C933720aIR(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void el1(RefreshMethod refreshMethod) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        wM(new C933520aI7(refreshMethod, RefreshType.REVISIT, "1,2,4,5,6", null, 0 == true ? 1 : 0, 24));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dl1(RefreshMethod refreshMethod) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        if (LiveTabRequestSplitOptSetting.LIZ()) {
            wM(new C933520aI7(refreshMethod, null, "1,2,3,4,5,6", 0 == true ? 1 : 0, RequestSourceType.BOTH, 10));
        } else {
            wM(new C933520aI7(refreshMethod, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30));
        }
    }

    public final void cl1(C0APH c0aph, boolean z) {
        wM(new C933690aIO(c0aph, z));
    }
}
