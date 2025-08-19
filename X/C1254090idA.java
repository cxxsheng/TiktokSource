package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* renamed from: X.0idA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254090idA extends C1253270ibq {
    public static final C1254090idA b = new C1254090idA();
    public static final List<C1254150idG> a = new ArrayList();

    public static void LJIIZILJ(C1254150idG c1254150idG) {
        List<C1254150idG> list = a;
        synchronized (list) {
            ((ArrayList) list).add(c1254150idG);
        }
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Application application = C1254020id3.LIZ;
        C1254630ie2 c1254630ie2 = C1254020id3.LJI;
        synchronized (c1254630ie2) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) c1254630ie2, (Function1) new ALambdaS911S0100000_27(activity, 81));
            CollectionsKt__MutableCollectionsKt.removeAll((List) C1254020id3.LJII, (Function1) new ALambdaS911S0100000_27(activity, 82));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        super.onActivityPreCreated(activity, bundle);
        List<C1254150idG> list = a;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1254150idG c1254150idG = (C1254150idG) it.next();
                c1254150idG.getClass();
                c1254150idG.LIZJ = activity.hashCode();
                if (c1254150idG.LJI > 0) {
                    TransmitHandler transmitHandler = C305600Brf.LIZ;
                    QmiHandler.removeCallbacks2(C305600Brf.LIZ, c1254150idG.LIZLLL);
                }
            }
        }
    }
}
