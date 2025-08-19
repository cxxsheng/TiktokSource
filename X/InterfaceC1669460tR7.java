package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.control.speed.module.FeedLongPressFastSpeedModule;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedLockOrientation;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedModeSource;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedTipsStyle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Pair;

/* renamed from: X.0tR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1669460tR7 {
    boolean LIZ();

    void LIZIZ(FragmentActivity fragmentActivity, String str, LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer);

    boolean LIZJ(Aweme aweme, String str);

    boolean LIZLLL(Aweme aweme, String str);

    C1656370t60 LJ(FragmentActivity fragmentActivity, String str);

    void LJFF();

    void LJI(FragmentActivity fragmentActivity, String str, C781220Udx c781220Udx, C781220Udx c781220Udx2);

    void LJII();

    boolean LJIIIIZZ(Context context, String str);

    String LJIIIZ(Aweme aweme, String str);

    String LJIIJ(Aweme aweme, String str);

    boolean LJIIJJI(Aweme aweme, Aweme aweme2, String str);

    LongPressFastSpeedLockOrientation LJIIL();

    boolean LJIILIIL(Aweme aweme, String str);

    boolean LJIILJJIL(VideoItemParams videoItemParams);

    void LJIILL();

    void LJIILLIIL(String str);

    CharSequence LJIIZILJ(Context context, Aweme aweme, boolean z);

    FeedLongPressFastSpeedModule LJIJ(View view);

    void LJIJI(LongPressFastSpeedModeSource longPressFastSpeedModeSource, boolean z);

    boolean LJIJJ(Aweme aweme, Context context, float f, float f2, String str, String str2, boolean z);

    LongPressFastSpeedTipsStyle LJIJJLI();
}
