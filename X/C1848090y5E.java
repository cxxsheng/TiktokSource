package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* renamed from: X.0y5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848090y5E {
    public static final int LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getFollowStatus() == 0) {
            IMUser.Companion companion = IMUser.Companion;
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            companion.getClass();
            if (IMUser.Companion.LIZJ(authorUid)) {
                return 3;
            }
        }
        return aweme.getFollowStatus();
    }

    public static final String LIZ(JSONObject jSONObject, String... strArr) {
        boolean z;
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        String strRelease = "{\n";
        for (String str : strArr) {
            String strOptString = jSONObject.optString(str, "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("\t\"");
                sb.append(str);
                sb.append("\":\"");
                sb.append(strOptString);
                sb.append("\",\n");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        String strDropLast = StringsKt___StringsKt.dropLast(strRelease, 2);
        if (strDropLast.length() == 0) {
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strDropLast);
        sb2.append("\n}\n");
        return StringBuilderCache.release(sb2);
    }
}
