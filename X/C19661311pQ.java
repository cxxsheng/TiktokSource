package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19661311pQ implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C19661411pR<JSONObject> LIZ;

    public C19661311pQ() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudienceGameDetailPageState:%s", this.LIZ);
    }

    public /* synthetic */ C19661311pQ(int i) {
        this((C19661411pR<JSONObject>) new C19661411pR(0));
    }

    public C19661311pQ(C19661411pR<JSONObject> commonData) {
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        this.LIZ = commonData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19661311pQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19661311pQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
