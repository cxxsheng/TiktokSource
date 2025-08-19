package com.bytedance.android.livesdk.interactivity.medialink.intercomment;

import X.C1578090r3k;
import X.C1580630r7q;
import X.C1606450rnU;
import X.C1608610rqy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C17IR;
import X.C17JB;
import X.C17LK;
import X.C17LL;
import X.C183P;
import X.C2078407yN;
import X.C21047817Ib;
import X.C2359291HGy;
import X.C941030aUE;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.InterComData;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.message.model.LinkIntercomInviteMessage;
import com.bytedance.android.livesdk.message.model.LinkIntercomReplyMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.ConstantKt;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class MediaInteractCommentDataContext extends C1627510sLS implements OnMessageListener {
    public static final C17JB p;
    public static final /* synthetic */ KProperty<Object>[] q;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final RoomContext c;
    public Disposable d;
    public final CompositeDisposable e;
    public final boolean f;
    public final MutableLiveData<Integer> g;
    public final MutableLiveData h;
    public final C951570alE i;
    public final MutableLiveData<Boolean> j;
    public final C17IR k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6632m;
    public boolean n;
    public long o;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MediaInteractCommentDataContext.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MediaInteractCommentDataContext.class, "onIconClickEvent", "getOnIconClickEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        p = new C17JB();
    }

    public final void Zk1() {
        long roomId;
        InterfaceC1162204Zt<Room> room;
        Room value;
        this.l = true;
        if (this.f6632m) {
            return;
        }
        this.f6632m = true;
        LinkInteractCommentApi linkInteractCommentApi = (LinkInteractCommentApi) LiveClient.get().getService(LinkInteractCommentApi.class);
        RoomContext roomContext = this.c;
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        Single<C941030aUE<InterComData>> singleIntercomInvite = linkInteractCommentApi.intercomInvite(roomId, C21047817Ib.LIZIZ());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(singleIntercomInvite.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 375), 210), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 376), 210)));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(X.InterfaceC1988607jt r7) {
        /*
            r6 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.g
            java.lang.Object r5 = r0.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.g
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r4 = 0
            if (r0 == 0) goto L57
            int r3 = r0.intValue()
        L17:
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r2 = 2
            r1 = 1
            r0 = 4
            if (r3 != 0) goto L37
            boolean r0 = r7 instanceof X.C2078407yN
            if (r0 == 0) goto L4f
            X.07yN r7 = (X.C2078407yN) r7
            boolean r0 = r7.LIZ
            if (r0 == 0) goto L35
            r4 = 1
        L2c:
            if (r5 == 0) goto L59
            int r0 = r5.intValue()
            if (r0 != r4) goto L59
            return
        L35:
            r4 = 2
            goto L2c
        L37:
            if (r3 == r1) goto L42
            if (r3 == r2) goto L42
            if (r3 != r0) goto L55
            boolean r0 = r7 instanceof X.C17LK
            if (r0 == 0) goto L55
            goto L2c
        L42:
            boolean r0 = r7 instanceof X.C1988507js
            if (r0 != 0) goto L53
            boolean r0 = r7 instanceof X.C17LL
            if (r0 != 0) goto L53
            boolean r0 = r7 instanceof X.C17LK
            if (r0 == 0) goto L55
            goto L2c
        L4f:
            boolean r0 = r7 instanceof X.C17LL
            if (r0 == 0) goto L55
        L53:
            r4 = 4
            goto L2c
        L55:
            r4 = r3
            goto L2c
        L57:
            r3 = 0
            goto L17
        L59:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r6.g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext.al1(X.07jt):void");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof LinkIntercomInviteMessage) {
            this.l = false;
            al1(new C2078407yN(false));
            return;
        }
        if (!(iMessage instanceof LinkIntercomReplyMessage)) {
            return;
        }
        LinkIntercomReplyMessage linkIntercomReplyMessage = (LinkIntercomReplyMessage) iMessage;
        String str = linkIntercomReplyMessage.mToast;
        if (str != null && str.length() != 0) {
            ToastUtil.centerToast(linkIntercomReplyMessage.mToast);
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        if (linkIntercomReplyMessage.mReplyStatus == 1) {
            al1(new C17LL());
            return;
        }
        if (this.f) {
            this.k.getClass();
            HashMap map = new HashMap();
            map.put("connection_scene", "connection");
            map.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
            C17IR.LIZ(map);
            C2359291HGy.LIZLLL().sendLog("livesdk_refuse_feedback", map, Room.class);
        }
        al1(new C17LK());
    }

    public MediaInteractCommentDataContext(int i) {
        boolean zBooleanValue;
        WRDSSettingItem<IntercomChangeSyncData> wRDSSettingItemAl1;
        Observable<C1608610rqy<IntercomChangeSyncData>> observableLIZIZ;
        Disposable disposableSubscribe;
        WRDSSettingItem<IntercomChangeSyncData> wRDSSettingItemAl12;
        IntercomChangeSyncData intercomChangeSyncDataLIZJ;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        RoomContext roomContext = (RoomContext) (c1627510sLSLJFF instanceof RoomContext ? c1627510sLSLJFF : null);
        this.c = roomContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        if (roomContext != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f = zBooleanValue;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = new MutableLiveData<>();
        this.k = new C17IR();
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 15)), compositeDisposable);
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.INTER_COM_INVITE.getIntType(), this);
            value.addMessageListener(MessageType.INTER_COM_REPLY.getIntType(), this);
        }
        C1580630r7q c1580630r7qLJFF = C1578090r3k.LJFF();
        if (c1580630r7qLJFF != null && (wRDSSettingItemAl12 = c1580630r7qLJFF.al1()) != null && (intercomChangeSyncDataLIZJ = wRDSSettingItemAl12.LIZJ()) != null) {
            if (intercomChangeSyncDataLIZJ.isInIntercom()) {
                al1(new C17LL());
            } else {
                al1(new C17LK());
            }
        }
        C1580630r7q c1580630r7qLJFF2 = C1578090r3k.LJFF();
        if (c1580630r7qLJFF2 != null && (wRDSSettingItemAl1 = c1580630r7qLJFF2.al1()) != null && (observableLIZIZ = wRDSSettingItemAl1.LIZIZ()) != null && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 372), 210))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
