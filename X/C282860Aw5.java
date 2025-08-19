package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282860Aw5 extends AbstractC283120AwV {
    public final String LIZIZ;
    public final Bundle LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C282860Aw5(Bundle bundle, String roomId, boolean z) {
        super(z);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZIZ = roomId;
        this.LIZJ = bundle;
    }
}
