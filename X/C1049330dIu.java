package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0dIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049330dIu {
    public static final String LIZ(CommentStruct commentStruct) {
        Intrinsics.checkNotNullParameter(commentStruct, "<this>");
        if (TextUtils.isEmpty(commentStruct.getMTimeDesc())) {
            String strLIZ = C207520162h.LIZ(commentStruct.getCommentTime() * 1000, AppContextManager.INSTANCE.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
            commentStruct.setMTimeDesc(new Regex("(.)").replace(strLIZ, "$1\u2060"));
        }
        String mTimeDesc = commentStruct.getMTimeDesc();
        if (mTimeDesc == null) {
            return "";
        }
        return mTimeDesc;
    }
}
