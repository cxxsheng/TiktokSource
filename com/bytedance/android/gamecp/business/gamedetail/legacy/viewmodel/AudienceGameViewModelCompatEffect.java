package com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel;

import X.C0X5B;
import X.C12BW;
import X.C1478570oTE;
import X.C1627510sLS;
import X.C183P;
import X.C19602311fu;
import X.C19612811hb;
import X.C19617511iM;
import X.C19619511ig;
import X.C19620611ir;
import X.C19620711is;
import X.C19625611jf;
import X.C19625711jg;
import X.C19626811jr;
import X.C19634011l1;
import X.C19634111l2;
import X.C19634211l3;
import X.C19663511pm;
import X.C19664211pt;
import X.C19681511sg;
import X.C2422409Ul;
import X.C637502Ty;
import X.C646030PFm;
import X.C968940bDF;
import X.InterfaceC1162204Zt;
import X.InterfaceC19606011gV;
import X.InterfaceC19618211iT;
import X.InterfaceC19618411iV;
import Y.AConsumerS126S0100000_39;
import androidx.fragment.app.Fragment;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AudienceGameViewModelCompatEffect extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final Fragment e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public Disposable i;
    public boolean j;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        this.d.LIZ();
    }

    public final GamePromoteCommentViewModel LJ() {
        return (GamePromoteCommentViewModel) this.f.getValue();
    }

    public final C19617511iM LJFF() {
        return (C19617511iM) this.g.getValue();
    }

    public final C19602311fu LJI() {
        return (C19602311fu) this.h.getValue();
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZIZ() {
        LJII();
        ((InterfaceC19618411iV) useState(C2422409Ul.LIZ()).getFirst()).LIZ(this.e, new ALambdaS512S0200000_39(this, (C19619511ig) useConstant(C19634211l3.LIZIZ), 100));
        ((InterfaceC19618411iV) useState(C19625611jf.LIZ()).getFirst()).LIZ(this.e, new ALambdaS923S0100000_39(this, 265));
    }

    public final void LJII() {
        String str;
        String str2;
        String str3;
        String requestId;
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        String str4 = "";
        if (c19619511ig.LJIIJ == 1) {
            LJI().h = c19619511ig.LIZIZ;
            LJFF().h = c19619511ig.LJJJJIZL;
            LJ().getClass();
            LJI().g = c19619511ig.LJJJJIZL;
        } else {
            LJI().h = "";
            LJFF().h = c19619511ig.LIZIZ;
            LJ().getClass();
            LJI().g = c19619511ig.LIZIZ;
        }
        LJFF().l = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c19619511ig.LJIILIIL, c19619511ig.LJIILL));
        LJFF().f = c19619511ig.LIZ;
        LJFF().i = c19619511ig.LIZJ;
        LJFF().j = c19619511ig.LIZLLL;
        LJFF().k = c19619511ig.LJ;
        LJFF().getClass();
        LJFF().getClass();
        LJFF().getClass();
        LJFF().e = c19619511ig.LJIIJ;
        LJFF().getClass();
        LJFF().getClass();
        C19617511iM c19617511iMLJFF = LJFF();
        GameStageType gameStageType = c19619511ig.LJIJ;
        c19617511iMLJFF.getClass();
        Intrinsics.checkNotNullParameter(gameStageType, "<set-?>");
        c19617511iMLJFF.o = gameStageType;
        LJFF().getClass();
        LJFF().getClass();
        LJFF().r = c19619511ig.LJJIIZ;
        LJFF().q = (C19626811jr) useConstant(C19634111l2.LIZIZ);
        LJFF().s = ((C968940bDF) useConstant(C19634011l1.LIZIZ)).LIZ;
        try {
            Result.m1866constructorimpl(((InterfaceC19618411iV) useState(C19625711jg.LIZ()).getFirst()).LIZ(this.e, new ALambdaS512S0200000_39(this, c19619511ig, 99)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.leg.vie1.aud23", "in", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19612811hb.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 264), 55));
        this.i = disposableSubscribe;
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
        LJ().e = LJFF().e;
        LJ().f = false;
        LJ().k = this.e.getChildFragmentManager();
        LJ().I = c19619511ig.LJJLJ;
        GamePromoteCommentViewModel gamePromoteCommentViewModelLJ = LJ();
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if ((interfaceC19606011gV != null && interfaceC19606011gV.hasToolbarShow()) || (c19619511ig.LJIIJ == 1 && Intrinsics.areEqual(c19619511ig.LJJJJIZL, "video_anchor"))) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        gamePromoteCommentViewModelLJ.getClass();
        gamePromoteCommentViewModelLJ.f5384J = str;
        GamePromoteCommentViewModel gamePromoteCommentViewModelLJ2 = LJ();
        if (c19619511ig.LJIIJJI.length() > 0) {
            str2 = c19619511ig.LJIIJJI;
        } else {
            String str5 = c19619511ig.LIZLLL;
            if (str5 == null || str5.length() <= 0) {
                str2 = "";
            } else {
                str2 = c19619511ig.LIZLLL;
            }
        }
        gamePromoteCommentViewModelLJ2.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        gamePromoteCommentViewModelLJ2.K = str2;
        int i = LJFF().e;
        if (i != 0) {
            if (i != 1) {
                str3 = "";
            } else {
                str3 = c19619511ig.LJIIL;
            }
        } else {
            str3 = c19619511ig.LJ;
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModelLJ3 = LJ();
        if (str3 == null) {
            str3 = "";
        }
        gamePromoteCommentViewModelLJ3.getClass();
        gamePromoteCommentViewModelLJ3.L = str3;
        LJI().f = c19619511ig.LJIIJJI;
        LJI().getClass();
        LJI().i = c19619511ig.LJJJJ;
        String str6 = LJI().i;
        if ((str6 == null || str6.length() == 0) && c19619511ig.LJIIJ == 0) {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ == null || (requestId = roomLIZJ.getRequestId()) == null) {
                requestId = "";
            }
            C19602311fu c19602311fuLJI = LJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"impr_id\":\"");
            sb.append(requestId);
            sb.append("\"}");
            c19602311fuLJI.i = StringBuilderCache.release(sb);
        }
        try {
            C19602311fu c19602311fuLJI2 = LJI();
            String str7 = LJI().i;
            if (str7 != null) {
                str4 = str7;
            }
            c19602311fuLJI2.j = new JSONObject(str4).optString("impr_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.leg.vie1.aud23", "in", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJI().k = c19619511ig.LJIIL;
        LJI().l = c19619511ig.LJ;
        LJI().f3983m = c19619511ig.LJJJJI;
        LJI().n = c19619511ig.LJJJJIZL;
        LJI().A = c19619511ig.LJJJI;
        LJI().B = c19619511ig.LJJJIL;
        LJI().C = c19619511ig.LJJJJJ;
        LJI().D = c19619511ig.LJJLIIIJILLIZJL;
        LJI().E = c19619511ig.LJJJJJL;
        LJI().F = c19619511ig.LJJJJL;
        LJI().G = c19619511ig.LJJJJLL;
        LJI().getClass();
        LJI().x = c19619511ig.LJJJJZ;
        LJI().y = c19619511ig.LJJJJZI;
        C19602311fu c19602311fuLJI3 = LJI();
        String str8 = c19619511ig.LJJJLIIL;
        c19602311fuLJI3.getClass();
        Intrinsics.checkNotNullParameter(str8, "<set-?>");
        c19602311fuLJI3.I = str8;
        C19602311fu c19602311fuLJI4 = LJI();
        String str9 = c19619511ig.LJJJLL;
        c19602311fuLJI4.getClass();
        Intrinsics.checkNotNullParameter(str9, "<set-?>");
        c19602311fuLJI4.f3982J = str9;
        C19602311fu c19602311fuLJI5 = LJI();
        String str10 = c19619511ig.LJJJLZIJ;
        c19602311fuLJI5.getClass();
        Intrinsics.checkNotNullParameter(str10, "<set-?>");
        c19602311fuLJI5.K = str10;
        C19602311fu c19602311fuLJI6 = LJI();
        String str11 = c19619511ig.LJJJZ;
        c19602311fuLJI6.getClass();
        Intrinsics.checkNotNullParameter(str11, "<set-?>");
        c19602311fuLJI6.L = str11;
        LJI().z = c19619511ig.LJJL;
        LJI().o = c19619511ig.LJJLI;
        LJI().p = c19619511ig.LJJLIIIIJ;
        LJI().getClass();
        LJI().q = c19619511ig.LJIIJ;
        LJI().r = c19619511ig.LJJLIIIJ;
        LJI().s = c19619511ig.LJJLIIIJJI;
        LJI().f3984t = c19619511ig.LJJLIIIJJIZ;
        LJI().u = c19619511ig.LJJLIIIJL;
        LJI().v = c19619511ig.LJJLIIIJLJLI;
        LJI().w = c19619511ig.LJJLIIIJLLLLLLLZ;
        LJI().H = c19619511ig.LJIJJ;
        LJI().M = (HashMap) C637502Ty.LJII(new HashMap().getClass(), c19619511ig.LJI);
        LJI().e = this.e.hashCode();
        this.j = true;
    }

    public final void LJIIIZ(C19664211pt c19664211pt) {
        String str;
        C19663511pm c19663511pm;
        C19663511pm c19663511pm2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1 = LJFF().al1();
        if (c19664211pt == null || (c19663511pm2 = c19664211pt.LIZ) == null || (str = c19663511pm2.LIZ) == null) {
            str = "";
        }
        interfaceC1162204ZtAl1.setValue(str);
        C19617511iM c19617511iMLJFF = LJFF();
        boolean z = false;
        if (c19664211pt != null && (c19663511pm = c19664211pt.LIZ) != null && c19663511pm.LIZJ == 1) {
            z = true;
        }
        c19617511iMLJFF.n = !z;
    }

    public final void LJIIIIZZ(C19619511ig c19619511ig) {
        String strLJIJI;
        C19681511sg c19681511sgLJ;
        C19681511sg c19681511sgLJ2;
        C19626811jr c19626811jr = LJFF().q;
        String strLJIJJLI = null;
        if (c19626811jr != null && (c19681511sgLJ2 = c19626811jr.LJ()) != null) {
            strLJIJI = c19681511sgLJ2.LJIJI();
        } else {
            strLJIJI = null;
        }
        C19626811jr c19626811jr2 = LJFF().q;
        if (c19626811jr2 != null && (c19681511sgLJ = c19626811jr2.LJ()) != null) {
            strLJIJJLI = c19681511sgLJ.LJIJJLI();
        }
        LJ().h = c19619511ig.LIZ;
        GamePromoteCommentViewModel gamePromoteCommentViewModelLJ = LJ();
        GameCpInfo gameCpInfo = new GameCpInfo();
        gameCpInfo.a = c19619511ig.LIZ;
        gameCpInfo.b = strLJIJI;
        gameCpInfo.s = strLJIJJLI;
        gamePromoteCommentViewModelLJ.g = gameCpInfo;
        LJFF().g = strLJIJI;
        LJI().getClass();
        GameDetailTrackV2.LIZ = LJFF();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        int i;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!this.j) {
            return;
        }
        if (action instanceof C19620611ir) {
            try {
                LJFF().q = (C19626811jr) useConstant(C19634111l2.LIZIZ);
                LJFF().s = ((C968940bDF) useConstant(C19634011l1.LIZIZ)).LIZ;
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.leg.vie1.aud23", "ugadetcomp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (!(action instanceof C19620711is)) {
            return;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
        if (!(c1627510sLSLJFF instanceof C19602311fu)) {
            c1627510sLSLJFF = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
        if (c19602311fu != null && (i = c19602311fu.e) != 0 && i != this.e.hashCode()) {
            LJII();
            LJIIIIZZ((C19619511ig) useConstant(C19634211l3.LIZIZ));
            LJIIIZ((C19664211pt) ((InterfaceC19618411iV) useState(C19625611jf.LIZ()).getFirst()).LIZIZ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceGameViewModelCompatEffect(Store store, Fragment fragment) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = new C0X5B();
        this.e = fragment;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, (AudienceGameViewModelCompatEffect) GamePromoteCommentViewModel.class, (Class<BaseGamePromoteDetailViewModel>) 23));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, (AudienceGameViewModelCompatEffect) C19617511iM.class, (Class<BaseGamePromoteDetailViewModel>) 23));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, (AudienceGameViewModelCompatEffect) C19602311fu.class, (Class<BaseGamePromoteDetailViewModel>) 23));
    }
}
