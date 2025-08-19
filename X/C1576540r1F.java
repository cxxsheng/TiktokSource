package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUserIdProvider;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.SecretChatApi;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentEntry;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentScene;
import com.bytedance.android.livesdk.interactivity.model.INPUT_PARAM_KEY;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS9S0200200_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576540r1F implements InterfaceC1575470qzW {
    public final C1627510sLS LIZ;
    public final DataCenter LIZIZ;
    public final C1576070r0U LIZJ;
    public final CommentInputConfig LIZLLL;
    public final String LJ;
    public final CompositeDisposable LJFF;

    @Override // X.InterfaceC1575470qzW
    public final void LIZJ(CommentFlowContext commentContext) {
        Intrinsics.checkNotNullParameter(commentContext, "commentContext");
    }

    @Override // X.InterfaceC1575470qzW
    public final void LIZLLL(CommentFlowContext commentContext) {
        Intrinsics.checkNotNullParameter(commentContext, "commentContext");
    }

    @Override // X.InterfaceC1575470qzW
    public final String getName() {
        return this.LJ;
    }

    @Override // X.InterfaceC1575470qzW
    public final void destroy() {
        this.LJFF.dispose();
    }

    @Override // X.InterfaceC1575470qzW
    public final boolean LIZ(CommentFlowContext commentContext) {
        Intrinsics.checkNotNullParameter(commentContext, "commentContext");
        return false;
    }

    @Override // X.InterfaceC1575470qzW
    public final CommentInputConfig LIZIZ(CommentFlowContext commentContext) {
        Intrinsics.checkNotNullParameter(commentContext, "commentContext");
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1575470qzW
    public final void LJFF(CommentFlowContext commentContext) throws NumberFormatException {
        long roomId;
        String str;
        Object obj;
        IUserIdProvider iUserIdProvider;
        Object obj2;
        Long l;
        long j;
        Observable<C941030aUE<SecretChannelChatResponse>> observableSubscribeOn;
        Observable<C941030aUE<SecretChannelChatResponse>> observableObserveOn;
        Disposable disposableSubscribe;
        String userId;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(commentContext, "commentContext");
        long j2 = commentContext.LIZ;
        C1627510sLS c1627510sLS = this.LIZ;
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        InterfaceC1591810rPs interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS);
        if (interfaceC1591810rPsLJI != null && (room = interfaceC1591810rPsLJI.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C1576530r1E c1576530r1E = commentContext.LJIIIIZZ;
        if (c1576530r1E == null || (str = c1576530r1E.LIZ) == null) {
            str = "";
        }
        Map<Object, Object> map = commentContext.LIZIZ;
        if (map != null) {
            obj = map.get(INPUT_PARAM_KEY.TargetUser);
        } else {
            obj = null;
        }
        if (obj instanceof IBaseUser) {
            iUserIdProvider = (IUserIdProvider) obj;
        } else {
            iUserIdProvider = null;
        }
        Map<Object, Object> map2 = commentContext.LIZIZ;
        if (map2 != null) {
            obj2 = map2.get(INPUT_PARAM_KEY.ReplyMsgId);
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Long) {
            l = (Long) obj2;
        } else {
            l = null;
        }
        SecretChatApi.LIZ.getClass();
        SecretChatApi secretChatApi = (SecretChatApi) LiveClient.get().getService(SecretChatApi.class);
        if (secretChatApi != null) {
            if (iUserIdProvider != null && (userId = iUserIdProvider.getUserId()) != null) {
                j = Long.parseLong(userId);
            } else {
                j = 0;
            }
            Observable<C941030aUE<SecretChannelChatResponse>> observableSendSecretChat = secretChatApi.sendSecretChat(roomId, j, str, j2, l);
            if (observableSendSecretChat != null && (observableSubscribeOn = observableSendSecretChat.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS9S0200200_32(this, commentContext, j2, roomId, 4), 315), new AConsumerS119S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(474), 315))) != null) {
                DisposableKt.bind(disposableSubscribe, this.LJFF);
            }
        }
    }

    @Override // X.InterfaceC1575470qzW
    public final CommentFlowContext LJ(CommentEntry entry, OpenInputSource openInputSource, Map<Object, ? extends Object> map) {
        long j;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (entry == CommentEntry.SecretChat) {
            if (openInputSource == OpenInputSource.SecretChat) {
                j = 1;
            } else {
                j = 2;
            }
            return new CommentFlowContext(this, entry, CommentScene.SecretChat, j, map);
        }
        return null;
    }

    public C1576540r1F(C1627510sLS roomContext, DataCenter dataCenter, C1576070r0U inputDraft) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(inputDraft, "inputDraft");
        this.LIZ = roomContext;
        this.LIZIZ = dataCenter;
        this.LIZJ = inputDraft;
        CommentInputConfig.State state = CommentInputConfig.State.ForeClose;
        this.LIZLLL = new CommentInputConfig(state, state, state, state, state, state, state, state, state, state, state, false, false, false, true, state, C1621630sBy.LJJIII(R.string.__res_0x7f11aecc), false, state, state, state, 2097160);
        this.LJ = "SecretChatCommentFlowPlugin";
        this.LJFF = new CompositeDisposable();
    }
}
