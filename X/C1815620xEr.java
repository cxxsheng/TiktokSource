package X;

import O.O;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.model.MsgCacheModel;
import com.bytedance.android.xr.xrsdk_api.model.SEIType;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfoAdaptation;
import com.bytedance.android.xr.xrsdk_api.model.XrFeedShareSyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815620xEr extends IRTCRoomEventHandler implements IXrRTCMsgAbility {
    public final InterfaceC1815630xEs LIZ;
    public final List<String> LIZIZ;
    public final CopyOnWriteArrayList<IXrMsgObservable> LIZJ;
    public final ConcurrentLinkedQueue<MsgCacheModel> LIZLLL;

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final ConcurrentLinkedQueue<MsgCacheModel> getRtmMessageCache() {
        return new ConcurrentLinkedQueue<>();
    }

    public C1815620xEr(C1823900xSD rtcMessageInterface) {
        Intrinsics.checkNotNullParameter(rtcMessageInterface, "rtcMessageInterface");
        this.LIZ = rtcMessageInterface;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new ConcurrentLinkedQueue<>();
    }

    public final boolean LIZIZ(String str) {
        if (str == null) {
            return true;
        }
        if (((ArrayList) this.LIZIZ).contains(str)) {
            return false;
        }
        if (((ArrayList) this.LIZIZ).size() > 20) {
            ((ArrayList) this.LIZIZ).clear();
        }
        ((ArrayList) this.LIZIZ).add(str);
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final void addMessageObservable(IXrMsgObservable observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMessageObservable ");
        sb.append(observable);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrRTCMsgAbility", strRelease);
        if (!this.LIZJ.contains(observable)) {
            this.LIZJ.add(observable);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final boolean containMessageObservable(IXrMsgObservable observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("containMessageObservable ");
        sb.append(observable);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrRTCMsgAbility", strRelease);
        return this.LIZJ.contains(observable);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final void removeMessageObservable(IXrMsgObservable observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMessageObservable ");
        sb.append(observable);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrRTCMsgAbility", strRelease);
        if (this.LIZJ.contains(observable)) {
            this.LIZJ.remove(observable);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final void sendSEIMessage(VoipSEISyncInfo msg) {
        String json;
        Intrinsics.checkNotNullParameter(msg, "msg");
        XrRtcLogger.LIZ.LJI("XrRTCMsgAbility", "sendSEIMessage");
        if (msg.getType() == SEIType.FEED_SHARE.getValue()) {
            json = GsonUtil.toJson(new VoipSEISyncInfoAdaptation(msg.getVoipFeedShareSEIModel()));
        } else {
            json = GsonUtil.toJson(msg);
        }
        InterfaceC1815630xEs interfaceC1815630xEs = this.LIZ;
        Intrinsics.checkNotNull(json);
        interfaceC1815630xEs.LIZIZ(json);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final void onSEIDataReceive(String seiInfo) {
        String identifier;
        Intrinsics.checkNotNullParameter(seiInfo, "seiInfo");
        XrRtcLogger.LIZ.LJI("XrRTCMsgAbility", O.C("onSEIDataReceive ", seiInfo));
        try {
            VoipSEISyncInfo voipSEISyncInfo = (VoipSEISyncInfo) GsonUtil.fromJson(seiInfo, VoipSEISyncInfo.class);
            if (voipSEISyncInfo != null) {
                XrFeedShareSyncInfo voipFeedShareSEIModel = voipSEISyncInfo.getVoipFeedShareSEIModel();
                if (voipFeedShareSEIModel != null) {
                    identifier = voipFeedShareSEIModel.getIdentifier();
                } else {
                    identifier = null;
                }
                boolean zLIZIZ = LIZIZ(identifier);
                Iterator<IXrMsgObservable> it = this.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().onReceiveSEISyncInfo(voipSEISyncInfo, zLIZIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.xrr2", "oseidrec1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageSendResult(long j, int i) {
        Iterator<IXrMsgObservable> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onRTMMsgSendResult(j, i, "room");
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageSendResult(long j, int i) {
        Iterator<IXrMsgObservable> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onRTMMsgSendResult(j, i, "user");
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageReceived(String str, String str2) {
        XrRtcLogger.LIZ.LJI("XrRTCMsgAbility", O.C("onRoomMessageReceived uid = ", str, ", message = ", str2));
        try {
            XrMsgModel xrMsgModel = (XrMsgModel) GsonUtil.fromJson(str2, XrMsgModel.class);
            if (xrMsgModel != null) {
                boolean zLIZIZ = LIZIZ(xrMsgModel.getIdentifier());
                Iterator<IXrMsgObservable> it = this.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().onReceiveRTMInfo(xrMsgModel, str, zLIZIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.xrr2", "oromerec3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageReceived(String str, String str2) {
        XrRtcLogger.LIZ.LJI("XrRTCMsgAbility", O.C("onUserMessageReceived uid = ", str, ", message = ", str2));
        try {
            XrMsgModel xrMsgModel = (XrMsgModel) GsonUtil.fromJson(str2, XrMsgModel.class);
            if (xrMsgModel != null) {
                boolean zLIZIZ = LIZIZ(xrMsgModel.getIdentifier());
                Iterator<IXrMsgObservable> it = this.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().onReceiveRTMInfo(xrMsgModel, str, zLIZIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.xrr2", "ousmerec3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final synchronized void LIZ(long j, String str, String str2, XrMsgModel xrMsgModel) {
        if (this.LIZLLL.size() >= 100) {
            this.LIZLLL.poll();
        }
        this.LIZLLL.add(new MsgCacheModel(j, str, str2, xrMsgModel));
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility
    public final void sendRTMMessage(String str, String str2, List<Long> list, XrMsgModel msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String json = GsonProtectorUtils.toJson(new Gson(), msg);
        if (str != null) {
            InterfaceC1815630xEs interfaceC1815630xEs = this.LIZ;
            Intrinsics.checkNotNull(json);
            Long lLLIIJLIL = interfaceC1815630xEs.LLIIJLIL(str, json);
            if (lLLIIJLIL != null) {
                LIZ(lLLIIJLIL.longValue(), str, str2, msg);
                return;
            }
            return;
        }
        if (C776370UQu.LIZ.getRtmRoom2User() == 1) {
            if (list == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                InterfaceC1815630xEs interfaceC1815630xEs2 = this.LIZ;
                String strValueOf = String.valueOf(jLongValue);
                Intrinsics.checkNotNull(json);
                Long lLLIIJLIL2 = interfaceC1815630xEs2.LLIIJLIL(strValueOf, json);
                if (lLLIIJLIL2 != null) {
                    LIZ(lLLIIJLIL2.longValue(), String.valueOf(jLongValue), str2, msg);
                }
            }
            return;
        }
        InterfaceC1815630xEs interfaceC1815630xEs3 = this.LIZ;
        Intrinsics.checkNotNull(json);
        Long lLIZ = interfaceC1815630xEs3.LIZ(json);
        if (lLIZ == null) {
            return;
        }
        LIZ(lLIZ.longValue(), null, str2, msg);
    }
}
