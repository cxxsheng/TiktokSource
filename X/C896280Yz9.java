package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896280Yz9 {
    public static BulletContainerView LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
            final C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.0YzA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1541590q6s.LJFF((LifecycleOwner) context);
                }
            });
            bulletContainerView.setActivityWrapper(c1541590q6s);
        }
        return bulletContainerView;
    }
}
