package Y;

import X.C04OR;
import X.C1423605ax;
import X.C1430760nE7;
import X.C274080Ahv;
import X.C303350Bo2;
import X.C919820Zw1;
import X.C921520Zyl;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public class AConsumerS0S0200200_22 implements Consumer {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS0S0200200_22 aConsumerS0S0200200_22, Object obj) {
        DATA data;
        long j = aConsumerS0S0200200_22.j2;
        Map<String, String> map = (Map) aConsumerS0S0200200_22.l0;
        long j2 = aConsumerS0S0200200_22.j3;
        Handler handler = (Handler) aConsumerS0S0200200_22.l1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        map.put("data_arrive_cost_time", String.valueOf(System.currentTimeMillis() - j));
        map.put("room_id", String.valueOf(j2));
        MiddlewareLiveLogger.inst().sendLog("livesdk_backend_no_chunk_time", map, new Object[0]);
        if (extraResponse != null && (data = extraResponse.LIZJ) != 0 && (data instanceof BackendData)) {
            EXTRA extra = extraResponse.LIZLLL;
            if (extra != 0) {
                ((BackendData) data).now = extra.now;
            }
            BackendData backendData = (BackendData) data;
            backendData.logId = extraResponse.logId;
            backendData.requestType = extraResponse.LIZ;
            backendData.traceId = extraResponse.LIZIZ;
            backendData.localBackendResponseTimeStamp = System.currentTimeMillis();
            Message messageObtainMessage = handler.obtainMessage(40);
            messageObtainMessage.obj = LiveRoomBackendUtils.LIZ.generateBackendWrapperData(j2, extraResponse.LIZJ);
            handler.sendMessage(messageObtainMessage);
            return;
        }
        BackendGeneratedData backendGeneratedData = new BackendGeneratedData();
        backendGeneratedData.roomId = j2;
        Message messageObtainMessage2 = handler.obtainMessage(40);
        messageObtainMessage2.obj = backendGeneratedData;
        handler.sendMessage(messageObtainMessage2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$1(AConsumerS0S0200200_22 aConsumerS0S0200200_22, Object obj) {
        DATA data;
        long j = aConsumerS0S0200200_22.j2;
        Map<String, String> map = (Map) aConsumerS0S0200200_22.l0;
        long j2 = aConsumerS0S0200200_22.j3;
        Function2 function2 = (Function2) aConsumerS0S0200200_22.l1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (!C04OR.LIZ.getValue().LJIIIIZZ) {
            map.put("data_arrive_cost_time", String.valueOf(jCurrentTimeMillis));
            map.put("room_id", String.valueOf(j2));
            MiddlewareLiveLogger.inst().sendLog("livesdk_backend_no_chunk_time", map, new Object[0]);
        }
        if (function2 != null && extraResponse != null && (data = extraResponse.LIZJ) != 0) {
            EXTRA extra = extraResponse.LIZLLL;
            if (extra != 0) {
                ((BackendData) data).now = extra.now;
            }
            BackendData backendData = (BackendData) data;
            backendData.logId = extraResponse.logId;
            backendData.requestType = extraResponse.LIZ;
            backendData.traceId = extraResponse.LIZIZ;
            backendData.localBackendResponseTimeStamp = System.currentTimeMillis();
            function2.invoke(extraResponse.LIZJ, -1);
        }
    }

    public static final void accept$2(AConsumerS0S0200200_22 aConsumerS0S0200200_22, Object obj) {
        C921520Zyl c921520Zyl = (C921520Zyl) aConsumerS0S0200200_22.l0;
        long j = aConsumerS0S0200200_22.j2;
        long j2 = aConsumerS0S0200200_22.j3;
        Handler handler = (Handler) aConsumerS0S0200200_22.l1;
        Throwable th = (Throwable) obj;
        c921520Zyl.getClass();
        C303350Bo2.LIZ(j, j2, "0");
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(4);
            Room roomLIZ = C274080Ahv.LIZ(j);
            if ((th instanceof ResponseNoDataException) && roomLIZ != null) {
                ResponseNoDataException responseNoDataException = (ResponseNoDataException) th;
                if (responseNoDataException.getResponse() != null && responseNoDataException.getResponse().extra != 0 && responseNoDataException.getResponse().statusCode == 0) {
                    C919820Zw1 c919820Zw1 = new C919820Zw1();
                    C1430760nE7 response = responseNoDataException.getResponse();
                    c919820Zw1.LIZ = roomLIZ;
                    EnterRoomExtra enterRoomExtra = (EnterRoomExtra) response.extra;
                    c919820Zw1.LIZIZ = enterRoomExtra;
                    roomLIZ.nowTime = enterRoomExtra.now / 1000;
                    roomLIZ.setEnterLogId(response.logId);
                    C1423605ax.LIZIZ().isLogin();
                    messageObtainMessage.obj = c919820Zw1;
                } else {
                    messageObtainMessage.obj = th;
                }
            } else {
                messageObtainMessage.obj = th;
            }
            handler.sendMessage(messageObtainMessage);
        }
    }

    public AConsumerS0S0200200_22(long j, Object obj, long j2, Object obj2, int i) {
        this.$t = i;
        this.j2 = j;
        this.l0 = obj;
        this.j3 = j2;
        this.l1 = obj2;
    }
}
