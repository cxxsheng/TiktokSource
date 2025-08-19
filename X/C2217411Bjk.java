package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;

/* renamed from: X.1Bjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217411Bjk extends ViewModel {
    public final NextLiveData<Integer> a = new NextLiveData<>(Integer.valueOf(C2217291BjY.LIZJ().getInt("theme", 1)));
    public final NextLiveData<Integer> b = new NextLiveData<>(Integer.valueOf(C2217291BjY.LIZJ().getInt("font_size", 21)));
    public final NextLiveData<Integer> c = new NextLiveData<>(Integer.valueOf(C2217291BjY.LIZJ().getInt("page_turn_mode", 4)));
}
