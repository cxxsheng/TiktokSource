package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y07, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Y07 {
    public ParamsBundle LIZ;
    public final Set<C0Y0A> LIZIZ;

    public C0Y07(Class<?> activityClazz) {
        Intrinsics.checkNotNullParameter(activityClazz, "activityClazz");
        this.LIZIZ = new LinkedHashSet();
    }

    public final void LIZ(Activity destActivity) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(destActivity, "destActivity");
        if (this.LIZ == null) {
            this.LIZ = new ParamsBundle();
        }
        for (C0Y0A c0y0a : this.LIZIZ) {
            if (c0y0a.LIZ(destActivity)) {
                c0y0a.LIZJ(this.LIZ, destActivity);
            }
        }
        if ((destActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) destActivity) != null) {
            ((C0Y09) ViewModelProviders.of(fragmentActivity).get(C0Y09.class)).a = this.LIZ;
            this.LIZ = null;
        }
    }

    public final void LIZIZ(Serializable serializable, Activity activity) {
        if (activity instanceof FragmentActivity) {
            C0Y09 c0y09 = (C0Y09) ViewModelProviders.of((FragmentActivity) activity).get(C0Y09.class);
            ParamsBundle paramsBundle = c0y09.a;
            if (paramsBundle == null) {
                paramsBundle = new ParamsBundle();
            }
            c0y09.a = paramsBundle;
            paramsBundle.put("channel_log_handler", (String) serializable);
            return;
        }
        ParamsBundle paramsBundle2 = this.LIZ;
        if (paramsBundle2 == null) {
            paramsBundle2 = new ParamsBundle();
        }
        this.LIZ = paramsBundle2;
        paramsBundle2.put("channel_log_handler", (String) serializable);
    }
}
