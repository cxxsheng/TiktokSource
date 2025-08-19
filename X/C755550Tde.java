package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStructHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755550Tde {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, StringBuilder titleBuilder, List list) {
        boolean z;
        String hashTag;
        Intrinsics.checkNotNullParameter(titleBuilder, "titleBuilder");
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str2);
                if (!StringsKt__StringsKt.contains$default((CharSequence) titleBuilder, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                    titleBuilder.append("#");
                    titleBuilder.append(str2);
                    titleBuilder.append(" ");
                }
            }
        }
        if (str == null) {
            AVChallenge aVChallenge = C701580RXd.LIZ;
            if (aVChallenge == null || (hashTag = aVChallenge.challengeName) == null) {
                return;
            }
        } else {
            hashTag = str;
        }
        if (hashTag.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(hashTag);
            if (!StringsKt__StringsKt.contains$default((CharSequence) titleBuilder, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null)) {
                titleBuilder.append("#");
                titleBuilder.append(hashTag);
                titleBuilder.append(" ");
                if (Intrinsics.areEqual(hashTag, str)) {
                    C755560Tdf c755560Tdf = new C755560Tdf(false, false);
                    Intrinsics.checkNotNullParameter(hashTag, "hashTag");
                    C755570Tdg.LIZ.put(hashTag, c755560Tdf);
                    return;
                }
                C755570Tdg.LIZ(C701580RXd.LIZ, false);
            }
        }
    }

    public static void LIZIZ(StringBuilder titleBuilder, List list, List structList) {
        boolean z;
        String userId;
        Intrinsics.checkNotNullParameter(titleBuilder, "titleBuilder");
        Intrinsics.checkNotNullParameter(structList, "structList");
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TaskMentionedUser taskMentionedUser = (TaskMentionedUser) it.next();
                if ((structList instanceof Collection) && structList.isEmpty()) {
                    z = true;
                } else {
                    Iterator it2 = structList.iterator();
                    while (it2.hasNext()) {
                        TextExtraStruct textExtraStruct = (TextExtraStruct) it2.next();
                        if (textExtraStruct.getType() == 0 && textExtraStruct.getSubtype() != 1 && Intrinsics.areEqual(textExtraStruct.getUserId(), taskMentionedUser.getUserId())) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                }
                String nickname = taskMentionedUser.getNickname();
                if (nickname != null && nickname.length() != 0 && (userId = taskMentionedUser.getUserId()) != null && userId.length() != 0 && z) {
                    int length = titleBuilder.length();
                    titleBuilder.append("@");
                    titleBuilder.append(taskMentionedUser.getNickname());
                    titleBuilder.append(" ");
                    int length2 = titleBuilder.length() - 1;
                    String userId2 = taskMentionedUser.getUserId();
                    Intrinsics.checkNotNull(userId2);
                    ((ArrayList) structList).add(AVTextExtraStructHelper.LIZ(length, length2, userId2, taskMentionedUser.getSecUid()));
                }
            }
        }
    }
}
