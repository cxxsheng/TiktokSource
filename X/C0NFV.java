package X;

import com.lynx.tasm.LynxView;
import com.lynx.tasm.PlatformCallBack;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFV implements InterfaceC588280MvX {
    public final LynxView LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC588280MvX
    public final void release() {
        this.LIZ.destroy();
    }

    public C0NFV(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        this.LIZ = lynxView;
        this.LIZIZ = "data";
    }

    @Override // X.InterfaceC588280MvX
    public final void LIZIZ(int i) {
        this.LIZ.setSessionStorageItem("ec.wb.global.openSchemaState", LJFF(Integer.valueOf(i)));
    }

    @Override // X.InterfaceC588280MvX
    public final void LIZLLL(boolean z) {
        this.LIZ.setSessionStorageItem("ec.wb.global.isVisible", LJFF(Boolean.valueOf(z)));
    }

    @Override // X.InterfaceC588280MvX
    public final void LIZJ(Map value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setSessionStorageItem("ec.wb.global.recommendInfo", LJFF(value));
    }

    public final TemplateData LJFF(Object obj) {
        TemplateData templateDataFromMap = TemplateData.fromMap(MapsKt__MapsJVMKt.mapOf(new Pair(this.LIZIZ, obj)));
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
        return templateDataFromMap;
    }

    @Override // X.InterfaceC588280MvX
    public final void LIZ(double d, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.unsubscribeSessionStorage(key, d);
    }

    @Override // X.InterfaceC588280MvX
    public final double LJ(String key, final Function1<Object, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return this.LIZ.subscribeSessionStorage(key, new PlatformCallBack() { // from class: X.0NFW
            @Override // com.lynx.tasm.PlatformCallBack
            public final void onSuccess(Object obj) {
                Map map;
                Object obj2;
                if ((obj instanceof Map) && (map = (Map) obj) != null && (obj2 = map.get(this.LIZ.LIZIZ)) != null) {
                    subscriber.invoke(obj2);
                }
            }
        });
    }
}
