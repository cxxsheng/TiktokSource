package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.account.experiment.PromptUseDuxToastSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VOU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VOU implements C0VOT {
    public final void LIZ(int i, Context context, String errorMsg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (C0VLN.LIZ.contains(Integer.valueOf(i))) {
            C0VLN.LIZ(context, errorMsg);
        } else if (((Boolean) PromptUseDuxToastSettings.LIZ.getValue()).booleanValue()) {
            DuxToastV2.INSTANCE.LJIIIIZZ(context, errorMsg);
        } else {
            DmtToast.makeNegativeToast(context, errorMsg).show();
        }
    }
}
