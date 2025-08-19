package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C06RW;
import X.C079X;
import X.C07A5;
import X.C07A6;
import X.C07AL;
import X.C07J1;
import X.C1792506tM;
import X.C1870807Eh;
import X.InterfaceC1792606tN;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AdminRecordUpdateLoader extends C06RW implements OnMessageListener {
    public final Function0<Unit> h;
    public final Lazy i;
    public Disposable j;

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final boolean LIZIZ() {
        Boolean value = C07A6.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
        if (LiveRoomPermission.Companion.LIZJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.RECORD);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        IMessageManager iMessageManager;
        if (UserSetting.LIZ() && (iMessageManager = (IMessageManager) this.i.getValue()) != null) {
            iMessageManager.removeMessageListener(MessageType.ADMIN_PRIVILEGE_CHANGE.getIntType(), this);
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        DataCenter dataCenter;
        Room room;
        RoomAuthStatus roomAuthStatus;
        Disposable disposableSubscribe;
        Observable<List<C07AL>> observableGV0;
        if (UserSetting.LIZIZ()) {
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            C07A5 c07a5LIZ = C079X.LIZ(this.b);
            if (c07a5LIZ != null && (observableGV0 = c07a5LIZ.gV0(LiveRoomPermission.LJJI)) != null) {
                disposableSubscribe = observableGV0.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 622), 386));
            } else {
                disposableSubscribe = null;
            }
            this.j = disposableSubscribe;
        } else {
            IMessageManager iMessageManager = (IMessageManager) this.i.getValue();
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.ADMIN_PRIVILEGE_CHANGE.getIntType(), this);
            }
        }
        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
        if (LiveRoomPermission.Companion.LIZJ() && (dataCenter = this.b) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (roomAuthStatus = room.mRoomAuthStatus) != null && !roomAuthStatus.isEnableRecordScreen()) {
            this.a.LIZ.lambda$put$1("cmd_update_admin_record", Unit.INSTANCE);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C07J1 c07j1;
        List<Integer> list;
        if (iMessage instanceof C1870807Eh) {
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.AdminPrivilegeMessage");
            C1870807Eh c1870807Eh = (C1870807Eh) iMessage;
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin() && (c07j1 = c1870807Eh.a) != null) {
                int i = c07j1.LIZ;
                int i2 = LiveRoomPermission.LJJI.LIZ;
                if (i == i2 || ((list = c07j1.LIZJ) != null && list.contains(Integer.valueOf(i2)))) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(500L, false, false, new ALambdaS834S0100000_3(this, 285));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdminRecordUpdateLoader(C1792506tM env, Function0<Unit> update) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(update, "update");
        this.h = update;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 286));
    }
}
