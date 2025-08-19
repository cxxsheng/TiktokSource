package Y;

import X.C12M5;
import X.C921520Zyl;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.network.chunk.LiveNetXChunkObserver;
import com.bytedance.android.live.network.chunk.LiveNetXChunkSource;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizResp;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.model.ErrorBackendGeneratedData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public class AConsumerS1S0300200_22 implements Consumer {
    public final int $t;
    public long j3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS1S0300200_22 aConsumerS1S0300200_22, Object obj) {
        C921520Zyl c921520Zyl = (C921520Zyl) aConsumerS1S0300200_22.l0;
        final long j = aConsumerS1S0300200_22.j3;
        final Handler handler = (Handler) aConsumerS1S0300200_22.l1;
        final Map map = (Map) aConsumerS1S0300200_22.l2;
        final long j2 = aConsumerS1S0300200_22.j4;
        c921520Zyl.getClass();
        ((LiveNetXChunkSource) obj).subscribeChunk(new LiveNetXChunkObserver<C12M5<BackendData>>() { // from class: X.0Zyh
            public int LIZ;
            public boolean LIZIZ = true;

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onComplete() {
                ALogger.e("RoomManager", "CHUNK onComplete");
                map.put("room_id", String.valueOf(j));
                map.put("chunk_count", String.valueOf(this.LIZ));
                map.put("all_chunk_arrive_time", String.valueOf(System.currentTimeMillis() - j2));
                MiddlewareLiveLogger.inst().sendLog("livesdk_backend_chunk_time", map, new Object[0]);
                if (this.LIZIZ) {
                    ALogger.e("RoomManager", "backend_chunk_all_fail");
                    Message messageObtainMessage = handler.obtainMessage(43);
                    messageObtainMessage.obj = new ErrorBackendGeneratedData();
                    handler.sendMessage(messageObtainMessage);
                    return;
                }
                Message messageObtainMessage2 = handler.obtainMessage(42);
                messageObtainMessage2.obj = Integer.valueOf(this.LIZ + 1);
                handler.sendMessage(messageObtainMessage2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZ(C12M5 c12m5) {
                BackendData backendData = (BackendData) c12m5.LIZJ;
                backendData.now = c12m5.LIZLLL.now;
                backendData.logId = c12m5.logId;
                backendData.requestType = c12m5.LIZ;
                backendData.traceId = c12m5.LIZIZ;
                backendData.localBackendResponseTimeStamp = System.currentTimeMillis();
            }

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onFailed(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CHUNK onFailed:");
                sb.append(th.toString());
                ALogger.e("RoomManager", StringBuilderCache.release(sb));
                Message messageObtainMessage = handler.obtainMessage(43);
                messageObtainMessage.obj = new ErrorBackendGeneratedData();
                handler.sendMessage(messageObtainMessage);
            }

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onDowngrade(C12M5<BackendData> c12m5) {
                C12M5<BackendData> c12m52 = c12m5;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CHUNK onDowngrade:");
                sb.append(c12m52.toString());
                ALogger.e("RoomManager", StringBuilderCache.release(sb));
                LIZ(c12m52);
                BackendGeneratedData backendGeneratedData = new BackendGeneratedData();
                backendGeneratedData.traceId = c12m52.LIZIZ;
                backendGeneratedData.logId = c12m52.logId;
                backendGeneratedData.requestType = c12m52.LIZ;
                backendGeneratedData.now = c12m52.LIZLLL.now;
                BackendData backendData = c12m52.LIZJ;
                backendGeneratedData.localBackendResponseTimeStamp = backendData.localBackendResponseTimeStamp;
                HashMap map2 = (HashMap) LiveRoomBackendUtils.LIZLLL(j, backendData);
                for (Class<?> cls : map2.keySet()) {
                    BackendItem backendItem = (BackendItem) map2.get(cls);
                    if (backendItem != null) {
                        backendGeneratedData.setBackendItem(cls, backendItem);
                        backendGeneratedData.roomId = backendItem.actualRoomId;
                    }
                }
                Message messageObtainMessage = handler.obtainMessage(42);
                messageObtainMessage.obj = backendGeneratedData;
                handler.sendMessage(messageObtainMessage);
            }

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onNext(C12M5<BackendData> c12m5) {
                C12M5<BackendData> c12m52 = c12m5;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CHUNK onNext:");
                sb.append(c12m52.toString());
                ALogger.i("RoomManager", StringBuilderCache.release(sb));
                Map<String, BizResp> map2 = c12m52.LIZJ.bizResp;
                if (map2 != null && !map2.isEmpty()) {
                    int i = this.LIZ + 1;
                    this.LIZ = i;
                    if (i == 1) {
                        map.put("first_chunk_arrive_time", String.valueOf(System.currentTimeMillis() - j2));
                    }
                    boolean z = false;
                    this.LIZIZ = false;
                    LIZ(c12m52);
                    BackendGeneratedData backendGeneratedData = new BackendGeneratedData();
                    backendGeneratedData.traceId = c12m52.LIZIZ;
                    backendGeneratedData.logId = c12m52.logId;
                    backendGeneratedData.requestType = c12m52.LIZ;
                    backendGeneratedData.now = c12m52.LIZLLL.now;
                    BackendData backendData = c12m52.LIZJ;
                    backendGeneratedData.localBackendResponseTimeStamp = backendData.localBackendResponseTimeStamp;
                    HashMap map3 = (HashMap) LiveRoomBackendUtils.LIZLLL(j, backendData);
                    for (Class<?> cls : map3.keySet()) {
                        BackendItem backendItem = (BackendItem) map3.get(cls);
                        if (backendItem != null) {
                            if (cls == NewPlayerInfoListData.class && AnonymousClass0602.LIZ.getValue().LIZ()) {
                                z = true;
                            }
                            backendGeneratedData.setBackendItem(cls, backendItem);
                            backendGeneratedData.roomId = backendItem.actualRoomId;
                        }
                    }
                    Message messageObtainMessage = handler.obtainMessage(41);
                    messageObtainMessage.obj = backendGeneratedData;
                    if (!new SSettingKey<Boolean>() { // from class: X.0Opq
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue().booleanValue() && !z) {
                        handler.sendMessage(messageObtainMessage);
                    } else {
                        AsyncStackHandler.sendMessageAtFrontOfQueue(handler, messageObtainMessage);
                    }
                }
            }
        });
    }

    public static final void accept$1(AConsumerS1S0300200_22 aConsumerS1S0300200_22, Object obj) {
        C921520Zyl c921520Zyl = (C921520Zyl) aConsumerS1S0300200_22.l0;
        final Function2 function2 = (Function2) aConsumerS1S0300200_22.l1;
        final Map map = (Map) aConsumerS1S0300200_22.l2;
        final long j = aConsumerS1S0300200_22.j3;
        final long j2 = aConsumerS1S0300200_22.j4;
        c921520Zyl.getClass();
        ((LiveNetXChunkSource) obj).subscribeChunk(new LiveNetXChunkObserver<C12M5<BackendData>>() { // from class: X.0Zyi
            public int LIZ;
            public boolean LIZIZ = true;

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onComplete() {
                ALogger.e("RoomManager", "CHUNK onComplete");
                if (!C04OR.LIZ.getValue().LJIIIIZZ) {
                    map.put("room_id", String.valueOf(j2));
                    map.put("chunk_count", String.valueOf(this.LIZ));
                    map.put("all_chunk_arrive_time", String.valueOf(System.currentTimeMillis() - j));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_backend_chunk_time", map, new Object[0]);
                }
                if (this.LIZIZ) {
                    ALogger.e("RoomManager", "backend_chunk_all_fail");
                    BackendData backendData = new BackendData();
                    backendData.isApiAllFailure = true;
                    function2.invoke(backendData, -1);
                    return;
                }
                function2.invoke(new BackendData(), Integer.valueOf(this.LIZ + 1));
            }

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onFailed(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CHUNK onFailed:");
                sb.append(th.toString());
                ALogger.e("RoomManager", StringBuilderCache.release(sb));
                if (function2 != null) {
                    BackendData backendData = new BackendData();
                    backendData.isApiAllFailure = true;
                    function2.invoke(backendData, -1);
                }
            }

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onDowngrade(C12M5<BackendData> c12m5) {
                C12M5<BackendData> c12m52 = c12m5;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CHUNK onDowngrade:");
                sb.append(c12m52.toString());
                ALogger.e("RoomManager", StringBuilderCache.release(sb));
                if (function2 != null) {
                    BackendData backendData = c12m52.LIZJ;
                    backendData.now = c12m52.LIZLLL.now;
                    backendData.logId = c12m52.logId;
                    backendData.requestType = c12m52.LIZ;
                    backendData.traceId = c12m52.LIZIZ;
                    backendData.localBackendResponseTimeStamp = System.currentTimeMillis();
                    function2.invoke(c12m52.LIZJ, 1);
                }
            }

            @Override // com.bytedance.android.live.network.chunk.LiveNetXChunkObserver
            public final void onNext(C12M5<BackendData> c12m5) {
                C12M5<BackendData> c12m52 = c12m5;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CHUNK onNext:");
                sb.append(c12m52.toString());
                ALogger.e("RoomManager", StringBuilderCache.release(sb));
                int i = this.LIZ + 1;
                this.LIZ = i;
                if (i == 1) {
                    map.put("first_chunk_arrive_time", String.valueOf(System.currentTimeMillis() - j));
                }
                Map<String, BizResp> map2 = c12m52.LIZJ.bizResp;
                if (map2 != null && !map2.isEmpty()) {
                    this.LIZIZ = false;
                }
                if (function2 != null) {
                    BackendData backendData = c12m52.LIZJ;
                    backendData.now = c12m52.LIZLLL.now;
                    backendData.logId = c12m52.logId;
                    backendData.requestType = c12m52.LIZ;
                    backendData.traceId = c12m52.LIZIZ;
                    backendData.localBackendResponseTimeStamp = System.currentTimeMillis();
                    function2.invoke(c12m52.LIZJ, -1);
                }
            }
        });
    }

    public AConsumerS1S0300200_22(Object obj, long j, Object obj2, Object obj3, long j2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j3 = j;
        this.l1 = obj2;
        this.l2 = obj3;
        this.j4 = j2;
    }
}
