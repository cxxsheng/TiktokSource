package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: X.0LPN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPN {
    public static void LIZ(Activity activity, Fragment fragment) {
        Intent intent;
        String stringExtra;
        if (activity == null || fragment == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("trigger_by")) == null) {
            return;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putString("trigger_by", stringExtra);
    }
}
