package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.NearbyGroupBuyCardActionHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985910bec {
    public final InterfaceC973680bKt LIZ;
    public final InterfaceC985880beZ LIZIZ;
    public final InterfaceC988160biF LIZJ;
    public final INearbyC2PlayStateListener LIZLLL;
    public final C985670beE LJ;
    public final Fragment LJFF;
    public final LifecycleOwner LJI;
    public final ArrayList<AbstractC988070bi6> LJII;
    public final RecyclerView LJIIIIZZ;
    public final InterfaceC980900bWX LJIIIZ;
    public InterfaceC985870beY LJIIJ;
    public C985950beg LJIIJJI;

    public C985910bec(InterfaceC973680bKt c2Context, NearbyGroupBuyCardActionHandler nearbyGroupBuyCardActionHandler, InterfaceC988160biF onDisplayListener, NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy, C985670beE sizeConfig, ArrayList visibleHolderList, RecyclerView recyclerView, InterfaceC980900bWX interfaceC980900bWX, NearbyC2Feed nearbyC2Feed, int i) {
        C1B2O fragment;
        C990460blx lifecycleOwner;
        nearbyGroupBuyCardActionHandler = (i & 2) != 0 ? null : nearbyGroupBuyCardActionHandler;
        nearbyC2FeedPlayStrategy = (i & 8) != 0 ? null : nearbyC2FeedPlayStrategy;
        if ((i & 32) != 0) {
            fragment = c2Context.getFragment();
        } else {
            fragment = null;
        }
        if ((i & 64) != 0) {
            lifecycleOwner = c2Context.getLifecycleOwner();
        } else {
            lifecycleOwner = null;
        }
        visibleHolderList = (i & 128) != 0 ? new ArrayList() : visibleHolderList;
        recyclerView = (i & 256) != 0 ? null : recyclerView;
        interfaceC980900bWX = (i & 512) != 0 ? null : interfaceC980900bWX;
        nearbyC2Feed = (i & 1024) != 0 ? null : nearbyC2Feed;
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(onDisplayListener, "onDisplayListener");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(visibleHolderList, "visibleHolderList");
        this.LIZ = c2Context;
        this.LIZIZ = nearbyGroupBuyCardActionHandler;
        this.LIZJ = onDisplayListener;
        this.LIZLLL = nearbyC2FeedPlayStrategy;
        this.LJ = sizeConfig;
        this.LJFF = fragment;
        this.LJI = lifecycleOwner;
        this.LJII = visibleHolderList;
        this.LJIIIIZZ = recyclerView;
        this.LJIIIZ = interfaceC980900bWX;
        this.LJIIJ = nearbyC2Feed;
        this.LJIIJJI = null;
    }
}
