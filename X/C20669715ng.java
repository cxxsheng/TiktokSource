package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;

/* renamed from: X.15ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20669715ng {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C20670315nm c20670315nm, TokenShareDialogParams tokenShareDialogParams) {
        if (c20670315nm != null && tokenShareDialogParams != null) {
            String enterFrom = tokenShareDialogParams.getEnterFrom();
            if (TextUtils.equals(enterFrom, "coin_task")) {
                c20670315nm.LIZ.LJ(enterFrom);
                return;
            }
            if (tokenShareDialogParams.getSchemaType() > 0 && !TextUtils.isEmpty(tokenShareDialogParams.getSchema())) {
                c20670315nm.LIZ.LIZLLL(tokenShareDialogParams.getSchemaType(), tokenShareDialogParams.getSchema());
                return;
            }
            c20670315nm.LIZ.LJFF();
        }
    }
}
