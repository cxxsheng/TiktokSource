package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.ugc.aweme.creative.PermissionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748970TJk {
    public static PermissionModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        PermissionModel permission = draft.LJJIJ().getPermission();
        if (permission == null) {
            return null;
        }
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_CLIENT_TRANSFER_SEND;
        String strLJJIII = draft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        C748950TJi.LIZIZ.LJJII(new C1FTD(awemePermissionModifierTag, strLJJIII, null), permission);
        return permission;
    }
}
