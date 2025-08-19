package X;

import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567910qnK extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "subviewFramesInLynxView";
    }

    @Override // X.AbstractC1569050qpA, X.InterfaceC1519340pWz
    public final void destroy() {
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        C1673720tXz c1673720tXz;
        QArchLiveData<Map<String, Rect>> qArchLiveData;
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (qArchLiveData = c1673720tXz.d) != null) {
            qArchLiveData.postValue(MapsKt__MapsKt.emptyMap());
        }
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1673720tXz c1673720tXz;
        QArchLiveData<Map<String, Rect>> qArchLiveData;
        C1673830tYA<C1573140qvl> c1673830tYA;
        Iterator<String> itKeys;
        int iDp2px;
        int iDp2px2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("subviewFrames");
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("x:");
                    sb.append(jSONObjectOptJSONObject2.optDouble("x"));
                    sb.append(",y:");
                    sb.append(jSONObjectOptJSONObject2.optDouble("y"));
                    sb.append(",width:");
                    sb.append(jSONObjectOptJSONObject2.optDouble("width"));
                    sb.append(",height:");
                    sb.append(jSONObjectOptJSONObject2.optDouble("height"));
                    splashAdLogger.i("getViewRectMap", StringBuilderCache.release(sb));
                    if (UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("x")) > 0) {
                        iDp2px = UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("x"));
                    } else {
                        iDp2px = UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("left"));
                    }
                    if (UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("y")) > 0) {
                        iDp2px2 = UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("y"));
                    } else {
                        iDp2px2 = UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("top"));
                    }
                    linkedHashMap.put(next, new Rect(iDp2px, iDp2px2, UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("width")) + iDp2px, UnitUtils.dp2px(jSONObjectOptJSONObject2.optDouble("height")) + iDp2px2));
                }
            }
        }
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
            Set<String> set = C1567820qnB.g;
            if (C1567730qn2.LIZIZ(component.LJIIIZ().getComponentId())) {
                C1567820qnB c1567820qnBLIZ = C1567730qn2.LIZ(fragmentLIZLLL);
                if (c1567820qnBLIZ != null && (c1673830tYA = c1567820qnBLIZ.d) != null) {
                    c1673830tYA.setValue(new C1573140qvl(linkedHashMap, null));
                    return;
                }
                return;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
            if (viewModelProviderLIZ == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (qArchLiveData = c1673720tXz.d) == null) {
                return;
            }
            qArchLiveData.postValue(linkedHashMap);
        }
    }
}
