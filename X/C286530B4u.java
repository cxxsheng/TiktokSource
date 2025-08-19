package X;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.impl.debugtool.JsonDisplayScreen;
import com.bytedance.android.ec.common.impl.debugtool.SceneListFragment;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286530B4u implements IVisitUnit {
    public static final Map<String, List<C286460B4n>> LIZ = new LinkedHashMap();

    @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
    public final void startDisplayRoutesRecords(Context context) {
        FragmentActivity fragmentActivity;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            Activity activityLIZ = C0B57.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                SceneListFragment.Companion.getClass();
                new SceneListFragment().show(supportFragmentManager, SceneListFragment.class.getName());
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
    public final void startDisplayRoutesDebug(FrameLayout container, Function0<? extends JSONObject> jsonObject) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            JsonDisplayScreen jsonDisplayScreen = new JsonDisplayScreen(context, null, 6);
            container.addView(jsonDisplayScreen, -1, -2);
            jsonDisplayScreen.LIZIZ(jsonObject.invoke());
        }
    }

    @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
    public final void hookToDirectCall(String routeName, Function0<? extends JSONObject> params) {
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        Intrinsics.checkNotNullParameter(params, "params");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            Map<String, List<C286460B4n>> map = LIZ;
            List list = (List) ((LinkedHashMap) map).get(routeName);
            if (list != null) {
                list.add(new C286460B4n(System.currentTimeMillis(), null, params.invoke()));
            } else {
                map.put(routeName, new ArrayList());
                hookToDirectCall(routeName, params);
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
    public final void hookToRequest(String routeName, Function0<? extends JSONObject> params) {
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        Intrinsics.checkNotNullParameter(params, "params");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            Map<String, List<C286460B4n>> map = LIZ;
            List list = (List) ((LinkedHashMap) map).get(routeName);
            if (list != null) {
                list.add(new C286460B4n(System.currentTimeMillis(), null, params.invoke()));
            } else {
                map.put(routeName, new ArrayList());
                hookToRequest(routeName, params);
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.debugtool.IVisitUnit
    public final void hookToSchema(String routeName, Function0<String> schema) throws JSONException {
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            Map<String, List<C286460B4n>> map = LIZ;
            List list = (List) ((LinkedHashMap) map).get(routeName);
            if (list != null) {
                String strInvoke = schema.invoke();
                long jCurrentTimeMillis = System.currentTimeMillis();
                UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(strInvoke);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : urlBuilderV2.queryMap().entrySet()) {
                    JSONObject jSONObjectLIZ = C286480B4p.LIZ(entry.getValue());
                    if (jSONObjectLIZ != null) {
                        jSONObject.put(entry.getKey(), jSONObjectLIZ);
                    } else {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                list.add(new C286460B4n(jCurrentTimeMillis, strInvoke, jSONObject));
                return;
            }
            map.put(routeName, new ArrayList());
            hookToSchema(routeName, schema);
        }
    }
}
