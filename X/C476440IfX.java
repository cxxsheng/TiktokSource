package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsLiveRoomInfoRequester;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476440IfX extends AbsLiveRoomInfoRequester {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsLiveRoomInfoRequester
    public final <T> T parseData(JSONObject jSONObject) {
        if (jSONObject == 0) {
            return null;
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C476440IfX(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
