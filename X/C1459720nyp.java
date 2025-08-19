package X;

import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS97S1300000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459720nyp implements InterfaceC1460000nzH {
    public final InteractToolsBaseContext LIZ;

    public C1459720nyp(InteractToolsBaseContext interactToolsContext) {
        Intrinsics.checkNotNullParameter(interactToolsContext, "interactToolsContext");
        this.LIZ = interactToolsContext;
    }

    @Override // X.InterfaceC1460000nzH
    public final C1459990nzG executeSync(JSONObject jSONObject) {
        return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
    }

    @Override // X.InterfaceC1460000nzH
    public final void LIZ(JSONObject jSONObject, C1HIP c1hip) {
        String strOptString;
        if (jSONObject == null || (strOptString = jSONObject.optString(Constants.APP_ID)) == null) {
            strOptString = "";
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS97S1300000_30(jSONObject, this, c1hip, strOptString, 0));
    }
}
