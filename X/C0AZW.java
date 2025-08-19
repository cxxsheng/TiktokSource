package X;

import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkPaidLinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.PaidExplainCardInfoResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.event.ToolbarMiniAppState;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicExplainCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdk.message.model.INormalPaidLinkmicExplainCardContent;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZW extends WidgetPresenter<C0AZX> implements OnMessageListener, Observer<KVData> {
    public final IRoom c;
    public final boolean d;
    public CompositeDisposable e;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.e = null;
    }

    public final boolean LJJJJLI() {
        ToolbarMiniAppState toolbarMiniAppState;
        DataCenter dataCenter = this.mDataCenter;
        Object obj = null;
        if (dataCenter != null) {
            toolbarMiniAppState = (ToolbarMiniAppState) dataCenter.get("data_bottom_right_state", (String) new ToolbarMiniAppState(false, 0));
        } else {
            toolbarMiniAppState = null;
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            obj = dataCenter2.get("data_promotion_right_card_container_show", (String) Boolean.FALSE);
        }
        if (!Intrinsics.areEqual(obj, Boolean.TRUE) && (toolbarMiniAppState == null || !toolbarMiniAppState.isShow())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0AZX c0azx) {
        super.attachView((C0AZW) c0azx);
        this.e = new CompositeDisposable();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_paid_link_profile_show", this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.mMessageManager;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC_PROFIT.getKey(), this);
        }
    }

    public final void LJJJJLL(IPaidLinkmicExplainCardInfo iPaidLinkmicExplainCardInfo) {
        C0AZX c0azx;
        IImageModel pic;
        IBaseUser baseOwner;
        if (!LJJJJLI() && (c0azx = (C0AZX) getViewInterface()) != null) {
            boolean z = this.d;
            IPaidLinkmicTag tag = iPaidLinkmicExplainCardInfo.getTag();
            IImageModel avatarThumb = null;
            if (tag != null) {
                pic = tag.getPic();
            } else {
                pic = null;
            }
            IRoom iRoom = this.c;
            if (iRoom != null && (baseOwner = iRoom.getBaseOwner()) != null) {
                avatarThumb = baseOwner.getAvatarThumb();
            }
            c0azx.KN(new C269250Aa8(z, pic, avatarThumb, iPaidLinkmicExplainCardInfo.getNumOfLink(), iPaidLinkmicExplainCardInfo.getAvgGrade()));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C0AZX c0azx;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "data_paid_link_profile_show")) {
            Object data = kVData.getData();
            if (Intrinsics.areEqual(data, Boolean.TRUE)) {
                if (this.c != null) {
                    Single<C12M5<PaidExplainCardInfoResponse>> paidExplainCardInfo = ((LinkPaidLinkApi) LiveClient.get().getService(LinkPaidLinkApi.class)).getPaidExplainCardInfo(this.c.getId());
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Disposable disposableSubscribe = paidExplainCardInfo.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 50), 7), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(21), 7));
                    CompositeDisposable compositeDisposable = this.e;
                    if (compositeDisposable != null) {
                        compositeDisposable.add(disposableSubscribe);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(data, Boolean.FALSE) || (c0azx = (C0AZX) getViewInterface()) == null) {
                return;
            }
            c0azx.cg();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0AZX c0azx;
        INormalPaidLinkmicExplainCardContent normalPaidLinkmicExplainCardContent;
        IPaidLinkmicExplainCardInfo paidLinkmicExplainCardInfo;
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            if (!this.d && C0Q6W.LJLIL() && iLinkMicGuideMessageBridge.getGuidelineType() == 9 && (normalPaidLinkmicExplainCardContent = iLinkMicGuideMessageBridge.getNormalPaidLinkmicExplainCardContent()) != null && (paidLinkmicExplainCardInfo = normalPaidLinkmicExplainCardContent.getPaidLinkmicExplainCardInfo()) != null) {
                C297730Bey.h.getClass();
                InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
                if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf()) {
                    LJJJJLL(paidLinkmicExplainCardInfo);
                    return;
                }
                return;
            }
            return;
        }
        if (!(iMessage instanceof ILinkmicProfitMessage) || ((ILinkmicProfitMessage) iMessage).getMsgType() != ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicClose.ordinal() || (c0azx = (C0AZX) getViewInterface()) == null) {
            return;
        }
        c0azx.Ap();
    }

    public C0AZW(IRoom iRoom, boolean z) {
        this.c = iRoom;
        this.d = z;
    }
}
