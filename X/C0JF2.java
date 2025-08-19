package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0JF2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JF2 {
    public static int LIZIZ = 12;
    public static int LIZJ = 28;
    public static int LIZLLL = 26;
    public static int LJ = 16;
    public final SecrecyUIHelper LIZ;

    public C0JF2(SecrecyUIHelper secrecyUIHelper) {
        this.LIZ = secrecyUIHelper;
        HostAppInfoUtil.getHostApplication();
        LIZIZ = (int) C496360JRv.LIZIZ(LIZIZ);
        LIZJ = (int) C496360JRv.LIZIZ(LIZJ);
        LIZLLL = (int) C496360JRv.LIZIZ(LIZLLL);
        LJ = (int) C496360JRv.LIZIZ(LJ);
    }

    public final String LIZ(Context context, int i) {
        int i2;
        String string;
        if (this.LIZ.getAppContext().getAppInfo().isGame()) {
            i2 = R.string.__res_0x7f115a26;
        } else {
            i2 = R.string.__res_0x7f115a25;
        }
        String string2 = context.getString(i2);
        String string3 = null;
        if (MiniGamePermissions.RECORD_AUDIO.getPermissionId() != i || (string = context.getString(R.string.__res_0x7f1158f5)) == null) {
            if (MiniGamePermissions.LOCATION.getPermissionId() == i) {
                string3 = context.getString(R.string.__res_0x7f1159c6);
            }
            string = string3;
        }
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return context.getString(R.string.__res_0x7f115ab0, string2, string);
    }
}
