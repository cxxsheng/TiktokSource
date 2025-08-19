package X;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ComponentCallbacksC215290197d implements ComponentCallbacks {
    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Application application;
        boolean z;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (application = iHostContextDepend.getApplication()) != null) {
            int iDip2Px = (int) UIUtils.dip2Px(application, newConfig.screenWidthDp);
            if (C215289197c.LIZIZ != iDip2Px) {
                C215289197c.LIZIZ = iDip2Px;
                z = true;
            } else {
                z = false;
            }
            int iDip2Px2 = (int) UIUtils.dip2Px(application, newConfig.screenHeightDp);
            if (C215289197c.LIZJ != iDip2Px2) {
                C215289197c.LIZJ = iDip2Px2;
            } else if (!z) {
                return;
            }
            ArrayList<InterfaceC215292197f> arrayList = C215289197c.LIZ;
            synchronized (arrayList) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(arrayList);
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC215292197f) it.next()).onChanged();
            }
        }
    }
}
