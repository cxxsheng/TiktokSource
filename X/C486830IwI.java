package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486830IwI {
    public static final C486830IwI LIZ = new C486830IwI();
    public static final CopyOnWriteArraySet<InterfaceC486840IwJ> LIZIZ = new CopyOnWriteArraySet<>();

    public final synchronized void LIZ(Activity activity, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<InterfaceC486840IwJ> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(activity, appContext);
        }
    }

    public final synchronized void LIZIZ(Activity activity, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<InterfaceC486840IwJ> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(activity, appContext);
        }
    }
}
