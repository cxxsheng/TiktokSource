package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15G0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15G0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final JSONObject LJI;
    public final Map<String, Object> LJII;

    public C15G0(String showReason, String sceneId, String nickName, String imageUrl, String objectId) {
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        this.LIZ = "annie";
        this.LIZIZ = showReason;
        this.LIZJ = sceneId;
        this.LIZLLL = nickName;
        this.LJ = imageUrl;
        this.LJFF = objectId;
        this.LJI = null;
        this.LJII = null;
    }
}
