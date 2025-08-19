package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2235271CTy implements JsEventSubscriber {
    public final String a;
    public C1CU5 b;
    public C1CU6 c;
    public InterfaceC2235081CTf d;

    public C2235271CTy(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a = eventName;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            C2235281CTz c2235281CTz = (C2235281CTz) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), C2325508x8.LIZJ(params.toMap()), C2235281CTz.class);
            C1CU5 c1cu5 = this.b;
            if (c1cu5 != null) {
                Intrinsics.checkNotNull(c2235281CTz);
                c1cu5.LIZ(c2235281CTz);
            }
            C1CU6 c1cu6 = this.c;
            if (c1cu6 != null) {
                Intrinsics.checkNotNull(c2235281CTz);
                c1cu6.LIZ(c2235281CTz);
            }
            InterfaceC2235081CTf interfaceC2235081CTf = this.d;
            if (interfaceC2235081CTf != null) {
                interfaceC2235081CTf.LIZ();
            }
        }
    }
}
