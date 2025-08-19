package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.richcontent.ResourceInfo;
import com.bytedance.live.richcontent.engine.SpanRendClient;
import com.bytedance.live.richcontent.utils.MainThreadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595760rWF extends AbstractRunnableC1595880rWR implements InterfaceC1577670r34 {
    public CallbackRunnable _d_p;
    public final SpanRendClient b;
    public final C1595670rW6 c;
    public final C1592990rRm d;
    public final InterfaceC1595970rWa e;

    public final void LIZIZ() {
        MainThreadUtils.LIZ(new Runnable() { // from class: X.0rWE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1595760rWF c1595760rWF = this.a;
                C1595670rW6 c1595670rW6 = c1595760rWF.c;
                C1592990rRm rendItem = c1595760rWF.d;
                c1595670rW6.getClass();
                Intrinsics.checkNotNullParameter(rendItem, "rendItem");
                c1595670rW6.LIZ.supportDebugInfo();
                C1595760rWF c1595760rWF2 = this.a;
                InterfaceC1595970rWa interfaceC1595970rWa = c1595760rWF2.e;
                if (interfaceC1595970rWa != null) {
                    interfaceC1595970rWa.LIZLLL(c1595760rWF2.d.LIZJ());
                }
            }
        });
    }

    public final void LIZJ() {
        MainThreadUtils.LIZ(new Runnable() { // from class: X.0rWQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1595760rWF c1595760rWF = this.a;
                InterfaceC1595970rWa interfaceC1595970rWa = c1595760rWF.e;
                if (interfaceC1595970rWa != null) {
                    interfaceC1595970rWa.LIZIZ(c1595760rWF.d.LIZJ());
                }
            }
        });
    }

    @Override // X.AbstractRunnableC1595880rWR
    public final void LIZ() {
        C1595670rW6 c1595670rW6 = this.c;
        C1592990rRm rendItem = this.d;
        c1595670rW6.getClass();
        Intrinsics.checkNotNullParameter(rendItem, "rendItem");
        c1595670rW6.LIZ.supportDebugInfo();
        List<ResourceInfo> listLIZLLL = this.d.LIZLLL();
        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
            if (this.a.get() == 1) {
                LIZJ();
            }
            for (ResourceInfo resourceInfo : listLIZLLL) {
                if (this.a.get() == 1) {
                    C1595810rWK c1595810rWK = new C1595810rWK(resourceInfo, this);
                    C1595690rW8 c1595690rW8 = this.b.LJFF;
                    C039O resource = resourceInfo.LIZ;
                    InterfaceC1589480rM7 content = resourceInfo.LIZIZ;
                    C1594230rTm config = this.d.LIZIZ;
                    c1595690rW8.getClass();
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    Intrinsics.checkNotNullParameter(content, "content");
                    Intrinsics.checkNotNullParameter(config, "config");
                    c1595690rW8.LIZIZ.LIZJ(resource);
                    InterfaceC1595940rWX interfaceC1595940rWXLIZ = c1595690rW8.LIZ(resource);
                    if (interfaceC1595940rWXLIZ == null) {
                        c1595810rWK.LIZIZ(null, null);
                    } else if (!(interfaceC1595940rWXLIZ instanceof InterfaceC1595860rWP)) {
                        c1595810rWK.LIZIZ(null, null);
                    } else {
                        try {
                            ((InterfaceC1595860rWP) interfaceC1595940rWXLIZ).LIZIZ(config, resource, content, new C1595820rWL(c1595690rW8, resource, c1595810rWK));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.l.ric4.res2.res36", "loas", "java/lang/Exception", ProfileManager.VERSION);
                            c1595690rW8.LIZIZ.LIZIZ(resource, e.getMessage(), e);
                            c1595810rWK.LIZIZ(null, null);
                        }
                    }
                } else {
                    return;
                }
            }
            return;
        }
        if (this.a.compareAndSet(1, 3)) {
            LIZIZ();
        }
    }

    public C1595760rWF(SpanRendClient client, C1595670rW6 monitor, C1592990rRm rendItem, InterfaceC1595970rWa interfaceC1595970rWa) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(rendItem, "rendItem");
        this.b = client;
        this.c = monitor;
        this.d = rendItem;
        this.e = interfaceC1595970rWa;
        monitor.getClass();
        monitor.LIZ.supportDebugInfo();
    }
}
