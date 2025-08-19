package X;

import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextConfig;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "FollowUserButtonTextConfig.build()", imports = {""}))
/* renamed from: X.10bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19322510bs {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final FollowUserButtonTextConfig LIZ() {
        FollowUserButtonTextConfig followUserButtonTextConfig = new FollowUserButtonTextConfig();
        followUserButtonTextConfig.followedText = this.LIZ;
        followUserButtonTextConfig.doubleFollowedText = this.LIZIZ;
        followUserButtonTextConfig.requestedText = this.LIZJ;
        followUserButtonTextConfig.followText = this.LIZLLL;
        followUserButtonTextConfig.followBackText = this.LJ;
        return followUserButtonTextConfig;
    }
}
