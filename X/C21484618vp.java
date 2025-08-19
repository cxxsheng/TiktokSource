package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientScene;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21484618vp implements ILiveService {
    @Override // com.ss.android.excitingvideo.live.ILiveService
    public final boolean isLiveAvailable() {
        if (TTLiveService.getLiveService() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public final void preloadPreviewStream(C21484718vq c21484718vq, RawLive rawLive) {
        ILiveService.DefaultImpls.preloadPreviewStream(this, c21484718vq, rawLive);
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public final View createLivePlayerView(Context context, JSONObject jSONObject) {
        if (context == null) {
            return null;
        }
        return new LivePlayerView(context, null, 0, 0L, PlayerClientType.NORMAL, PlayerClientScene.REWARD_AD_PREVIEW, false);
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public final void sendEvent2Live(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        EventCenter.enqueueEvent(new Event(event, jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public final ILiveMessageManager createCustomSceneMessageManager(Context context, long j, String str, Map<String, String> map) {
        ILive live;
        final IMessageManager iMessageManagerCreateCustomSceneMessageManager;
        if (context != null && j > 0 && str != null && str.length() != 0 && (live = LiveOuterService.LLLLLLIL().getLive()) != null && (iMessageManagerCreateCustomSceneMessageManager = live.createCustomSceneMessageManager(str, j, context, map)) != null) {
            return new ILiveMessageManager(iMessageManagerCreateCustomSceneMessageManager) { // from class: X.19HR
                public final IMessageManager LIZ;
                public final Map<ILiveMessageManager.OnMessageListener, OnMessageListener> LIZIZ;

                @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
                public final void startMessage() {
                    this.LIZ.startMessage();
                }

                @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
                public final void release() {
                    ((LinkedHashMap) this.LIZIZ).clear();
                    this.LIZ.release();
                }

                {
                    Intrinsics.checkNotNullParameter(iMessageManagerCreateCustomSceneMessageManager, "messageManager");
                    this.LIZ = iMessageManagerCreateCustomSceneMessageManager;
                    this.LIZIZ = new LinkedHashMap();
                }

                @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
                public final void addMessageListener(String messageMethod, final ILiveMessageManager.OnMessageListener listener) {
                    Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    OnMessageListener onMessageListener = new OnMessageListener() { // from class: X.19HQ
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(final IMessage iMessage) {
                            Executor executorBackground = BDARExecutors.INSTANCE.background();
                            final ILiveMessageManager.OnMessageListener onMessageListener2 = listener;
                            executorBackground.execute(new Runnable() { // from class: X.180b
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (iMessage == null) {
                                        return;
                                    }
                                    onMessageListener2.onMessage(FastJSONObject.anyToJSONObject(GsonHelper.get(), iMessage));
                                }
                            });
                        }
                    };
                    this.LIZIZ.put(listener, onMessageListener);
                    this.LIZ.addMessageListener(messageMethod, onMessageListener);
                }

                @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
                public final void removeMessageListener(String messageMethod, ILiveMessageManager.OnMessageListener listener) {
                    Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.LIZ.removeMessageListener(messageMethod, this.LIZIZ.remove(listener));
                }
            };
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0236  */
    @Override // com.ss.android.excitingvideo.live.ILiveService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean openLive(final android.app.Activity r17, com.ss.android.excitingvideo.model.LiveAd r18, org.json.JSONObject r19, final com.ss.android.excitingvideo.live.ILiveStatusListener r20, final java.util.List<? extends com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod> r21, android.view.View r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21484618vp.openLive(android.app.Activity, com.ss.android.excitingvideo.model.LiveAd, org.json.JSONObject, com.ss.android.excitingvideo.live.ILiveStatusListener, java.util.List, android.view.View):boolean");
    }
}
