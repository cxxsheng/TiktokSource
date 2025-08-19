package X;

import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1D2X, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2X {
    public static final boolean LIZ(RelationDynamicLabel relationDynamicLabel) {
        String nickName;
        Intrinsics.checkNotNullParameter(relationDynamicLabel, "<this>");
        if (relationDynamicLabel.isValid()) {
            return true;
        }
        List<RelationLabelUser> userList = relationDynamicLabel.getUserList();
        if (userList != null && userList.size() > 0 && (nickName = userList.get(0).getNickName()) != null && !StringsKt__StringsKt.isBlank(nickName)) {
            return true;
        }
        return false;
    }
}
