package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099S, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099S {
    public static boolean LIZ(SearchAiViewModel searchAiViewModel) {
        MutableLiveData<Boolean> mutableLiveData;
        UserModelConfig userModelConfig;
        if (C099T.LIZ() || searchAiViewModel == null || (mutableLiveData = searchAiViewModel.k) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) || searchAiViewModel == null || (userModelConfig = searchAiViewModel.l) == null || !Intrinsics.areEqual(userModelConfig.getAigcModelEnable(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
