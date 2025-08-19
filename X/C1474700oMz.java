package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474700oMz implements InterfaceC1477370oRI {
    public final /* synthetic */ C1474560oMl LIZ;

    public C1474700oMz(C1474560oMl c1474560oMl) {
        this.LIZ = c1474560oMl;
    }

    @Override // X.InterfaceC1477370oRI
    public final void LIZ(C1474710oN0 c1474710oN0) throws JSONException {
        boolean zBooleanValue;
        boolean z;
        int i;
        int iLIZJ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1474710oN0 c1474710oN02 = c1474710oN0;
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), c1474710oN02);
        if (json == null) {
            json = "";
        }
        if (c1474710oN02 == null) {
            c1474710oN02 = new C1474710oN0("0", 0L, 0L, 0L, 0L, new C391201Xf(0, "", "", CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1929207aJLIZ.v.LIZ(c1929207aJLIZ, C1929207aJ.x[5])) != null) {
            zBooleanValue = ((Boolean) interfaceC1162304Zu.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZ.getClass();
        if (!Intrinsics.areEqual(c1474710oN02.LIZIZ(), "0") && c1474710oN02.LIZ() == 0 && c1474710oN02.LIZJ() - c1474710oN02.LJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && !zBooleanValue) {
            ((InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class)).H(this.LIZ.b.getPluginInfo().LIZIZ);
            i = 1;
        } else {
            i = 2;
        }
        C1474560oMl c1474560oMl = this.LIZ;
        JSONObject jSONObject = new JSONObject(json);
        C1474560oMl c1474560oMl2 = this.LIZ;
        try {
            c1474560oMl2.getClass();
            if (i == 2) {
                iLIZJ = 0;
            } else {
                iLIZJ = (int) (c1474710oN02.LIZJ() - c1474710oN02.LJ());
            }
            jSONObject.put("left_time", iLIZJ);
            jSONObject.put("total_time", c1474710oN02.LIZJ() - c1474710oN02.LIZLLL());
            jSONObject.put("type", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.GetCounterRankMethod$call$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
            String str = c1474560oMl2.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetCounterRankMethod e = ");
            sb.append(e.getMessage());
            C1465310o7q.LJ(str, StringBuilderCache.release(sb));
        }
        c1474560oMl.LJIIZILJ(jSONObject);
    }

    @Override // X.InterfaceC1477370oRI
    public final void onFailed(int i, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ.LJIIL(i, null, errorMsg);
    }
}
