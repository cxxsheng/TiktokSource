package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Laa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549810Laa {
    public static final void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Zk1(new C549800LaZ(), C549800LaZ.class);
        C1727080uw3 c1727080uw3 = (C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class);
        Object objYk1 = ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Yk1(C549800LaZ.class);
        if (objYk1 != null) {
            c1727080uw3.Zk1(new BatchUrlListUseCase((C549800LaZ) objYk1), BatchUrlListUseCase.class);
            C1727080uw3 c1727080uw32 = (C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class);
            C0LYA c0lya = C0LYA.a;
            Intrinsics.checkNotNull(c0lya, "null cannot be cast to non-null type kotlin.Any");
            c1727080uw32.Zk1(c0lya, C0LYA.class);
            C1727080uw3 c1727080uw33 = (C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class);
            C548790LXm c548790LXm = C548790LXm.LIZ;
            Intrinsics.checkNotNull(c548790LXm, "null cannot be cast to non-null type kotlin.Any");
            c1727080uw33.Zk1(c548790LXm, C548790LXm.class);
            ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Zk1(new FetchThemeUseCase(), FetchThemeUseCase.class);
            ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Zk1(new C549840Lad(), C549840Lad.class);
            C1727080uw3 c1727080uw34 = (C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class);
            Object objYk12 = ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Yk1(BatchUrlListUseCase.class);
            if (objYk12 != null) {
                BatchUrlListUseCase batchUrlListUseCase = (BatchUrlListUseCase) objYk12;
                Object objYk13 = ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Yk1(FetchThemeUseCase.class);
                if (objYk13 != null) {
                    c1727080uw34.Zk1(new ConvChatThemeBusiness(batchUrlListUseCase, (FetchThemeUseCase) objYk13), ConvChatThemeBusiness.class);
                    C1727080uw3 c1727080uw35 = (C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class);
                    Object objYk14 = ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Yk1(ConvChatThemeBusiness.class);
                    if (objYk14 != null) {
                        ConvChatThemeBusiness convChatThemeBusiness = (ConvChatThemeBusiness) objYk14;
                        Object objYk15 = ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).Yk1(C549840Lad.class);
                        if (objYk15 != null) {
                            c1727080uw35.Zk1(new ConvChatThemeViewModel(convChatThemeBusiness, (C549840Lad) objYk15), ConvChatThemeViewModel.class);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.SetThemeUseCase");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness");
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchUrlListUseCase");
    }
}
