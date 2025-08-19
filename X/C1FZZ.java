package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1FZZ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FZZ implements WsDataReceiveListener, WsStateListener {
    public static final C1FZZ a = new C1FZZ();
    public static WsChannelBridgeService b;

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
    public void onReceiveConnectEvent(WsConnectState state) {
        ConnectionState connectionState;
        Intrinsics.checkNotNullParameter(state, "state");
        ConnectEvent connectEvent = state.getConnectEvent();
        if (connectEvent != null && (connectionState = connectEvent.connectionState) != null) {
            int i = C11K4.LIZ[connectionState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C1G59.LJIILIIL(C0GE0.LIZIZ, "CreativeWsService ConnectionState CONNECT_CLOSED");
                            return;
                        }
                        return;
                    }
                    C1G59.LJIILIIL(C0GE0.LIZIZ, "CreativeWsService ConnectionState CONNECT_FAILED");
                    return;
                }
                C1G59.LJIILIIL(C0GE0.LIZIZ, "CreativeWsService ConnectionState CONNECTING");
                return;
            }
            C1G59.LJIILIIL(C0GE0.LIZIZ, "CreativeWsService ConnectionState CONNECTED");
        }
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        AIGCStickerModel aigcStickerModel;
        AwemeDraftModel awemeDraftModelLJJIJ;
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] payload = data.getWsChannelMsg().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        try {
            C21561819Jt c21561819Jt = (C21561819Jt) JsonParseUtils.LIZJ(new String(payload, Charsets.UTF_8), C21561819Jt.class);
            if (c21561819Jt != null) {
                AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
                String strLIZJ = c21561819Jt.LIZJ();
                if (strLIZJ != null) {
                    if (C2313031FZa.LIZJ(strLIZJ) >= 2) {
                        C1G59.LJIILIIL(C0GE0.LIZIZ, "onReceiveMsg task status: PUSH");
                        aIGCStickerServiceImpl.getAigcStickerMobService().LIZ(-100010, "onReceiveMsg task status has already reach PUSH");
                        return;
                    }
                    if (C2313031FZa.LIZJ(strLIZJ) == -1) {
                        C1G59.LJIILIIL(C0GE0.LIZIZ, "onReceiveMsg task status: ERROR");
                        aIGCStickerServiceImpl.getAigcStickerMobService().LIZ(-100011, "onReceiveMsg task status has already reach ERROR");
                        return;
                    }
                    C2268221DjV.LIZ().LJJIIZ();
                    AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(C2313031FZa.LIZIZ(strLIZJ));
                    if (awemeDraftQueryDraft != null && (awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ()) != null) {
                        aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel();
                    } else {
                        aigcStickerModel = null;
                    }
                    C2313031FZa.LJII(strLIZJ, 2);
                    if (Intrinsics.areEqual(c21561819Jt.LIZLLL(), Boolean.TRUE)) {
                        C0GE0 c0ge0 = C0GE0.LIZIZ;
                        C1G59.LJIILIIL(c0ge0, "onReceiveMsg success");
                        if (TextUtils.equals(C2313031FZa.LIZLLL(strLIZJ), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                            Video videoLJ = c21561819Jt.LJ();
                            if (videoLJ != null) {
                                aIGCStickerServiceImpl.getAigcStickerMobService().LJIIIIZZ(c21561819Jt, aigcStickerModel, System.currentTimeMillis());
                                AIGCStickerServiceImpl.LIZIZ(strLIZJ, videoLJ, false, null);
                                return;
                            } else {
                                aIGCStickerServiceImpl.getAigcStickerMobService().LIZ(-100004, "onReceiveMsg success, but data is invalid");
                                AIGCStickerServiceImpl.LIZJ(new AIGCStickerModel(strLIZJ, -1, C2313031FZa.LIZIZ(strLIZJ), null, null, -100004, c21561819Jt.LIZIZ(), null, null, null, null, null));
                                return;
                            }
                        }
                        aIGCStickerServiceImpl.getAigcStickerMobService().LIZ(-100012, "onReceiveMsg success, but uid changed");
                        C1G59.LJIILIIL(c0ge0, "onReceiveMsg success, but uid changed");
                        return;
                    }
                    C1G59.LJIILIIL(C0GE0.LIZIZ, "onReceiveMsg failed");
                    aIGCStickerServiceImpl.getAigcStickerMobService().LJIIIIZZ(c21561819Jt, aigcStickerModel, System.currentTimeMillis());
                    AIGCStickerServiceImpl.LIZJ(new AIGCStickerModel(strLIZJ, -1, C2313031FZa.LIZIZ(strLIZJ), null, null, c21561819Jt.LIZ(), c21561819Jt.LIZIZ(), null, null, null, null, null));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aig.cre56", "orec1ms", "java/lang/Throwable", ProfileManager.VERSION);
            AIGCStickerServiceImpl.LIZ.getAigcStickerMobService().LIZ(-100003, "CreativeWsService onReceiveMsg json parse error");
        }
    }
}
