package Y;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.model.LivePushResponse;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.IMNotificationManager;
import com.ss.android.ugc.aweme.im.service.model.LivePushMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;

/* loaded from: classes44.dex */
public class AContinuationS27S2100000_48 implements Continuation {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS27S2100000_48 aContinuationS27S2100000_48, Task task) {
        ((IMNotificationManager) aContinuationS27S2100000_48.l2).LIZLLL(aContinuationS27S2100000_48.s0, aContinuationS27S2100000_48.s1);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS27S2100000_48 aContinuationS27S2100000_48, Task task) {
        if (task.isCompleted() && task.getResult() != null && ((LivePushResponse) task.getResult()).getData() != null) {
            LivePushMessage data = ((LivePushResponse) task.getResult()).getData();
            if (data != null) {
                IMNotificationManager iMNotificationManager = (IMNotificationManager) aContinuationS27S2100000_48.l2;
                String str = aContinuationS27S2100000_48.s0;
                String str2 = aContinuationS27S2100000_48.s1;
                iMNotificationManager.LIZIZ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(data.getSchema());
                sb.append("&push_source=");
                sb.append(str);
                data.setSchema(StringBuilderCache.release(sb));
                iMNotificationManager.LJ(data, str2, str);
                return null;
            }
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("message fetch error for ");
        sb2.append("result is null");
        IMLog.i("LivePushTracer", StringBuilderCache.release(sb2));
        return null;
    }

    public AContinuationS27S2100000_48(IMNotificationManager iMNotificationManager, String str, String str2, int i) {
        this.$t = i;
        this.l2 = iMNotificationManager;
        this.s0 = str;
        this.s1 = str2;
    }
}
