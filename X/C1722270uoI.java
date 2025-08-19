package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDialog;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722270uoI {
    @JvmStatic
    public static IMShareProfileDialog LIZ(String conversationId, HashMap extra) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IMShareProfileDialog iMShareProfileDialog = new IMShareProfileDialog();
        Bundle bundle = new Bundle();
        bundle.putString("key_conversationId", conversationId);
        bundle.putSerializable("key_extry", extra);
        iMShareProfileDialog.setArguments(bundle);
        return iMShareProfileDialog;
    }
}
