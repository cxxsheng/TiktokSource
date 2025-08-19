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

/* renamed from: X.1Cjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2243001Cjv implements InterfaceC2243071Ck2 {
    public abstract boolean LJIIIIZZ();

    @Override // X.InterfaceC2243071Ck2
    public final String getConfigName() {
        return "notice_box";
    }

    public final boolean LJII(Aweme aweme, boolean z) {
        return C2242981Cjt.LIZ(aweme, z);
    }

    @Override // X.InterfaceC2243071Ck2
    public final boolean LJ(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (LJIIIIZZ()) {
            if (c2243081Ck3 != null) {
                aweme = c2243081Ck3.LIZ;
            } else {
                aweme = null;
            }
            return LJII(aweme, true);
        }
        return false;
    }

    @Override // X.InterfaceC2243071Ck2
    public boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
        User user;
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(params, "params");
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin == null || (user = c2242301Cin.getUser()) == null) {
            return false;
        }
        params.setUid(String.valueOf(user.getUid()));
        params.setAweme(c2242301Cin.getAweme());
        params.setEnterMethod(getEnterMethod());
        params.setShareType(LIZ());
        params.setFromType(0);
        return true;
    }

    @Override // X.InterfaceC2243071Ck2
    public final C2243061Ck1 LIZLLL(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
        String str;
        Intrinsics.checkNotNullParameter(notice, "notice");
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        String str2 = null;
        if (c2242301Cin == null) {
            return null;
        }
        Aweme aweme = c2242301Cin.getAweme();
        User user = c2242301Cin.getUser();
        int sceneType = getSceneType();
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "enter_method", getEnterMethod());
        if (c2243081Ck3 != null) {
            str = c2243081Ck3.LIZJ;
        } else {
            str = null;
        }
        bundle.putString("ref_text", str);
        if (c2243081Ck3 != null) {
            str2 = c2243081Ck3.LIZLLL;
        }
        bundle.putString("schema", str2);
        return new C2243061Ck1(aweme, user, sceneType, bundle);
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
    public void LJI(BaseNotice baseNotice, Aweme aweme, Bundle bundle) {
        C2242981Cjt.LIZJ(baseNotice, aweme, bundle);
    }
}
