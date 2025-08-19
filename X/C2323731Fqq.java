package X;

import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323731Fqq {
    public C2323721Fqp LIZ;

    public final synchronized C2323721Fqp LIZ(C2323751Fqs key, SlcTemplateViewInfo sliceView, C955860as9 c955860as9, Function2<? super C2323751Fqs, ? super InterfaceC956240asl, Unit> onRelease) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sliceView, "sliceView");
        Intrinsics.checkNotNullParameter(onRelease, "onRelease");
        C2323721Fqp c2323721Fqp = this.LIZ;
        if (c2323721Fqp != null) {
            return c2323721Fqp;
        }
        C2323721Fqp c2323721Fqp2 = new C2323721Fqp(sliceView, key);
        c2323721Fqp2.LIZ = onRelease;
        c2323721Fqp2.LJ = c955860as9;
        this.LIZ = c2323721Fqp2;
        return c2323721Fqp2;
    }
}
