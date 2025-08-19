package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0tEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661700tEb extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public C1661680tEZ a;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Integer numValueOf;
        super.onCleared();
        ALog.i("slides_clip", "SlidesPlayerManagerViewModel onCleared  destroy() ");
        C1661680tEZ c1661680tEZ = this.a;
        if (c1661680tEZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player");
            InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
            if (interfaceC1662260tFV != null) {
                numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" destroy() ");
            ALog.i("slides_clip", StringBuilderCache.release(sb));
            InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZ.LIZ;
            if (interfaceC1662260tFV2 != null) {
                interfaceC1662260tFV2.LJIIIZ(null);
                interfaceC1662260tFV2.stop();
                interfaceC1662260tFV2.release();
            }
            c1661680tEZ.LIZ = null;
            C1661890tEu c1661890tEu = c1661680tEZ.LIZLLL;
            LifecycleOwner lifecycleOwner = c1661890tEu.LJFF;
            if (lifecycleOwner != null) {
                c1661890tEu.LIZ.LIZLLL(lifecycleOwner);
                c1661890tEu.LIZLLL.LIZLLL(lifecycleOwner);
                c1661890tEu.LIZIZ.LIZLLL(lifecycleOwner);
                c1661890tEu.LJ.LIZLLL(lifecycleOwner);
            }
            c1661890tEu.LJFF = null;
        }
    }
}
