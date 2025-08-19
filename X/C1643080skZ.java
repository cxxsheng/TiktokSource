package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.revenue.platform.trace.api.MonitorRequestSerialImpl;
import com.bytedance.revenue.platform.api.core.JsonOrBytesJvm;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0skZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643080skZ implements InterfaceC21095917aE<InterfaceC1643070skY> {
    public static final /* synthetic */ C1643080skZ LIZ = new C1643080skZ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;
    public static final boolean LJI;

    @Override // X.InterfaceC21095917aE
    public final boolean LIZ() {
        return LJI;
    }

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk(MetaBox.TYPE, 0, new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.trace.api.IDynamicHostTraceService.TraceMeta"), new AObjectS39S0000000_32(29));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("category", 1, C260350A2c.LIZIZ("JsonOrBytes"), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("metric", 2, C260350A2c.LIZIZ("JsonOrBytes"), null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, C260350A2c.LIZIZ("JsonOrBytes"), null);
        LJ = c21247917yk4;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MonitorRequestSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.trace.api.MonitorRequest");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(MonitorRequestSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        LJI = true;
    }

    @Override // X.InterfaceC21095917aE
    public final boolean LIZIZ(KClass<?> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(InterfaceC1643070skY.class), type);
    }

    @Override // X.InterfaceC21095917aE
    public final JsonObject LIZJ(Object obj, C21095717aC context) {
        InterfaceC1643070skY obj2 = (InterfaceC1643070skY) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObject = new JsonObject();
        InterfaceC1643050skW meta = obj2.getMeta();
        if (meta != null) {
            jsonObject.add(MetaBox.TYPE, context.LIZIZ(meta));
        }
        JsonOrBytesJvm category = obj2.getCategory();
        if (category != null) {
            jsonObject.add("category", context.LIZIZ(category));
        }
        JsonOrBytesJvm metric = obj2.getMetric();
        if (metric != null) {
            jsonObject.add("metric", context.LIZIZ(metric));
        }
        JsonOrBytesJvm extra = obj2.getExtra();
        if (extra != null) {
            jsonObject.add(MiPushMessage.KEY_EXTRA, context.LIZIZ(extra));
        }
        return jsonObject;
    }

    @Override // X.InterfaceC21095917aE
    public final Object LIZLLL(KClass type, JsonObject jsonObject, C21095717aC context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1643070skY interfaceC1643070skY = (InterfaceC1643070skY) C21248617yr.LIZLLL(InterfaceC1643070skY.class);
        JsonElement jsonElement = jsonObject.get(MetaBox.TYPE);
        if (jsonElement != null) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
            interfaceC1643070skY.setMeta((InterfaceC1643050skW) context.LIZ(asJsonObject, Reflection.getOrCreateKotlinClass(InterfaceC1643050skW.class)));
        }
        JsonElement jsonElement2 = jsonObject.get("category");
        if (jsonElement2 != null) {
            interfaceC1643070skY.setCategory(new JsonOrBytesJvm(jsonElement2));
        }
        JsonElement jsonElement3 = jsonObject.get("metric");
        if (jsonElement3 != null) {
            interfaceC1643070skY.setMetric(new JsonOrBytesJvm(jsonElement3));
        }
        JsonElement jsonElement4 = jsonObject.get(MiPushMessage.KEY_EXTRA);
        if (jsonElement4 != null) {
            interfaceC1643070skY.setExtra(new JsonOrBytesJvm(jsonElement4));
        }
        return interfaceC1643070skY;
    }

    @Override // X.InterfaceC21095917aE
    public final void LJ(C1643250skq c1643250skq, Object obj, C21095717aC context) {
        InterfaceC1643070skY obj2 = (InterfaceC1643070skY) obj;
        Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
        Intrinsics.checkNotNullParameter(obj2, "obj");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1643050skW meta = obj2.getMeta();
        if (meta != null) {
            C1643250skq c1643250skq2 = new C1643250skq(c1643250skq.LIZ);
            context.LIZJ(c1643250skq2, meta);
            C21251717zM c21251717zMLIZ = c1643250skq2.LIZ(1);
            if (!c1643250skq.LIZ || c21251717zMLIZ.LIZLLL()) {
                ((ArrayList) c1643250skq.LIZIZ).add(c21251717zMLIZ);
            }
        }
        JsonOrBytesJvm category = obj2.getCategory();
        if (category != null && category.LIZ()) {
            String string = category.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c1643250skq.LIZLLL(2, string);
        }
        JsonOrBytesJvm metric = obj2.getMetric();
        if (metric != null && metric.LIZ()) {
            String string2 = metric.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            c1643250skq.LIZLLL(3, string2);
        }
        JsonOrBytesJvm extra = obj2.getExtra();
        if (extra != null && extra.LIZ()) {
            String string3 = extra.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            c1643250skq.LIZLLL(4, string3);
        }
    }
}
