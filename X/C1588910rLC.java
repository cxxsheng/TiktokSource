package X;

import O.O;
import android.view.View;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588910rLC<T> implements InterfaceC1588860rL7<T> {
    public final InterfaceC1588860rL7<T> LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC1588860rL7
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1588860rL7
    public final void LIZIZ(T t2) {
        this.LIZ.LIZIZ(t2);
    }

    @Override // X.InterfaceC1588860rL7
    public final View.OnClickListener LIZJ(InterfaceC1589290rLo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LIZJ(listener);
    }

    public C1588910rLC(InterfaceC1588860rL7<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = delegate.getName();
    }

    @Override // X.InterfaceC1588860rL7
    public final void LIZLLL(T t2) {
        try {
            this.LIZ.LIZLLL(t2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ren5.saf10", "opre1pr", "java/lang/Exception", ProfileManager.VERSION);
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI(O.C("RenderTextProcessor onPreProcess failed, msg is ", LJ(t2), ", error is ", e.getMessage()));
            SafetyGuard.ensureNotReachHere(e, "TextMessageTracer_RendText");
            PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
            PublicScreenTraceMonitor.LJIIIIZZ("onPreProcess", LJ(t2), e);
        }
    }

    public static String LJ(Object obj) {
        AbstractC1587520rIx abstractC1587520rIx;
        C1588430rKQ c1588430rKQ = null;
        if ((obj instanceof AbstractC1587520rIx) && (abstractC1587520rIx = (AbstractC1587520rIx) obj) != null) {
            if (abstractC1587520rIx instanceof C1588430rKQ) {
                c1588430rKQ = (C1588430rKQ) abstractC1587520rIx;
            }
            if (c1588430rKQ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IPSMessageModel[");
                sb.append(c1588430rKQ.LJJIJIIJI.LJFF());
                sb.append(']');
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AbsTextMessage[");
            sb2.append(abstractC1587520rIx.LIZIZ.getMessageMethod());
            sb2.append('&');
            sb2.append(abstractC1587520rIx.LJIILLIIL());
            sb2.append(']');
            return StringBuilderCache.release(sb2);
        }
        return "unknown";
    }

    @Override // X.InterfaceC1588860rL7
    public final C1589280rLn LIZ(T t2, C1589400rLz config, InterfaceC1589170rLc<T> interfaceC1589170rLc) {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1589280rLn c1589280rLnLIZ = this.LIZ.LIZ(t2, config, interfaceC1589170rLc);
            C1591380rPB.LIZ(PSRealtimeIndicatorNode.MessageRendTextConsume, System.currentTimeMillis() - jCurrentTimeMillis);
            if (c1589280rLnLIZ.LIZ != null) {
                C1591380rPB.LIZIZ(PSRealtimeIndicatorNode.MessageRendTextSuccessRate, true);
                return c1589280rLnLIZ;
            }
            C1591380rPB.LIZIZ(PSRealtimeIndicatorNode.MessageRendTextSuccessRate, false);
            PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
            PublicScreenTraceMonitor.LJIIIIZZ("EmptySpannable", LJ(t2), null);
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RenderTextProcessor onProcess empty, msg is ");
            sb.append(LJ(t2));
            TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
            return c1589280rLnLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ren5.saf10", "opr", "java/lang/Exception", ProfileManager.VERSION);
            TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RenderTextProcessor onProcess failed, msg is ");
            sb2.append(LJ(t2));
            sb2.append(", error is ");
            sb2.append(e.getMessage());
            TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb2));
            SafetyGuard.ensureNotReachHere(e, "TextMessageTracer_RendText");
            PublicScreenTraceMonitor publicScreenTraceMonitor2 = PublicScreenTraceMonitor.LIZ;
            PublicScreenTraceMonitor.LJIIIIZZ("onProcess", LJ(t2), e);
            C1591380rPB.LIZIZ(PSRealtimeIndicatorNode.MessageRendTextSuccessRate, false);
            return new C1589280rLn(null, null);
        }
    }
}
