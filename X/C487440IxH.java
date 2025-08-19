package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshStatus;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType;
import com.minigame.merge.interactgame.cloud.AwemeCloudRequester;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* renamed from: X.0IxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487440IxH {
    public static void LIZ(AwemeCloudConstant$ResultType awemeCloudConstant$ResultType, String str, Integer num, JSONObject jSONObject, int i) {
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
        sb.append(AwemeCloudRequester.LIZIZ.size());
        objArr[0] = sb.toString();
        BdpLogger.i("AwemeCloudRequester", objArr);
        while (true) {
            LinkedBlockingQueue<InterfaceC487460IxJ> linkedBlockingQueue = AwemeCloudRequester.LIZIZ;
            if (linkedBlockingQueue.peek() != null) {
                InterfaceC487460IxJ interfaceC487460IxJPoll = linkedBlockingQueue.poll();
                if (interfaceC487460IxJPoll != null) {
                    interfaceC487460IxJPoll.onComplete(awemeCloudConstant$ResultType, str, num, jSONObject);
                }
            } else {
                AwemeCloudRequester.LIZJ = AwemeCloudConstant$RefreshStatus.Idle;
                return;
            }
        }
    }
}
