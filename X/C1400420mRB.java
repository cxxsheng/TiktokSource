package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.experiment.LARadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.ManualRadioModeExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400420mRB extends C20193613t5 {
    public final Lazy b;
    public final C1400430mRC c;
    public final C1400410mRA d;

    @Override // X.C20193613t5
    public final void onDestroy() {
        if (LARadioModeExperiment.LIZ()) {
            ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this.c);
        }
        if (ManualRadioModeExperiment.LIZ().LIZJ()) {
            this.a.getPlayer().LJIIZILJ(false);
            this.a.getFragment().getLifecycle().removeObserver(this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mRC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0mRA] */
    public C1400420mRB(final C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((InterfaceC20192913sy) feedContext, 434));
        this.c = new LifecycleEventObserver(this) { // from class: X.0mRC
            public final /* synthetic */ C1400420mRB b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = C277570AnY.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        feedContext.getPlayer().LJIIZILJ(true);
                        ALog.d("RadioModeComponent", "onStateChanged: ON_STOP");
                        return;
                    }
                    return;
                }
                if (ManualRadioModeExperiment.LIZ().LIZJ()) {
                    feedContext.getPlayer().LJIIZILJ(((C1400400mR9) this.b.b.getValue()).g);
                } else {
                    feedContext.getPlayer().LJIIZILJ(false);
                }
                ALog.d("RadioModeComponent", "onStateChanged: ON_START");
            }
        };
        this.d = new LifecycleEventObserver() { // from class: X.0mRA
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (C277330AnA.LIZ[event.ordinal()] == 1) {
                    C1400400mR9 c1400400mR9 = (C1400400mR9) this.a.b.getValue();
                    Lazy lazy = ListenAwemeKVUtils.LIZ;
                    boolean zBooleanValue = ((Boolean) ListenAwemeKVUtils.LIZIZ("manual_radio_mode", Boolean.valueOf(ManualRadioModeExperiment.LIZ().LIZIZ()))).booleanValue();
                    c1400400mR9.getClass();
                    ListenAwemeKVUtils.LIZJ(Boolean.valueOf(zBooleanValue), "manual_radio_mode");
                    c1400400mR9.g = zBooleanValue;
                    feedContext.getPlayer().LJIIZILJ(((C1400400mR9) this.a.b.getValue()).g);
                }
            }
        };
    }

    @Override // X.C20193613t5
    public final void LIZJ(Bundle bundle) {
        if (LARadioModeExperiment.LIZ()) {
            ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.c);
        }
        if (ManualRadioModeExperiment.LIZ().LIZJ()) {
            this.a.getPlayer().LJIIZILJ(((C1400400mR9) this.b.getValue()).g);
            this.a.getFragment().getLifecycle().addObserver(this.d);
        }
    }
}
