package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384110m0s extends C1384140m0v {

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public Comment LIZJ;

    @SerializedName("digg")
    public C1383950m0c LIZLLL;

    @SerializedName("view")
    public BrowseItem LJ;

    @SerializedName("coin")
    public C1384150m0w LJFF;

    @SerializedName("gold_like")
    public C1384160m0x LJI;
    public Aweme LJII;

    public C1384110m0s() {
    }

    public final C1384150m0w LIZLLL() {
        return this.LJFF;
    }

    public final Comment LJ() {
        return this.LIZJ;
    }

    public final C1383950m0c LJFF() {
        return this.LIZLLL;
    }

    public final C1384160m0x LJI() {
        return this.LJI;
    }

    @Override // X.C1384140m0v
    public final UrlModel LIZ() {
        User author;
        User user;
        User userLIZ;
        User userLIZJ;
        User userLIZIZ;
        int iLIZIZ = LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1) {
                if (iLIZIZ != 2) {
                    if (iLIZIZ != 4) {
                        if (iLIZIZ != 6) {
                            if (iLIZIZ != 9) {
                                return null;
                            }
                        } else {
                            C1384160m0x c1384160m0x = this.LJI;
                            if (c1384160m0x == null || (userLIZIZ = c1384160m0x.LIZIZ()) == null) {
                                return null;
                            }
                            return userLIZIZ.getAvatarThumb();
                        }
                    } else {
                        C1384150m0w c1384150m0w = this.LJFF;
                        if (c1384150m0w == null || (userLIZJ = c1384150m0w.LIZJ()) == null) {
                            return null;
                        }
                        return userLIZJ.getAvatarThumb();
                    }
                } else {
                    C1383950m0c c1383950m0c = this.LIZLLL;
                    if (c1383950m0c == null || (userLIZ = c1383950m0c.LIZ()) == null) {
                        return null;
                    }
                    return userLIZ.getAvatarThumb();
                }
            } else {
                Comment comment = this.LIZJ;
                if (comment == null || (user = comment.getUser()) == null) {
                    return null;
                }
                return user.getAvatarThumb();
            }
        }
        Aweme aweme = this.LJII;
        if (aweme == null || (author = aweme.getAuthor()) == null) {
            return null;
        }
        return author.getAvatarThumb();
    }

    public final void LJII(Comment comment) {
        this.LIZJ = comment;
    }

    public final void LJIIIIZZ(C1383950m0c c1383950m0c) {
        this.LIZLLL = c1383950m0c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1384110m0s(C1384130m0u bean) {
        this();
        Intrinsics.checkNotNullParameter(bean, "bean");
        LIZJ(bean.LJ());
        this.LIZJ = bean.LIZIZ();
        this.LIZLLL = bean.LIZJ();
        this.LJ = bean.LJFF();
        this.LJFF = bean.LIZ();
        this.LJI = bean.LIZLLL();
    }
}
