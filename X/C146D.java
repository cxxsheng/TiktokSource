package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.146D, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C146D {
    String LIZ();

    Object LIZIZ();

    C21615119bm LIZLLL();

    InterfaceC1564960qiZ LJ();

    Surface LJFF();

    BaseAdFeedComponent LJI(InterfaceC944310aZW interfaceC944310aZW);

    int LJII();

    Handler LJIIIIZZ(int i, Function1<? super Message, Unit> function1);

    C191X LJIIIZ();

    Aweme getAweme();

    Context getContext();

    String getEventType();

    Fragment getFragment();

    int getPageType();

    View getRootView();
}
