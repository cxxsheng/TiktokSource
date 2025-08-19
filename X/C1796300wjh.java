package X;

import android.content.Context;
import com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796300wjh extends AbstractC1796280wjf {
    public boolean LIZJ;

    @Override // X.AbstractC1796280wjf
    public final int LIZJ() {
        return 0;
    }

    @Override // X.AbstractC1796280wjf
    public final int LIZLLL() {
        return 0;
    }

    public final LiveInteractButton.TYPE LJIIJ() {
        try {
            String strOptString = this.LIZIZ.optString("type", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(TYPE, \"\")");
            String upperCase = strOptString.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return LiveInteractButton.TYPE.valueOf(upperCase);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.but.liv323", "gty", "java/lang/Exception", ProfileManager.VERSION);
            return LiveInteractButton.TYPE.UNKNOWN;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1796300wjh(Context context, JSONObject jsonObject) {
        super(context, jsonObject);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LIZJ = true;
    }
}
