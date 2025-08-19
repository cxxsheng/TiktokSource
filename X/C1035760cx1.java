package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035760cx1 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        ArrayList arrayList = new ArrayList();
        if (C1044620dBJ.LJJIJIIJI(comment)) {
            arrayList.add("pic");
        }
        String text = comment.getText();
        if (StringExtKt.isNotNullOrEmpty(text)) {
            int iLIZJ = EmojiViewHelper.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), text);
            if (iLIZJ != 0) {
                if (iLIZJ != 1) {
                    if (iLIZJ == 2) {
                        arrayList.add("text");
                        arrayList.add("emoji");
                    }
                } else {
                    arrayList.add("emoji");
                }
            } else {
                arrayList.add("text");
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }
}
