package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;

/* renamed from: X.0zTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901410zTE {
    public Aweme LIZ;
    public final Story24BlurStruct LIZIZ;

    public final String LIZ() {
        Story24BlurStruct story24BlurStruct;
        String awemeId;
        Aweme aweme = this.LIZ;
        if ((aweme != null && (awemeId = aweme.getAid()) != null && awemeId.length() > 0) || ((story24BlurStruct = this.LIZIZ) != null && (awemeId = story24BlurStruct.getAwemeId()) != null)) {
            return awemeId;
        }
        return "";
    }

    public C1901410zTE(Aweme aweme, Story24BlurStruct story24BlurStruct) {
        this.LIZ = aweme;
        this.LIZIZ = story24BlurStruct;
    }
}
