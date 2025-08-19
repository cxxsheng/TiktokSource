package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708690RkG implements C0QLQ {
    public final FragmentActivity a;
    public ShortVideoContext b;
    public String c;
    public final Lazy d;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public final Bundle LJ() {
        return (Bundle) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02fe  */
    @Override // X.C0QLQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Intent r40) {
        /*
            Method dump skipped, instructions count: 1373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C708690RkG.LIZ(android.content.Intent):void");
    }

    public C708690RkG(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(diContainer, this, 116));
    }
}
