package X;

import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13FM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FM implements C13GT {
    public final Aweme LIZ;
    public int LIZIZ;
    public JSONObject LIZJ;

    @Override // X.C13GT
    public final JSONObject LIZ() {
        return this.LIZJ;
    }

    @Override // X.C13GT
    public final int LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C13GT
    public final JSONObject LIZJ() {
        JSONObject jSONObjectLJIIIIZZ = RecentFeedRecorderService.LIZ.LJIIIIZZ(this.LIZ);
        if (jSONObjectLJIIIIZZ == null) {
            return new JSONObject();
        }
        return jSONObjectLJIIIIZZ;
    }

    @Override // X.C13GT
    public final JSONObject LIZLLL() {
        JSONObject jSONObjectLJIIIIZZ = RecentFeedRecorderService.LIZ.LJIIIIZZ(this.LIZ);
        if (jSONObjectLJIIIIZZ == null) {
            return new JSONObject();
        }
        return jSONObjectLJIIIIZZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedSimpleModel:%s", this.LIZ);
    }

    public C13FM(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = -1;
        this.LIZJ = new JSONObject();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13FM)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C13FM) obj).LIZ}, new Object[]{this.LIZ});
    }
}
