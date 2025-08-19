package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IQQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQQ {
    public List<String> LIZ;
    public boolean LIZIZ;

    public C0IQQ(String str) {
        this.LIZ = CollectionsKt__CollectionsKt.emptyList();
        if (str != null && str.length() != 0 && !Intrinsics.areEqual("null", str)) {
            JSONObject jSONObject = new JSONObject(str);
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_blocklist");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(string, "it.getString(i)");
                        arrayList.add(string);
                    }
                    this.LIZ = CollectionsKt___CollectionsKt.toList(arrayList);
                }
                this.LIZIZ = jSONObject.optBoolean("auto_jump_intercept");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.int2.url4.NewInterceptStrategyModel", "pa", "java/lang/Exception", ProfileManager.VERSION);
                C12W7.LIZIZ("InterceptStrategyModel fromJson", e);
            }
        }
    }
}
