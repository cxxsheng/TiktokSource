package X;

import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C342210DMy implements InterfaceC328930CoC {
    public final /* synthetic */ EventActionImpl a = new EventActionImpl();

    public final void LIZ(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LIZIZ(params);
    }

    public final void LIZIZ(String actionName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LIZJ(actionName, params);
    }

    public final void LIZJ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.a.LJ(paramsMap);
    }

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.X91(value);
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.initEventContext(params);
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.nk0(pageFinder, actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return this.a.LIZLLL();
    }

    public final void LIZLLL(int i, BtmItemBuilder btmItemBuilder) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("inflow_order", Integer.valueOf(i));
        C342290DNg.LIZIZ(linkedHashMap, btmItemBuilder);
        LIZIZ("aftersale_information_right", linkedHashMap);
    }
}
