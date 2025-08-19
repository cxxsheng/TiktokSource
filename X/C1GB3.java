package X;

import android.view.View;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1GB3, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GB3 {
    public static final C1GCQ LIZ = new InterfaceC524901uO() { // from class: X.1GCQ
        @Override // X.InterfaceC524901uO
        public final void LIZ(View view, String str, JsonElement jsonElement, final C524201uH c524201uH, C524801uN c524801uN) {
            Object tag = view.getTag(R.id.zxl);
            if (tag instanceof C2332391GBm) {
                ((C2332391GBm) tag).LJJI.LIZIZ(new InterfaceC1508420pFN<JsonObject>() { // from class: X.1GDL
                    @Override // X.InterfaceC1508420pFN
                    public final void accept(JsonObject jsonObject) {
                        InterfaceC1508420pFN interfaceC1508420pFN = c524201uH;
                        if (interfaceC1508420pFN != null) {
                            interfaceC1508420pFN.accept(jsonObject);
                        }
                    }
                }, c524801uN, jsonElement, str);
                return;
            }
            new C1GCT(PiaMethod.Scope.All, null, new C1GC9()).LIZIZ(new InterfaceC1508420pFN<JsonObject>() { // from class: X.1GDM
                @Override // X.InterfaceC1508420pFN
                public final void accept(JsonObject jsonObject) {
                    InterfaceC1508420pFN interfaceC1508420pFN = c524201uH;
                    if (interfaceC1508420pFN != null) {
                        interfaceC1508420pFN.accept(jsonObject);
                    }
                }
            }, c524801uN, jsonElement, str);
        }
    };
}
