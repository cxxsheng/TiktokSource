package X;

import com.GlobalProxyLancet;
import com.bytedance.oscar.module.p015case.TargetViewInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC858420XfB {
    public static final /* synthetic */ int d = 0;
    public final TargetViewInfo a;
    public final String b;
    public final int c;

    public abstract long LIZ();

    public boolean LIZIZ() {
        return false;
    }

    public void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
    }

    public void LIZLLL(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
    }

    public abstract boolean LJ();

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public JSONObject LJFF() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("process", this.b);
        jSONObject.put("index", this.c);
        TargetViewInfo targetViewInfo = this.a;
        TargetViewInfo.CREATOR.getClass();
        if (targetViewInfo != TargetViewInfo.n) {
            TargetViewInfo targetViewInfo2 = this.a;
            targetViewInfo2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("target_view", targetViewInfo2.a.toJson());
            jSONObject2.put("location_x", targetViewInfo2.b);
            jSONObject2.put("location_y", targetViewInfo2.c);
            if (targetViewInfo2.f.length() > 0) {
                jSONObject2.put("view_id", targetViewInfo2.f);
            }
            jSONObject2.put("node", targetViewInfo2.g);
            jSONObject2.put("window_attribute", targetViewInfo2.h);
            jSONObject2.put("page_type", targetViewInfo2.i);
            jSONObject2.put("index", targetViewInfo2.f8093m);
            jSONObject2.put("text", targetViewInfo2.j);
            jSONObject2.put(MiPushMessage.KEY_DESC, targetViewInfo2.k);
            jSONObject2.put("windowoffset_x", targetViewInfo2.d);
            jSONObject2.put("windowoffset_y", targetViewInfo2.e);
            jSONObject.put("target_view", jSONObject2);
        }
        return jSONObject;
    }

    public AbstractC858420XfB(TargetViewInfo targetViewInfo, String str, int i) {
        this.a = targetViewInfo;
        this.b = str;
        this.c = i;
    }
}
