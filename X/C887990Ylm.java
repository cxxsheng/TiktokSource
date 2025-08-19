package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* renamed from: X.0Ylm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887990Ylm {
    public final int LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;
    public final boolean LIZLLL;
    public final Aweme LJ;
    public final String LJFF;

    public C887990Ylm() {
        throw null;
    }

    public C887990Ylm(int i, String str, Map map, boolean z, Aweme aweme, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = z;
        this.LJ = aweme;
        this.LJFF = str2;
    }

    public /* synthetic */ C887990Ylm(int i, String str, Map map, boolean z, Aweme aweme, String str2, String str3, int i2) {
        this(i, str, map, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : aweme, (i2 & 32) != 0 ? LiveAudienceAvatarConfig.DEFAULT : str2);
    }
}
