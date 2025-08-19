package X;

import com.bytedance.android.goldboxentrance.api.EntranceResult;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635700sYf {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(long j, String anchorId, String reqFrom) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("req_from", reqFrom);
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("anchor_id", anchorId);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("biz_extra", jsonObject.toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/task_center/entrance/", TypesJVMKt.getJavaType(Reflection.typeOf(EntranceResult.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }
}
