package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20719715vk extends AbstractC20719615vj {
    public final String LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20719715vk(int i, int i2, String filePath, String errorMessage) {
        super(i, i2, filePath);
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.LIZLLL = errorMessage;
    }
}
