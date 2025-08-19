package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.HotSearchDataSource;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786970UnE {
    public static final boolean LIZJ(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 106) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(HotSpotParam hotSpotParam) {
        boolean z;
        List<HotSearchDataSource> dataSource;
        if (hotSpotParam != null && (dataSource = hotSpotParam.getDataSource()) != null && !dataSource.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LIZIZ(Comment comment) {
        String uid;
        if (comment == null) {
            return false;
        }
        User user = comment.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (!TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        return true;
    }

    public static final HashMap<String, String> LIZLLL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }
}
