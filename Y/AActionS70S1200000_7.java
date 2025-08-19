package Y;

import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Action;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class AActionS70S1200000_7 implements Action {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public static final void run$0(AActionS70S1200000_7 aActionS70S1200000_7) {
        ((EventActionImpl) aActionS70S1200000_7.l1).hostLogService.logV3(aActionS70S1200000_7.s0, new JSONObject((Map) ((Ref.ObjectRef) aActionS70S1200000_7.l2).element));
    }

    public static final void run$1(AActionS70S1200000_7 aActionS70S1200000_7) {
        ((EventActionImpl) aActionS70S1200000_7.l1).hostLogService.logV3(aActionS70S1200000_7.s0, new JSONObject((Map) aActionS70S1200000_7.l2));
        ((EventActionImpl) aActionS70S1200000_7.l1).logEventIfNeed(aActionS70S1200000_7.s0, (Map) aActionS70S1200000_7.l2);
    }

    public static final void run$2(AActionS70S1200000_7 aActionS70S1200000_7) {
        ((EventActionImpl) aActionS70S1200000_7.l1).hostLogService.logV3(aActionS70S1200000_7.s0, new JSONObject((Map) ((Ref.ObjectRef) aActionS70S1200000_7.l2).element));
        ((EventActionImpl) aActionS70S1200000_7.l1).logEventIfNeed(aActionS70S1200000_7.s0, (Map) ((Ref.ObjectRef) aActionS70S1200000_7.l2).element);
    }

    public static final void run$3(AActionS70S1200000_7 aActionS70S1200000_7) {
        ((com.bytedance.android.shopping.base.event.EventActionImpl) aActionS70S1200000_7.l1).a.logV3(aActionS70S1200000_7.s0, new JSONObject((Map) aActionS70S1200000_7.l2));
        com.bytedance.android.shopping.base.event.EventActionImpl eventActionImpl = (com.bytedance.android.shopping.base.event.EventActionImpl) aActionS70S1200000_7.l1;
        String str = aActionS70S1200000_7.s0;
        Map map = (Map) aActionS70S1200000_7.l2;
        eventActionImpl.getClass();
        if (ECAppInfoService.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<<<=========");
            sb.append(str);
            sb.append(" start =========>>>\n");
            new StringBuilder(StringBuilderCache.release(sb));
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) entry.getKey());
                sb2.append(" -> ");
                sb2.append(entry.getValue());
                sb2.append('\n');
                StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<<<=========");
            sb3.append(str);
            sb3.append(" end =========>>>");
            StringBuilderCache.release(sb3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS70S1200000_7(Object obj, EventActionImpl eventActionImpl, String str, Map<String, String> map) {
        this.$t = map;
        this.l1 = obj;
        this.s0 = eventActionImpl;
        this.l2 = str;
    }
}
