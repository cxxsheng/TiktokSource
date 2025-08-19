package X;

import com.bytedance.android.logsdk.format.Spm;
import java.lang.ref.SoftReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614140rzt {
    @JvmStatic
    public static Spm LIZ(String spm) {
        Intrinsics.checkNotNullParameter(spm, "spm");
        return LIZIZ(spm, 19999);
    }

    @JvmStatic
    public static Spm LIZIZ(String spm, int i) {
        Spm spm2;
        Intrinsics.checkNotNullParameter(spm, "spm");
        SoftReference<Spm> softReferencePoll = Spm.mSpmPools.poll();
        if (softReferencePoll == null || (spm2 = softReferencePoll.get()) == null) {
            spm2 = new Spm(spm);
        }
        spm2.timestamp = System.currentTimeMillis();
        spm2.setSpm(spm);
        spm2.type(i);
        return spm2;
    }
}
