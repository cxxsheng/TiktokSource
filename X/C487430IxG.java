package X;

import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshStatus;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.ALambdaS36S1400000_11;
import org.json.JSONObject;

/* renamed from: X.0IxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487430IxG {
    public static void LIZ(AwemeCloudConstant$ResultType awemeCloudConstant$ResultType, String str, Integer num, JSONObject jSONObject, int i) {
        LinkedBlockingQueue<C1C5L> linkedBlockingQueue = AwemeCloudRequester.LIZJ;
        String strRelease = null;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            jSONObject = new JSONObject();
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder("result:");
        sb.append(awemeCloudConstant$ResultType.name());
        sb.append(", ");
        if (str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("errMsg: ");
            sb2.append(str);
            sb2.append(", ");
            strRelease = StringBuilderCache.release(sb2);
        }
        String str2 = "";
        if (strRelease == null) {
            strRelease = "";
        }
        sb.append(strRelease);
        if (num != null) {
            int iIntValue = num.intValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("errNo: ");
            sb3.append(iIntValue);
            sb3.append(", ");
            String strRelease2 = StringBuilderCache.release(sb3);
            if (strRelease2 != null) {
                str2 = strRelease2;
            }
        }
        sb.append(str2);
        sb.append("currentListenerSize:");
        sb.append(AwemeCloudRequester.LIZJ.size());
        objArr[0] = sb.toString();
        BdpLogger.i("AwemeCloudRequester", objArr);
        while (true) {
            LinkedBlockingQueue<C1C5L> linkedBlockingQueue2 = AwemeCloudRequester.LIZJ;
            if (linkedBlockingQueue2.peek() != null) {
                C1C5L c1c5lPoll = linkedBlockingQueue2.poll();
                if (c1c5lPoll != null) {
                    BdpPool.executeQuickly(new ALambdaS36S1400000_11(c1c5lPoll, awemeCloudConstant$ResultType, str, num, jSONObject, 0));
                }
            } else {
                AwemeCloudRequester.LIZLLL = AwemeCloudConstant$RefreshStatus.Idle;
                return;
            }
        }
    }
}
