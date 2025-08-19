package X;

import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VBW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VBW extends AndroidViewModel {
    public BaseAccountLoginFragment a;
    public OneLoginPhoneBean b;
    public final MutableLiveData<AccountActionState> c;
    public final MutableLiveData<String> d;
    public boolean e;
    public String f;

    public final OneLoginPhoneBean Yk1() {
        OneLoginPhoneBean oneLoginPhoneBean = this.b;
        if (oneLoginPhoneBean != null) {
            return oneLoginPhoneBean;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoneInfo");
        return null;
    }

    public final void Zk1() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", this.f);
        c793650Uy0.LJFF("login_suggest_method", "one_click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_guide_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginViewModel", "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginViewModel", "mobLoginGuideClick", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VBW(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.f = "";
    }

    public final void bl1(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("one key login isCarrierMask == ");
        sb.append(z);
        AccountLog.LIZJ("one_key_phone_info", StringBuilderCache.release(sb));
        AccountActionState value = this.c.getValue();
        AccountActionState accountActionState = AccountActionState.LOADING;
        if (value != accountActionState) {
            this.c.setValue(accountActionState);
        }
        BaseAccountLoginFragment baseAccountLoginFragment = null;
        if (C212400l5.LIZ) {
            OneLoginPhoneBean oneLoginPhoneBeanYk1 = Yk1();
            if (z) {
                oneLoginPhoneBeanYk1.getMobile();
            }
            BaseAccountLoginFragment baseAccountLoginFragment2 = this.a;
            if (baseAccountLoginFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            } else {
                baseAccountLoginFragment = baseAccountLoginFragment2;
            }
            NetworkHelper.LJIILIIL(baseAccountLoginFragment, Step.ONE_KEY_LOGIN, Scene.LOGIN, oneLoginPhoneBeanYk1).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 176), 54)).doOnComplete(new AActionS583S0100000_19(this, 33)).LJIIL();
            return;
        }
        OneLoginPhoneBean oneLoginPhoneBeanYk12 = Yk1();
        if (z) {
            BaseAccountLoginFragment baseAccountLoginFragment3 = this.a;
            if (baseAccountLoginFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            } else {
                baseAccountLoginFragment = baseAccountLoginFragment3;
            }
            NetworkHelper.LJIJJ(baseAccountLoginFragment, oneLoginPhoneBeanYk12, Scene.LOGIN, Step.ONE_KEY_LOGIN).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 177), 54)).doOnComplete(new AActionS583S0100000_19(this, 34)).LJIIL();
            return;
        }
        BaseAccountLoginFragment baseAccountLoginFragment4 = this.a;
        if (baseAccountLoginFragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
        } else {
            baseAccountLoginFragment = baseAccountLoginFragment4;
        }
        NetworkHelper.LJIJI(baseAccountLoginFragment, oneLoginPhoneBeanYk12).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 178), 54)).doOnComplete(new AActionS583S0100000_19(this, 35)).LJIIL();
    }

    public final void al1(boolean z, boolean z2) {
        Object obj;
        String str;
        String str2;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountLoginFragment baseAccountLoginFragment = this.a;
        if (baseAccountLoginFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountLoginFragment = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("login_method", "one_click");
        pairArr[1] = TuplesKt.to("carrier", Yk1().getFromMobLabel());
        String str3 = "0";
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_intermediate_process", obj);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (z && !C212400l5.LIZ) {
            mapHashMapOf.put("trust_one_click_is_show", ProfileManager.VERSION);
            mapHashMapOf.put("platform", "carrier_mask_login");
            mapHashMapOf.put("carrier_verify_type", "mask");
        } else {
            mapHashMapOf.put("platform", "carrier_one_click");
            mapHashMapOf.put("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
            if (!OneKeyLoginUtils.LJI()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            mapHashMapOf.put("carrier_token_is_cache", str);
            mapHashMapOf.put("carrier_token_cache_source", OneKeyLoginUtils.LIZJ());
            if (!OneKeyLoginUtils.LJFF()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            mapHashMapOf.put("carrier_token_cache_is_prefetching", str2);
            if (C212400l5.LIZ) {
                str3 = ProfileManager.VERSION;
            }
            mapHashMapOf.put("is_integrated_carrier", str3);
        }
        baseAccountLoginFragment.appendCommonParams(c793650Uy0, mapHashMapOf);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
    }
}
