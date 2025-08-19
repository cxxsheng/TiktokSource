package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03c2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C920703c2 {
    public static final FragmentActivity LIZ(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Context context = qContext.context();
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            return (FragmentActivity) currentActivity;
        }
        return null;
    }
}
