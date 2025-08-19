package com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm;

import X.C1486800ogV;
import X.C15979067i;
import X.C1639270seQ;
import X.C173E;
import X.C173F;
import X.C173G;
import X.C173I;
import X.C173R;
import X.C173S;
import X.C20864816e3;
import X.C20881516gk;
import X.C20901916k2;
import X.C20934316pG;
import X.C210148175j;
import X.C210163175y;
import X.C2481609hD;
import X.C270180Abd;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC20887716hk;
import X.InterfaceC20920216mz;
import X.InterfaceC20941316qO;
import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IRecommendSearchBar;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.ITopTip;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorPkInviteViewModel extends ViewModel implements C173F {
    public final C173S a = new C173S(this);
    public final PublishSubject<Boolean> b;
    public final MutableLiveData<ITopTip> c;
    public final MutableLiveData<IRecommendSearchBar> d;
    public final MutableLiveData<List<Object>> e;
    public C210163175y f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<C173R> h;
    public boolean i;
    public boolean j;
    public final C173E k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public List<? extends IAnchorLinkUser> f6092m;
    public final InterfaceC1641580si9 n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData p;
    public final InterfaceC20920216mz q;
    public final C20881516gk r;

    public final int getCurrentScene() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 4)) {
            return 1;
        }
        return 7;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.l.dispose();
        C173E c173e = this.k;
        C173I c173i = c173e.LIZJ;
        InterfaceC20941316qO interfaceC20941316qO = c173i.LIZ;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(c173i.LIZJ);
        }
        c173i.LJ = null;
        C173G c173g = c173e.LIZLLL;
        Disposable disposable = c173g.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
            c173g.LIZIZ = null;
        }
        c173e.LJIIIIZZ = null;
        c173e.LJIIIZ.dispose();
        InterfaceC20920216mz interfaceC20920216mz = this.q;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this.r);
            interfaceC20920216mz.tG0(1, this.r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.16gk, X.16sy] */
    public MultiAnchorPkInviteViewModel() {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.j = true;
        C173E c173e = new C173E(C20901916k2.LJIIJ());
        this.k = c173e;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.l = compositeDisposable;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.n = interfaceC1641580si9;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.o = mutableLiveData;
        this.p = mutableLiveData;
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        this.q = interfaceC20920216mzLIZ;
        ?? r4 = new C20934316pG() { // from class: X.16gk
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                ILinkerReplyContent reply = ((ILinkerMessage) linkerMessage.castTo(ILinkerMessage.class)).getReply();
                if (reply != null && ((int) reply.getReplyStatus()) == 1) {
                    this.a.o.postValue(Boolean.TRUE);
                }
            }
        };
        this.r = r4;
        c173e.LJIIIIZZ = this;
        C173I c173i = c173e.LIZJ;
        c173i.getClass();
        c173i.LJ = c173e;
        InterfaceC20941316qO interfaceC20941316qO = c173i.LIZ;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(c173i.LIZJ);
        }
        c173e.LIZLLL.getClass();
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 348))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            }
        }
        if (interfaceC20920216mzLIZ != 0) {
            interfaceC20920216mzLIZ.gx0(7, r4);
            if (!C20864816e3.LIZ()) {
                interfaceC20920216mzLIZ.gx0(1, r4);
            }
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel$1, reason: invalid class name */
    /* loaded from: classes51.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiAnchorPkInviteViewModel.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            MultiAnchorPkInviteViewModel multiAnchorPkInviteViewModel = (MultiAnchorPkInviteViewModel) this.receiver;
            multiAnchorPkInviteViewModel.getClass();
            if ((p0 instanceof ILinkerMessageBridge) && ((int) ((ILinkerMessageBridge) ((ILinkerMessageBridge) p0).castTo(ILinkerMessage.class)).getType()) == 31) {
                multiAnchorPkInviteViewModel.o.postValue(Boolean.TRUE);
            }
        }
    }

    @Override // X.C173F
    public final void z71(List<? extends IBaseUser> inviteeList) {
        String strLIZ;
        boolean z;
        IRoom room;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        List<Object> value = this.e.getValue();
        if (value == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!value.isEmpty()) {
            for (Object obj : value) {
                if (obj instanceof C210148175j) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C210148175j c210148175j = (C210148175j) it.next();
            IBattleRival iBattleRival = c210148175j.LIZ;
            if (iBattleRival != null && (room = iBattleRival.getRoom()) != null && (owner = room.getOwner()) != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            IAnchorLinkUser iAnchorLinkUserYk1 = Yk1(strLIZ, this.f6092m);
            if (iAnchorLinkUserYk1 != null && iAnchorLinkUserYk1.getStatus() != 2) {
                if (iAnchorLinkUserYk1.getRoleType() != 4 && Zk1(strLIZ, inviteeList)) {
                    z = true;
                } else {
                    z = false;
                }
                c210148175j.LJIIJJI = z;
            }
        }
        this.e.setValue(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(java.lang.Integer r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel.al1(java.lang.Integer):void");
    }

    public static boolean Zk1(String str, List list) {
        if (str == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(C1639270seQ.LIZ((IBaseUser) it.next()), str)) {
                return true;
            }
        }
        return false;
    }

    public final IAnchorLinkUser Yk1(String str, List list) {
        String strLIZ;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) it.next();
            IBaseUser user = iAnchorLinkUser.getUser();
            if (user != null) {
                strLIZ = C1639270seQ.LIZ(user);
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(strLIZ, str)) {
                return iAnchorLinkUser;
            }
        }
        return null;
    }

    @Override // X.C173F
    public final void XO0(List<? extends IAnchorLinkUser> anchorList, List<? extends IAnchorLinkUser> waitingList, List<? extends IBaseUser> inviteeList, IRivalRankRecommendResponse iRivalRankRecommendResponse, boolean z) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(waitingList, "waitingList");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        iX(anchorList, waitingList, inviteeList, iRivalRankRecommendResponse, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01ec  */
    @Override // X.C173F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void iX(java.util.List<? extends com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r21, java.util.List<? extends com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r22, java.util.List<? extends com.bytedance.android.live.base.model.user.IBaseUser> r23, com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel.iX(java.util.List, java.util.List, java.util.List, com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse, boolean):void");
    }
}
