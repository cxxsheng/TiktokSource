package X;

import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0c15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999840c15 {
    public final String LIZ;
    public final IBaseListFragmentPanel LIZIZ;

    @Subscribe
    public final void onPageChange(C1679660thZ e) {
        C0PL8 c0pl8;
        Intrinsics.checkNotNullParameter(e, "e");
        if (Intrinsics.areEqual(e.LIZJ, this.LIZIZ)) {
            if (e.LIZ == 1) {
                c0pl8 = new C0PL8("__dopFragmentOnPageResume");
            } else {
                c0pl8 = new C0PL8("__dopFragmentOnPagePause");
            }
            C999870c18.LIZ(new C999850c16(c0pl8, CollectionsKt__CollectionsJVMKt.listOf(this.LIZ), 4));
        }
    }

    public C999840c15(NearbyFullScreenFragmentPanel fragment, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = scene;
        this.LIZIZ = fragment;
    }
}
