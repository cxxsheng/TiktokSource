package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitorAB;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189670gxG extends LayoutInflater {
    public final LayoutInflater LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1189670gxG(LayoutInflater origin) {
        super(origin, origin.getContext());
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // android.view.LayoutInflater
    public final void setFactory(LayoutInflater.Factory factory) {
        super.setFactory(factory);
        LayoutInflater layoutInflater = this.LIZ;
        if (layoutInflater != null) {
            layoutInflater.setFactory(factory);
        }
    }

    @Override // android.view.LayoutInflater
    public final void setFactory2(LayoutInflater.Factory2 factory2) {
        super.setFactory2(factory2);
        LayoutInflater layoutInflater = this.LIZ;
        if (layoutInflater != null) {
            layoutInflater.setFactory2(factory2);
        }
    }

    @Override // android.view.LayoutInflater
    public final void setFilter(LayoutInflater.Filter filter) {
        super.setFilter(filter);
        LayoutInflater layoutInflater = this.LIZ;
        if (layoutInflater != null) {
            layoutInflater.setFilter(filter);
        }
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        LayoutInflater layoutInflaterCloneInContext = this.LIZ.cloneInContext(newContext);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return new C1189670gxG(layoutInflaterCloneInContext);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        if (C870190XyA.LIZIZ && C870190XyA.LJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, i, viewGroup, z);
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread()) && viewGroup != null) {
                try {
                    Resources resources = viewGroup.getResources();
                    if (resources != null) {
                        final String name = resources.getResourceEntryName(i);
                        Intrinsics.checkNotNull(name);
                        Intrinsics.checkNotNullParameter(name, "name");
                        if (SearchInflaterMonitorAB.LIZ() && C870190XyA.LJ) {
                            final JSONObject jSONObject = new JSONObject();
                            final String str = C870190XyA.LIZJ;
                            final String str2 = C870190XyA.LIZLLL;
                            Task.callInBackground(new Callable() { // from class: X.02JG
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    JSONObject jSONObjectPut;
                                    try {
                                        try {
                                            jSONObject.put("res_id", name);
                                            jSONObject.put("card_type", str);
                                            jSONObject.put("cost", jCurrentTimeMillis2);
                                            jSONObjectPut = jSONObject.put("other_info", str2);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.SearchInflaterMonitor$reportMainThreadInflate$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            jSONObjectPut = jSONObject.put(PushMessageHelper.ERROR_MESSAGE, e.getMessage());
                                        }
                                        return jSONObjectPut;
                                    } finally {
                                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_main_thread_inflate", jSONObject, "com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitor", "com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitor$reportMainThreadInflate$1", "call", "()Lorg/json/JSONObject;", "0");
                                    }
                                }
                            });
                        }
                    }
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.SearchHookLayoutInflater", "inf", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                }
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
