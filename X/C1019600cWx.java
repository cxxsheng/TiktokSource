package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019600cWx {
    /* JADX WARN: Multi-variable type inference failed */
    public static BulletContainerView LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
            C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
            c1541590q6s.LJFF((LifecycleOwner) context);
            bulletContainerView.setActivityWrapper(c1541590q6s);
        }
        return bulletContainerView;
    }
}
