package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.profile.model.ModuleDiffConf;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10M9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10M9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, User user, boolean z) {
        ModuleDiffConf moduleDiffConf;
        Integer forbidCompanyEdit;
        if (user == null || (moduleDiffConf = user.moduleDiffConf) == null || (forbidCompanyEdit = moduleDiffConf.getForbidCompanyEdit()) == null || forbidCompanyEdit.intValue() != 1 || !C192374107t.LIZJ(user)) {
            return false;
        }
        if (z && context != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "该信息暂不支持编辑", null, null, 0, false, null, false, 252, null);
        }
        return true;
    }
}
