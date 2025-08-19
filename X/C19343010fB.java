package X;

import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10fB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19343010fB {
    @JvmStatic
    public static SyncConfig LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C19342910fA c19342910fA = new C19342910fA();
        block.invoke(c19342910fA);
        return new SyncConfig(c19342910fA, null);
    }
}
