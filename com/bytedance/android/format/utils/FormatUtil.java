package com.bytedance.android.format.utils;

import X.AbstractC19783912Ly;
import X.C1295704vQ;
import X.C1408470meA;
import X.C1472005il;
import X.C1E0C;
import X.C2277551DyY;
import X.C2277581Dyb;
import X.C2277701Dyn;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C2277941DzB;
import X.C2278041DzL;
import X.C2278051DzM;
import X.C300830Bjy;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterpolatorC300840Bjz;
import Y.AConsumerS136S0100000_49;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.message.LiveVideoSEIMsgLiveContent;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainEvent;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.profile.FormatProfileDialog;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatUtil {
    public static final TransmitHandler LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FormatUtil_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = "https://sf3-cdn-tos.douyinstatic.com/obj/ies-hotsoon-draft/douyin_agreement/16e81d3b-ee6e-48bc-9812-77cc5579f61b.html";
        LIZJ = new SSettingKey<String>() { // from class: X.181w
        }.getValue();
    }

    public static String LJIIIIZZ(FormatLiveExplainEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LJI;
        if (i == LiveVideoSEIMsgLiveContent.LiveContentTriggerType.LiveContentTriggerType_Next.getMode()) {
            return "next";
        }
        if (i == LiveVideoSEIMsgLiveContent.LiveContentTriggerType.LiveContentTriggerType_Interrupt.getMode()) {
            return "interrupt";
        }
        return "";
    }

    public static String LJI(Integer num) {
        int type = FormatLivePlayType.V1.getType();
        if (num != null && num.intValue() == type) {
            return "stream";
        }
        int type2 = FormatLivePlayType.V2.getType();
        if (num != null && num.intValue() == type2) {
            return "slice";
        }
        int type3 = FormatLivePlayType.V3.getType();
        if (num != null && num.intValue() == type3) {
            return "virtual";
        }
        FormatLivePlayType.V4.getType();
        if (num != null) {
            num.intValue();
            return "";
        }
        return "";
    }

    public static String LJII(int i) {
        if (i == FormatLivePlayInfo.TaskType.TopicInteract.getType()) {
            return MiPushMessage.KEY_TOPIC;
        }
        if (i == FormatLivePlayInfo.TaskType.ScriptInteract.getType()) {
            return "play_script";
        }
        if (i != FormatLivePlayInfo.TaskType.E_Commerce.getType() && i != FormatLivePlayInfo.TaskType.Local_Service.getType()) {
            return "";
        }
        return "commerce";
    }

    public static List LJIIJ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FormatLiveRoom.TimelineEvent timelineEvent = (FormatLiveRoom.TimelineEvent) it.next();
                if (timelineEvent.getStartTimestamp() > 0) {
                    C2278051DzM c2278051DzM = new C2278051DzM();
                    c2278051DzM.LIZ = timelineEvent.getText();
                    c2278051DzM.LIZIZ = timelineEvent.getStartTimestamp();
                    arrayList.add(c2278051DzM);
                }
            }
        }
        return arrayList;
    }

    public static void LJIJ(String message) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2277931DzA c2277931DzALIZ;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(message, "message");
        C2277931DzA.H1.getClass();
        C2277931DzA c2277931DzALIZ2 = C2277941DzB.LIZ();
        if (c2277931DzALIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzALIZ2.P0.LIZ(c2277931DzALIZ2, C2277931DzA.L1[53])) != null && interfaceC1162304Zu.getValue() != null && (c2277931DzALIZ = C2277941DzB.LIZ()) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c2277931DzALIZ.P0.LIZ(c2277931DzALIZ, C2277931DzA.L1[53])) != null) {
            interfaceC1162304Zu2.setValue(message);
        }
    }

    public static void LIZ(String playId) {
        Observable<AbstractC19783912Ly> observableError;
        Intrinsics.checkNotNullParameter(playId, "playId");
        FormatApi formatApi = C2277901Dz7.LIZ;
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == null || (observableError = formatApi2.clearFormatLiveChatHistory(playId)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        observableError.subscribe(new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(18), 35), new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(19), 35));
    }

    public static String LJFF(C2277931DzA c2277931DzA) throws JSONException {
        String value;
        String value2;
        String roomId;
        String value3;
        InterfaceC1702306eo<String> interfaceC1702306eoNl1;
        String value4;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value5;
        InterfaceC1702306eo<String> interfaceC1702306eoUl1;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        JSONObject jSONObject = new JSONObject();
        String str = "";
        if (c2277931DzA == null || (interfaceC1702306eoZl1 = c2277931DzA.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
            value = "";
        }
        jSONObject.put("avatar_live_play_id", value);
        if (c2277931DzA == null || (interfaceC1702306eoUl1 = c2277931DzA.ul1()) == null || (value2 = interfaceC1702306eoUl1.getValue()) == null) {
            value2 = "";
        }
        jSONObject.put("avatar_live_item_id", value2);
        if (c2277931DzA == null || (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) == null || (value5 = interfaceC1162704ZyPl1.getValue()) == null || (roomId = value5.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("avatar_live_room_id", roomId);
        if (c2277931DzA == null || (interfaceC1702306eoMl1 = c2277931DzA.ml1()) == null || (value3 = interfaceC1702306eoMl1.getValue()) == null) {
            value3 = "";
        }
        jSONObject.put("avatar_live_enter_from", value3);
        if (c2277931DzA != null && (interfaceC1702306eoNl1 = c2277931DzA.nl1()) != null && (value4 = interfaceC1702306eoNl1.getValue()) != null) {
            str = value4;
        }
        jSONObject.put("avatar_live_enter_method", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static String LJIIIZ(FormatLivePlayInfo playInfo) {
        String itemTitle;
        Object obj;
        C2277701Dyn c2277701DynLIZIZ;
        Map<String, Object> mapLJ;
        C2277551DyY c2277551DyYLIZJ;
        FormatLivePlayInfo.TextData textDataLJ;
        String word;
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        int taskType = playInfo.getTaskType();
        if (taskType == FormatLivePlayInfo.TaskType.TopicInteract.getType()) {
            C2277581Dyb interactPlayData = playInfo.getInteractPlayData();
            if (interactPlayData == null || (c2277551DyYLIZJ = interactPlayData.LIZJ()) == null || (textDataLJ = c2277551DyYLIZJ.LJ()) == null || (word = textDataLJ.getWord()) == null) {
                return "";
            }
            return word;
        }
        if (taskType == FormatLivePlayInfo.TaskType.ScriptInteract.getType()) {
            C2277581Dyb interactPlayData2 = playInfo.getInteractPlayData();
            if (interactPlayData2 != null && (c2277701DynLIZIZ = interactPlayData2.LIZIZ()) != null && (mapLJ = c2277701DynLIZIZ.LJ()) != null) {
                obj = mapLJ.get(MiPushMessage.KEY_TITLE);
            } else {
                obj = null;
            }
            return String.valueOf(obj);
        }
        FormatLivePlayInfo.VideoItem videoItem = playInfo.getVideoItem();
        if (videoItem == null || (itemTitle = videoItem.getItemTitle()) == null) {
            return "";
        }
        return itemTitle;
    }

    public static void LJIIZILJ(String message) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2277931DzA c2277931DzALIZ;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(message, "message");
        C2277931DzA.H1.getClass();
        C2277931DzA c2277931DzALIZ2 = C2277941DzB.LIZ();
        if (c2277931DzALIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzALIZ2.L0.LIZ(c2277931DzALIZ2, C2277931DzA.L1[52])) != null && interfaceC1162304Zu.getValue() != null && (c2277931DzALIZ = C2277941DzB.LIZ()) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c2277931DzALIZ.L0.LIZ(c2277931DzALIZ, C2277931DzA.L1[52])) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date()));
            sb.append(" : ");
            sb.append(message);
            interfaceC1162304Zu2.setValue(StringBuilderCache.release(sb));
        }
        ALogger.i("FormatLiveDebug", message);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[PHI: r4
      0x0015: PHI (r4v11 java.lang.String) = (r4v0 java.lang.String), (r4v13 java.lang.String) binds: [B:9:0x0013, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r4
      0x0023: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v11 java.lang.String), (r4v11 java.lang.String) binds: [B:9:0x0013, B:11:0x0019, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[PHI: r4 r5
      0x0026: PHI (r4v10 java.lang.String) = (r4v1 java.lang.String), (r4v11 java.lang.String) binds: [B:15:0x0024, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r5v9 java.lang.String) = (r5v0 java.lang.String), (r5v11 java.lang.String) binds: [B:15:0x0024, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[PHI: r4 r5
      0x0034: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v10 java.lang.String), (r4v10 java.lang.String) binds: [B:15:0x0024, B:17:0x002a, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v9 java.lang.String), (r5v9 java.lang.String) binds: [B:15:0x0024, B:17:0x002a, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037 A[PHI: r3 r4 r5
      0x0037: PHI (r3v7 java.lang.String) = (r3v0 java.lang.String), (r3v9 java.lang.String) binds: [B:21:0x0035, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r4v9 java.lang.String) = (r4v2 java.lang.String), (r4v10 java.lang.String) binds: [B:21:0x0035, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r5v8 java.lang.String) = (r5v1 java.lang.String), (r5v9 java.lang.String) binds: [B:21:0x0035, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045 A[PHI: r3 r4 r5
      0x0045: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v7 java.lang.String), (r3v7 java.lang.String) binds: [B:21:0x0035, B:23:0x003b, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v9 java.lang.String), (r4v9 java.lang.String) binds: [B:21:0x0035, B:23:0x003b, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v8 java.lang.String), (r5v8 java.lang.String) binds: [B:21:0x0035, B:23:0x003b, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048 A[PHI: r3 r4 r5 r7
      0x0048: PHI (r3v6 java.lang.String) = (r3v1 java.lang.String), (r3v7 java.lang.String) binds: [B:27:0x0046, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r4v8 java.lang.String) = (r4v3 java.lang.String), (r4v9 java.lang.String) binds: [B:27:0x0046, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r5v7 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:27:0x0046, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r7v5 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:27:0x0046, B:25:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[PHI: r3 r4 r5 r7
      0x0060: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String), (r3v6 java.lang.String) binds: [B:27:0x0046, B:29:0x0056, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v8 java.lang.String), (r4v8 java.lang.String) binds: [B:27:0x0046, B:29:0x0056, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v7 java.lang.String), (r5v7 java.lang.String) binds: [B:27:0x0046, B:29:0x0056, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String), (r7v5 java.lang.String) binds: [B:27:0x0046, B:29:0x0056, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[PHI: r3 r4 r5 r7 r8
      0x0063: PHI (r3v5 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:33:0x0061, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r4v7 java.lang.String) = (r4v4 java.lang.String), (r4v8 java.lang.String) binds: [B:33:0x0061, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r5v6 java.lang.String) = (r5v3 java.lang.String), (r5v7 java.lang.String) binds: [B:33:0x0061, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r7v4 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String) binds: [B:33:0x0061, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:33:0x0061, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092 A[PHI: r10
      0x0092: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:45:0x0090, B:43:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce A[PHI: r3 r4 r5 r7 r8
      0x00ce: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String), (r3v5 java.lang.String) binds: [B:33:0x0061, B:35:0x0067, B:37:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r4v5 java.lang.String) = (r4v4 java.lang.String), (r4v7 java.lang.String), (r4v7 java.lang.String) binds: [B:33:0x0061, B:35:0x0067, B:37:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v6 java.lang.String), (r5v6 java.lang.String) binds: [B:33:0x0061, B:35:0x0067, B:37:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String) binds: [B:33:0x0061, B:35:0x0067, B:37:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String) binds: [B:33:0x0061, B:35:0x0067, B:37:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2271241DoN LIZLLL(X.C2277931DzA r12) {
        /*
            java.lang.String r6 = ""
            if (r12 == 0) goto L12
            X.06eo r0 = r12.ml1()
            if (r0 == 0) goto L12
            java.lang.Object r4 = r0.getValue()
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L15
        L12:
            r4 = r6
            if (r12 == 0) goto L23
        L15:
            X.06eo r0 = r12.nl1()
            if (r0 == 0) goto L23
            java.lang.Object r5 = r0.getValue()
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L26
        L23:
            r5 = r6
            if (r12 == 0) goto L34
        L26:
            X.06eo r0 = r12.zl1()
            if (r0 == 0) goto L34
            java.lang.Object r3 = r0.getValue()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L37
        L34:
            r3 = r6
            if (r12 == 0) goto L45
        L37:
            X.06eo r0 = r12.ul1()
            if (r0 == 0) goto L45
            java.lang.Object r7 = r0.getValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L48
        L45:
            r7 = r6
            if (r12 == 0) goto L60
        L48:
            X.0alE r2 = r12.k
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C2277931DzA.L1
            r0 = 9
            r0 = r1[r0]
            java.lang.Object r0 = r2.LIZ(r12, r0)
            X.06eq r0 = (X.InterfaceC1702506eq) r0
            if (r0 == 0) goto L60
            java.lang.Object r8 = r0.getValue()
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L63
        L60:
            r8 = r6
            if (r12 == 0) goto Lce
        L63:
            X.06ep r0 = r12.Gl1()
            if (r0 == 0) goto Lce
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lce
            int r9 = r0.intValue()
        L75:
            if (r12 == 0) goto L8f
            X.0alE r2 = r12.l
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C2277931DzA.L1
            r0 = 10
            r0 = r1[r0]
            java.lang.Object r0 = r2.LIZ(r12, r0)
            X.06eq r0 = (X.InterfaceC1702506eq) r0
            if (r0 == 0) goto L8f
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L92
        L8f:
            r10 = r6
            if (r12 == 0) goto La1
        L92:
            X.04Zt r0 = r12.Fl1()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto La1
            r6 = r0
        La1:
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            if (r12 == 0) goto Lc0
            X.0alE r2 = r12.z
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C2277931DzA.L1
            r0 = 24
            r0 = r1[r0]
            java.lang.Object r0 = r2.LIZ(r12, r0)
            X.04Zu r0 = (X.InterfaceC1162304Zu) r0
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto Lc5
        Lc0:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
        Lc5:
            r11.putAll(r0)
            X.1DoN r2 = new X.1DoN
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
        Lce:
            r9 = 0
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.utils.FormatUtil.LIZLLL(X.1DzA):X.1DoN");
    }

    public static float LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UIUtils.dip2Px(context, i);
    }

    public static void LJIIJJI(long j, Context context) {
        if (context == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(j);
        sb.append("?extra_previous_page_position=format_im");
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
    }

    public static void LJIILLIIL(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(j);
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
    }

    public static void LJIILL(C2277931DzA c2277931DzA, FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
        long jLongValue;
        InterfaceC1702306eo<Long> interfaceC1702306eoHl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c2277931DzA != null && (interfaceC1702306eoHl1 = c2277931DzA.hl1()) != null) {
            jLongValue = interfaceC1702306eoHl1.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis - jLongValue));
        if (formatLiveLogServiceLogic != null) {
            formatLiveLogServiceLogic.LJIIZILJ("avatar_live_stream_show", linkedHashMap);
        }
    }

    public static void LJIJI(float f, float f2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(230L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        valueAnimatorOfFloat.start();
    }

    public static Object LJIILJJIL(HSImageView hSImageView, String str, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (hSImageView == null) {
            cancellableContinuationImpl.resume(Boxing.boxBoolean(false), AFLambdaS377S0000000_19.get$arr$(27));
        } else {
            LiveImageUtils.LJIILIIL(hSImageView, new ImageModel(str, CollectionsKt__CollectionsJVMKt.listOf(str)), new ImageLoadListener() { // from class: com.bytedance.android.format.utils.FormatUtil$loadImageAsync$2$listener$1
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel, Exception exc) {
                    if (!cancellableContinuationImpl.isCancelled()) {
                        cancellableContinuationImpl.resume(Boolean.FALSE, AFLambdaS377S0000000_19.get$arr$(28));
                    }
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                    if (!cancellableContinuationImpl.isCancelled()) {
                        cancellableContinuationImpl.resume(Boolean.TRUE, AFLambdaS377S0000000_19.get$arr$(29));
                    }
                }
            });
            cancellableContinuationImpl.invokeOnCancellation(AFLambdaS383S0000000_25.get$arr$(7));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LIZJ(Context context, String schema, Map map) {
        String strEncode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(map, "map");
        String queryParameter = Uri.parse(schema).getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        Uri uri = Uri.parse(Uri.decode(queryParameter));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!map.keySet().contains(str)) {
                builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Ome
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            strEncode = builderBuildUpon.build().toString();
        } else {
            strEncode = Uri.encode(builderBuildUpon.build().toString());
        }
        Intrinsics.checkNotNull(strEncode);
        Uri uri2 = Uri.parse(schema);
        Uri.Builder builderBuildUpon2 = Uri.parse(schema).buildUpon();
        builderBuildUpon2.clearQuery();
        Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames2, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames2) {
            if (!Intrinsics.areEqual("url", str2)) {
                builderBuildUpon2.appendQueryParameter(str2, uri2.getQueryParameter(str2));
            }
        }
        builderBuildUpon2.appendQueryParameter("url", strEncode);
        String string = builderBuildUpon2.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpSchema ");
        sb.append(string);
        ALogger.d("SUG_TAG", StringBuilderCache.release(sb));
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.handleSchema(context, string, new Bundle());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r5, X.C2277931DzA r6, java.lang.String r7, java.lang.String r8) {
        /*
            if (r6 != 0) goto L3
            return r5
        L3:
            r2 = 1
            if (r5 == 0) goto Le
            int r0 = r5.length()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto Le
            r0 = 0
            goto Lf
        Le:
            r0 = 1
        Lf:
            if (r0 == 0) goto L12
            return r5
        L12:
            X.04Zy r0 = r6.ol1()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> La2
            com.bytedance.android.format.model.FormatLivePlayInfo r0 = (com.bytedance.android.format.model.FormatLivePlayInfo) r0     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L2e
            int r1 = r0.getTaskType()     // Catch: java.lang.Throwable -> La2
            com.bytedance.android.format.model.FormatLivePlayInfo$TaskType r0 = com.bytedance.android.format.model.FormatLivePlayInfo.TaskType.Local_Service     // Catch: java.lang.Throwable -> La2
            int r0 = r0.getType()     // Catch: java.lang.Throwable -> La2
            if (r1 != r0) goto L2e
            r0 = 1
            goto L2f
        L2e:
            r0 = 0
        L2f:
            if (r0 == 0) goto L6b
            android.net.Uri r0 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> La2
            android.net.Uri$Builder r2 = r0.buildUpon()     // Catch: java.lang.Throwable -> La2
            java.lang.String r1 = "life_extra_info"
            java.lang.String r0 = LJFF(r6)     // Catch: java.lang.Throwable -> La2
            android.net.Uri$Builder r1 = r2.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = "product_id"
            if (r7 != 0) goto L49
            java.lang.String r7 = ""
        L49:
            android.net.Uri$Builder r2 = r1.appendQueryParameter(r0, r7)     // Catch: java.lang.Throwable -> La2
            java.lang.String r1 = "detail_enter_page"
            java.lang.String r0 = "avatar_live"
            android.net.Uri$Builder r2 = r2.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> La2
            java.lang.String r1 = "detail_enter_method"
            java.lang.String r0 = "product_card"
            android.net.Uri$Builder r0 = r2.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> La2
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> La2
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> La2
            return r1
        L6b:
            X.04Zy r0 = r6.ol1()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L86
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> La2
            com.bytedance.android.format.model.FormatLivePlayInfo r0 = (com.bytedance.android.format.model.FormatLivePlayInfo) r0     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L86
            int r1 = r0.getTaskType()     // Catch: java.lang.Throwable -> La2
            com.bytedance.android.format.model.FormatLivePlayInfo$TaskType r0 = com.bytedance.android.format.model.FormatLivePlayInfo.TaskType.E_Commerce     // Catch: java.lang.Throwable -> La2
            int r0 = r0.getType()     // Catch: java.lang.Throwable -> La2
            if (r1 != r0) goto L86
            goto L87
        L86:
            r2 = 0
        L87:
            if (r2 == 0) goto La1
            if (r8 == 0) goto La1
            android.net.Uri r0 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> La2
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = "source_btm_token"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r8)     // Catch: java.lang.Throwable -> La2
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> La2
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> La2
        La1:
            return r5
        La2:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.for.ut.FormatUtil"
            java.lang.String r2 = "getGoodDetailSchema"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lbc
            return r5
        Lbc:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.utils.FormatUtil.LJ(java.lang.String, X.1DzA, java.lang.String, java.lang.String):java.lang.String");
    }

    public static void LJIIL(Context context, C2277931DzA c2277931DzA, String str, String str2) throws JSONException {
        Long lValueOf;
        String value;
        String value2;
        String value3;
        FormatLiveRoom value4;
        FormatLiveRoom.AvatarInfo avatarInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c2277931DzA == null) {
            return;
        }
        String strLJI = C1E0C.LIZ().LJI();
        HashMap map = new HashMap();
        map.put("format_live_room_id", c2277931DzA.Fl1().getValue());
        map.put("format_live_task_type", String.valueOf(c2277931DzA.Kl1().getValue().intValue()));
        map.put("format_live_room_type", String.valueOf(c2277931DzA.Gl1().getValue()));
        if (str == null) {
            str = "";
        }
        map.put("format_live_product_id", str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", c2277931DzA.ml1().getValue());
        jSONObject.put("enter_method", c2277931DzA.nl1().getValue());
        FormatLiveRoom value5 = c2277931DzA.pl1().getValue();
        Integer numValueOf = null;
        if (value5 != null && (avatarInfo = value5.getAvatarInfo()) != null) {
            lValueOf = Long.valueOf(avatarInfo.getAvatarUid());
        } else {
            lValueOf = null;
        }
        jSONObject.put("format_owner_id", String.valueOf(lValueOf));
        InterfaceC1702306eo<String> interfaceC1702306eoJl1 = c2277931DzA.jl1();
        if (interfaceC1702306eoJl1 != null) {
            value = interfaceC1702306eoJl1.getValue();
        } else {
            value = null;
        }
        jSONObject.put("request_id", value);
        InterfaceC1702306eo<String> interfaceC1702306eoUl1 = c2277931DzA.ul1();
        if (interfaceC1702306eoUl1 != null) {
            value2 = interfaceC1702306eoUl1.getValue();
        } else {
            value2 = null;
        }
        jSONObject.put("item_id", value2);
        InterfaceC1702306eo<String> interfaceC1702306eoZl1 = c2277931DzA.zl1();
        if (interfaceC1702306eoZl1 != null) {
            value3 = interfaceC1702306eoZl1.getValue();
        } else {
            value3 = null;
        }
        jSONObject.put("play_id", value3);
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1 = c2277931DzA.pl1();
        if (interfaceC1162704ZyPl1 != null && (value4 = interfaceC1162704ZyPl1.getValue()) != null) {
            numValueOf = Integer.valueOf(value4.getPlayType());
        }
        jSONObject.put("play_type", LJI(numValueOf));
        map.put("format_live_common_mob_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        map.put("format_live_life_extra_info", LJFF(c2277931DzA));
        if (str2 == null) {
            str2 = "";
        }
        map.put("format_live_btm_token", str2);
        map.put("format_live_detail_enter_page", "avatar_live");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, C1472005il.LIZIZ(strLJI, map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIILIIL(String avatarUid, Context context, boolean z, HashMap map) {
        int iIntValue;
        String str;
        String str2;
        String str3;
        String str4;
        String strRelease;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(avatarUid);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        if (DoubleClickUtil.isDoubleClick(iIntValue, 1000L)) {
            return;
        }
        if (C1408470meA.LIZ.getValue().booleanValue()) {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            Fragment formatProfileDialog = null;
            if (fragmentActivityLIZIZ != null) {
                supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            if (supportFragmentManager != null) {
                formatProfileDialog = supportFragmentManager.findFragmentByTag("FormatProfileDialog");
            }
            if (!(formatProfileDialog instanceof FormatProfileDialog) || formatProfileDialog == null) {
                C300830Bjy c300830Bjy = FormatProfileDialog.Companion;
                Bundle bundle = new Bundle();
                c300830Bjy.getClass();
                formatProfileDialog = new FormatProfileDialog();
                formatProfileDialog.setArguments(bundle);
            }
            if (supportFragmentManager != null && !supportFragmentManager.isStateSaved() && !formatProfileDialog.isAdded()) {
                C300830Bjy c300830Bjy2 = FormatProfileDialog.Companion;
                Bundle bundle2 = new Bundle();
                c300830Bjy2.getClass();
                FormatProfileDialog formatProfileDialog2 = new FormatProfileDialog();
                formatProfileDialog2.setArguments(bundle2);
                WeakReference weakReference = new WeakReference(formatProfileDialog2);
                FormatProfileDialog formatProfileDialog3 = (FormatProfileDialog) weakReference.get();
                if (formatProfileDialog3 != null) {
                    formatProfileDialog3.setParams(avatarUid, z, map);
                }
                DialogFragment dialogFragment = (DialogFragment) weakReference.get();
                if (dialogFragment != null) {
                    dialogFragment.show(supportFragmentManager, "FormatProfileDialog");
                    return;
                }
                return;
            }
            return;
        }
        String str5 = "0";
        String str6 = "";
        if (!new SSettingKey<Boolean>() { // from class: X.0OmX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            String strLIZ = new SSettingKey<C2278041DzL>() { // from class: X.1DzK
                {
                    new C2278041DzL();
                    new C2278041DzL();
                }
            }.getValue().LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_lynxview?url=");
            sb.append(strLIZ);
            sb.append("&enable_latch=1&type=popup&gravity=bottom&mask_alpha=0.5");
            String strRelease2 = StringBuilderCache.release(sb);
            if (PadConfigUtils.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append("&height=600");
                strRelease = StringBuilderCache.release(sb2);
            } else if (FoldScreenUtils.LJFF()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append("&height_percent=35");
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease2);
                sb4.append("&height=337");
                strRelease = StringBuilderCache.release(sb4);
            }
            HashMap map2 = new HashMap();
            map2.put("avatar_uid", avatarUid);
            if (!z) {
                str5 = ProfileManager.VERSION;
            }
            map2.put("button_action", str5);
            if (map == null || (obj = map.get("enter_from")) == null) {
                obj = "";
            }
            map2.put("enter_from", obj);
            if (map == null || (obj2 = map.get("enter_method")) == null) {
                obj2 = "";
            }
            map2.put("enter_method", obj2);
            if (map == null || (obj3 = map.get("action_type")) == null) {
                obj3 = "";
            }
            map2.put("action_type", obj3);
            if (map != null && (obj4 = map.get("log_extra")) != 0) {
                str6 = obj4;
            }
            map2.put("log_extra", str6);
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, C1472005il.LIZIZ(strRelease, map2));
            return;
        }
        String strLIZIZ = new SSettingKey<C2278041DzL>() { // from class: X.1DzK
            {
                new C2278041DzL();
                new C2278041DzL();
            }
        }.getValue().LIZIZ();
        Uri.Builder builderBuildUpon = Uri.parse("aweme://lynxview_popup").buildUpon();
        builderBuildUpon.appendQueryParameter("url", strLIZIZ);
        builderBuildUpon.appendQueryParameter("gravity", "bottom");
        if (PadConfigUtils.LIZ()) {
            builderBuildUpon.appendQueryParameter("height", "600");
        } else if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZ() == 0) {
            builderBuildUpon.appendQueryParameter("height", "600");
        } else if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZ() == 1) {
            builderBuildUpon.appendQueryParameter("height", "290");
        } else {
            builderBuildUpon.appendQueryParameter("height", "337");
        }
        builderBuildUpon.appendQueryParameter("mix_container_type", "annie");
        builderBuildUpon.appendQueryParameter("close_by_gesture", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("mask_bg_color", "00000057");
        builderBuildUpon.appendQueryParameter("close_by_mask", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("avatar_uid", avatarUid);
        if (!z) {
            str5 = ProfileManager.VERSION;
        }
        builderBuildUpon.appendQueryParameter("button_action", str5);
        if (map == null || (str = (String) map.get("enter_from")) == null) {
            str = "";
        }
        builderBuildUpon.appendQueryParameter("enter_from", str);
        if (map == null || (str2 = (String) map.get("enter_method")) == null) {
            str2 = "";
        }
        builderBuildUpon.appendQueryParameter("enter_method", str2);
        if (map == null || (str3 = (String) map.get("action_type")) == null) {
            str3 = "";
        }
        builderBuildUpon.appendQueryParameter("action_type", str3);
        if (map != null && (str4 = (String) map.get("log_extra")) != null) {
            str6 = str4;
        }
        builderBuildUpon.appendQueryParameter("log_extra", str6);
        SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
    }
}
