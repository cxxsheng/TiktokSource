package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0dDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046230dDu {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Map<String, String> LIZ() {
        HashMap map = new HashMap();
        String str = this.LIZ;
        if (str != null) {
            map.put("group_id", str);
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            map.put("serviceId", str2);
        }
        String str3 = this.LIZJ;
        if (str3 != null) {
            map.put("enter_from", str3);
        }
        String str4 = this.LIZLLL;
        if (str4 != null) {
            map.put("comment_id", str4);
        }
        return map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1046230dDu(CommentRoot<?> commentRoot, String str, String str2) {
        String str3;
        String str4 = null;
        if (commentRoot != null) {
            str3 = commentRoot.LIZ;
            str4 = commentRoot.LIZIZ;
        } else {
            str3 = null;
        }
        this(str3, str4, str, str2);
    }

    public C1046230dDu(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
