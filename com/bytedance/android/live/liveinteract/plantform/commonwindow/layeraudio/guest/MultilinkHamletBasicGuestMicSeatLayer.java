package com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest;

import X.C0C8O;
import X.C0C8P;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0PN5;
import X.C1637570sbg;
import X.C315660CIv;
import X.C645310PCs;
import X.C664550PvG;
import X.C664690PvU;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC664060PuT;
import X.RunnableC664790Pve;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public abstract class MultilinkHamletBasicGuestMicSeatLayer extends C664690PvU {
    public RequestSongAvatarMicSeatView A;
    public Context B;
    public final CompositeDisposable y;
    public LinkMicQuickInteractView z;

    public abstract void LJJJJLI();

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663300PtF
    public boolean LJFF() {
        if (LJIILLIIL().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final RequestSongAvatarMicSeatView LJJJJL() {
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatView = this.A;
        if (requestSongAvatarMicSeatView != null) {
            return requestSongAvatarMicSeatView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestSongAvatarMicSeatView");
        return null;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void onDetach() {
        super.onDetach();
        RequestSongAvatarMicSeatView requestSongAvatarMicSeatViewLJJJJL = LJJJJL();
        requestSongAvatarMicSeatViewLJJJJL.LJ(0);
        requestSongAvatarMicSeatViewLJJJJL.LIZLLL();
        LinkMicQuickInteractView linkMicQuickInteractView = this.z;
        if (linkMicQuickInteractView != null) {
            linkMicQuickInteractView.LJIIJJI(0, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linkMicQuickInteractView.getExtraContainer(), LJJJJL());
        }
        this.B = null;
        this.y.dispose();
    }

    @Override // X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        LinkMicQuickInteractView linkMicQuickInteractView;
        BehaviorSubject<C315660CIv> behaviorSubject;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.A = new RequestSongAvatarMicSeatView(context);
        MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
        if (multiLinkMicSeatGiftIconElement != null) {
            linkMicQuickInteractView = multiLinkMicSeatGiftIconElement.LIZIZ;
        } else {
            linkMicQuickInteractView = null;
        }
        this.z = linkMicQuickInteractView;
        this.B = context;
        if (LJIIL() == 0) {
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJIL) != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = behaviorSubject.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 220), 93))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.y);
                }
            }
        }
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIIZI */
    public void LIZIZ(int i, C664550PvG itemData) throws NumberFormatException {
        BehaviorSubject<C315660CIv> behaviorSubject;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        Integer lastSubUILayout;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        LinkMicQuickInteractView linkMicQuickInteractView;
        String fanTicketDisplayStr;
        String idString;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(i, itemData);
        LinkMicQuickInteractView linkMicQuickInteractView2 = this.z;
        if (linkMicQuickInteractView2 != null) {
            C664550PvG c664550PvG = this.e;
            if (c664550PvG == null || (c0ci62 = c664550PvG.LJIIJ) == null || (iLinkPlayerInfoBridge2 = c0ci62.LIZ) == null || (fanTicketDisplayStr = iLinkPlayerInfoBridge2.getFanTicketDisplayStr()) == null) {
                fanTicketDisplayStr = "0";
            }
            C664550PvG c664550PvG2 = this.e;
            if (c664550PvG2 == null || (c0ci6 = c664550PvG2.LJIIJ) == null || (iLinkPlayerInfoBridge = c0ci6.LIZ) == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            linkMicQuickInteractView2.LIZIZ(fanTicketDisplayStr, idString);
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        boolean zBooleanValue = false;
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ.jl1()) != null && interfaceC1162204ZtJl1.getValue().booleanValue() && this.B != null && (linkMicQuickInteractView = this.z) != null) {
            TimonTransmit.android_view_View_post(linkMicQuickInteractView, new RunnableC664790Pve(this));
        }
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1162204ZtGl1 = c0pn5LIZ.gl1()) != null) {
            interfaceC1162204ZtGl1.getValue().booleanValue();
        }
        if (LJIIL() != 0) {
            InterfaceC664060PuT interfaceC664060PuTLJIILJJIL = LJIILJJIL();
            if (interfaceC664060PuTLJIILJJIL != null && (lastSubUILayout = interfaceC664060PuTLJIILJJIL.getLastSubUILayout()) != null) {
                lastSubUILayout.intValue();
            }
            LJJJJLI();
            return;
        }
        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
        if (c0pn5LIZ2 != null && (interfaceC1162204ZtLl1 = c0pn5LIZ2.ll1()) != null) {
            zBooleanValue = interfaceC1162204ZtLl1.getValue().booleanValue();
        }
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJIL) != null) {
            behaviorSubject.getValue();
        }
        if (zBooleanValue) {
            LJJJJLI();
        } else {
            LJJJJLI();
        }
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultilinkHamletBasicGuestMicSeatLayer(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, layoutConfig, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.y = new CompositeDisposable();
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIJ */
    public void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Boolean bool;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        Boolean bool2;
        LinkMicQuickInteractView linkMicQuickInteractView;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        for (String str : payload.keySet()) {
            if (Intrinsics.areEqual(str, "payload_key_hamlet_avatar_rending_update")) {
                Object obj = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_HAMLET_AVATAR_RENDING");
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    bool.booleanValue();
                    C0PN5.G.getClass();
                    C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                    if (c0pn5LIZ != null && (interfaceC1162204ZtLl1 = c0pn5LIZ.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
                        LJJJJLI();
                    }
                }
            } else if (Intrinsics.areEqual(str, "payload_key_request_song_open_update")) {
                Object obj2 = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_REQUEST_SONG_OPEN");
                if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
                    bool2.booleanValue();
                    if (this.B != null && (linkMicQuickInteractView = this.z) != null) {
                        TimonTransmit.android_view_View_post(linkMicQuickInteractView, new RunnableC664790Pve(this));
                    }
                }
            }
        }
    }
}
