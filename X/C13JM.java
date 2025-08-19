package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JM {
    public final String LIZ;
    public final String LIZIZ;
    public final C13JJ LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C13JM() {
        String str = null;
        this(str, str, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13JM) {
            return CheckNpe.checkEqual(((C13JM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenerateParams:%s,%s,%s", LIZ());
    }

    static {
        String str = null;
        new C13JM(str, str, 7);
    }

    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(TuplesKt.to("user_prompt", this.LIZ), TuplesKt.to("system_prompt", this.LIZIZ)), this.LIZJ.LJIILJJIL());
    }

    public C13JM(String userPrompt, String systemPrompt, C13JJ chatRequest) {
        Intrinsics.checkNotNullParameter(userPrompt, "userPrompt");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(chatRequest, "chatRequest");
        this.LIZ = userPrompt;
        this.LIZIZ = systemPrompt;
        this.LIZJ = chatRequest;
    }

    public /* synthetic */ C13JM(String str, String str2, int i) {
        C13JJ c13jj;
        String str3 = (i & 1) != 0 ? "" : str;
        String str4 = (i & 2) == 0 ? str2 : "";
        if ((i & 4) != 0) {
            c13jj = new C13JJ(1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, 0.0f, 1.0f, 50, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0, false, "<|im_start|>", "<|im_end|>\n");
        } else {
            c13jj = null;
        }
        this(str3, str4, c13jj);
    }
}
