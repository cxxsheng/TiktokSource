package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ywp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894840Ywp {
    public static BulletContainerView LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
            final C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.0Ywq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c1541590q6s.LJFF((LifecycleOwner) context);
                    } catch (NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.del.BulletWrapperView$Companion$createBulletContainerView$1$1$1", "ru", "java/lang/NullPointerException", ProfileManager.VERSION);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C881030YaY c881030YaY = C881030YaY.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BulletWrapperView ");
                        sb.append(e);
                        sb.append(" current State: ");
                        sb.append(((LifecycleOwner) context).getLifecycle().getCurrentState());
                        c881030YaY.report("BulletWrapperView", linkedHashMap, new Exception(StringBuilderCache.release(sb)));
                    }
                }
            });
            bulletContainerView.setActivityWrapper(c1541590q6s);
        }
        return bulletContainerView;
    }
}
