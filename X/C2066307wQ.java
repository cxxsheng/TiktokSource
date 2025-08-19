package X;

import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoTipsViewModel;

/* renamed from: X.07wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2066307wQ {
    public static LongVideoTipsViewModel LIZ(C1025120cfr c1025120cfr) {
        if (c1025120cfr != null && c1025120cfr.getActivity() != null) {
            return (LongVideoTipsViewModel) ViewModelProviders.of(c1025120cfr).get(LongVideoTipsViewModel.class);
        }
        return new LongVideoTipsViewModel();
    }
}
