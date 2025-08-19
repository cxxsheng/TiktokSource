package com.bytedance.android.livesdk.drawer;

import X.C06WE;
import X.C06WP;
import X.C0B39;
import X.C1621630sBy;
import X.C286060B2z;
import Y.AObjectS146S0100000_6;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.drawer.LiveSingleDrawerDialog;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LiveSingleDrawerDialog extends BaseDialogFragment {
    public static final C0B39 Companion = new Object() { // from class: X.0B39
    };
    public Bundle mArgs;
    public DataCenter mDataCenter;
    public final float mDialogWidth = 112.0f;
    public DrawCleanScreenViewModel mDrawCleanScreenViewModel;
    public Fragment mPanelFragment;
    public View mRootView;
    public C286060B2z mSingleDrawViewModel;

    private final void registerLiveData() {
        NextLiveData<Boolean> nextLiveData;
        C286060B2z c286060B2z = this.mSingleDrawViewModel;
        if (c286060B2z != null && (nextLiveData = c286060B2z.f) != null) {
            nextLiveData.observe(this, new AObjectS146S0100000_6(this, 92));
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DrawCleanScreenViewModel drawCleanScreenViewModel = this.mDrawCleanScreenViewModel;
        if (drawCleanScreenViewModel != null) {
            drawCleanScreenViewModel.al1();
        }
        C286060B2z c286060B2z = this.mSingleDrawViewModel;
        if (c286060B2z != null) {
            c286060B2z.Yk1(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = C1621630sBy.LIZJ(this.mDialogWidth);
                attributes.height = -1;
                attributes.gravity = 5;
            }
            if (window != null) {
                window.setAttributes(attributes);
            }
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120c1b);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mSingleDrawViewModel = (C286060B2z) ViewModelProviders.of(activity).get(C286060B2z.class);
            this.mDrawCleanScreenViewModel = (DrawCleanScreenViewModel) ViewModelProviders.of(activity).get(DrawCleanScreenViewModel.class);
        }
        registerLiveData();
        C286060B2z c286060B2z = this.mSingleDrawViewModel;
        if (c286060B2z != null) {
            if (c286060B2z.i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                IRoomService iRoomService = (IRoomService) ServiceManager.LJIIJ(IRoomService.class);
                FragmentActivity activity2 = getActivity();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("LIVE_DRAW_DIALOG_OPEN_SEARCH", true);
                iRoomService.openDrawer(activity2, true, bundle2, null);
                return;
            }
            if (c286060B2z == null || !c286060B2z.j) {
                return;
            }
            IRoomService iRoomService2 = (IRoomService) ServiceManager.LJIIJ(IRoomService.class);
            FragmentActivity activity3 = getActivity();
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("LIVE_DRAW_DIALOG_OPEN_HISTORY", true);
            iRoomService2.openDrawer(activity3, true, bundle3, null);
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IHostFeed iHostFeed = (IHostFeed) ServiceManager.getService(IHostFeed.class);
        DataCenter dataCenter = this.mDataCenter;
        Fragment fragmentCreateSingleDrawerFeedFragment = null;
        if (dataCenter != null) {
            dataCenter.get("data_room", (String) null);
        }
        if (iHostFeed != null) {
            fragmentCreateSingleDrawerFeedFragment = iHostFeed.createSingleDrawerFeedFragment();
        }
        this.mPanelFragment = fragmentCreateSingleDrawerFeedFragment;
        if (fragmentCreateSingleDrawerFeedFragment != null) {
            fragmentCreateSingleDrawerFeedFragment.setArguments(this.mArgs);
        }
        C286060B2z c286060B2z = this.mSingleDrawViewModel;
        if (c286060B2z != null && (c286060B2z.j || c286060B2z.i)) {
            View view2 = this.mRootView;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0B37
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveSingleDrawerDialog liveSingleDrawerDialog = this.a;
                        Fragment fragment = liveSingleDrawerDialog.mPanelFragment;
                        if (fragment != null && !fragment.isAdded()) {
                            FragmentTransaction fragmentTransactionBeginTransaction = liveSingleDrawerDialog.getChildFragmentManager().beginTransaction();
                            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                            fragmentTransactionBeginTransaction.add(R.id.ydr, fragment);
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        }
                    }
                }, 200L);
            }
        } else {
            Fragment fragment = this.mPanelFragment;
            if (fragment != null && !fragment.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.ydr, fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        C286060B2z c286060B2z2 = this.mSingleDrawViewModel;
        if (c286060B2z2 != null) {
            c286060B2z2.j = false;
            c286060B2z2.i = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ab3, viewGroup, false);
        C06WE.LIZ.LIZIZ(new C06WP(this.mDrawCleanScreenViewModel));
        DrawCleanScreenViewModel drawCleanScreenViewModel = this.mDrawCleanScreenViewModel;
        if (drawCleanScreenViewModel != null) {
            drawCleanScreenViewModel.bl1();
        }
        return this.mRootView;
    }
}
