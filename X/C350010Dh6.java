package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350010Dh6 {
    public final C350020Dh7 LIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Dh7] */
    public C350010Dh6(final Function1<? super C352930Dlo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = new IECJsEventSubscriber() { // from class: X.0Dh7
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Map map;
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("fields");
                JSONObject jSONObjectLJIIZILJ = C337620D5h.LJIIZILJ(params.optString("session_params"));
                String strOptString2 = jSONObjectLJIIZILJ.optString("session_id", "none");
                String strOptString3 = params.optString("type", "");
                String strOptString4 = jSONObjectLJIIZILJ.optString("node_id", "");
                Function1<C352930Dlo, Unit> function1 = callback;
                Intrinsics.checkNotNull(strOptString3);
                Map<String, Object> mapLJIL = C337620D5h.LJIL(strOptString);
                if (mapLJIL != null) {
                    map = MapsKt__MapsKt.toMap(mapLJIL);
                } else {
                    map = null;
                }
                function1.invoke(new C352930Dlo(strOptString2, strOptString4, strOptString3, map));
            }
        };
    }
}
