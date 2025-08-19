package X;

import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243011Cjw implements InterfaceC2243071Ck2 {
    public final String LIZ = "general_notice";
    public final String LIZIZ = "click_notice_button";
    public final int LIZJ = 0;
    public final String LIZLLL = "notice_modular_box";

    @Override // X.InterfaceC2243071Ck2
    public final boolean LJ(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        return false;
    }

    @Override // X.InterfaceC2243071Ck2
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2243071Ck2
    public final String getConfigName() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2243071Ck2
    public final String getEnterMethod() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2243071Ck2
    public final int getSceneType() {
        return this.LIZJ;
    }

    public C2243011Cjw(int i) {
    }

    @Override // X.InterfaceC2243071Ck2
    public final boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
        C2242301Cin c2242301Cin;
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(params, "params");
        User userLIZIZ = C2240821CgP.LIZIZ(notice);
        if (userLIZIZ == null && ((c2242301Cin = notice.interactiveGeneralNoticeStruct) == null || (userLIZIZ = c2242301Cin.getUser()) == null)) {
            return false;
        }
        params.setUid(String.valueOf(userLIZIZ.getUid()));
        params.setEnterMethod(this.LIZIZ);
        return true;
    }

    @Override // X.InterfaceC2243071Ck2
    public final C2243061Ck1 LIZLLL(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
        User user;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (c2243081Ck3 != null) {
            user = c2243081Ck3.LIZIZ;
        } else {
            user = null;
        }
        int i = this.LIZJ;
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "enter_method", this.LIZIZ);
        if (c2243081Ck3 != null) {
            str = c2243081Ck3.LIZJ;
        } else {
            str = null;
        }
        bundle.putString("ref_text", str);
        if (c2243081Ck3 != null) {
            str2 = c2243081Ck3.LIZLLL;
        } else {
            str2 = null;
        }
        bundle.putString("schema", str2);
        return new C2243061Ck1(null, user, i, bundle);
    }

    @Override // X.InterfaceC2243071Ck2
    public final boolean LJFF(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
        User user;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (c2243081Ck3 == null || (user = c2243081Ck3.LIZIZ) == null) {
            return false;
        }
        if (!C2242981Cjt.LIZIZ(user)) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110b7a);
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2243071Ck2
    public final void LJI(BaseNotice baseNotice, Aweme aweme, Bundle bundle) {
        C2242981Cjt.LIZJ(baseNotice, aweme, bundle);
    }
}
