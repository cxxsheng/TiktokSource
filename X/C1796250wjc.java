package X;

import android.content.Context;
import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796250wjc extends AbstractC1796280wjf {
    public boolean LIZJ;

    public final String LJIIJ() {
        String strOptString = this.LIZIZ.optString("interactiveMode", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(INTERACTIVE_MODE, \"\")");
        return strOptString;
    }

    public final InteractButton.TYPE LJIIJJI() {
        try {
            String strOptString = this.LIZIZ.optString("usage", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(USAGE, \"\")");
            String upperCase = strOptString.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return InteractButton.TYPE.valueOf(upperCase);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.but.int55", "gusa", "java/lang/Exception", ProfileManager.VERSION);
            return InteractButton.TYPE.UNKNOWN;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1796250wjc(Context context, JSONObject jsonObject) {
        super(context, jsonObject);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LIZJ = true;
    }
}
