package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V5I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5I {
    public static final <T extends C0V1A> JSONObject LIZJ(C0V19<T> c0v19) {
        T t2;
        JSONObject jSONObject;
        if (c0v19 != null && (t2 = c0v19.LIZ) != null && (jSONObject = t2.LIZLLL) != null) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
        }
        return null;
    }

    public static final String LIZLLL(BaseAccountFlowFragment baseAccountFlowFragment) {
        String string;
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        Bundle arguments = baseAccountFlowFragment.getArguments();
        if (arguments == null || (string = arguments.getString("set_password_scene")) == null) {
            return "";
        }
        return string;
    }

    public static final boolean LJ(BaseAccountFlowFragment baseAccountFlowFragment) {
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        if (LJFF(baseAccountFlowFragment) && C799130VGi.LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(BaseAccountFlowFragment baseAccountFlowFragment) {
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        Bundle arguments = baseAccountFlowFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("oversea_login_style");
        }
        return false;
    }

    public static final int LJIIIZ(BaseLoginMethod baseLoginMethod) {
        LoginMethodName loginMethodName;
        if (baseLoginMethod != null) {
            loginMethodName = baseLoginMethod.getLoginMethodName();
        } else {
            loginMethodName = null;
        }
        if (loginMethodName != null) {
            int i = C799240VGt.LIZ[loginMethodName.ordinal()];
            int i2 = 1;
            if (i != 1 && i != 2) {
                i2 = 3;
                if (i != 3) {
                    if (i != 4) {
                    }
                } else {
                    return 2;
                }
            }
            return i2;
        }
        return -1;
    }

    public static void LJI(BaseAccountFlowFragment baseAccountFlowFragment) {
        int value;
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        Bundle arguments = baseAccountFlowFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (IMExtensionsKt.isNonNullOrEmpty("")) {
            arguments.putString("email", "");
        }
        arguments.putString("email_type", "common");
        if (LJ(baseAccountFlowFragment)) {
            value = Step.EMAIL_SMS_LOGIN.getValue();
        } else {
            value = Step.EMAIL_PASSWORD_LOGIN.getValue();
        }
        arguments.putInt("next_page_need_to_jump", value);
        baseAccountFlowFragment.notifyResult(arguments, 1);
    }

    public static final void LIZ(BaseAccountFlowFragment baseAccountFlowFragment, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle arguments = baseAccountFlowFragment.getArguments();
        if (arguments != null) {
            C1837340xnt.LIZJ(arguments, "bind_conflict_error_extra_mob", params);
        }
    }

    public static final void LIZIZ(BaseAccountFlowFragment baseAccountFlowFragment, C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (((String) baseAccountFlowFragment.j.getValue()).length() > 0) {
            builder.LIZLLL("notify_reason", (String) baseAccountFlowFragment.j.getValue());
        }
    }

    public static final void LJIIJ(int i, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        ((C0V5N) ViewModelProviders.of(fragmentActivity).get(C0V5N.class)).a.postValue(Integer.valueOf(i));
        ((C0V5N) ViewModelProviders.of(fragmentActivity).get(C0V5N.class)).b.postValue(Integer.valueOf(i));
    }

    public static final void LJII(BaseAccountFlowFragment baseAccountFlowFragment, Step nextStep, Boolean bool, Boolean bool2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(baseAccountFlowFragment, "<this>");
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bool != null) {
            bundle.putBoolean("before_jump_finish_current", bool.booleanValue());
        }
        if (bool2 != null) {
            bundle.putBoolean("can_back_to_last_page", bool2.booleanValue());
        }
        bundle.putInt("next_page_need_to_jump", nextStep.getValue());
        baseAccountFlowFragment.notifyResult(bundle, 1);
    }
}
