package X;

import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551180Lcn {
    public final C551220Lcr LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C0LOW LIZLLL;
    public final C0LOW LJ;
    public final C550700Lc1 LJFF;
    public final List<C0LOV> LJI;
    public final InterfaceC551310Ld0 LJII;
    public final C551210Lcq LJIIIIZZ;
    public final C034C LJIIIZ;

    public /* synthetic */ C551180Lcn() {
        this(new C551220Lcr(true, true), true, true, new DefaultTopNavigationStyle(null, null, 3), C546340LOb.LIZ, new C550700Lc1(0), CollectionsKt__CollectionsKt.emptyList(), C551230Lcs.a, new C551210Lcq(), new C034C(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C551180Lcn(C551220Lcr profileConfig, boolean z, boolean z2, C0LOW topNavigationStyle, C0LOW bottomNavigationStyle, C550700Lc1 statusViewStyle, List<? extends C0LOV> viewExtensions, InterfaceC551310Ld0 animationStyle, C551210Lcq dragExitConfig, C034C feedConfig) {
        Intrinsics.checkNotNullParameter(profileConfig, "profileConfig");
        Intrinsics.checkNotNullParameter(topNavigationStyle, "topNavigationStyle");
        Intrinsics.checkNotNullParameter(bottomNavigationStyle, "bottomNavigationStyle");
        Intrinsics.checkNotNullParameter(statusViewStyle, "statusViewStyle");
        Intrinsics.checkNotNullParameter(viewExtensions, "viewExtensions");
        Intrinsics.checkNotNullParameter(animationStyle, "animationStyle");
        Intrinsics.checkNotNullParameter(dragExitConfig, "dragExitConfig");
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
        this.LIZ = profileConfig;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = topNavigationStyle;
        this.LJ = bottomNavigationStyle;
        this.LJFF = statusViewStyle;
        this.LJI = viewExtensions;
        this.LJII = animationStyle;
        this.LJIIIIZZ = dragExitConfig;
        this.LJIIIZ = feedConfig;
    }
}
