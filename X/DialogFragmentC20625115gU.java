package X;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* renamed from: X.15gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class DialogFragmentC20625115gU extends DialogFragment {
    public InterfaceC697402h7 a;
    public boolean b;

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onDetach() {
        boolean zPush = SceneContextTracker.push(this, "onDetach", "fragment");
        super.onDetach();
        this.a = null;
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onSaveInstanceState", "fragment");
        this.b = true;
        super.onSaveInstanceState(bundle);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onAttach(Context context) {
        boolean zPush = SceneContextTracker.push(this, "onAttach", "fragment");
        super.onAttach(context);
        if (getParentFragment() != null && (getParentFragment() instanceof InterfaceC697402h7)) {
            this.a = (InterfaceC697402h7) getParentFragment();
        } else if (context instanceof InterfaceC697402h7) {
            this.a = (InterfaceC697402h7) context;
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder;
        setCancelable(false);
        C20625215gV c20625215gV = new C20625215gV(getArguments());
        DialogInterfaceOnClickListenerC20624815gR dialogInterfaceOnClickListenerC20624815gR = new DialogInterfaceOnClickListenerC20624815gR(this, c20625215gV, this.a);
        Activity activity = getActivity();
        if (c20625215gV.LIZJ > 0) {
            builder = new AlertDialog.Builder(activity, c20625215gV.LIZJ);
        } else {
            builder = new AlertDialog.Builder(activity);
        }
        return builder.setCancelable(false).setPositiveButton(c20625215gV.LIZ, dialogInterfaceOnClickListenerC20624815gR).setNegativeButton(c20625215gV.LIZIZ, dialogInterfaceOnClickListenerC20624815gR).setMessage(c20625215gV.LJ).create();
    }
}
