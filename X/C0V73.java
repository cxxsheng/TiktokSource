package X;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V73, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0V73 {
    public final BaseAccountFlowFragment LIZ;

    public abstract boolean LIZ();

    public C0V73(BaseAccountFlowFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public static Dialog LIZJ(DmtDialog.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
        Intrinsics.checkNotNullExpressionValue(dialogShowDefaultDialog, "showDefaultDialog(...)");
        return dialogShowDefaultDialog;
    }

    public final void LIZLLL(int i) {
        Context context = this.LIZ.getContext();
        if (context != null) {
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LJ(string, null);
        }
    }

    public final void LJ(String message, Integer num) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.length() > 0) {
            if (num != null) {
                this.LIZ.UV(num.intValue(), message);
            } else {
                this.LIZ.showErrorToast(message);
            }
        }
    }

    public boolean LIZIZ(int i, String errorMsg, Scene scene, Step step, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return baseAccountFlowFragment.onInterceptError(i, errorMsg, scene, step, jSONObject2);
    }
}
