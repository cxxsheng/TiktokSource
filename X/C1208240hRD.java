package X;

import Y.AObjectS164S0100000_26;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import defpackage.SearchAiStreamControlVM;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208240hRD extends BaseTextCardPresenter {
    public final AObjectS164S0100000_26 i = new AObjectS164S0100000_26(this, 126);
    public final AObjectS164S0100000_26 j = new AObjectS164S0100000_26(this, NitaOptAB.OPEN_ALL);
    public LiveData<Boolean> k;
    public final HandlerC1208260hRF l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3072m;

    public C1208240hRD() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hRF
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                String id;
                FeedStructModel feedStructModel;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TextCardState: after time delay, set state to timeout. searchId=");
                    sb.append(this.r.U());
                    sb.append(", cardId=");
                    C1207240hPb c1207240hPb = (C1207240hPb) this.r.b;
                    if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
                        id = feedStructModel.getId();
                    } else {
                        id = null;
                    }
                    sb.append(id);
                    C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
                    C1208250hRE c1208250hREV = this.r.V();
                    if (c1208250hREV != null) {
                        c1208250hREV.el1();
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AiTextStatePresenter_<init>_mainHandler");
        this.l = (HandlerC1208260hRF) transmitHandler;
    }

    public final void Z() {
        String id;
        FeedStructModel feedStructModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearTimeoutTimer: searchId=");
        sb.append(U());
        sb.append(", cardId=");
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(this.l, 1);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184770gpM<List<C1205890hNQ>> c1184770gpM;
        super.onUnBind();
        C1208250hRE c1208250hREV = V();
        if (c1208250hREV != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StateVM: onTextCardUnBind ");
            sb.append(c1208250hREV.Yk1());
            C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
            c1208250hREV.c.postValue(AiTextCardState.UNBIND);
            c1208250hREV.d.setValue(CollectionsKt__CollectionsKt.emptyList());
            c1208250hREV.b = null;
        }
        C1208250hRE c1208250hREV2 = V();
        if (c1208250hREV2 != null && (c1184770gpM = c1208250hREV2.d) != null) {
            c1184770gpM.removeObserver(this.i);
        }
        LiveData<Boolean> liveData = this.k;
        if (liveData != null) {
            liveData.removeObserver(this.j);
        }
        this.k = null;
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0() {
        int iIntValue;
        String id;
        FeedStructModel feedStructModel;
        C1207210hPY c1207210hPY;
        C1208130hR2 c1208130hR2LIZLLL;
        C963880b55 c963880b55LIZLLL;
        C962000b23 c962000b23LJ;
        Integer numLIZ;
        LiveData<Boolean> liveData = this.k;
        if (liveData != null && Intrinsics.areEqual(liveData.getValue(), Boolean.FALSE)) {
            return;
        }
        Z();
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (c1207210hPY = (C1207210hPY) c1207240hPb.c) != null && (c1208130hR2LIZLLL = c1207210hPY.LIZLLL()) != null && (c963880b55LIZLLL = c1208130hR2LIZLLL.LIZLLL()) != null && (c962000b23LJ = c963880b55LIZLLL.LJ()) != null && (numLIZ = c962000b23LJ.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 30;
        }
        long j = iIntValue * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimeoutTimer: overtime=");
        sb.append(j);
        sb.append(", searchId=");
        sb.append(U());
        sb.append(", cardId=");
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (feedStructModel = c1207240hPb2.d) != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        sendEmptyMessageDelayed(1, j);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
    public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
        T(c1207240hPb);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    public final void X(AiStreamState streamState) {
        C1208250hRE c1208250hREV;
        Intrinsics.checkNotNullParameter(streamState, "streamState");
        if (streamState == AiStreamState.PAUSE_FINISHED) {
            C1208250hRE c1208250hREV2 = V();
            if ((c1208250hREV2 != null && c1208250hREV2.Zk1()) || (c1208250hREV = V()) == null) {
                return;
            }
            c1208250hREV.al1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    public final void Y(AiTextCardState textCardState) {
        String id;
        C1207240hPb c1207240hPb;
        FeedStructModel feedStructModel;
        String id2;
        C1207240hPb c1207240hPb2;
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ;
        AiCardClientDataHolder aiCardClientDataHolder;
        InterfaceC1207480hPz interfaceC1207480hPz;
        SearchAiStreamControlVM searchAiStreamControlVMLJIJI;
        C1207210hPY c1207210hPY2;
        C1207330hPk c1207330hPkLJ2;
        AiCardClientDataHolder aiCardClientDataHolder2;
        C1207210hPY c1207210hPY3;
        C1208130hR2 c1208130hR2LIZLLL;
        C963880b55 c963880b55LIZLLL;
        C1207620hQD c1207620hQDLIZ;
        FeedStructModel feedStructModel2;
        Intrinsics.checkNotNullParameter(textCardState, "textCardState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTextCardStateChange: renderState=");
        sb.append(textCardState.name());
        sb.append(", searchId=");
        sb.append(U());
        sb.append(", cardId=");
        C1207240hPb c1207240hPb3 = (C1207240hPb) this.b;
        String strLJI = null;
        if (c1207240hPb3 != null && (feedStructModel2 = c1207240hPb3.d) != null) {
            id = feedStructModel2.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        C1208250hRE c1208250hREV = V();
        if (c1208250hREV != null && c1208250hREV.Zk1()) {
            Z();
        }
        AiTextCardState aiTextCardState = AiTextCardState.END;
        if ((textCardState == aiTextCardState || textCardState == AiTextCardState.TIMEOUT) && (c1207240hPb = (C1207240hPb) this.b) != null && (feedStructModel = c1207240hPb.d) != null && (id2 = feedStructModel.getId()) != null) {
            C1207240hPb c1207240hPb4 = (C1207240hPb) this.b;
            if (c1207240hPb4 != null && (c1207210hPY3 = (C1207210hPY) c1207240hPb4.c) != null && (c1208130hR2LIZLLL = c1207210hPY3.LIZLLL()) != null && (c963880b55LIZLLL = c1208130hR2LIZLLL.LIZLLL()) != null && (c1207620hQDLIZ = c963880b55LIZLLL.LIZ()) != null) {
                strLJI = c1207620hQDLIZ.LJI();
            }
            if (textCardState == aiTextCardState) {
                C1207240hPb c1207240hPb5 = (C1207240hPb) this.b;
                if (c1207240hPb5 != null && (c1207210hPY2 = (C1207210hPY) c1207240hPb5.c) != null && (c1207330hPkLJ2 = c1207210hPY2.LJ()) != null && (aiCardClientDataHolder2 = c1207330hPkLJ2.LIZ) != null) {
                    ((Map) aiCardClientDataHolder2.A.getValue()).put(id2, "0");
                }
            } else if (textCardState == AiTextCardState.TIMEOUT && (c1207240hPb2 = (C1207240hPb) this.b) != null && (c1207210hPY = (C1207210hPY) c1207240hPb2.c) != null && (c1207330hPkLJ = c1207210hPY.LJ()) != null && (aiCardClientDataHolder = c1207330hPkLJ.LIZ) != null) {
                ((Map) aiCardClientDataHolder.A.getValue()).put(id2, "2");
            }
            C1207240hPb c1207240hPb6 = (C1207240hPb) this.b;
            if (c1207240hPb6 != null && (interfaceC1207480hPz = c1207240hPb6.g) != null && (searchAiStreamControlVMLJIJI = interfaceC1207480hPz.LJIJI(strLJI)) != null) {
                searchAiStreamControlVMLJIJI.LJIIIIZZ(id2, new C960990b0Q(true));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0197  */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C1207240hPb<X.C1207210hPY> r8) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1208240hRD.T(X.0hPb):void");
    }
}
