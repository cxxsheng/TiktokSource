package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes43.dex */
public interface AccessibilityViewCommand {
    boolean perform(View view, CommandArguments commandArguments);

    public static abstract class CommandArguments {
        public Bundle mBundle;

        public void setBundle(Bundle bundle) {
            this.mBundle = bundle;
        }
    }
}
