package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0KLG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KLG {
    public final String LIZ;
    public Job LIZIZ;

    public C0KLG(String conversationId, Job job) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = job;
    }
}
