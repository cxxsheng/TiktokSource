package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319601FkB extends AbstractC2319571Fk8 {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    @Expose
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2319601FkB(String reason) {
        super(2);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZIZ = reason;
    }
}
