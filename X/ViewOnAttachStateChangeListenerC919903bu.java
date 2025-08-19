package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.seclink.impl.BizInfoManager;
import com.bytedance.ies.seclink.impl.SecLinkManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class ViewOnAttachStateChangeListenerC919903bu implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ISecLinkStrategy a;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public ViewOnAttachStateChangeListenerC919903bu(ISecLinkStrategy iSecLinkStrategy) {
        this.a = iSecLinkStrategy;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.removeOnAttachStateChangeListener(this);
        ((ConcurrentHashMap) SecLinkManager.LIZ).remove(v);
        int iIdentityHashCode = System.identityHashCode(v);
        try {
            BizInfoManager.LIZ.remove(Integer.valueOf(iIdentityHashCode));
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Integer> entry : BizInfoManager.LIZIZ.entrySet()) {
                if (entry.getValue().intValue() == iIdentityHashCode) {
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BizInfoManager.LIZIZ.remove(it.next());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec1.im.biz6", "remca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ISecLinkStrategy iSecLinkStrategy = this.a;
        if (iSecLinkStrategy != null) {
            iSecLinkStrategy.LIZ(null);
        }
    }
}
