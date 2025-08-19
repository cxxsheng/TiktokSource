package X;

import com.bytedance.android.anniex.scene.core.SceneOrigin;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790050UsC {
    public final Set<C790100UsH> LIZ;
    public final long LIZIZ;
    public final SceneOrigin LIZJ;
    public final String LIZLLL;
    public String LJ;
    public final Map<String, Map<String, Object>> LJFF;
    public String LJI;
    public int LJII;
    public JSONObject LJIIIIZZ;

    public final C790040UsB LIZ() {
        String input = this.LJ;
        if (input == null) {
            input = CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS377S0000000_19.get$arr$(1), 30, null);
            Intrinsics.checkNotNullParameter(input, "input");
        }
        C790040UsB c790040UsB = new C790040UsB(input, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJFF);
        c790040UsB.LJI = this.LJI;
        c790040UsB.LJII = Integer.valueOf(this.LJII);
        c790040UsB.LJIIIIZZ = this.LJIIIIZZ;
        return c790040UsB;
    }

    public C790050UsC(Set<C790100UsH> aViewUrls, long j, SceneOrigin origin, String attachScene) {
        Intrinsics.checkNotNullParameter(aViewUrls, "aViewUrls");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.LIZ = aViewUrls;
        this.LIZIZ = j;
        this.LIZJ = origin;
        this.LIZLLL = attachScene;
        this.LJFF = new LinkedHashMap();
        this.LJI = "";
    }
}
