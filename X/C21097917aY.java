package X;

import com.bytedance.android.live.profit.dress.config.ResourceLoadErrorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17aY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21097917aY extends AbstractC21098417ad<AbstractC21097717aW> {
    public final ResourceLoadErrorType LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;

    public C21097917aY(String dressId, ResourceLoadErrorType reason, String str) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
        this.LIZIZ = str;
        this.LIZJ = null;
    }
}
