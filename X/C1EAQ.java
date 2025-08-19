package X;

import android.app.ActivityOptions;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;

/* renamed from: X.1EAQ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EAQ extends ActivityOptionsCompat {
    public final ActivityOptions LIZ;

    @Override // androidx.core.app.ActivityOptionsCompat
    public final Bundle toBundle() {
        return this.LIZ.toBundle();
    }

    public C1EAQ(ActivityOptions activityOptions) {
        this.LIZ = activityOptions;
    }
}
