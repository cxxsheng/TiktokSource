package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;

/* renamed from: X.15DQ, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15DQ implements IPushPermissionUIGuideLoadListener<DialogFragment> {
    public final /* synthetic */ C15DR LIZ;

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
    public final void onLoadFailed(FailedType failedType) {
    }

    public C15DQ(C15DR c15dr) {
        this.LIZ = c15dr;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
    public final void onLoadSucceed(DialogFragment dialogFragment) {
        DialogFragment dialogFragment2 = dialogFragment;
        Context context = this.LIZ.LIZ;
        if (context != null && (context instanceof FragmentActivity)) {
            dialogFragment2.showNow(((FragmentActivity) context).getSupportFragmentManager(), "PushPermissionModelViewDialog");
        }
    }
}
