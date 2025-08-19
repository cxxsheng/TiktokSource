package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0XiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860320XiF {
    @JvmStatic
    public static final int LIZ(Aweme aweme) {
        List<TextExtraStruct> list;
        int i = 0;
        if (aweme == null) {
            return 0;
        }
        List<TextExtraStruct> textExtra = aweme.getTextExtra();
        if (textExtra != null) {
            Iterator<TextExtraStruct> it = textExtra.iterator();
            while (it.hasNext()) {
                int type = it.next().getType();
                if (type != 0 && type != 1) {
                    if (type == 11) {
                        i |= 256;
                    }
                } else {
                    i |= 1;
                }
            }
        }
        User author = aweme.getAuthor();
        if (author != null && (list = author.textExtra) != null) {
            Iterator<TextExtraStruct> it2 = list.iterator();
            while (it2.hasNext()) {
                if (it2.next().getType() == 11) {
                    i |= 16;
                }
            }
        }
        return i;
    }
}
