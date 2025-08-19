package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment;

import X.AnonymousClass0701;
import X.AnonymousClass0753;
import X.C07QI;
import X.C1712206gP;
import com.bytedance.android.live.base.model.message.IRoomVerifyMessage;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayCommentPresenter extends C07QI<AnonymousClass0753> implements OnMessageListener {
    public boolean d = true;
    public Episode e;
    public CompositeDisposable f;

    @Override // X.C07QI
    public final void LJFF() {
        super.LJFF();
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            Intrinsics.checkNotNull(compositeDisposable);
            compositeDisposable.dispose();
        }
        this.e = null;
        this.f = null;
    }

    public final void LJI(AnonymousClass0753 iView) {
        Episode episodeLIZ;
        CompositeDisposable compositeDisposable;
        Intrinsics.checkNotNullParameter(iView, "iView");
        LIZLLL(iView);
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter);
        } else {
            episodeLIZ = null;
        }
        this.e = episodeLIZ;
        this.d = true;
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getROOM_VERIFY()), this);
        }
        CompositeDisposable compositeDisposable2 = this.f;
        if (compositeDisposable2 != null) {
            compositeDisposable2.dispose();
        }
        this.f = new CompositeDisposable();
        Disposable disposableLJIJI = AnonymousClass0701.LJFF().LJIJI(new ALambdaS887S0100000_3(this, 296));
        if (disposableLJIJI != null && (compositeDisposable = this.f) != null) {
            compositeDisposable.add(disposableLJIJI);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Episode episode;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        if (this.a != 0 && iMessage != null && Intrinsics.areEqual(iMessage.getMessageMethod(), C1712206gP.LIZ(VSMessageType.INSTANCE.getROOM_VERIFY())) && (iMessage instanceof IRoomVerifyMessage) && (episode = this.e) != null && episode.getRoomAuthStatus() != null) {
            IRoomVerifyMessage iRoomVerifyMessage = (IRoomVerifyMessage) iMessage;
            int iLJI = iRoomVerifyMessage.LJI();
            iRoomVerifyMessage.LJIIL();
            if (iLJI == 3) {
                Episode episode2 = this.e;
                if (episode2 != null && (roomAuthStatus2 = episode2.getRoomAuthStatus()) != null) {
                    roomAuthStatus2.setEnableChat(false);
                }
                AnonymousClass0753 anonymousClass0753 = (AnonymousClass0753) this.a;
                if (anonymousClass0753 != null) {
                    anonymousClass0753.Lc();
                    return;
                }
                return;
            }
            iRoomVerifyMessage.LJIILIIL();
            if (iLJI != 4) {
                return;
            }
            Episode episode3 = this.e;
            if (episode3 != null && (roomAuthStatus = episode3.getRoomAuthStatus()) != null) {
                roomAuthStatus.setEnableChat(true);
            }
            AnonymousClass0753 anonymousClass07532 = (AnonymousClass0753) this.a;
            if (anonymousClass07532 == null) {
                return;
            }
            anonymousClass07532.Lc();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a2  */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.07SD] */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v72, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent r24) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentPresenter.LJII(com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent):void");
    }
}
