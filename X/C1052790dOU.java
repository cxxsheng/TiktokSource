package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dOU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052790dOU {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZJ(Comment comment) {
        String text;
        int start;
        String strSubstring;
        String strSubstring2;
        String text2;
        List<TextExtraStruct> textExtra;
        if (comment != null && (textExtra = comment.getTextExtra()) != null) {
            for (TextExtraStruct textExtraStruct : textExtra) {
                if (textExtraStruct.getType() == 16) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        textExtraStruct = null;
        if (textExtraStruct != null) {
            try {
                if (textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() > 0) {
                    String text3 = comment.getText();
                    if (text3 == null) {
                        strSubstring = "";
                    } else {
                        if (textExtraStruct.getStart() > 0) {
                            start = textExtraStruct.getStart() - 1;
                        } else {
                            start = textExtraStruct.getStart();
                        }
                        strSubstring = text3.substring(0, start);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    String text4 = comment.getText();
                    if (text4 == null) {
                        strSubstring2 = "";
                    } else {
                        strSubstring2 = text4.substring(textExtraStruct.getStart());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    }
                    return new Pair(strSubstring, strSubstring2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentGroupChatHelper", "splitOutTheText", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentGroupChatModel splitOutTheText e:");
                sb.append(e.getMessage());
                C1053000dOp.LJFF(StringBuilderCache.release(sb));
                if (comment == null || (text = comment.getText()) == null) {
                    text = "";
                }
                return new Pair(text, "");
            }
        }
        if (comment == null || (text2 = comment.getText()) == null) {
            text2 = "";
        }
        return new Pair(text2, "");
    }

    public static int LIZIZ(String content, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[群聊] ");
        sb.append(str);
        return StringsKt__StringsKt.indexOf$default((CharSequence) content, StringBuilderCache.release(sb), 0, false, 6, (Object) null);
    }

    public static String LIZ(String str, String str2) {
        String strRelease;
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            if (str.length() == 0) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(' ');
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            sb.append("[群聊] ");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
