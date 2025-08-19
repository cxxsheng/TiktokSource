package Y;

import X.C1461700o21;
import X.C1485210odw;
import X.C1485440oeJ;
import X.C1826406yp;
import X.C936910aNa;
import X.C944720aaB;
import android.os.SystemClock;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.user.UserCenter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AConsumerS0S1201200_30 implements Consumer {
    public final int $t;
    public int i3;
    public long j4;
    public long j5;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS0S1201200_30 aConsumerS0S1201200_30, Object obj) throws JSONException {
        String str;
        UserCenter userCenter = (UserCenter) aConsumerS0S1201200_30.l1;
        int i = aConsumerS0S1201200_30.i3;
        String str2 = aConsumerS0S1201200_30.s0;
        long j = aConsumerS0S1201200_30.j4;
        long j2 = aConsumerS0S1201200_30.j5;
        HashMap map = (HashMap) aConsumerS0S1201200_30.l2;
        C1485210odw c1485210odw = (C1485210odw) obj;
        userCenter.LIZJ.onFollowStatusChanged(c1485210odw.LJFF, c1485210odw.LIZ);
        C1485440oeJ.LIZ(c1485210odw, "notifyFollowStatus kmp User Follow By follow");
        userCenter.LJIIIZ.onNext(c1485210odw);
        IUser iUser = userCenter.LIZ;
        if (iUser != null) {
            int i2 = c1485210odw.LJFF;
            String idString = iUser.getIdString();
            long jUptimeMillis = SystemClock.uptimeMillis() - j2;
            if (i == 1) {
                str = "ttlive_follow";
            } else {
                str = "ttlive_unfollow";
            }
            HashMap map2 = new HashMap();
            map2.put("proponent_id", idString);
            map2.put("adopter_id", str2);
            map2.put("follow_status", Integer.valueOf(i2));
            map2.put("room_id", Long.valueOf(j));
            C944720aaB c944720aaB = new C944720aaB(C1461700o21.LIZ(str));
            c944720aaB.LJII = true;
            c944720aaB.LJIIIZ(jUptimeMillis);
            c944720aaB.LJIILIIL(0);
            c944720aaB.LJ = new JSONObject(map2);
            c944720aaB.LIZ().LIZ();
            C1826406yp.LIZ(1, "", str, map, map2);
        }
    }

    public static final void accept$1(AConsumerS0S1201200_30 aConsumerS0S1201200_30, Object obj) throws JSONException {
        String str;
        String message;
        int errorCode;
        UserCenter userCenter = (UserCenter) aConsumerS0S1201200_30.l1;
        HashMap map = (HashMap) aConsumerS0S1201200_30.l2;
        int i = aConsumerS0S1201200_30.i3;
        String str2 = aConsumerS0S1201200_30.s0;
        long j = aConsumerS0S1201200_30.j4;
        long j2 = aConsumerS0S1201200_30.j5;
        Throwable th = (Throwable) obj;
        userCenter.getClass();
        if (th instanceof CustomApiServerException) {
            map.put("log_id", ((CustomApiServerException) th).getXTtLogId());
        }
        IUser iUser = userCenter.LIZ;
        if (iUser != null) {
            String idString = iUser.getIdString();
            long jUptimeMillis = SystemClock.uptimeMillis() - j2;
            if (i == 1) {
                str = "ttlive_follow";
            } else {
                str = "ttlive_unfollow";
            }
            HashMap map2 = new HashMap();
            map2.put("proponent_id", idString);
            map2.put("adopter_id", str2);
            map2.put("room_id", Long.valueOf(j));
            if (th != null) {
                message = th.getMessage();
                if (th instanceof ApiException) {
                    ApiException apiException = (ApiException) th;
                    map2.put("error_code", Integer.valueOf(apiException.getErrorCode()));
                    errorCode = apiException.getErrorCode();
                }
                map2.put("error_msg", message);
                C936910aNa.LJII(C1461700o21.LIZIZ(str), 1, map2);
                C944720aaB c944720aaB = new C944720aaB(C1461700o21.LIZ(str));
                c944720aaB.LJII = true;
                c944720aaB.LJIIIZ(jUptimeMillis);
                c944720aaB.LJIILIIL(errorCode);
                c944720aaB.LJ = new JSONObject(map2);
                c944720aaB.LIZ().LIZ();
                C1826406yp.LIZ(0, message, str, map, map2);
            }
            message = "";
            errorCode = 1;
            map2.put("error_msg", message);
            C936910aNa.LJII(C1461700o21.LIZIZ(str), 1, map2);
            C944720aaB c944720aaB2 = new C944720aaB(C1461700o21.LIZ(str));
            c944720aaB2.LJII = true;
            c944720aaB2.LJIIIZ(jUptimeMillis);
            c944720aaB2.LJIILIIL(errorCode);
            c944720aaB2.LJ = new JSONObject(map2);
            c944720aaB2.LIZ().LIZ();
            C1826406yp.LIZ(0, message, str, map, map2);
        }
    }

    public AConsumerS0S1201200_30(int i, long j, long j2, UserCenter userCenter, String str, HashMap map, int i2) {
        this.$t = i2;
        if (i2 != 0) {
            this.l1 = userCenter;
            this.l2 = map;
            this.i3 = i;
            this.s0 = str;
            this.j4 = j;
            this.j5 = j2;
            return;
        }
        this.l1 = userCenter;
        this.i3 = i;
        this.s0 = str;
        this.j4 = j;
        this.j5 = j2;
        this.l2 = map;
    }
}
