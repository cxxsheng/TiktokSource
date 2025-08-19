package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291071EfG {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(Function1 function1) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_category", "jsbridge");
        jSONObject.put("error_position", "openSearchVideoDetail");
        function1.invoke(jSONObject);
        return jSONObject;
    }

    public static JSONObject LIZIZ(String element, Function1 function1) throws JSONException {
        Intrinsics.checkNotNullParameter(element, "element");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_category", "element");
        jSONObject.put("error_position", element);
        if (function1 != null) {
            function1.invoke(jSONObject);
        }
        return jSONObject;
    }

    public static void LIZLLL(View view, Exception exception, JSONObject jSONObject) {
        LynxContext lynxContext;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Context context = null;
        if (view != null) {
            context = view.getContext();
        }
        if ((context instanceof LynxContext) && (lynxContext = (LynxContext) context) != null) {
            lynxContext.handleException(exception, 9901, jSONObject);
        }
    }

    public static void LJ(LynxContext lynxContext, Exception exception, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if ((lynxContext instanceof LynxContext) && lynxContext != null) {
            lynxContext.handleException(exception, 9901, jSONObject);
        }
    }

    public static void LIZJ(LynxView lynxView, C894820Ywn category, C894810Ywm extra) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C2286121ETn c2286121ETn = new C2286121ETn(category, extra);
        JSONObject jSONObjectLIZ = c2286121ETn.LJ.LIZ();
        JSONObject jSONObjectLIZ2 = c2286121ETn.LJFF.LIZ();
        CustomInfo.Builder builder = new CustomInfo.Builder(c2286121ETn.LIZ);
        builder.setBid("抖音主业务搜索业务");
        builder.setCategory(jSONObjectLIZ);
        builder.setExtra(jSONObjectLIZ2);
        builder.setSample(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" reportError: category: ");
        sb.append(jSONObjectLIZ);
        sb.append(" extra: ");
        sb.append(jSONObjectLIZ2);
        C1181120gjT.LIZJ("SearchDynamic", StringBuilderCache.release(sb), null);
        LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
        CustomInfo customInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(customInfoBuild, "build(...)");
        instance.getClass();
        LynxViewMonitor.LIZLLL(lynxView, customInfoBuild);
    }
}
