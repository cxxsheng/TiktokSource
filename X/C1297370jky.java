package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297370jky {
    @JvmStatic
    public static C1311400k7b LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            return (C1311400k7b) ViewModelProviders.of((FragmentActivity) currentActivity).get("SendGoldAnimViewModel", C1311400k7b.class);
        }
        return null;
    }
}
