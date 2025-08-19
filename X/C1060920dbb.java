package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* renamed from: X.0dbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060920dbb {
    public final Comment LIZ;
    public C1060930dbc LIZIZ;
    public boolean LIZJ;

    public final String LIZIZ() {
        Word word;
        C1060930dbc c1060930dbc = this.LIZIZ;
        if (c1060930dbc != null && (word = c1060930dbc.LIZ) != null) {
            return word.getId();
        }
        return null;
    }

    public final String LIZLLL() {
        Word word;
        C1060930dbc c1060930dbc = this.LIZIZ;
        if (c1060930dbc != null && (word = c1060930dbc.LIZ) != null) {
            return word.getWord();
        }
        return null;
    }

    public final String LIZJ() {
        if (LIZ()) {
            return "proper";
        }
        if (!TextUtils.isEmpty(LIZLLL())) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        if (this.LIZIZ != null) {
            return "none";
        }
        return null;
    }

    public final boolean LIZ() {
        Word word;
        Params params;
        CommentExtraInfo extraInfo;
        C1060930dbc c1060930dbc = this.LIZIZ;
        if (c1060930dbc == null || (word = c1060930dbc.LIZ) == null || TextUtils.isEmpty(word.getWord()) || (params = word.getParams()) == null || (extraInfo = params.getExtraInfo()) == null || !extraInfo.getDisplay()) {
            return false;
        }
        return true;
    }

    public C1060920dbb(Comment comment) {
        this.LIZ = comment;
    }
}
