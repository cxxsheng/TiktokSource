package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.moment.MomentTabOfflineHintLimitCount;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0tfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678270tfK extends ViewModel {
    public final Map<String, Boolean> a = new LinkedHashMap();
    public final QArchLiveData<Boolean> b;

    public C1678270tfK() {
        QArchLiveData<Boolean> qArchLiveData = new QArchLiveData<>();
        this.b = qArchLiveData;
        qArchLiveData.setValue(Boolean.valueOf(Yk1()));
    }

    public final boolean Yk1() {
        boolean zBooleanValue;
        Boolean needTips;
        Map<String, Boolean> map = this.a;
        String curUserId = AccountProxyService.userService().getCurUserId();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objValueOf = linkedHashMap.get(curUserId);
        if (objValueOf == null) {
            SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
            if (socialFamiliarSettingData != null && (needTips = socialFamiliarSettingData.getNeedTips()) != null) {
                zBooleanValue = needTips.booleanValue();
            } else {
                zBooleanValue = false;
            }
            objValueOf = Boolean.valueOf(zBooleanValue);
            linkedHashMap.put(curUserId, objValueOf);
        }
        if (!((Boolean) objValueOf).booleanValue() || C430801fD.LIZ().getBoolean("exit", false) || C430801fD.LIZ().getInt("count", 0) >= ((Number) MomentTabOfflineHintLimitCount.LIZ.getValue()).intValue() || TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            return false;
        }
        return true;
    }
}
