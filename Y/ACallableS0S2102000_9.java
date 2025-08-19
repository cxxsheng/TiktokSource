package Y;

import com.bytedance.apm.ApmAgent;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ACallableS0S2102000_9 implements Callable {
    public final int $t;
    public int i3;
    public int i4;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2102000_9 aCallableS0S2102000_9) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = aCallableS0S2102000_9.i3;
        Set set = (Set) aCallableS0S2102000_9.l2;
        int i2 = aCallableS0S2102000_9.i4;
        String str = aCallableS0S2102000_9.s0;
        jSONObject.put("total_count", i);
        jSONObject.put("repeat_item_count", set.size());
        jSONObject.put("is_outer_feed", i2);
        jSONObject.put("enter_from", str);
        JSONObject jSONObject2 = new JSONObject();
        int i3 = aCallableS0S2102000_9.i3;
        Set set2 = (Set) aCallableS0S2102000_9.l2;
        jSONObject2.put("total_count", i3);
        jSONObject2.put("repeat_item_count", set2.size());
        JSONObject jSONObject3 = new JSONObject();
        Set set3 = (Set) aCallableS0S2102000_9.l2;
        String str2 = aCallableS0S2102000_9.s1;
        jSONObject3.put("aweme_id_list", set3.toString());
        jSONObject3.put("request_id", str2);
        ApmAgent.monitorStatusAndEvent("learning_repeat_item_monitor", 0, jSONObject, jSONObject2, jSONObject3);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S2102000_9 aCallableS0S2102000_9) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = aCallableS0S2102000_9.i3;
        Set set = (Set) aCallableS0S2102000_9.l2;
        int i2 = aCallableS0S2102000_9.i4;
        String str = aCallableS0S2102000_9.s0;
        jSONObject.put("total_count", i);
        jSONObject.put("repeat_item_count", set.size());
        jSONObject.put("is_outer_feed", i2);
        jSONObject.put("enter_from", str);
        JSONObject jSONObject2 = new JSONObject();
        int i3 = aCallableS0S2102000_9.i3;
        Set set2 = (Set) aCallableS0S2102000_9.l2;
        jSONObject2.put("total_count", i3);
        jSONObject2.put("repeat_item_count", set2.size());
        JSONObject jSONObject3 = new JSONObject();
        Set set3 = (Set) aCallableS0S2102000_9.l2;
        String str2 = aCallableS0S2102000_9.s1;
        jSONObject3.put("aweme_id_list", set3.toString());
        jSONObject3.put("request_id", str2);
        ApmAgent.monitorStatusAndEvent("learning_repeat_item_monitor", 0, jSONObject, jSONObject2, jSONObject3);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS0S2102000_9(int r3, java.lang.String r4, java.lang.String r5, java.util.Set r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L14
            r1 = r2
            r1.i3 = r3
            r1.l2 = r6
            r0 = 0
            r1.i4 = r0
            r1.s0 = r4
            r1.s1 = r5
        L10:
            r1.<init>()
            return
        L14:
            r1 = r2
            r1.i3 = r3
            r1.l2 = r6
            r0 = 1
            r1.i4 = r0
            r1.s0 = r4
            r1.s1 = r5
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S2102000_9.<init>(int, java.lang.String, java.lang.String, java.util.Set, int):void");
    }
}
