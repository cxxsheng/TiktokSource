package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PZJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PZJ extends FrameLayout implements IInteractFeedView {
    public final HSImageView a;

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIILJJIL(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final Observable<InterfaceC908870ZeM> LJJIJIL() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJLIJ(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJLLLL(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLIIL(Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLL(int i, int i2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    public String getFeedViewName() {
        return "EmptyFeedView";
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC908770ZeC getIKtvInteractFeedView() {
        return null;
    }

    public C0PZC getIMultiFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC904270ZSs getIPkFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<String> getImCacheTags() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public IKtvComponentFeedView getKtvComponentFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
    }

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        return IInteractFeedView.DefaultImpls.getFeedViewRoomInfoStore(this);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public View getViewCompat() {
        return IInteractFeedView.DefaultImpls.LIZ(this);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject jSONObject) {
        IInteractFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJI(List<? extends IMessage> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJL(Map<String, ? extends InterfaceC908010Zcy> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void e0(InteractFeedActionCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setInteractPlayView(IInteractPlayView interactPlayView) {
        Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PZJ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HSImageView(context);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.EmptyFeedView", "com_bytedance_android_live_liveinteract_feed_EmptyFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new FrameLayout.LayoutParams(-1, -1));
        addView(this.a);
        HSImageView hSImageView = this.a;
        IImageModel cover = room.getCover();
        if (cover == null) {
            IBaseUser owner = room.getOwner();
            if (owner != null) {
                cover = owner.getAvatarMedium();
            } else {
                cover = null;
            }
        }
        ImageUtil.LJ(hSImageView, cover, 0);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IInteractFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }
}
