package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.popupmanager.ECMallPopupForceTrigger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19772012Hj {
    public C856600XcF LIZ;
    public boolean LIZIZ;
    public Object LIZJ;

    public final void LIZ(Object obj) {
        if (!C180900g0.LIZ()) {
            return;
        }
        if (!Intrinsics.areEqual(obj, this.LIZJ) && !Intrinsics.areEqual(obj, "global_force_dismiss")) {
            return;
        }
        C856600XcF c856600XcF = this.LIZ;
        if (c856600XcF != null) {
            c856600XcF.LIZIZ();
        }
        this.LIZ = null;
        this.LIZIZ = false;
    }

    public final void LIZIZ(Fragment fragment, Object obj) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!C180900g0.LIZ() || this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZJ = obj;
        Context context = fragment.getContext();
        if (context != null && (activity = fragment.getActivity()) != null) {
            PopViewManager.LJIILIIL(C112K.LIZ(C112J.LIZJ, context, activity), new ECMallPopupForceTrigger(this));
        }
    }
}
