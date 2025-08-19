package X;

import android.view.View;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0dSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055440dSl {
    public final /* synthetic */ AbstractC1055280dSV<E> LIZ;

    public C1055440dSl(AbstractC1055280dSV<E> abstractC1055280dSV) {
        this.LIZ = abstractC1055280dSV;
    }

    public final View LIZ(String str) {
        Map<String, View> map;
        CommentInputParam commentInputParam = this.LIZ.c.h;
        if (commentInputParam != null && (map = commentInputParam.LJ) != null) {
            return (View) ((LinkedHashMap) map).get(str);
        }
        return null;
    }
}
