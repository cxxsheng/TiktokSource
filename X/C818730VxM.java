package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0VxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818730VxM implements InterfaceC818740VxN {
    public final void LIZ(Context context, String str, String str2) throws Resources.NotFoundException {
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        if (TextUtils.isEmpty(str)) {
            str = "https://api.tiktokv.com/magic/runtime/?id=1079";
        }
        intent.setData(Uri.parse(str));
        intent.putExtra("hide_nav_bar", true);
        if (TextUtils.isEmpty(str2)) {
            str2 = context.getResources().getString(R.string.__res_0x7f117142);
        }
        intent.putExtra(MiPushMessage.KEY_TITLE, str2);
        AppBaseUtils.LIZJ(context, intent);
    }
}
