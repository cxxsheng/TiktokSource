package X;

import com.bytedance.ies.ugc.aweme.hangout.bean.LSearchEntrance;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0lAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351490lAG {
    public final LSearchEntrance LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;

    public C1351490lAG(LSearchEntrance entrance, String str, boolean z, Aweme aweme, String str2, int i) {
        aweme = (i & 8) != 0 ? null : aweme;
        str2 = (i & 16) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = entrance;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = aweme;
        this.LJ = str2;
        this.LJFF = null;
    }
}
