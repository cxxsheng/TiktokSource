package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162590gFa {
    public static void LIZ(SearchResultParam param, SearchIntermediateViewModel searchIntermediateViewModel) {
        NextLiveData<Boolean> nextLiveDataBl1;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!SearchInputBarAiConfig.LIZ().getEnable()) {
            return;
        }
        if (param.getDeepThinkPre() != -1) {
            param.setDeepThink(param.getDeepThinkPre());
            return;
        }
        String searchFrom = param.getSearchFrom();
        if (searchFrom == null) {
            return;
        }
        switch (searchFrom.hashCode()) {
            case -1882741760:
                if (!searchFrom.equals("normal_search") || searchIntermediateViewModel == null) {
                    return;
                }
                if (searchIntermediateViewModel.Fl1()) {
                    NextLiveData<Boolean> nextLiveDataAl1 = searchIntermediateViewModel.al1();
                    if (nextLiveDataAl1 == null || !Intrinsics.areEqual(nextLiveDataAl1.getValue(), Boolean.TRUE)) {
                        return;
                    }
                    param.setDeepThink(1);
                    return;
                }
                NextLiveData<Boolean> nextLiveDataBl12 = searchIntermediateViewModel.bl1();
                if (nextLiveDataBl12 == null || !Intrinsics.areEqual(nextLiveDataBl12.getValue(), Boolean.TRUE)) {
                    return;
                }
                param.setDeepThink(1);
                return;
            case -710131922:
                if (!searchFrom.equals("search_sug")) {
                    return;
                }
                break;
            case -274665417:
                if (!searchFrom.equals("voice_input_middle_page")) {
                    return;
                }
                break;
            case 36581392:
                if (!searchFrom.equals("default_search_keyword")) {
                    return;
                }
                break;
            default:
                return;
        }
        if (searchIntermediateViewModel == null || (nextLiveDataBl1 = searchIntermediateViewModel.bl1()) == null || !Intrinsics.areEqual(nextLiveDataBl1.getValue(), Boolean.TRUE)) {
            return;
        }
        param.setDeepThink(1);
    }
}
