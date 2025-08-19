package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;

/* renamed from: X.10E0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10E0 {
    public static final boolean LIZ(BookUserCommentStruct bookUserCommentStruct) {
        if (bookUserCommentStruct != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(bookUserCommentStruct.getCid())) {
            return true;
        }
        return false;
    }
}
