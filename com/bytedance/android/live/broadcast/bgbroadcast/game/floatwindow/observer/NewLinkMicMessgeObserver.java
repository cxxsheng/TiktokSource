package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C1457080nuZ;
import X.C1458060nw9;
import X.C183P;
import X.C20934316pG;
import X.InterfaceC1162204Zt;
import X.InterfaceC20920216mz;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.ILinkerInviteContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NewLinkMicMessgeObserver extends AbstractC1452790nne {
    public Disposable b;
    public ILinkerMessageBridge c;
    public Disposable d;
    public final C1458060nw9 e;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        InterfaceC20920216mz connectService;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (connectService = iLinkServiceExternal.getConnectService()) != null) {
            connectService.tG0(7, this.e);
        }
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC20920216mz connectService;
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
        if (middlewareRoomContext != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGm1 = middlewareRoomContext.Gm1();
            if (interfaceC1162204ZtGm1 != null && interfaceC1162204ZtGm1.getValue().booleanValue()) {
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (connectService = iLinkServiceExternal.getConnectService()) != null) {
                    connectService.gx0(7, this.e);
                    return;
                }
                return;
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGm12 = middlewareRoomContext.Gm1();
            if (interfaceC1162204ZtGm12 == null || (observableOnValueChanged = interfaceC1162204ZtGm12.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 36), 34))) == null) {
                return;
            }
            this.b = disposableSubscribe;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c A[PHI: r15
      0x006c: PHI (r15v4 java.lang.String) = (r15v1 java.lang.String), (r15v5 java.lang.String) binds: [B:20:0x006a, B:18:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[PHI: r15
      0x0078: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v4 java.lang.String), (r15v4 java.lang.String) binds: [B:20:0x006a, B:22:0x0070, B:24:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r25) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.NewLinkMicMessgeObserver.LJFF(int):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nw9] */
    public NewLinkMicMessgeObserver(C1457080nuZ dataContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = new C20934316pG() { // from class: X.0nw9
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void U3(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                if (i != 7) {
                    return;
                }
                Disposable disposable = this.a.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                C1452940nnt.LIZIZ(MessageSource.VOICE_LINK);
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void dd(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                long waitSec;
                IBaseUser user;
                String nickName;
                IImageModel avatarThumb;
                Disposable disposable;
                com.bytedance.android.livesdk.message.ILinkerMessage iLinkerMessage;
                ILinkerInviteContent invite;
                IAnchorLinkUserBridge anchorLinkUser;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                if (i != 7) {
                    return;
                }
                this.a.c = linkerMessage;
                ILinkerInviteContent invite2 = ((com.bytedance.android.livesdk.message.ILinkerMessage) linkerMessage.castTo(com.bytedance.android.livesdk.message.ILinkerMessage.class)).getInvite();
                if (invite2 != null) {
                    waitSec = invite2.getWaitSec();
                } else {
                    waitSec = 10;
                }
                FloatWindowDebugLog.LIZIZ("LinkMicMessageReceiver", "showNewVoiceLinkMessage");
                MessageSource messageSource = MessageSource.VOICE_LINK;
                ILinkerMessageBridge iLinkerMessageBridge = this.a.c;
                Integer numValueOf = null;
                if (iLinkerMessageBridge != null && (iLinkerMessage = (com.bytedance.android.livesdk.message.ILinkerMessage) iLinkerMessageBridge.castTo(com.bytedance.android.livesdk.message.ILinkerMessage.class)) != null && (invite = iLinkerMessage.getInvite()) != null && (anchorLinkUser = invite.getAnchorLinkUser()) != null) {
                    user = anchorLinkUser.getUser();
                } else {
                    user = null;
                }
                if (user != null) {
                    nickName = user.getNickName();
                    avatarThumb = user.getAvatarThumb();
                    numValueOf = Integer.valueOf(user.getGender());
                } else {
                    nickName = null;
                    avatarThumb = null;
                }
                C21049917Iw c21049917Iw = new C21049917Iw(nickName, avatarThumb, numValueOf, 0L, 0L, null, null, null);
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197f0);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                C1452940nnt.LIZJ(new C08UQ(messageSource, c21049917Iw, strLJJIII, new ALambdaS861S0100000_30(this.a, 14), new ALambdaS861S0100000_30(this.a, 15)));
                Disposable disposable2 = this.a.d;
                if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.a.d) != null) {
                    disposable.dispose();
                }
                this.a.d = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(waitSec, this.a, 1), 34));
            }
        };
    }
}
