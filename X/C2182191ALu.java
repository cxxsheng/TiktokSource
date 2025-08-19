package X;

import Y.AConsumerS133S0100000_46;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameRoomStickerApi;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerTask;
import com.bytedance.android.livesdkapi.depend.message.GameRoomStickerOprMessage;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1ALu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182191ALu {
    public static final C2182191ALu LIZ = new C2182191ALu();
    public static final HashMap<String, InterfaceC2182201ALv> LIZIZ = new HashMap<>();

    public final void LIZLLL(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap<String, InterfaceC2182201ALv> map = LIZIZ;
        InterfaceC2182201ALv interfaceC2182201ALv = map.get(roomId);
        if (interfaceC2182201ALv != null) {
            int iLIZ = interfaceC2182201ALv.LIZ();
            if (iLIZ > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(roomId);
                sb.append(" recycle task false cause referenceCount ");
                sb.append(iLIZ);
                ALogger.i("GameStickerTaskManager", StringBuilderCache.release(sb));
                return;
            }
            InterfaceC2182201ALv interfaceC2182201ALv2 = map.get(roomId);
            if (interfaceC2182201ALv2 != null) {
                interfaceC2182201ALv2.release();
            }
            map.remove(roomId);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(roomId);
            sb2.append(" recycle task success , current taskMap size ");
            sb2.append(map.size());
            ALogger.i("GameStickerTaskManager", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZ(String roomId, GameRoomStickerOprMessage message) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC2182201ALv interfaceC2182201ALv = LIZIZ.get(roomId);
        if (interfaceC2182201ALv != null) {
            interfaceC2182201ALv.LJ(message);
        }
    }

    public final void LIZIZ(String roomId, String sei) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(sei, "sei");
        InterfaceC2182201ALv interfaceC2182201ALv = LIZIZ.get(roomId);
        if (interfaceC2182201ALv != null) {
            interfaceC2182201ALv.onSei(sei);
        }
    }

    public final InterfaceC2182201ALv LIZJ(GameStickerScene scene, String roomId, Set<Integer> stickerTypes) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(stickerTypes, "stickerTypes");
        InterfaceC2182201ALv interfaceC2182201ALv = LIZIZ.get(roomId);
        if (interfaceC2182201ALv != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(roomId);
            sb.append(" obtainTask has exist");
            ALogger.i("GameStickerTaskManager", StringBuilderCache.release(sb));
            interfaceC2182201ALv.LIZJ(scene);
            return interfaceC2182201ALv;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(roomId);
        sb2.append(" obtainTask type:");
        sb2.append(stickerTypes);
        ALogger.i("GameStickerTaskManager", StringBuilderCache.release(sb2));
        GameStickerTask gameStickerTask = new GameStickerTask(roomId);
        gameStickerTask.l = scene;
        if (!stickerTypes.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator<T> it = stickerTypes.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sticker_type", iIntValue);
                    jSONObject.put("record_id", "");
                    jSONArray.put(jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.GameStickerTask", "getRecordJsonArray", "java/lang/Exception", ProfileManager.VERSION);
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            gameStickerTask.b = ((GameRoomStickerApi) LiveClient.get().getService(GameRoomStickerApi.class)).getGameRoomSticker(gameStickerTask.a, string, gameStickerTask.l.ordinal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(gameStickerTask, 3), 1), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(104), 1));
        }
        LIZIZ.put(roomId, gameStickerTask);
        return gameStickerTask;
    }
}
