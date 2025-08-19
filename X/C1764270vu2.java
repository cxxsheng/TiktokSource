package X;

import com.ss.android.vesdk.VERecorder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764270vu2 implements InterfaceC688790QtG {
    public final VERecorder LIZ;
    public final Function0<Boolean> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC688790QtG> LIZJ;

    public C1764270vu2(VERecorder recorder, Function0<Boolean> interceptCallback) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        this.LIZ = recorder;
        this.LIZIZ = interceptCallback;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallBackForTrack(int i, int i2, float f, long j) {
        if (this.LIZIZ.invoke().booleanValue()) {
            return;
        }
        Iterator<InterfaceC688790QtG> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onCallBackForTrack(i, i2, f, j);
        }
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(int i, int i2, float f, String str) {
        if (this.LIZIZ.invoke().booleanValue()) {
            return;
        }
        Iterator<InterfaceC688790QtG> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onCallback(i, i2, f, str);
        }
    }
}
