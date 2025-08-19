package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0LDA, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LDA {
    Single<Boolean> LIZ(ShareDataWrapService shareDataWrapService);

    Single<ShareDataWrapService> LIZIZ(ShareDataWrapService shareDataWrapService, InterfaceC544500LGz interfaceC544500LGz);

    void LIZJ(C0LFF c0lff);

    void LIZLLL(FragmentActivity fragmentActivity, ShareDataWrapService shareDataWrapService, ShareContext shareContext, String str, AsyncAVService asyncAVService, InterfaceC544500LGz interfaceC544500LGz, Function1 function1, Function1 function12);

    Single<ShareDataWrapService> LJ(ShareDataWrapService shareDataWrapService);

    boolean LJFF();

    Single<C543730LEa> LJI(C0LFF c0lff);

    boolean LJII(C0LFF c0lff);

    boolean LJIIIIZZ(C0LFF c0lff);

    void LJIIIZ(int i, VideoComposer videoComposer, ShareDataWrapService shareDataWrapService);

    boolean LJIIJ();

    void LJIIJJI(Bundle bundle, C0LFF c0lff);

    Single<ShareDataWrapService> LJIIL(ShareDataWrapService shareDataWrapService);

    Single<Boolean> LJIILIIL(ShareDataWrapService shareDataWrapService);

    void LJIILJJIL(int i, Creation creation, ShareDataWrapService shareDataWrapService);

    boolean LJIILL(ShareDataWrapService shareDataWrapService);

    C0LG1 LJIILLIIL(C0LFF c0lff);

    Single<ShareDataWrapService> LJIIZILJ(ShareDataWrapService shareDataWrapService);
}
