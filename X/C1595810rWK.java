package X;

import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.richcontent.ResourceInfo;
import com.bytedance.live.richcontent.utils.MainThreadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595810rWK implements InterfaceC1595920rWV {
    public final /* synthetic */ ResourceInfo LIZ;
    public final /* synthetic */ C1595760rWF LIZIZ;

    @Override // X.InterfaceC1595920rWV
    public final void LIZ(final Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (this.LIZIZ.a.get() == 1) {
            MainThreadUtils.LIZ(new Runnable() { // from class: X.0rWG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1595810rWK c1595810rWK = this.a;
                    C1595760rWF c1595760rWF = c1595810rWK.LIZIZ;
                    ResourceInfo resourceInfo = c1595810rWK.LIZ;
                    Drawable drawable2 = drawable;
                    c1595760rWF.d.getClass();
                    Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                    if (resourceInfo.LIZJ == ResourceInfo.State.READY) {
                        ResourceInfo.State state = ResourceInfo.State.SUCCESS;
                        Intrinsics.checkNotNullParameter(state, "<set-?>");
                        resourceInfo.LIZJ = state;
                        try {
                            InterfaceC1593020rRp interfaceC1593020rRpLIZ = c1595760rWF.b.LIZ(resourceInfo.LIZIZ);
                            if (interfaceC1593020rRpLIZ != null) {
                                interfaceC1593020rRpLIZ.LIZIZ(c1595760rWF.d, resourceInfo.LIZIZ, resourceInfo.LIZ, drawable2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.l.ric4.spa.ta.AsyncLoadResourceTask", "updateSpanWhenResourceSuccess", "java/lang/Exception", ProfileManager.VERSION);
                            c1595760rWF.c.LIZ(c1595760rWF.d, resourceInfo.LIZIZ, e.getMessage(), e);
                        }
                        C1595760rWF c1595760rWF2 = this.a.LIZIZ;
                        if (c1595760rWF2.d.LJ()) {
                            if (c1595760rWF2.a.compareAndSet(1, 3)) {
                                c1595760rWF2.LIZIZ();
                                return;
                            }
                            return;
                        } else {
                            if (c1595760rWF2.a.get() == 1) {
                                c1595760rWF2.LIZJ();
                                return;
                            }
                            return;
                        }
                    }
                    c1595760rWF.c.LJFF(resourceInfo, true);
                }
            });
        }
    }

    public C1595810rWK(ResourceInfo resourceInfo, C1595760rWF c1595760rWF) {
        this.LIZ = resourceInfo;
        this.LIZIZ = c1595760rWF;
    }

    @Override // X.InterfaceC1595920rWV
    public final void LIZIZ(String str, Throwable th) {
        if (this.LIZIZ.a.get() == 1) {
            MainThreadUtils.LIZ(new Runnable() { // from class: X.0rWH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1595810rWK c1595810rWK = this.a;
                    C1595760rWF c1595760rWF = c1595810rWK.LIZIZ;
                    ResourceInfo resourceInfo = c1595810rWK.LIZ;
                    c1595760rWF.d.getClass();
                    Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                    if (resourceInfo.LIZJ == ResourceInfo.State.READY) {
                        ResourceInfo.State state = ResourceInfo.State.FAILED;
                        Intrinsics.checkNotNullParameter(state, "<set-?>");
                        resourceInfo.LIZJ = state;
                        try {
                            InterfaceC1593020rRp interfaceC1593020rRpLIZ = c1595760rWF.b.LIZ(resourceInfo.LIZIZ);
                            if (interfaceC1593020rRpLIZ != null) {
                                interfaceC1593020rRpLIZ.LIZ(c1595760rWF.d, resourceInfo.LIZIZ, resourceInfo.LIZ);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.l.ric4.spa.ta.AsyncLoadResourceTask", "updateSpanWhenResourceFailed", "java/lang/Exception", ProfileManager.VERSION);
                            c1595760rWF.c.LIZ(c1595760rWF.d, resourceInfo.LIZIZ, "update resource span error", e);
                        }
                        C1595760rWF c1595760rWF2 = this.a.LIZIZ;
                        if (c1595760rWF2.d.LJ()) {
                            if (c1595760rWF2.a.compareAndSet(1, 3)) {
                                c1595760rWF2.LIZIZ();
                                return;
                            }
                            return;
                        } else {
                            if (c1595760rWF2.a.get() == 1) {
                                c1595760rWF2.LIZJ();
                                return;
                            }
                            return;
                        }
                    }
                    c1595760rWF.c.LJFF(resourceInfo, false);
                }
            });
        }
    }
}
