package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0t6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1656750t6c {
    void J0();

    void LJLIL(ICommonHorizonView iCommonHorizonView, Aweme aweme, Function0<Boolean> function0);

    void LJLLL();

    void LLJJJJLIIL(long j);

    void LLZIL(Aweme aweme, Function0<Boolean> function0);

    View getContainer();

    void onPageScrollStateChanged(int i);

    void updatePosition(int i);
}
