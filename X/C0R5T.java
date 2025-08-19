package X;

import Y.AObjectS209S0300000_16;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0R5T, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5T extends AbstractC753930Tb2 {
    public final RecordControlCoreComponent<?> a;
    public final FragmentActivity b;

    public C0R5T(RecordControlCoreComponent<?> recordControlCoreComponent, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = recordControlCoreComponent;
        this.b = activity;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0R5Z) {
                if (next != null) {
                    C0R5Z c0r5z = (C0R5Z) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0R50) {
                            if (next2 != null) {
                                C0R50 c0r50 = (C0R50) next2;
                                Ref.LongRef longRef = new Ref.LongRef();
                                if (c0r50.LIZJ && c0r50.LIZ == 0) {
                                    this.a.G3.observe(this.b, new AObjectS209S0300000_16(this, longRef, (WaveNode.StartNodeCallback) nodeCallback, 4));
                                }
                                if (c0r5z.LIZ) {
                                    longRef.element = this.a.E0(c0r50);
                                }
                                if (c0r50.LIZJ && c0r50.LIZ == 0) {
                                    return;
                                }
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(Long.valueOf(longRef.element), false);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.creativex.recorder.camera.api.StopRecordingCommandEvent");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single.StopVECameraRecordTask.VEStopState");
    }
}
