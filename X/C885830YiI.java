package X;

import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0YiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885830YiI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Word word) {
        Params params;
        CommentExtraInfo extraInfo;
        String ecomCoverImageUrl;
        if (word != null && (params = word.getParams()) != null && (extraInfo = params.getExtraInfo()) != null && (ecomCoverImageUrl = extraInfo.getEcomCoverImageUrl()) != null && StringExtKt.isNotNullOrEmpty(ecomCoverImageUrl)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(List list) {
        boolean z = false;
        if (C885820YiH.LIZIZ() && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (LIZ((Word) it.next())) {
                    z = true;
                }
            }
        }
        return z;
    }
}
