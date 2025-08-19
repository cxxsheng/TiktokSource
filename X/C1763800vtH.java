package X;

import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VERecorder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763800vtH implements VECommonCallback {
    public final VERecorder LIZ;
    public final Function0<Boolean> LIZIZ;
    public final CopyOnWriteArrayList<VECommonCallback> LIZJ;

    @Override // com.ss.android.vesdk.VECommonCallback
    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
    }

    public C1763800vtH(VERecorder recorder, Function0<Boolean> interceptCallbacks) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
        this.LIZ = recorder;
        this.LIZIZ = interceptCallbacks;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(int i, int i2, float f, String str) {
        if (this.LIZIZ.invoke().booleanValue()) {
            return;
        }
        Iterator<VECommonCallback> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onCallback(i, i2, f, str);
        }
    }
}
