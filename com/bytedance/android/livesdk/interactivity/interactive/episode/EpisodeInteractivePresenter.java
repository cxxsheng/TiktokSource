package com.bytedance.android.livesdk.interactivity.interactive.episode;

import X.AnonymousClass0701;
import X.C07JV;
import X.C07YZ;
import X.C1712206gP;
import X.C1922207Yb;
import X.C1922307Yc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1530705sE;
import X.InterfaceC1922107Ya;
import X.InterfaceC1923107Yk;
import X.InterfaceC902620ZMj;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class EpisodeInteractivePresenter extends C1922307Yc {
    public final C1922207Yb h = new InterfaceC902620ZMj() { // from class: X.07Yb
        @Override // X.InterfaceC902620ZMj
        public final void LIZJ(long j) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZLLL(long j) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJI(long j) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJII(boolean z) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZIZ(long j) {
            if (this.LIZ.getViewInterface() != 0) {
                ((InterfaceC1922107Ya) this.LIZ.getViewInterface()).hd0("pause", j, 0.0f, new JSONObject());
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJ(long j) {
            if (this.LIZ.getViewInterface() != 0) {
                ((InterfaceC1922107Ya) this.LIZ.getViewInterface()).hd0("seek", j, 1.0f, new JSONObject());
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJFF(long j) {
            if (this.LIZ.getViewInterface() != 0) {
                ((InterfaceC1922107Ya) this.LIZ.getViewInterface()).hd0("recovery", j, 1.0f, new JSONObject());
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZ(long j) {
            ViewModel viewModelLIZ;
            EpisodeInteractiveContext episodeInteractiveContext;
            EpisodeInteractiveContext episodeInteractiveContext2;
            InterfaceC1162304Zu interfaceC1162304Zu;
            InterfaceC1162304Zu interfaceC1162304Zu2;
            ViewModel viewModelLIZ2 = null;
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.LIZ.mDataCenter, null);
            if (c07jvLJIJI != null) {
                viewModelLIZ = c07jvLJIJI.LIZ();
            } else {
                viewModelLIZ = null;
            }
            if (viewModelLIZ instanceof EpisodeInteractiveContext) {
                episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ;
            } else {
                episodeInteractiveContext = null;
            }
            if (episodeInteractiveContext != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) episodeInteractiveContext.g.LIZ(episodeInteractiveContext, EpisodeInteractiveContext.j[5])) != null && ((Boolean) interfaceC1162304Zu2.getValue()).booleanValue()) {
                if (this.LIZ.getViewInterface() != 0) {
                    ((InterfaceC1922107Ya) this.LIZ.getViewInterface()).hd0("continue", j, 1.0f, new JSONObject());
                    return;
                }
                return;
            }
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.LIZ.mDataCenter, null);
            if (c07jvLJIJI2 != null) {
                viewModelLIZ2 = c07jvLJIJI2.LIZ();
            }
            if (!(viewModelLIZ2 instanceof EpisodeInteractiveContext) || (episodeInteractiveContext2 = (EpisodeInteractiveContext) viewModelLIZ2) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) episodeInteractiveContext2.g.LIZ(episodeInteractiveContext2, EpisodeInteractiveContext.j[5])) == null) {
                return;
            }
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
    };

    @Override // X.C1922307Yc, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        C07YZ.LIZIZ(this.h);
    }

    @Override // X.C1922307Yc, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    public final /* bridge */ /* synthetic */ void attachView(IWidget iWidget) {
        attachView((InterfaceC1922107Ya) iWidget);
    }

    @Override // X.C1922307Yc, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final /* bridge */ /* synthetic */ void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        attachView((InterfaceC1922107Ya) interfaceC1530705sE);
    }

    @Override // X.C1922307Yc
    /* renamed from: LJJJJL */
    public final void attachView(InterfaceC1922107Ya interfaceC1922107Ya) {
        InterfaceC1923107Yk interfaceC1923107YkLJIIIIZZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJII;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.attachView(interfaceC1922107Ya);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            VSMessageType vSMessageType = VSMessageType.INSTANCE;
            iMessageManager.addMessageListener(C1712206gP.LIZ(vSMessageType.getVS_INTERACTIVE_MESSAGE()), this);
            this.mMessageManager.addMessageListener(C1712206gP.LIZ(vSMessageType.getIN_ROOM_BANNER_MESSAGE()), this);
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null && c07jvLJIJI.LJIIJJI()) {
            this.d.add(AnonymousClass0701.LJIIIIZZ().LJIL(new ALambdaS887S0100000_3(this, 788)));
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.mDataCenter, null);
            if (c07jvLJIJI2 != null && (interfaceC1162204ZtCameraId = c07jvLJIJI2.cameraId()) != null && (observableOnValueChanged = interfaceC1162204ZtCameraId.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 787), MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID))) != null) {
                this.d.add(disposableSubscribe);
            }
            DataCenter dataCenter = this.mDataCenter;
            if (dataCenter != null && (interfaceC1923107YkLJIIIIZZ = AnonymousClass0701.LJIIIIZZ()) != null && (interfaceC1162204ZtLJII = interfaceC1923107YkLJIIIIZZ.LJII(dataCenter)) != null && interfaceC1162204ZtLJII.getValue().booleanValue()) {
                C07YZ.LIZ(this.h);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // X.C1922307Yc, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractivePresenter.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }
}
