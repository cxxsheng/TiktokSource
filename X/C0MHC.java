package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHC, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MHC {
    public final WeakReference<FragmentActivity> LIZ;

    public final FragmentActivity LIZ() {
        Context validTopActivity = (FragmentActivity) this.LIZ.get();
        if (validTopActivity == null) {
            validTopActivity = ActivityStack.getValidTopActivity();
        }
        if (validTopActivity instanceof FragmentActivity) {
            return (FragmentActivity) validTopActivity;
        }
        return null;
    }

    public C0MHC(WeakReference<FragmentActivity> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        this.LIZ = contextRef;
    }
}
