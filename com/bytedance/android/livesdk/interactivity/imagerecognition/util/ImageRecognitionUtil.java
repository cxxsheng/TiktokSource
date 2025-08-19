package com.bytedance.android.livesdk.interactivity.imagerecognition.util;

import X.C04YG;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import android.graphics.Bitmap;
import android.util.Base64;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS598S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ImageRecognitionUtil {
    public static final ImageRecognitionUtil LIZ = new ImageRecognitionUtil();

    public static void LIZLLL(Function2 cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null) {
            cb.invoke(null, "client_is_null");
        } else {
            currentClient.saveFrameV2(new ALambdaS598S0200000_22(cb, (Function2<? super Bitmap, ? super String, Unit>) currentClient, (ILivePlayerClient) 6));
        }
    }

    public static Pair LIZ(int i, Bitmap bitmap) {
        Bitmap.CompressFormat compressFormat;
        byte[] byteArray;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i == 0) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = null;
        try {
            if (bitmap.compress(compressFormat, i, byteArrayOutputStream)) {
                byteArray = byteArrayOutputStream.toByteArray();
            } else {
                byteArray = new byte[0];
            }
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return TuplesKt.to(byteArray, compressFormat);
        } finally {
        }
    }

    public static String LIZIZ(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Pair pairLIZ = LIZ(i, bitmap);
        if (((byte[]) pairLIZ.getFirst()).length == 0) {
            return "";
        }
        String strEncodeToString = Base64.encodeToString((byte[]) pairLIZ.getFirst(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static String LIZJ(View view, String btmId) {
        Room value;
        String string;
        String ownerUserIdString;
        String requestId;
        String str;
        String str2;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        BcmParams.Companion companion = BcmParams.Companion;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Map<String, String> map3 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        String str3 = "0";
        if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "0";
        }
        map2.put("room_id", string);
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map2.put("author_id", ownerUserIdString);
        String str4 = "";
        if (value == null || (requestId = value.getRequestId()) == null) {
            requestId = "";
        }
        map2.put("request_id", requestId);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null && (map3 = filter.getMap()) != null && (str2 = map3.get("enter_from_merge")) != null) {
            str4 = str2;
        }
        if (map3 != null && (str = map3.get("is_from_ad")) != null) {
            str3 = str;
        }
        map2.put("chnid", str4);
        map2.put("cid", LiveAdLog.inst().getCreativeId());
        map2.put("is_from_ad", str3);
        map.put("live_guide_search", map2);
        BcmParams bcmParamsFromMap = companion.fromMap(map);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createJumpSourceBtmToken(btmId, pageFinderVia, bcmParamsFromMap);
    }
}
