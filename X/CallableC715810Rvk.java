package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.vesdk.VEUtils;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class CallableC715810Rvk<V> implements Callable {
    public final /* synthetic */ C715980Rw1 a;
    public final /* synthetic */ InterfaceC741680SwN b;

    public CallableC715810Rvk(C715980Rw1 c715980Rw1, InterfaceC741680SwN interfaceC741680SwN) {
        this.a = c715980Rw1;
        this.b = interfaceC741680SwN;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C715980Rw1 c715980Rw1 = this.a;
        boolean z = true;
        if (!CreationReviewerExtKt.j((CreationData) c715980Rw1.p.getValue(c715980Rw1, C715980Rw1.y[1])) && C760580Tll.LJIIJJI(this.b)) {
            InterfaceC741680SwN interfaceC741680SwN = this.b;
            Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
            if (interfaceC741680SwN.getEditor().LJIIJJI().LLILII(AudioParams.Type.ORIGIN) == null) {
                Iterator<T> it = interfaceC741680SwN.getEditor().LJIIJ().LLJ().iterator();
                z = false;
                while (it.hasNext()) {
                    if (VEUtils.checkAudioFile(((InterfaceC732090Sgu) it.next()).getResourceInfo().getFirst()) == 0) {
                        z = true;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }
}
