package X;

import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.ARunnableS379S0100000_43;
import android.os.Handler;
import android.util.SparseArray;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176R, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C176R extends ViewModel {
    public boolean a;
    public int b = -1;
    public final CompositeDisposable c = new CompositeDisposable();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 137));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(277));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(278));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01wr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RevLinkAnchorBaseViewModel_mainHandler_delegate$lambda$3");
            return transmitHandler;
        }
    });

    public static C210174176j fl1() {
        return C20955716si.LIZLLL();
    }

    public static C210166176b dl1() {
        C210166176b.s.getClass();
        return C20877716g8.LIZIZ();
    }

    public final C176Q hl1() {
        return (C176Q) this.d.getValue();
    }

    public final C210164175z gl1() {
        C210166176b c210166176bDl1 = dl1();
        if (c210166176bDl1 != null) {
            return (C210164175z) c210166176bDl1.i.getValue();
        }
        return null;
    }

    public static long el1() {
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        if (anonymousClass1701.LJII().getEnableListOpt() != 2) {
            return 0L;
        }
        InterfaceC210179176o interfaceC210179176oLJII = anonymousClass1701.LJII();
        Intrinsics.checkNotNullParameter(interfaceC210179176oLJII, "<this>");
        if (interfaceC210179176oLJII.getListUpdateTimeOut() <= 0) {
            return 200L;
        }
        return interfaceC210179176oLJII.getListUpdateTimeOut();
    }

    public final IRoom bl1() {
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    public final long cl1() {
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            return value.getRoomId();
        }
        return 0L;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.c.dispose();
        int size = ((SparseArray) this.f.getValue()).size();
        for (int i = 0; i < size; i++) {
            QmiHandler.removeCallbacks2((Handler) this.g.getValue(), (Runnable) ((SparseArray) this.f.getValue()).valueAt(i));
        }
        ((SparseArray) this.f.getValue()).clear();
    }

    public C177W Yk1(boolean z) {
        C177W c177w = new C177W();
        c177w.LIZIZ = z;
        return c177w;
    }

    public final void il1(int i, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (el1() <= 0) {
            task.invoke();
        }
        Runnable runnable = (Runnable) ((SparseArray) this.f.getValue()).get(i);
        if (runnable != null) {
            QmiHandler.removeCallbacks2((Handler) this.g.getValue(), runnable);
        }
        Handler handler = (Handler) this.g.getValue();
        ARunnableS379S0100000_43 aRunnableS379S0100000_43 = new ARunnableS379S0100000_43(task, 23);
        ((SparseArray) this.f.getValue()).put(i, aRunnableS379S0100000_43);
        handler.postDelayed(aRunnableS379S0100000_43, el1());
    }

    public static C210148175j Zk1(int i, long j, IBattleRival iBattleRival, String str) {
        C210148175j c210148175j = new C210148175j();
        c210148175j.LIZIZ = iBattleRival.getRoom();
        c210148175j.LIZJ = iBattleRival.getLinkText();
        c210148175j.LJFF = iBattleRival.getRivalExtraInfo();
        c210148175j.LIZLLL = false;
        c210148175j.LJI = iBattleRival.getBattleRivalTagList();
        c210148175j.LIZ = iBattleRival;
        c210148175j.LJIIIZ = "";
        c210148175j.LJIIJ = null;
        c210148175j.LJIIL = 1;
        if (str == null) {
            str = "";
        }
        c210148175j.LJII = str;
        c210148175j.LJ = i;
        c210148175j.LJIIZILJ = iBattleRival.getRankSeasonInfo();
        return c210148175j;
    }

    public static void al1(C176R c176r, int i, String source, String str, int i2) {
        String posStr;
        int i3;
        String activityId = str;
        if ((i2 & 4) != 0) {
            activityId = "0";
        }
        if ((i2 & 8) != 0) {
            posStr = "";
        } else {
            posStr = null;
        }
        c176r.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(posStr, "posStr");
        C210174176j c210174176jFl1 = fl1();
        if (c210174176jFl1 != null) {
            C210166176b c210166176bDl1 = dl1();
            if (c210166176bDl1 != null) {
                i3 = c210166176bDl1.g;
            } else {
                i3 = 0;
            }
            c210174176jFl1.LJ(i3, i, activityId, source, posStr);
        }
    }
}
