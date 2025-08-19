package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;

/* renamed from: X.0KHZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KHZ {
    public static boolean LIZ(CharSequence charSequence, SearchIntermediateViewModel searchIntermediateViewModel) {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        if (TextUtils.isEmpty(charSequence) || (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0)) {
            return false;
        }
        return true;
    }
}
