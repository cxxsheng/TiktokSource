package com.bytedance.android.livesdk.chatroom.gamestickerv2;

import X.C0ZPI;
import X.C21293818Er;
import X.C2179821ACr;
import X.C460800HvP;
import X.InterfaceC2179801ACp;
import X.InterfaceC2182201ALv;
import Y.AComparatorS820S0100000_44;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerTask;
import com.bytedance.android.livesdkapi.depend.message.GameRoomStickerOprMessage;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameRoomStickerSize;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerRecord;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerSource;
import com.bytedance.android.livesdkapi.gamestickerv2.config.AlignMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class GameStickerTask implements InterfaceC2182201ALv, Handler.Callback {
    public final String a;
    public Disposable b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public volatile String f;
    public volatile C0ZPI g;
    public final C21293818Er h;
    public final List<InterfaceC2179801ACp> i;
    public GameStickerInfo j;
    public volatile boolean k;
    public GameStickerScene l;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJFF(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // X.InterfaceC2182201ALv
    public final int LIZ() {
        return ((ArrayList) this.i).size();
    }

    @Override // X.InterfaceC2182201ALv
    public final void release() {
        ((ArrayList) this.i).clear();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
        ((HandlerThread) this.c.getValue()).quit();
        this.h.LIZ.clear();
    }

    @Override // X.InterfaceC2182201ALv
    public final void LIZJ(GameStickerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.l = scene;
    }

    @Override // X.InterfaceC2182201ALv
    public final void LIZIZ(InterfaceC2179801ACp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.i).remove(listener);
    }

    @Override // X.InterfaceC2182201ALv
    public final void LIZLLL(InterfaceC2179801ACp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.i).add(listener);
        C0ZPI c0zpi = this.g;
        if (c0zpi != null) {
            listener.LIZJ(c0zpi.LIZIZ, c0zpi.LIZJ);
        }
        GameStickerInfo gameStickerInfo = this.j;
        if (gameStickerInfo != null) {
            listener.LIZLLL(gameStickerInfo);
        }
    }

    public final void LJII(final GameStickerInfo gameStickerInfo) {
        ((Handler) this.e.getValue()).post(new Runnable() { // from class: X.1ACt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GameStickerInfo gameStickerInfo2 = this.a.j;
                if (gameStickerInfo2 == null || gameStickerInfo2.LIZJ == GameStickerOpr.DESTROY || gameStickerInfo2.getStickerType() == gameStickerInfo.getStickerType()) {
                    this.a.j = gameStickerInfo;
                }
                GameStickerTask gameStickerTask = this.a;
                gameStickerTask.k = true ^ gameStickerTask.i.isEmpty();
                List<InterfaceC2179801ACp> list = this.a.i;
                GameStickerInfo gameStickerInfo3 = gameStickerInfo;
                Iterator<InterfaceC2179801ACp> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(gameStickerInfo3);
                }
            }
        });
    }

    @Override // X.InterfaceC2182201ALv
    public final void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (sei.length() == 0) {
            return;
        }
        this.f = sei;
        ((Handler) this.d.getValue()).sendEmptyMessage(1);
    }

    public final void LJIIIIZZ(GameStickerInfo gameStickerInfo) {
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
        if (GameStickerSetting.LIZJ(gameStickerInfo) == AlignMode.IM) {
            LJI(gameStickerInfo);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = gameStickerInfo;
        ((Handler) this.d.getValue()).sendMessage(messageObtain);
    }

    public GameStickerTask(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = roomId;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 5));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 4));
        this.e = LazyKt__LazyJVMKt.lazy((GameStickerTask$uiHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerTask$uiHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "GameStickerTask$uiHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.f = "";
        this.h = new C21293818Er(roomId);
        this.i = new ArrayList();
        this.l = GameStickerScene.UNKNOWN;
    }

    public final void LJI(GameStickerInfo gameStickerInfo) {
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
        int i = C2179821ACr.LIZ[GameStickerSetting.LIZJ(gameStickerInfo).ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJII(gameStickerInfo);
            }
        } else {
            if (gameStickerInfo.LIZJ == GameStickerOpr.DESTROY) {
                this.h.LIZ.clear();
                LJII(gameStickerInfo);
                return;
            }
            C21293818Er c21293818Er = this.h;
            c21293818Er.getClass();
            PriorityQueue<GameStickerInfo> priorityQueue = c21293818Er.LIZ.get(Integer.valueOf(gameStickerInfo.getStickerType()));
            if (priorityQueue == null) {
                priorityQueue = new PriorityQueue<>(10, new AComparatorS820S0100000_44(AFLambdaS460S0000000_46.get$arr$(0), 0));
                c21293818Er.LIZ.put(Integer.valueOf(gameStickerInfo.getStickerType()), priorityQueue);
            }
            priorityQueue.add(gameStickerInfo);
            if (this.k) {
                return;
            }
            LJII(gameStickerInfo);
        }
    }

    @Override // X.InterfaceC2182201ALv
    public final void LJ(GameRoomStickerOprMessage message) {
        GameStickerOpr gameStickerOpr;
        long jCurrentTimeMillis;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(message, "message");
        int stickerType = message.getStickerType();
        int oprType = message.getOprType();
        if (oprType != 1) {
            if (oprType != 2) {
                if (oprType != 3) {
                    gameStickerOpr = GameStickerOpr.UNKNOWN;
                } else {
                    gameStickerOpr = GameStickerOpr.DESTROY;
                }
            } else {
                gameStickerOpr = GameStickerOpr.REFRESH;
            }
        } else {
            gameStickerOpr = GameStickerOpr.CREATE;
        }
        GameRoomStickerSize stickerSize = message.getStickerSize();
        if (stickerSize == null) {
            stickerSize = new GameRoomStickerSize();
        }
        String stickerData = message.getStickerData();
        String str = "";
        if (stickerData == null) {
            stickerData = "";
        }
        String stickerDigest = message.getStickerDigest();
        if (stickerDigest == null) {
            stickerDigest = "";
        }
        String stickerUrl = message.getStickerUrl();
        if (stickerUrl == null) {
            stickerUrl = "";
        }
        String gameId = message.getGameId();
        if (gameId != null) {
            str = gameId;
        }
        String recordId = message.getRecordId();
        if (recordId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(recordId)) != null) {
            jCurrentTimeMillis = longOrNull.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        }
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        }
        GameStickerInfo gameStickerInfo = new GameStickerInfo(GameStickerSource.IM, stickerType, gameStickerOpr, stickerSize, stickerData, stickerDigest, stickerUrl, jCurrentTimeMillis, str);
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
        if (GameStickerSetting.LIZJ(gameStickerInfo) == AlignMode.IM) {
            LJI(gameStickerInfo);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = gameStickerInfo;
        ((Handler) this.d.getValue()).sendMessage(messageObtain);
    }

    public final void LJFF(Message p0) {
        GameStickerInfo gameStickerInfoPeek;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(p0, "p0");
        int i = p0.what;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            Object obj = p0.obj;
            if (!(obj instanceof GameStickerInfo)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo");
            LJI((GameStickerInfo) obj);
            return;
        }
        String sei = this.f;
        Intrinsics.checkNotNullParameter(sei, "sei");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
            int iLIZ = C460800HvP.LIZ(rawSeiJsonObject);
            linkedHashSet.add(Integer.valueOf(iLIZ));
            linkedHashSet2.addAll(C460800HvP.LIZIZ(rawSeiJsonObject));
            JSONObject jSONObjectOptJSONObject = rawSeiJsonObject.optJSONObject("game_sticker");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("data")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    String strOptString = jSONObjectOptJSONObject2.optString("type", "");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("record_id", "");
                    Intrinsics.checkNotNull(strOptString);
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString);
                    Intrinsics.checkNotNull(strOptString2);
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2);
                    if (intOrNull != null && longOrNull != null) {
                        arrayList.add(new GameStickerRecord(iLIZ, intOrNull.intValue(), longOrNull.longValue()));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.gam87", "pasei", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.g = new C0ZPI(arrayList, linkedHashSet, linkedHashSet2);
        C0ZPI c0zpi = this.g;
        if (c0zpi == null) {
            return;
        }
        final Set<Integer> set = c0zpi.LIZIZ;
        final Set<String> set2 = c0zpi.LIZJ;
        ((Handler) this.e.getValue()).post(new Runnable() { // from class: X.1ACo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC2179801ACp> list = this.a.i;
                Set<Integer> set3 = set;
                Set<String> set4 = set2;
                Iterator<InterfaceC2179801ACp> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(set3, set4);
                }
            }
        });
        C21293818Er c21293818Er = this.h;
        List<GameStickerRecord> recordIds = c0zpi.LIZ;
        c21293818Er.getClass();
        Intrinsics.checkNotNullParameter(recordIds, "recordIds");
        ArrayList arrayList2 = new ArrayList();
        for (GameStickerRecord gameStickerRecord : recordIds) {
            int type = gameStickerRecord.getType();
            long id = gameStickerRecord.getId();
            PriorityQueue<GameStickerInfo> priorityQueue = c21293818Er.LIZ.get(Integer.valueOf(type));
            if (priorityQueue != null) {
                Iterator<GameStickerInfo> it = priorityQueue.iterator();
                while (true) {
                    if (it.hasNext()) {
                        GameStickerInfo next = it.next();
                        if (id == next.getStickerRecordId()) {
                            if (next != null) {
                                while (priorityQueue.isEmpty() && (gameStickerInfoPeek = priorityQueue.peek()) != null && gameStickerInfoPeek.getStickerRecordId() < id) {
                                    priorityQueue.poll();
                                }
                                arrayList2.add(next);
                            }
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            LJII((GameStickerInfo) it2.next());
        }
    }
}
