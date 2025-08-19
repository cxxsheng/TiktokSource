package X;

import android.app.Activity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569530qpw {
    @JvmStatic
    public static final boolean LIZ(int i, int i2, String refer) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (i == 5 && CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.TYPE_PHOTO, "name", "general_search"}).contains(refer) && i2 > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final C1569520qpv LIZIZ(final Activity activity, final Aweme aweme, final String methodFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(methodFrom, "methodFrom");
        final AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null) {
            return null;
        }
        final C1569520qpv c1569520qpv = new C1569520qpv();
        awemeRawAdLIZIZ.getWebTitle();
        IProfileDependentComponentService iProfileDependentComponentServiceLJIJ = ProfileDependentComponentImpl.LJIJ();
        final InterfaceC2264051Dcm interfaceC2264051DcmLIZIZ = iProfileDependentComponentServiceLJIJ.LIZIZ();
        if (aweme.getAuthor() != null) {
            final User author = aweme.getAuthor();
            User author2 = aweme.getAuthor();
            Intrinsics.checkNotNull(author2);
            author2.getTotalFavorited();
            aweme.getUserDigg();
            Intrinsics.checkNotNull(author);
            c1569520qpv.LIZJ = author.getFollowerCount();
            c1569520qpv.LIZ = author.getNickname();
            c1569520qpv.LJFF = C196Y.LIZIZ.LIZJ();
            c1569520qpv.LJI = author;
            c1569520qpv.LJIIIIZZ = new Runnable() { // from class: X.0qpx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//user/profile");
                    smartRouteBuildRoute.withParam("uid", author.getUid());
                    smartRouteBuildRoute.withParam("sec_user_id", author.getSecUid());
                    smartRouteBuildRoute.withParam("enter_from", "native_external_url");
                    smartRouteBuildRoute.withParam("source_aid", String.valueOf(awemeRawAdLIZIZ.getCreativeId()));
                    smartRouteBuildRoute.open();
                    c1569520qpv.getClass();
                    interfaceC2264051DcmLIZIZ.LJIIJJI(aweme);
                }
            };
            c1569520qpv.LJIIIZ = new Runnable() { // from class: X.0qq0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1569520qpv.getClass();
                    interfaceC2264051DcmLIZIZ.LJFF(aweme);
                }
            };
            User author3 = aweme.getAuthor();
            Intrinsics.checkNotNull(author3);
            c1569520qpv.LIZIZ = author3.getAvatarThumb();
        }
        c1569520qpv.LIZLLL = awemeRawAdLIZIZ.getRealUserProfileAdType();
        c1569520qpv.LJ = new Runnable() { // from class: X.0cso
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1033090csi.LIZ.LIZ().LJIILLIIL(activity, aweme.getAid(), methodFrom);
            }
        };
        new ALambdaS922S0100000_38(iProfileDependentComponentServiceLJIJ, 64);
        return c1569520qpv;
    }
}
