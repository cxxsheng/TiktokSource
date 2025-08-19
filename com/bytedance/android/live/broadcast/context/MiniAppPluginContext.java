package com.bytedance.android.live.broadcast.context;

import X.AbstractC1459950nzC;
import X.AbstractC1460010nzI;
import X.C1424530n44;
import X.C1459650nyi;
import X.C1459720nyp;
import X.C1459740nyr;
import X.C1459750nys;
import X.C1459850nz2;
import X.C787170UnY;
import X.InterfaceC1459970nzE;
import X.InterfaceC1460000nzH;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.android.live.broadcast.network.InteractToolsNetWorkUtils;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.InteractionPluginCommentMessage;
import com.bytedance.android.livesdk.message.model.InteractionPluginCommonMessage;
import com.bytedance.android.livesdk.message.model.InteractionPluginGiftMessage;
import com.bytedance.android.livesdk.message.model.InteractionPluginLikeMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.dataguard.cacheinvalidate.Log;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MiniAppPluginContext extends InteractToolsBaseContext {
    public final C1424530n44 g;
    public Map<String, String> h;
    public InterfaceC1459970nzE i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StopType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StopType[] $VALUES;
        public static final StopType ON_APP_EXIT;

        public static EnumEntries<StopType> getEntries() {
            return $ENTRIES;
        }

        public static StopType[] values() {
            return (StopType[]) $VALUES.clone();
        }

        static {
            StopType stopType = new StopType();
            ON_APP_EXIT = stopType;
            StopType[] stopTypeArr = {stopType};
            $VALUES = stopTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stopTypeArr);
        }

        public static StopType valueOf(String str) {
            return (StopType) Enum.valueOf(StopType.class, str);
        }
    }

    @Override // com.bytedance.android.live.broadcast.context.InteractToolsBaseContext
    public final void LIZIZ() {
        super.LIZIZ();
        Map<String, String> map = this.h;
        if (map != null) {
            map.clear();
        }
        if (C787170UnY.LIZ.getValue().booleanValue()) {
            C1424530n44 c1424530n44 = this.g;
            c1424530n44.getClass();
            IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
            if (iInteractPluginService != null) {
                iInteractPluginService.removePluginStateListener(c1424530n44.LIZIZ);
            }
        }
    }

    public final void LJFF() {
        LJ("createLiveCard", new C1459650nyi(this));
        LJ("closeLiveCard", new InterfaceC1460000nzH(this) { // from class: X.0nyo
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null || strOptString.length() == 0 || C1459680nyl.LIZIZ(strOptString, c1hip)) {
                    return;
                }
                IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
                if (iInteractPluginService != null) {
                    iInteractPluginService.closePlugin(strOptString, false);
                }
                c1hip.LIZ(C1459980nzF.LIZIZ(null));
            }
        });
        LJ("hideLiveCard", new InterfaceC1460000nzH(this) { // from class: X.0nyn
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null) {
                    strOptString = "";
                }
                if (C1459680nyl.LIZIZ(strOptString, c1hip)) {
                    return;
                }
                IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iMiddlewareBroadcastService != null) {
                    iMiddlewareBroadcastService.pauseCast(3);
                }
                IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
                if (iInteractPluginService != null) {
                    iInteractPluginService.hidePlugin(strOptString);
                }
                c1hip.LIZ(C1459980nzF.LIZIZ(null));
            }
        });
        LJ("showLiveCard", new InterfaceC1460000nzH(this) { // from class: X.0nym
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null) {
                    strOptString = "";
                }
                if (C1459680nyl.LIZIZ(strOptString, c1hip)) {
                    return;
                }
                IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
                if (iInteractPluginService != null) {
                    iInteractPluginService.showPlugin(strOptString);
                }
                IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iMiddlewareBroadcastService != null) {
                    iMiddlewareBroadcastService.resumeCast(3);
                }
                c1hip.LIZ(C1459980nzF.LIZIZ(null));
            }
        });
        LJ("subscribeLiveInteractPluginMessage", new InterfaceC1460000nzH(this) { // from class: X.0nyu
            public final InteractToolsBaseContext LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
                this.LIZ = this;
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                String strOptString2;
                String str = "";
                if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null) {
                    strOptString = "";
                }
                if (jSONObject != null && (strOptString2 = jSONObject.optString(MiPushMessage.KEY_MESSAGE_TYPE)) != null) {
                    str = strOptString2;
                }
                long j = this.LIZ.e;
                if (C1459680nyl.LIZJ(strOptString, c1hip, 172503, 21306, "do not subscribe messages before creating a live card")) {
                    return;
                }
                if (str.length() == 0) {
                    C1459980nzF.LIZ(170301, 0, "D", "subscribe message is null");
                    return;
                }
                InteractToolsBaseContext interactToolsBaseContext = this.LIZ;
                Lazy lazy = InteractToolsNetWorkUtils.LIZ;
                Disposable disposableSubscribe = InteractToolsNetWorkUtils.LIZ().startIMTask(strOptString, j, 1, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((InterfaceC1459660nyj) c1hip, 140), 89), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, c1hip, 14), 89));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                interactToolsBaseContext.LIZ(disposableSubscribe);
            }
        });
        LJ("unSubscribeLiveInteractPluginMessage", new InterfaceC1460000nzH(this) { // from class: X.0nyt
            public final InteractToolsBaseContext LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
                this.LIZ = this;
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                String strOptString2;
                String str = "";
                if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null) {
                    strOptString = "";
                }
                if (jSONObject != null && (strOptString2 = jSONObject.optString(MiPushMessage.KEY_MESSAGE_TYPE)) != null) {
                    str = strOptString2;
                }
                long j = this.LIZ.e;
                if (C1459680nyl.LIZJ(strOptString, c1hip, 172703, 21310, "do not unsubscribe messages before creating a live card")) {
                    return;
                }
                if (str.length() == 0) {
                    c1hip.LIZ(C1459980nzF.LIZ(170401, 0, "D", "unsubscribe message is null"));
                    return;
                }
                InteractToolsBaseContext interactToolsBaseContext = this.LIZ;
                Lazy lazy = InteractToolsNetWorkUtils.LIZ;
                Disposable disposableSubscribe = InteractToolsNetWorkUtils.LIZ().stopIMTask(strOptString, j, str, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((InterfaceC1459660nyj) c1hip, 141), 90), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, c1hip, 15), 90));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                interactToolsBaseContext.LIZ(disposableSubscribe);
            }
        });
        LJ("updateLiveCard", new C1459720nyp(this));
        LJ("getOpenRoomData", new C1459750nys(this));
        LJ("callOpenLiveData", new C1459740nyr(this));
        LJ("getLiveRoomInfo", new InterfaceC1460000nzH(this) { // from class: X.0nyv
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) throws JSONException {
                String strOptString;
                boolean z;
                Rect cardViewMaxRect;
                if (jSONObject == null || (strOptString = jSONObject.optString("infoType")) == null) {
                    strOptString = "";
                }
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c1hip.LIZ(C1459980nzF.LIZ(170501, 0, "D", "get live room info param error"));
                }
                if (Intrinsics.areEqual(strOptString, "live_room_card")) {
                    JSONObject jSONObject2 = new JSONObject();
                    IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
                    if (iInteractPluginService != null) {
                        cardViewMaxRect = iInteractPluginService.getCardViewMaxRect();
                    } else {
                        cardViewMaxRect = null;
                    }
                    if (cardViewMaxRect != null) {
                        try {
                            jSONObject2.put("liveCardMaxWidth", UtilityKotlinExtentionsKt.LJIIL(cardViewMaxRect.width()));
                            jSONObject2.put("liveCardMaxHeight", UtilityKotlinExtentionsKt.LJIIL(cardViewMaxRect.height()));
                            c1hip.LIZ(C1459980nzF.LIZIZ(jSONObject2));
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ev.get80", "hme", "java/lang/Exception", ProfileManager.VERSION);
                            c1hip.LIZ(C1459980nzF.LIZ(170501, 0, "F", "No Plugin Card"));
                            return;
                        }
                    }
                    c1hip.LIZ(C1459980nzF.LIZ(170501, 0, "F", "No Plugin Card"));
                }
            }
        });
        LJ("subscribeLiveRoomLyric", new InterfaceC1460000nzH(this) { // from class: X.0nyz
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                String strOptString;
                InterfaceC644870PBa lyricsRecognizer;
                InterfaceC639450Ovs value;
                InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                ALogger.i("SubscribeLiveRoomLyricMethod", "executeSync");
                if (jSONObject != null && (strOptString = jSONObject.optString(Constants.APP_ID)) != null && strOptString.length() != 0) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null && (lyricsRecognizer = iKtvService.getLyricsRecognizer()) != null) {
                        lyricsRecognizer.initEngine();
                        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                        if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
                            value = liveStream.getValue();
                        } else {
                            value = null;
                        }
                        lyricsRecognizer.LJI(null, value, new C1E4B(strOptString, false, 1L, null, false, 24));
                    }
                    return C1459980nzF.LIZIZ(null);
                }
                return C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                InterfaceC644870PBa lyricsRecognizer;
                InterfaceC639450Ovs value;
                InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                ALogger.i("SubscribeLiveRoomLyricMethod", "executeAsync");
                if (jSONObject != null && (strOptString = jSONObject.optString(Constants.APP_ID)) != null && strOptString.length() != 0) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null && (lyricsRecognizer = iKtvService.getLyricsRecognizer()) != null) {
                        lyricsRecognizer.initEngine();
                        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                        if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
                            value = liveStream.getValue();
                        } else {
                            value = null;
                        }
                        lyricsRecognizer.LJI(null, value, new C1E4B(strOptString, false, 1L, null, false, 24));
                    }
                    c1hip.LIZ(C1459980nzF.LIZIZ(null));
                    return;
                }
                c1hip.LIZ(C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty"));
            }
        });
        LJ("onReceiveLiveRoomLyric", new InterfaceC1460000nzH(this) { // from class: X.0nz1
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                ALogger.i("ReceiveLiveRoomLyricMethod", "executeSync");
                return C1459980nzF.LIZIZ(null);
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                ALogger.i("ReceiveLiveRoomLyricMethod", "executeAsync");
                if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null || strOptString.length() == 0) {
                    c1hip.LIZ(C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty"));
                }
            }
        });
        LJ("unsubscribeLiveRoomLyric", new InterfaceC1460000nzH(this) { // from class: X.0nyx
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                String strOptString;
                InterfaceC644870PBa lyricsRecognizer;
                ALogger.i("UnsubscribeLiveRoomLyricMethod", "executeSync");
                if (jSONObject != null && (strOptString = jSONObject.optString(Constants.APP_ID)) != null && strOptString.length() != 0) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null && (lyricsRecognizer = iKtvService.getLyricsRecognizer()) != null) {
                        lyricsRecognizer.destroyEngine();
                    }
                    return C1459980nzF.LIZIZ(null);
                }
                return C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                InterfaceC644870PBa lyricsRecognizer;
                ALogger.i("UnsubscribeLiveRoomLyricMethod", "executeAsync");
                if (jSONObject != null && (strOptString = jSONObject.optString(Constants.APP_ID)) != null && strOptString.length() != 0) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null && (lyricsRecognizer = iKtvService.getLyricsRecognizer()) != null) {
                        lyricsRecognizer.destroyEngine();
                    }
                    c1hip.LIZ(C1459980nzF.LIZIZ(null));
                    return;
                }
                c1hip.LIZ(C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty"));
            }
        });
        LJ("calibrateLiveRoomLyric", new InterfaceC1460000nzH(this) { // from class: X.0nyy
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                String strOptString;
                InterfaceC644870PBa lyricsRecognizer;
                InterfaceC639450Ovs value;
                InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                ALogger.i("CalibrateLiveRoomLyricMethod", "executeSync");
                if (jSONObject != null && (strOptString = jSONObject.optString(Constants.APP_ID)) != null && strOptString.length() != 0) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null && (lyricsRecognizer = iKtvService.getLyricsRecognizer()) != null) {
                        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                        if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
                            value = liveStream.getValue();
                        } else {
                            value = null;
                        }
                        lyricsRecognizer.LJI(null, value, new C1E4B(strOptString, true, 1L, null, false, 24));
                    }
                    return C1459980nzF.LIZIZ(null);
                }
                return C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                String strOptString;
                InterfaceC644870PBa lyricsRecognizer;
                InterfaceC639450Ovs value;
                InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                ALogger.i("CalibrateLiveRoomLyricMethod", "executeAsync");
                if (jSONObject != null && (strOptString = jSONObject.optString(Constants.APP_ID)) != null && strOptString.length() != 0) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null && (lyricsRecognizer = iKtvService.getLyricsRecognizer()) != null) {
                        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                        if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
                            value = liveStream.getValue();
                        } else {
                            value = null;
                        }
                        lyricsRecognizer.LJI(null, value, new C1E4B(strOptString, true, 1L, null, false, 24));
                    }
                    c1hip.LIZ(C1459980nzF.LIZIZ(null));
                    return;
                }
                c1hip.LIZ(C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty"));
            }
        });
        LJ("uploadInteractToolInfo", new InterfaceC1460000nzH(this) { // from class: X.0nz3
            {
                Intrinsics.checkNotNullParameter(this, "interactToolsContext");
            }

            @Override // X.InterfaceC1460000nzH
            public final C1459990nzG executeSync(JSONObject jSONObject) {
                return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
            }

            @Override // X.InterfaceC1460000nzH
            public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
                if (jSONObject == null) {
                    c1hip.LIZ(C1459980nzF.LIZ(-1, -1, "F", "param is null"));
                } else {
                    RxBus.LIZJ().LIZ(new C410470FwQ(jSONObject));
                    c1hip.LIZ(C1459980nzF.LIZIZ(null));
                }
            }
        });
        if (C787170UnY.LIZ.getValue().booleanValue()) {
            C1424530n44 c1424530n44 = this.g;
            c1424530n44.getClass();
            c1424530n44.LIZ = this;
            IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
            if (iInteractPluginService != null) {
                iInteractPluginService.registPluginStateListener(c1424530n44.LIZIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPluginContext(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new C1424530n44();
    }

    @Override // com.bytedance.android.live.broadcast.context.InteractToolsBaseContext
    public final void LIZLLL(C1459850nz2 manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        manager.LIZ(new AbstractC1459950nzC<InteractionPluginCommentMessage>(this) { // from class: X.0nz6
            public final InteractToolsBaseContext LIZIZ;

            @Override // X.AbstractC1459950nzC
            public final MessageType LIZ() {
                return MessageType.INTERACTION_PLUGIN_COMMENT_MESSAGE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "interactToolsBaseContext");
                this.LIZIZ = this;
            }

            @Override // X.AbstractC1459950nzC
            public final void LIZIZ(IMessage iMessage) {
                InteractionPluginCommentMessage message = (InteractionPluginCommentMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                Log.LIZ("onReceiveMessage:", message.getMessageMethod());
                List<String> list = message.a;
                if (list != null) {
                    InteractToolsBaseContext interactToolsBaseContext = this.LIZIZ;
                    Intrinsics.checkNotNull(interactToolsBaseContext, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.context.MiniAppPluginContext");
                    C1459880nz5.LIZ(list, (MiniAppPluginContext) interactToolsBaseContext);
                }
            }
        });
        manager.LIZ(new AbstractC1459950nzC<InteractionPluginCommonMessage>(this) { // from class: X.0nz7
            public final InteractToolsBaseContext LIZIZ;

            @Override // X.AbstractC1459950nzC
            public final MessageType LIZ() {
                return MessageType.INTERACTION_PLUGIN_COMMON_MESSAGE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "interactToolsBaseContext");
                this.LIZIZ = this;
            }

            @Override // X.AbstractC1459950nzC
            public final void LIZIZ(IMessage iMessage) {
                InteractionPluginCommonMessage message = (InteractionPluginCommonMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                Log.LIZ("onReceiveMessage:", message.getMessageMethod());
                List<String> list = message.a;
                if (list != null) {
                    InteractToolsBaseContext interactToolsBaseContext = this.LIZIZ;
                    Intrinsics.checkNotNull(interactToolsBaseContext, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.context.MiniAppPluginContext");
                    C1459880nz5.LIZ(list, (MiniAppPluginContext) interactToolsBaseContext);
                }
            }
        });
        manager.LIZ(new AbstractC1459950nzC<InteractionPluginLikeMessage>(this) { // from class: X.0nz9
            public final InteractToolsBaseContext LIZIZ;

            @Override // X.AbstractC1459950nzC
            public final MessageType LIZ() {
                return MessageType.INTERACTION_PLUGIN_LIKE_MESSAGE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "interactToolsBaseContext");
                this.LIZIZ = this;
            }

            @Override // X.AbstractC1459950nzC
            public final void LIZIZ(IMessage iMessage) {
                InteractionPluginLikeMessage message = (InteractionPluginLikeMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                Log.LIZ("onReceiveMessage:", message.getMessageMethod());
                List<String> list = message.a;
                if (list != null) {
                    InteractToolsBaseContext interactToolsBaseContext = this.LIZIZ;
                    Intrinsics.checkNotNull(interactToolsBaseContext, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.context.MiniAppPluginContext");
                    C1459880nz5.LIZ(list, (MiniAppPluginContext) interactToolsBaseContext);
                }
            }
        });
        manager.LIZ(new AbstractC1459950nzC<InteractionPluginGiftMessage>(this) { // from class: X.0nz8
            public final InteractToolsBaseContext LIZIZ;

            @Override // X.AbstractC1459950nzC
            public final MessageType LIZ() {
                return MessageType.INTERACTION_PLUGIN_GIFT_MESSAGE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "interactToolsBaseContext");
                this.LIZIZ = this;
            }

            @Override // X.AbstractC1459950nzC
            public final void LIZIZ(IMessage iMessage) {
                InteractionPluginGiftMessage message = (InteractionPluginGiftMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                Log.LIZ("onReceiveMessage:", message.getMessageMethod());
                List<String> list = message.a;
                if (list != null) {
                    InteractToolsBaseContext interactToolsBaseContext = this.LIZIZ;
                    Intrinsics.checkNotNull(interactToolsBaseContext, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.context.MiniAppPluginContext");
                    C1459880nz5.LIZ(list, (MiniAppPluginContext) interactToolsBaseContext);
                }
            }
        });
    }

    public final void LJI(InterfaceC1459970nzE interfaceC1459970nzE) {
        if (interfaceC1459970nzE != null) {
            this.i = interfaceC1459970nzE;
            interfaceC1459970nzE.LIZIZ("app_exit", new AbstractC1460010nzI(this) { // from class: X.0nyw
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "miniAppContext");
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
                @Override // X.InterfaceC2350361Gsh
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final android.os.Bundle LIZ(android.os.Bundle r8) {
                    /*
                        r7 = this;
                        java.lang.Class<com.bytedance.android.live.broadcast.service.IInteractPluginService> r0 = com.bytedance.android.live.broadcast.service.IInteractPluginService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.live.broadcast.service.IInteractPluginService r0 = (com.bytedance.android.live.broadcast.service.IInteractPluginService) r0
                        r6 = 0
                        if (r0 == 0) goto Le
                        r0.closeAllPlugin(r6)
                    Le:
                        com.bytedance.android.live.broadcast.context.MiniAppPluginContext r0 = r7.LIZ
                        X.0nzE r0 = r0.i
                        r5 = 0
                        if (r0 == 0) goto L72
                        java.lang.String r3 = r0.getAppId()
                    L19:
                        java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
                        if (r0 == 0) goto L6f
                        X.0PBa r2 = r0.getLyricsRecognizer()
                        if (r2 == 0) goto L70
                        java.lang.String r1 = r2.getAppId()
                    L2d:
                        r4 = 1
                        if (r1 == 0) goto L41
                        int r0 = r1.length()
                        if (r0 == 0) goto L41
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                        if (r0 == 0) goto L41
                        if (r2 == 0) goto L41
                        r2.destroyEngine()
                    L41:
                        java.lang.Class<com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService> r0 = com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService r0 = (com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService) r0
                        if (r0 == 0) goto L4e
                        r0.setMiniAppActivityStatue(r6)
                    L4e:
                        java.lang.String r1 = "InteractPluginService"
                        java.lang.String r0 = "CommonOnMiniAppStopEventListener"
                        com.bytedance.android.live.core.log.ALogger.e(r1, r0)
                        com.bytedance.android.live.broadcast.context.MiniAppPluginContext r3 = r7.LIZ
                        com.bytedance.android.live.broadcast.context.MiniAppPluginContext$StopType r2 = com.bytedance.android.live.broadcast.context.MiniAppPluginContext.StopType.ON_APP_EXIT
                        r3.getClass()
                        java.lang.String r0 = "type"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        int[] r1 = X.C1459930nzA.LIZ
                        int r0 = r2.ordinal()
                        r0 = r1[r0]
                        if (r0 != r4) goto L74
                        r3.LJI(r5)
                        return r5
                    L6f:
                        r2 = r5
                    L70:
                        r1 = r5
                        goto L2d
                    L72:
                        r3 = r5
                        goto L19
                    L74:
                        kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                        r0.<init>()
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1459790nyw.LIZ(android.os.Bundle):android.os.Bundle");
                }
            });
            interfaceC1459970nzE.LIZIZ("miniapp_showing", new AbstractC1460010nzI(this) { // from class: X.0nzB
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "miniAppContext");
                }

                @Override // X.InterfaceC2350361Gsh
                public final Bundle LIZ(Bundle bundle) {
                    ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                    if (iLiveMiniAppService != null) {
                        iLiveMiniAppService.setMiniAppActivityStatue(true);
                    }
                    ALogger.e("InteractPluginService", "CommonOnMiniAppShowingEventListener");
                    return null;
                }
            });
        } else {
            ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
            if (iLiveMiniAppService != null) {
                iLiveMiniAppService.setMiniAppActivityStatue(false);
            }
            this.d.LIZ();
            this.i = null;
        }
    }
}
