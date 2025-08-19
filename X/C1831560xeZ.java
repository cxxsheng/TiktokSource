package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyStatusEnum;

/* renamed from: X.0xeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831560xeZ {
    public static boolean LIZ(Context context, Integer num) {
        if (num != null && context != null) {
            if (num.intValue() != KeyWordReplyStatusEnum.Reviewing.getValue()) {
                return true;
            }
            C1745020vOz.LJIIIIZZ(context, context.getResources().getString(R.string.__res_0x7f114387), 0, 12);
        }
        return false;
    }
}
