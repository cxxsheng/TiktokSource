package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C0ZSE;
import X.C17AR;
import X.C20900316jm;
import X.C20978116wK;
import X.C970720bG7;
import X.InterfaceC20873116fO;
import X.InterfaceC20889516i2;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20978916wS;
import X.InterfaceC20979516wY;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ForwardControlSnapShot implements InterfaceC20978916wS<List<? extends Long>>, InterfaceC20889516i2 {
    public final InterfaceC20873116fO a;
    public final InterfaceC20979516wY b;
    public final InterfaceC20900716jq c;
    public final CompositeDisposable d;
    public List<Long> e;
    public List<Long> f;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.c;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.c;
    }

    @Override // X.InterfaceC20978916wS
    public final void detach() {
        this.d.clear();
        this.e = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC20978916wS
    public final void LIZIZ() {
        MutableLiveData mutableLiveData;
        Disposable disposableLIZLLL;
        DisposableKt.bind(C0ZSE.LIZIZ(this.a.qe1(), new ForwardControlSnapShot$attach$1(this)), this.d);
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextLJJLIIJ = C20900316jm.LJJLIIJ(this);
        if (revLinkMultiChannelDataContextLJJLIIJ != null && (mutableLiveData = revLinkMultiChannelDataContextLJJLIIJ.e) != null && (disposableLIZLLL = C17AR.LIZLLL(mutableLiveData, new ForwardControlSnapShot$attach$2(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.d);
        }
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJIIZ = C20900316jm.LJJIIZ(this);
        ForwardControlSnapShot$attach$3 forwardControlSnapShot$attach$3 = new ForwardControlSnapShot$attach$3(this);
        anchorLinkUserCenterV2LJJIIZ.getClass();
        DisposableKt.bind(anchorLinkUserCenterV2LJJIIZ.LJ(new C970720bG7(forwardControlSnapShot$attach$3)), this.d);
    }

    public final void LIZ(IMultiChannelInfo iMultiChannelInfo) {
        List<Long> listEmptyList;
        Set<Long> setKeySet;
        if (iMultiChannelInfo != null && iMultiChannelInfo.getUseMultiChannel()) {
            Map<Long, String> channelMap = iMultiChannelInfo.getChannelMap();
            if (channelMap == null || (setKeySet = channelMap.keySet()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(setKeySet)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.f = listEmptyList;
            this.b.requestLayout();
            return;
        }
        this.f = CollectionsKt__CollectionsKt.emptyList();
    }

    public ForwardControlSnapShot(InterfaceC20873116fO rtcDataContext, C20978116wK snapShotContext, InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(rtcDataContext, "rtcDataContext");
        Intrinsics.checkNotNullParameter(snapShotContext, "snapShotContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = rtcDataContext;
        this.b = snapShotContext;
        this.c = context;
        this.d = new CompositeDisposable();
        this.e = CollectionsKt__CollectionsKt.emptyList();
        this.f = CollectionsKt__CollectionsKt.emptyList();
    }
}
