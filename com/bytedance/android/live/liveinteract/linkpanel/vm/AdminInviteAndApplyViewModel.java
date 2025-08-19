package com.bytedance.android.live.liveinteract.linkpanel.vm;

import X.C0BZ7;
import X.C0Q6W;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C307660Buz;
import X.C671040QDr;
import X.C945080aal;
import Y.AActionS572S0100000_6;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListSource;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* loaded from: classes52.dex */
public final class AdminInviteAndApplyViewModel extends C1627510sLS {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(586));
    public Disposable c;
    public Disposable d;
    public final CompositeDisposable e;
    public final MutableLiveData<Pair<C12M5<IWaitingListResponse>, Throwable>> f;
    public final MutableLiveData<Pair<C12M5<PlayerInfoListData>, Throwable>> g;

    public AdminInviteAndApplyViewModel() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS572S0100000_6(this, 0));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        MutableLiveData<Pair<C12M5<IWaitingListResponse>, Throwable>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new Pair<>(null, null));
        this.f = mutableLiveData;
        MutableLiveData<Pair<C12M5<PlayerInfoListData>, Throwable>> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(new Pair<>(null, null));
        this.g = mutableLiveData2;
    }

    public final void Zk1() {
        boolean z;
        byte b;
        long jLJ = 20;
        if (LinkPanelUtilKt.LJIJ(C307660Buz.LIZLLL())) {
            if (!C307660Buz.LIZLLL() && !LinkPanelUtilKt.LJJIJIIJIL()) {
                z = false;
            } else {
                z = true;
            }
            IRoom iRoom = (IRoom) this.b.getValue();
            if (iRoom != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Disposable disposable = this.d;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
                long id = iRoom.getId();
                if (z) {
                    b = (byte) 3;
                } else {
                    b = 2;
                }
                C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
                if (c0bz7LIZ != null) {
                    jLJ = c0bz7LIZ.LJ();
                }
                Single<C12M5<PlayerInfoListData>> inviteList = linkAnchorApi.getInviteList(id, b, jLJ);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.d = inviteList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 31), 108), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 32), 108));
                return;
            }
            return;
        }
        IRoom iRoom2 = (IRoom) this.b.getValue();
        if (iRoom2 == null) {
            return;
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        if (C0Q6W.LJIIL()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LinkAnchorApi linkAnchorApi2 = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
            long id2 = iRoom2.getId();
            C0BZ7 c0bz7LIZ2 = C671040QDr.LIZ();
            if (c0bz7LIZ2 != null) {
                jLJ = c0bz7LIZ2.LJ();
            }
            Single<C12M5<PlayerInfoListData>> inviteList2 = linkAnchorApi2.getInviteList(id2, 1, jLJ);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            this.d = inviteList2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis2, this, 33), 108), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis2, this, 34), 108));
            return;
        }
        this.d = ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAllList(iRoom2.getId(), iRoom2.getOwnerUserIdString(), KtExtFunsKt.parseLong(iRoom2.getOwnerUserIdString()), 1, 1, false, "fetchInviteList").subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 239), 108), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, ReportExperiment.MASK_REPORT), 108));
    }

    public static void al1(AdminInviteAndApplyViewModel adminInviteAndApplyViewModel) {
        long jLIZLLL;
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null) {
            jLIZLLL = c0bz7LIZ.LIZLLL();
        } else {
            jLIZLLL = 10;
        }
        int iOrdinal = WaitingListType.UNKNOWN.ordinal();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IRoom iRoom = (IRoom) adminInviteAndApplyViewModel.b.getValue();
        if (iRoom != null) {
            Disposable disposable = adminInviteAndApplyViewModel.c;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            Single<C12M5<IWaitingListResponse>> linkWaitingList = ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(iRoom.getId(), jLIZLLL, "", iOrdinal, WaitingListSource.ANCHOR_PANEL.ordinal());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            adminInviteAndApplyViewModel.c = linkWaitingList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, adminInviteAndApplyViewModel, 35), 108), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, iRoom, adminInviteAndApplyViewModel, 8), 108));
        }
    }
}
