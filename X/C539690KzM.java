package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0KzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539690KzM {
    public static final Keva LIZ = Keva.getRepo("keva_repo_profile_component");

    @JvmStatic
    public static final void LIZ(int i, boolean z) {
        if ((i == 4 || i == 0) && z) {
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117086).show();
        }
    }
}
