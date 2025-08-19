package X;

import com.bytedance.android.shopping.store.home.event.ChangeStateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ncw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602230Ncw implements C090S {
    public final int LIZ;
    public final ChangeStateType LIZIZ;

    public /* synthetic */ C602230Ncw(int i) {
        this(i, ChangeStateType.HAND);
    }

    public C602230Ncw(int i, ChangeStateType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = i;
        this.LIZIZ = changeType;
    }
}
