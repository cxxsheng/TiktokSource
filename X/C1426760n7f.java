package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.bridge.method.abs.ResultCodeEnumSerializer;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0n7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1426760n7f implements InterfaceC1426770n7g {
    @Override // X.InterfaceC1426770n7g
    public BaseStatefulMethod.Provider LJIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    @Override // X.InterfaceC1426770n7g
    public InterfaceC1539260q37 LJJIJ(FragmentActivity context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // X.InterfaceC1426770n7g
    public void LJJJJIZL(ShareInfo shareInfo, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1426770n7g
    public void LJJLIIIJJI(JsBridge2 jsBridge2) {
        Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
    }

    @Override // X.InterfaceC1426770n7g
    public InterfaceC1539430q3O LJJLL(IContainer container, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(container, "container");
        return null;
    }

    @Override // X.InterfaceC1426770n7g
    public List<Disposable> LJLJJI(Function2<? super String, Object, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return null;
    }

    @Override // X.InterfaceC1426770n7g
    public InterfaceC1539430q3O LLIIJLIL(FragmentActivity fragmentActivity, HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // X.InterfaceC1426770n7g
    public IDataConverter LJJLIIIJJIZ() {
        return new IDataConverter() { // from class: X.0n9k
            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T value) {
                String json;
                Intrinsics.checkNotNullParameter(value, "value");
                Class<?> cls = value.getClass();
                if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
                    if (Intrinsics.areEqual(cls, String.class)) {
                        return value.toString();
                    }
                    if (value instanceof IResultModel) {
                        GsonBuilder gsonBuilder = C1444660naX.LIZ;
                        gsonBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                        json = GsonProtectorUtils.toJson(gsonBuilder.create(), value);
                    } else {
                        json = GsonProtectorUtils.toJson(C1444660naX.LIZIZ, value);
                    }
                    Intrinsics.checkNotNullExpressionValue(json, "{\n                      …  }\n                    }");
                    return json;
                }
                return value.toString();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                T t2 = (T) GsonProtectorUtils.fromJson(C1444660naX.LIZIZ, data, type);
                Intrinsics.checkNotNullExpressionValue(t2, "get().fromJson(data, type)");
                return t2;
            }
        };
    }

    @Override // X.InterfaceC1426770n7g
    public Map LJJIII(RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1426770n7g
    public Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1426770n7g
    public InterfaceC406220FpZ LJJJIL(JSBridgeManager jsBridgeManager, String url) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(url, "url");
        return new InterfaceC406220FpZ() { // from class: X.0FpY
            @Override // X.InterfaceC406220FpZ
            public final void LIZIZ(String url2, JSONArray jSONArray, Function1<? super String, Unit> stateSubscriber) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(stateSubscriber, "stateSubscriber");
            }

            @Override // X.InterfaceC406220FpZ
            public final void release() {
            }

            @Override // X.InterfaceC406220FpZ
            public final Map<String, Object> LIZ() {
                return MapsKt__MapsKt.emptyMap();
            }
        };
    }

    @Override // X.InterfaceC1426770n7g
    public Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1426770n7g
    public Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        return MapsKt__MapsKt.emptyMap();
    }
}
