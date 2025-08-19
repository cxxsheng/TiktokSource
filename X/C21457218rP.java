package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18rP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21457218rP {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public C21457218rP(int i) {
        this(LiveAudienceAvatarConfig.DEFAULT, null);
    }

    public C21457218rP(String type, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = jSONObject;
    }
}
