package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0d6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041880d6t {
    public static final C1046720dEh LIZ(Comment comment) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        int i6;
        Intrinsics.checkNotNullParameter(comment, "<this>");
        String text = comment.getText();
        if (text == null) {
            text = "";
        }
        Iterator it = ((ArrayList) EmojiViewHelper.LJIIL(null, text, null)).iterator();
        String strReplace$default = text;
        int i7 = 0;
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            Intrinsics.checkNotNull(str);
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, str, "", false, 4, (Object) null);
            i7 = 1;
        }
        List<TextExtraStruct> textExtra = comment.getTextExtra();
        if (textExtra != null) {
            i2 = 0;
            for (TextExtraStruct textExtraStruct : textExtra) {
                int length = text.length();
                if (textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() >= 0 && textExtraStruct.getStart() <= (i6 = length - 1) && textExtraStruct.getEnd() <= i6 && textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getType() == 0) {
                    String strSubstring = text.substring(textExtraStruct.getStart(), textExtraStruct.getEnd());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, strSubstring, "", false, 4, (Object) null);
                    i2 = 1;
                }
            }
        } else {
            i2 = 0;
        }
        if (StringsKt__StringsJVMKt.replace$default(strReplace$default, " ", "", false, 4, (Object) null).length() == 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i8 = i3 ^ 1;
        if (comment.getEmoji() == null) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        if (comment.getImageList() == null) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        List<CommentImageStruct> imageList = comment.getImageList();
        if (imageList == null || (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.firstOrNull((List) imageList)) == null || (originUrl = commentImageStruct.getOriginUrl()) == null || originUrl.getHeight().intValue() <= originUrl.getWidth().intValue() * 3.0f) {
            i = 0;
        }
        return new C1046720dEh(i8, i7, i4, i5, i, C1044620dBJ.LJJJJIZL(comment) ? 1 : 0, i2, C1044620dBJ.LJJI(comment) ? 1 : 0);
    }
}
