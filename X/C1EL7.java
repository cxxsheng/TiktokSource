package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.drawer.LiveDrawerLayout;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EL7, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EL7 {
    public final Context LIZ;
    public final Activity LIZIZ;
    public final FragmentManager LIZJ;
    public final DataCenter LIZLLL;
    public final List<? extends DrawerLayout.DrawerListener> LJ;
    public final Bundle LJFF;
    public final C1ELE LJI;
    public LiveDrawerLayout LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public Fragment LJIIJ;
    public Fragment LJIIJJI;
    public Fragment LJIIL;
    public DouyinLoadingLayout LJIILIIL;
    public View LJIILJJIL;
    public RelativeLayout LJIILL;
    public boolean LJIILLIIL;
    public RelativeLayout LJIIZILJ;
    public View LJIJ;
    public final C1ELA LJIJI;

    public static float LIZ(float f) {
        if (PadConfigUtils.LIZJ()) {
            return (C1621630sBy.LJJIJ(ScreenUtils.getScreenWidth()) - 358.0f) - f;
        }
        return 0.0f;
    }

    public final void LIZIZ(Fragment fragment, Fragment fragment2) {
        boolean z;
        if (fragment2 == null) {
            return;
        }
        if (this.LJIIL != fragment2) {
            this.LJIIL = fragment2;
            FragmentTransaction fragmentTransactionBeginTransaction = this.LIZJ.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            if (!fragment2.isAdded()) {
                if (fragment != null && fragment.isAdded()) {
                    fragmentTransactionBeginTransaction.hide(fragment);
                }
                fragmentTransactionBeginTransaction.add(R.id.s2i, fragment2);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                if (fragment != null && fragment.isAdded()) {
                    fragmentTransactionBeginTransaction.hide(fragment);
                }
                fragmentTransactionBeginTransaction.show(fragment2);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        ActivityResultCaller activityResultCaller = this.LJIIJJI;
        if (activityResultCaller instanceof C1ELD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.live.search.api.ILiveSearchFragment");
            C1ELD c1eld = (C1ELD) activityResultCaller;
            if (this.LJIIL == this.LJIIJJI) {
                z = true;
            } else {
                z = false;
            }
            c1eld.Ga(z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1ELA] */
    public C1EL7(Context context, FragmentActivity fragmentActivity, FragmentManager fragmentManager, DataCenter dataCenter, List list, Bundle bundle, C1ELE containerCallBack) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(containerCallBack, "containerCallBack");
        this.LIZ = context;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = fragmentManager;
        this.LIZLLL = dataCenter;
        this.LJ = list;
        this.LJFF = bundle;
        this.LJI = containerCallBack;
        this.LJIJI = new DrawerLayout.SimpleDrawerListener() { // from class: X.1ELA
            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerOpened(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                ALogger.i("LiveDrawerContainerDialog", "ondrawerOpened");
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerClosed(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ALogger.i("LiveDrawerContainerDialog", "ondrawerClosed");
                this.LIZ.LJI.closeContainer();
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerStateChanged(int i) {
                LiveDrawerLayout liveDrawerLayout;
                if (i == 0 && (liveDrawerLayout = this.LIZ.LJII) != null && liveDrawerLayout.isDrawerOpen(8388613) && !this.LIZ.LJI.isDrawerShowing()) {
                    LiveDrawerLayout liveDrawerLayout2 = this.LIZ.LJII;
                    if (liveDrawerLayout2 != null) {
                        liveDrawerLayout2.closeDrawer(8388613);
                    }
                    this.LIZ.LJI.closeContainer();
                }
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerSlide(View drawerView, float f) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                View view = this.LIZ.LJIILJJIL;
                if (view != null) {
                    view.setAlpha(f);
                }
            }
        };
    }
}
