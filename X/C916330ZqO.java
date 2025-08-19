package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* renamed from: X.0ZqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916330ZqO extends C1627510sLS {
    public final MutableLiveData<C0ZU8> b = new MutableLiveData<>(C0ZUA.LIZIZ);
    public int c;
    public int d;

    public static String Zk1(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 100 ? "unknown" : "scroll" : "xtab_inner" : "bottom_tab" : "top_tab" : "profile" : LiveAudienceAvatarConfig.DEFAULT;
    }
}
