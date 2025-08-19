package X;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1535950pxm implements InterfaceC1535520px5 {
    public IContainer a;
    public DialogFragment b;

    @Override // X.InterfaceC1535520px5
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1535520px5
    public final void LJI(Fragment fragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // X.InterfaceC1535520px5
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.InterfaceC1535520px5
    public void onRelease() {
        this.a = null;
        this.b = null;
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZJ() {
        final IContainer iContainer = this.a;
        if (iContainer != null) {
            iContainer.sendEvent(new IEvent(iContainer) { // from class: X.0pxo
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "bulletOnBackPressAction";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("containerID", iContainer.getContainerId());
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.InterfaceC1535520px5
    public final void LIZIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.InterfaceC1535520px5
    public final List<Object> LJIIIIZZ(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return null;
    }

    @Override // X.InterfaceC1535520px5
    public final void LJFF(DialogFragment dialogFragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.b = dialogFragment;
    }

    @Override // X.InterfaceC1535520px5
    public final AbstractC1539970q4G LJII(View rootView, AnnieXLitePageContainer iContainer) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(iContainer, "iContainer");
        return new AbstractC1539970q4G() { // from class: X.0pxl
            @Override // X.AbstractC1535330pwm
            public final View LIZIZ() {
                IContainer iContainer2 = this.LIZ.a;
                if (iContainer2 != null) {
                    return C1533460ptl.LIZ(iContainer2);
                }
                return null;
            }

            @Override // X.AbstractC1535330pwm
            public final View LIZJ() {
                IContainer iContainer2 = this.LIZ.a;
                if (iContainer2 != null) {
                    return C1533460ptl.LIZIZ(iContainer2);
                }
                return null;
            }

            @Override // X.AbstractC1535330pwm
            public final void LIZ() {
                FragmentActivity activity;
                DialogFragment dialogFragment;
                Dialog dialog;
                DialogFragment dialogFragment2 = this.LIZ.b;
                if (dialogFragment2 != null && (activity = dialogFragment2.getActivity()) != null) {
                    C1535950pxm c1535950pxm = this.LIZ;
                    if (!activity.isDestroyed() && (dialogFragment = c1535950pxm.b) != null && (dialog = dialogFragment.getDialog()) != null) {
                        if (dialog.isShowing()) {
                            DialogFragment dialogFragment3 = c1535950pxm.b;
                            if (dialogFragment3 != null) {
                                dialogFragment3.dismiss();
                                return;
                            }
                            return;
                        }
                        DialogFragment dialogFragment4 = c1535950pxm.b;
                        if (dialogFragment4 == null) {
                            return;
                        }
                        dialogFragment4.dismissAllowingStateLoss();
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1535520px5
    public void LIZLLL(View rootView, IContainer iContainer, C1528280plP annieXContext) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(iContainer, "iContainer");
        Intrinsics.checkNotNullParameter(annieXContext, "annieXContext");
        this.a = iContainer;
    }
}
