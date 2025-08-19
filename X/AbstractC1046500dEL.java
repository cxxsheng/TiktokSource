package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1046500dEL {
    public final Comment LIZ;
    public final Map<String, List<AbstractC1046500dEL>> LIZIZ;

    public abstract void LIZ(Comment comment);

    public AbstractC1046500dEL(Comment comment, Map<String, List<AbstractC1046500dEL>> map) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = comment;
        this.LIZIZ = map;
    }
}
