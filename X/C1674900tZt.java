package X;

import android.content.Context;
import android.view.View;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674900tZt implements InterfaceC1674920tZv {
    public final InterfaceC1674890tZs LIZ;

    @Override // X.InterfaceC1674920tZv
    public final C1674910tZu LIZ() {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
        if (interfaceC1674890tZs != null) {
            interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ();
        } else {
            interfaceC1674860tZpLIZ = null;
        }
        return new C1674910tZu(interfaceC1674860tZpLIZ);
    }

    public C1674900tZt(InterfaceC1674890tZs interfaceC1674890tZs) {
        this.LIZ = interfaceC1674890tZs;
    }

    public final View LIZJ(Context context) {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
        if (interfaceC1674890tZs == null || (view = interfaceC1674890tZs.getView(context)) == null) {
            return new View(context);
        }
        return view;
    }

    @Override // X.InterfaceC1674920tZv
    public final boolean LIZIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.get("videoDataType"), (Object) 0)) {
            Object obj = params.get("associatedFeedId");
            if (obj == null) {
                obj = "";
            }
            C1674880tZr c1674880tZr = InterfaceC1674890tZs.LIZ;
            String vid = obj.toString();
            c1674880tZr.getClass();
            Intrinsics.checkNotNullParameter(vid, "vid");
            Pair<Boolean, Object> pair = C1674880tZr.LIZIZ.get(vid);
            if (pair == null) {
                return false;
            }
            InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
            if (interfaceC1674890tZs != null) {
                interfaceC1674890tZs.bind(pair.getSecond());
            }
            InterfaceC1674890tZs interfaceC1674890tZs2 = this.LIZ;
            if (interfaceC1674890tZs2 != null) {
                interfaceC1674890tZs2.LIZIZ(pair.getFirst().booleanValue());
                return true;
            }
            return true;
        }
        Object obj2 = params.get("videoModel");
        InterfaceC1674890tZs interfaceC1674890tZs3 = this.LIZ;
        if (interfaceC1674890tZs3 != null) {
            interfaceC1674890tZs3.bind(obj2);
            return true;
        }
        return true;
    }
}
