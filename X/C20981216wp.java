package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS2S0200100_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.multianchor.connect.RelinkBackendService;
import com.bytedance.android.live.revlink.impl.pk.service.RingDrawable;
import com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.16wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20981216wp implements C07VH, InterfaceC20983616xD {
    public static final String j;
    public final InterfaceC20941316qO a;
    public final C20955016sb b;
    public C408100Fsb c;
    public C20950916rw d;
    public RelinkBackendService e;
    public List<String> f;
    public final CompositeDisposable g;
    public Disposable h;
    public Disposable i;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/ttlive_anim_pk_random_point.webp");
        j = StringBuilderCache.release(sb);
    }

    public final AbstractC20950316rq LJIIIZ() {
        InterfaceC1162204Zt<AbstractC20950316rq> interfaceC1162204ZtZk1;
        AbstractC20950316rq value;
        C20950916rw c20950916rw = this.d;
        if (c20950916rw == null || (interfaceC1162204ZtZk1 = c20950916rw.Zk1()) == null || (value = interfaceC1162204ZtZk1.getValue()) == null) {
            return C20950716ru.LIZ;
        }
        return value;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.g.dispose();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final IRoom getRoom() {
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    @Override // X.C07VH
    public final void onStart() {
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<ISwitchSceneData> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe3;
        InterfaceC1616790s4A interfaceC1616790s4A2;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe4;
        InterfaceC1616790s4A interfaceC1616790s4A3;
        PublishSubject publishSubjectOnEvent4;
        Disposable disposableSubscribe5;
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(384));
        C20950916rw c20950916rw = (C20950916rw) pairLIZ.getFirst();
        this.d = c20950916rw;
        if (c20950916rw != null) {
            C183Q.LIZ(Reflection.getOrCreateKotlinClass(C20950916rw.class), c20950916rw);
        }
        this.g.add((Disposable) pairLIZ.getSecond());
        this.e = new RelinkBackendService(this, (C20950916rw) pairLIZ.getFirst());
        C20950916rw c20950916rw2 = this.d;
        if (c20950916rw2 != null && (interfaceC1616790s4A3 = (InterfaceC1616790s4A) c20950916rw2.d.LIZ(c20950916rw2, C20950916rw.f4329m[1])) != null && (publishSubjectOnEvent4 = interfaceC1616790s4A3.onEvent()) != null && (disposableSubscribe5 = publishSubjectOnEvent4.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 570), 989))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe5, this.g);
        }
        C20950916rw c20950916rw3 = this.d;
        if (c20950916rw3 != null && (interfaceC1616790s4A2 = (InterfaceC1616790s4A) c20950916rw3.e.LIZ(c20950916rw3, C20950916rw.f4329m[2])) != null && (publishSubjectOnEvent3 = interfaceC1616790s4A2.onEvent()) != null && (disposableSubscribe4 = publishSubjectOnEvent3.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 571), 961))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.g);
        }
        C20950916rw c20950916rw4 = this.d;
        if (c20950916rw4 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c20950916rw4.f.LIZ(c20950916rw4, C20950916rw.f4329m[3])) != null && (publishSubjectOnEvent2 = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 558), 963))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.g);
        }
        C20950916rw c20950916rw5 = this.d;
        if (c20950916rw5 != null && (interfaceC1616790s4AAl1 = c20950916rw5.al1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 560), 966))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.g);
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 567), 988))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
    }

    @Override // X.InterfaceC20983616xD
    public final void LIZLLL(C20982716x4 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIIIZZ("cancelSuccess", true);
    }

    @Override // X.InterfaceC20983616xD
    public final void LJFF(C20982916x6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LIZ;
        if (i != 4 && i != 1) {
            LJIILL(C20950716ru.LIZ);
        }
    }

    public final List<String> LJIILIIL(boolean z) {
        C20950816rv c20950816rv;
        C20982816x5 c20982816x5;
        if (z) {
            AbstractC20950316rq abstractC20950316rqLJIIIZ = LJIIIZ();
            if (!(abstractC20950316rqLJIIIZ instanceof C20950816rv) || (c20950816rv = (C20950816rv) abstractC20950316rqLJIIIZ) == null || (c20982816x5 = c20950816rv.LIZ) == null) {
                return null;
            }
            return c20982816x5.LIZ;
        }
        return CollectionsKt___CollectionsKt.toList(this.f);
    }

    public final void LJIILL(AbstractC20950316rq abstractC20950316rq) {
        AbstractC20950316rq value;
        InterfaceC1162204Zt<AbstractC20950316rq> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<AbstractC20950316rq> interfaceC1162204ZtZk12;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("relinkState ");
        C20950916rw c20950916rw = this.d;
        if (c20950916rw != null && (interfaceC1162204ZtZk12 = c20950916rw.Zk1()) != null) {
            value = interfaceC1162204ZtZk12.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(" -> ");
        sb.append(abstractC20950316rq);
        C21223317um.LJ("ttlive_anchor_link_relink", StringBuilderCache.release(sb), null);
        C20950916rw c20950916rw2 = this.d;
        if (c20950916rw2 != null && (interfaceC1162204ZtZk1 = c20950916rw2.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(abstractC20950316rq);
        }
    }

    public final void LJIIJJI(boolean z) {
        Map<String, String> mapKj0;
        String strLJIIZILJ;
        C20950916rw c20950916rw = this.d;
        String strLJFF = "";
        if (c20950916rw != null) {
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI == null) {
                strLJIIZILJ = "";
            } else {
                strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
            }
            Intrinsics.checkNotNullParameter(strLJIIZILJ, "<set-?>");
            c20950916rw.i = strLJIIZILJ;
        }
        C20950916rw c20950916rw2 = this.d;
        if (c20950916rw2 != null) {
            C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI2 != null) {
                strLJFF = c20900016jjLJJJJZI2.LJFF();
            }
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            c20950916rw2.j = strLJFF;
        }
        C20950916rw c20950916rw3 = this.d;
        if (c20950916rw3 != null) {
            InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ != null) {
                mapKj0 = interfaceC20912116lgLJJJJ.kj0();
            } else {
                mapKj0 = null;
            }
            c20950916rw3.k = mapKj0;
        }
        C20950916rw c20950916rw4 = this.d;
        if (c20950916rw4 != null) {
            c20950916rw4.l = z;
        }
    }

    @Override // X.InterfaceC20983616xD
    public final void LIZ(C20982716x4 params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1442730nXQ.LJ(C1419670mwE.LIZ(), th);
    }

    @Override // X.InterfaceC20983616xD
    public final void LIZIZ(C20982816x5 params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1442730nXQ.LJ(C1419670mwE.LIZ(), th);
    }

    @Override // X.InterfaceC20983616xD
    public final void LJII(C20982916x6 params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1442730nXQ.LJ(C1419670mwE.LIZ(), th);
        if (params.LIZ != 1) {
            LJIILL(C20950716ru.LIZ);
        }
    }

    public C20981216wp(InterfaceC20941316qO interfaceC20941316qO, C20955016sb linkDialogService) {
        Intrinsics.checkNotNullParameter(linkDialogService, "linkDialogService");
        this.a = interfaceC20941316qO;
        this.b = linkDialogService;
        this.c = new C408100Fsb(0L, 0L);
        this.f = new ArrayList();
        this.g = new CompositeDisposable();
    }

    public final void LJIIIIZZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearRelinkStatus source=");
        sb.append(str);
        C21223317um.LJ("ttlive_anchor_link_relink", StringBuilderCache.release(sb), null);
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        InterfaceC20983416xB interfaceC20983416xBLJJL = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL != null) {
            interfaceC20983416xBLJJL.z3(!C20982016wx.LIZJ());
        }
        if (C20982016wx.LIZJ()) {
            C20900116jk c20900116jkLJIIL = C20901916k2.LJIIL();
            if (c20900116jkLJIIL != null && c20900116jkLJIIL.LJI()) {
                InterfaceC20983416xB interfaceC20983416xBLJJL2 = C20901916k2.LJJL();
                if (interfaceC20983416xBLJJL2 != null) {
                    interfaceC20983416xBLJJL2.B3(ToolBarPic.PK_CLOSE_BROADCAST);
                }
            } else {
                InterfaceC20983416xB interfaceC20983416xBLJJL3 = C20901916k2.LJJL();
                if (interfaceC20983416xBLJJL3 != null) {
                    interfaceC20983416xBLJJL3.onMultiAnchorStateChange(2);
                }
            }
        }
        if (z) {
            this.f.clear();
        }
        LJIILL(C20950716ru.LIZ);
    }

    @Override // X.InterfaceC20983616xD
    public final void LIZJ(C20982816x5 params, ISwitchChannelInviteData iSwitchChannelInviteData) {
        String str;
        InterfaceC20941316qO interfaceC20941316qO;
        IAnchorLinkUser guestInfo;
        IBaseUser user;
        InterfaceC20983416xB interfaceC20983416xBLJJL;
        Intrinsics.checkNotNullParameter(params, "params");
        if (iSwitchChannelInviteData == null) {
            return;
        }
        if (iSwitchChannelInviteData.isFailure()) {
            ToastUtil.centerToast(iSwitchChannelInviteData.getToast());
            return;
        }
        LJIILL(new C20950816rv(params));
        this.f = CollectionsKt___CollectionsKt.toMutableList((Collection) params.LIZ);
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = iSwitchChannelInviteData.getWaitSec();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(1L, timeUnit);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.h = observableLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(longRef, 568), 984));
        InterfaceC20983416xB interfaceC20983416xBLJJL2 = C20901916k2.LJJL();
        if (interfaceC20983416xBLJJL2 != null) {
            interfaceC20983416xBLJJL2.v3(RingDrawable.ttlive_ic_pk_random_normal_circle);
        }
        List<String> list = params.LIZ;
        if ((!list.isEmpty()) && (str = (String) CollectionsKt___CollectionsKt.first((List) list)) != null && (interfaceC20941316qO = this.a) != null && (guestInfo = interfaceC20941316qO.getGuestInfo(str, null)) != null && (user = guestInfo.getUser()) != null && (interfaceC20983416xBLJJL = C20901916k2.LJJL()) != null) {
            interfaceC20983416xBLJJL.D3(user.getAvatarThumb());
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C21000816zz c21000816zz = C21000816zz.LIZ;
        c21000816zz.getClass();
        this.i = Observable.timer(((Number) C21000816zz.LJJIIJ.getValue(c21000816zz, C21000816zz.LIZIZ[26])).longValue(), timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(params, this, 105), 987));
    }

    public final void LJIIJ(int i, int i2, List inviteAnchorIds) {
        long jLIZJ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(inviteAnchorIds, "inviteAnchorIds");
        RelinkBackendService relinkBackendService = this.e;
        if (relinkBackendService != null) {
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            long id = 0;
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            IRoom room = getRoom();
            if (room != null) {
                id = room.getId();
            }
            C20982816x5 c20982816x5 = new C20982816x5(inviteAnchorIds, i, i2, jLIZJ, id);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchChannelInvite ");
            sb.append(c20982816x5);
            C21223317um.LIZLLL("ttlive_anchor_link_relink", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable observableLJIILIIL = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJIILIIL(c20982816x5.LIZLLL, c20982816x5.LJ, c20982816x5.LIZIZ, c20982816x5.LIZJ, c20982816x5.LIZ, c20982816x5.LJFF);
            if (observableLJIILIIL != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJIILIIL.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(c20982816x5, relinkBackendService, jCurrentTimeMillis, 18), 975), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(c20982816x5, relinkBackendService, jCurrentTimeMillis, 20), 978))) != null) {
                    relinkBackendService.d.add(disposableSubscribe);
                }
            }
        }
        LJIIJJI(true);
    }

    public final void LJIILJJIL(int i, long j2, long j3, int i2, int i3, String fromAnchorId) {
        long id;
        long jLIZJ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(fromAnchorId, "fromAnchorId");
        RelinkBackendService relinkBackendService = this.e;
        if (relinkBackendService != null) {
            IRoom room = getRoom();
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            C20982916x6 c20982916x6 = new C20982916x6(i, fromAnchorId, j2, id, jLIZJ, j3, i2, i3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchChannelReply ");
            sb.append(c20982916x6);
            C21223317um.LIZLLL("ttlive_anchor_link_relink", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<ExtraResponse<Object, Extra>> observableLJIIZILJ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJIIZILJ(c20982916x6.LIZ, c20982916x6.LIZIZ, c20982916x6.LIZJ, c20982916x6.LIZLLL, c20982916x6.LJ, c20982916x6.LJFF, c20982916x6.LJI, c20982916x6.LJII);
            if (observableLJIIZILJ != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableLJIIZILJ.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(c20982916x6, relinkBackendService, jCurrentTimeMillis, 23), 985), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(c20982916x6, relinkBackendService, jCurrentTimeMillis, 19), 972))) != null) {
                    relinkBackendService.d.add(disposableSubscribe);
                }
            }
        }
        if (i == 1) {
            LJIIJJI(false);
        }
    }
}
