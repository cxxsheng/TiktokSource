package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HRP extends C1HRN {
    public final boolean g;
    public final C1HRF h;
    public final boolean i;
    public final C1HRU j;
    public C1HRS k;

    @Override // X.C1HRN, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1HRN, X.C0RO5
    public final void unRegister() {
        super.unRegister();
        C1HRS c1hrs = this.k;
        if (c1hrs != null) {
            Intrinsics.checkNotNull(c1hrs);
            c1hrs.disable();
        }
    }

    @Override // X.C1HRN, X.C0RO5
    public final void register() {
        Sensor sensorLIZIZ;
        this.c = true;
        Sensor sensorLIZIZ2 = LIZIZ(9, C2361931HRc.LIZ);
        if (sensorLIZIZ2 == null) {
            C1HRS c1hrs = new C1HRS(this.a, this.h);
            this.k = c1hrs;
            Intrinsics.checkNotNull(c1hrs);
            c1hrs.enable();
        } else {
            C1HRE c1hre = new C1HRE(this.h, this.g);
            try {
                SensorEntry.Companion companion = SensorEntry.Companion;
                SensorManager sensorManager = this.d;
                int i = this.e.get(sensorLIZIZ2.getType(), 10000);
                Handler handler = this.b;
                C696210RCm c696210RCm = C696210RCm.LIZ;
                companion.registerListener(sensorManager, c1hre, sensorLIZIZ2, i, handler, (Cert) null);
                LIZ(c1hre);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sen5.pre.def19", "reggra3sen1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BPEA-registerGravitySenor: ");
                sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                interfaceC699930RQuLJFF.w(StringBuilderCache.release(sb));
            }
        }
        if (!this.i || (sensorLIZIZ = LIZIZ(15, C2361921HRb.LIZ)) == null) {
            sensorLIZIZ = LIZIZ(11, C2361941HRd.LIZ);
        }
        if (sensorLIZIZ != null) {
            final C1HRF c1hrf = this.h;
            final boolean z = this.g;
            C1HRC c1hrc = new C1HRC(c1hrf, z) { // from class: X.1HRG
                public final C1HRF b;

                @Override // android.hardware.SensorEventListener
                public final void onAccuracyChanged(Sensor sensor, int i2) {
                    Intrinsics.checkNotNullParameter(sensor, "sensor");
                }

                @Override // android.hardware.SensorEventListener
                public final void onSensorChanged(SensorEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (this.a) {
                        C1HRF c1hrf2 = this.b;
                        float[] values = event.values;
                        Intrinsics.checkNotNullExpressionValue(values, "values");
                        c1hrf2.LIZJ(values, C1HRC.LIZ(event));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(z);
                    Intrinsics.checkNotNullParameter(c1hrf, "mListener");
                    this.b = c1hrf;
                }
            };
            try {
                SensorEntry.Companion companion2 = SensorEntry.Companion;
                SensorManager sensorManager2 = this.d;
                int i2 = this.e.get(sensorLIZIZ.getType(), 10000);
                Handler handler2 = this.b;
                C696210RCm c696210RCm2 = C696210RCm.LIZ;
                companion2.registerListener(sensorManager2, c1hrc, sensorLIZIZ, i2, handler2, (Cert) null);
                LIZ(c1hrc);
            } catch (BPEAException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.sen5.pre.def19", "regrotsen1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BPEA-registerRotationVectorSenor: ");
                sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e2));
                interfaceC699930RQuLJFF2.w(StringBuilderCache.release(sb2));
            }
        }
    }

    public final Sensor LIZIZ(int i, C1HRR c1hrr) {
        Sensor sensorLJIIIIZZ;
        C1HRU c1hru = this.j;
        if (c1hru == null || (sensorLJIIIIZZ = c1hru.LJIIIIZZ(this.d, i, c1hrr)) == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(this.d, i);
        }
        return sensorLJIIIIZZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HRP(AppCompatActivity appCompatActivity, LifecycleOwner lifecycleOwner, boolean z, C1HRF mListener, boolean z2, Handler handler, C1HRU c1hru, boolean z3) {
        super(appCompatActivity, lifecycleOwner, handler);
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNull(appCompatActivity);
        Intrinsics.checkNotNull(lifecycleOwner);
        this.g = z;
        this.h = mListener;
        this.i = z2;
        this.j = c1hru;
    }
}
