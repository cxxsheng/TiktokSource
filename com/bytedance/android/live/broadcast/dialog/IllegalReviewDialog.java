package com.bytedance.android.live.broadcast.dialog;

import X.C07IB;
import X.C1461640o1v;
import X.C1621630sBy;
import X.C2551909sY;
import X.InterfaceC1450950nkg;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.BaseDialogFragmentV2;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.utility.ServiceManager;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;

/* loaded from: classes25.dex */
public class IllegalReviewDialog extends BaseDialogFragmentV2 implements InterfaceC1450950nkg, View.OnClickListener {
    public LinearLayout mBottomImageContainer;
    public TextView mCenterReviewStatusText;
    public RelativeLayout mContentLayout;
    public Context mContext;
    public List<C2551909sY> mCurrentRules;
    public C1461640o1v mIllegalPresenter;
    public boolean mIsViewValid;
    public LoadingStatusView mLoadingStatusView;
    public TextView mReviewTitleText;
    public ProgressBar mReviewTitleTipBar;
    public TextView mReviewTitleTipText;
    public TextView mReviewWaitingQueueText;
    public TextView mReviewWaitingTimeText;
    public View mRootView;

    private void initEvents() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public boolean isViewValid() {
        return this.mIsViewValid;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mIsViewValid = false;
        LoadingStatusView loadingStatusView = this.mLoadingStatusView;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
    }

    private void initViews() {
        this.mContentLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.content_layout);
        this.mReviewTitleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.kmn);
        this.mReviewTitleTipText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.kmf);
        this.mReviewTitleTipBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.kme);
        this.mReviewWaitingQueueText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._476_res_0x7f0aca0d);
        this.mReviewWaitingTimeText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._477_res_0x7f0aca0e);
        this.mCenterReviewStatusText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.c_7_res_0x7f0a1965);
        this.mBottomImageContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.b80);
        LoadingStatusView loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.pwn);
        this.mLoadingStatusView = loadingStatusView;
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b3d));
        loadingStatusView.setBuilder(c07ibLIZ);
        this.mLoadingStatusView.setVisibility(0);
        this.mLoadingStatusView.LIZLLL();
        this.mLoadingStatusView.setVisibility(0);
        this.mLoadingStatusView.LIZLLL();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIsViewValid = false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        configDialog(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    public void updateReviewTitle(CharSequence charSequence) {
        this.mReviewTitleText.setText(charSequence);
    }

    public void updateReviewTitleTip(CharSequence charSequence) {
        this.mReviewTitleTipText.setText(charSequence);
    }

    public void configDialog(Dialog dialog) {
        if (dialog == null) {
            return;
        }
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(true);
    }

    public void updateContentLayoutView(boolean z) {
        if (z) {
            this.mContentLayout.setVisibility(0);
        } else {
            this.mContentLayout.setVisibility(4);
        }
    }

    private void openLiveConvention(C2551909sY c2551909sY) {
        if (c2551909sY != null && !TextUtils.isEmpty(c2551909sY.LIZ)) {
            ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(getContext(), c2551909sY.LIZ).jump();
        }
    }

    public void configWindow(Window window) {
        if (window == null) {
            return;
        }
        window.setGravity(80);
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            configWindow(window);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C1461640o1v c1461640o1v = this.mIllegalPresenter;
        if (c1461640o1v != null && c1461640o1v.g != 1) {
            c1461640o1v.h = true;
            c1461640o1v.LJJJZ();
        }
        super.onDismiss(dialogInterface);
    }

    public void setTitleTipBarVisibility(boolean z) {
        if (z) {
            this.mReviewTitleTipBar.setVisibility(0);
        } else {
            this.mReviewTitleTipBar.setVisibility(8);
        }
    }

    public void updateLoadingStatusView(boolean z) {
        if (z) {
            this.mLoadingStatusView.setVisibility(0);
            this.mLoadingStatusView.LIZLLL();
        } else {
            this.mLoadingStatusView.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIntValue;
        ViewEventTracker.onViewClick(view);
        if (view instanceof HSImageView) {
            if (view.getTag() != null) {
                iIntValue = ((Integer) view.getTag()).intValue();
            } else {
                iIntValue = -1;
            }
            List<C2551909sY> list = this.mCurrentRules;
            if (list != null && !list.isEmpty() && iIntValue >= 0 && iIntValue < this.mCurrentRules.size()) {
                openLiveConvention(this.mCurrentRules.get(iIntValue));
            }
        }
    }

    public void updateBottomImageInfo(List<C2551909sY> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            this.mBottomImageContainer.setVisibility(0);
            this.mCurrentRules = list;
            if (this.mBottomImageContainer.getChildCount() == this.mCurrentRules.size()) {
                z = true;
            } else {
                z = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mBottomImageContainer);
            }
            for (int i = 0; i < list.size(); i++) {
                C2551909sY c2551909sY = list.get(i);
                if (c2551909sY != null && !TextUtils.isEmpty(c2551909sY.LIZJ)) {
                    addOrUpdateBottomImage(z, i, c2551909sY.LIZJ);
                }
            }
        }
    }

    public static IllegalReviewDialog newInstance(Context context, C1461640o1v c1461640o1v) {
        IllegalReviewDialog illegalReviewDialog = new IllegalReviewDialog();
        illegalReviewDialog.mContext = context;
        illegalReviewDialog.mIllegalPresenter = c1461640o1v;
        return illegalReviewDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mIsViewValid = true;
        C1461640o1v c1461640o1v = this.mIllegalPresenter;
        if (c1461640o1v != null) {
            c1461640o1v.LJJJLZIJ();
        }
    }

    public void updateCenterReviewStatus(boolean z, CharSequence charSequence) {
        if (z) {
            this.mCenterReviewStatusText.setVisibility(0);
            this.mCenterReviewStatusText.setText(charSequence);
        } else {
            this.mCenterReviewStatusText.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3994, viewGroup, false);
        initViews();
        initEvents();
        return this.mRootView;
    }

    private Spannable createWaitingSpannableInfo(String str, int i, int i2) {
        SpannableString spannableString = new SpannableString(str);
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) C1621630sBy.LIZIZ(25.0f));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f06123a));
        spannableString.setSpan(absoluteSizeSpan, i, i2, 18);
        spannableString.setSpan(foregroundColorSpan, i, i2, 18);
        return spannableString;
    }

    public void updateWaitingInfo(boolean z, int i, int i2) {
        if (z) {
            this.mReviewWaitingQueueText.setVisibility(0);
            this.mReviewWaitingQueueText.setText(createWaitingSpannableInfo(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a469, Integer.valueOf(i)), 4, String.valueOf(i).length() + 4));
            this.mReviewWaitingTimeText.setVisibility(0);
            this.mReviewWaitingTimeText.setText(createWaitingSpannableInfo(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a46a, Integer.valueOf(i2)), 4, String.valueOf(i2).length() + 4));
            return;
        }
        this.mReviewWaitingQueueText.setVisibility(4);
        this.mReviewWaitingTimeText.setVisibility(4);
    }

    private void addOrUpdateBottomImage(boolean z, int i, String str) {
        boolean z2;
        int iLIZJ;
        int iLIZJ2;
        if (!z) {
            HSImageView hSImageView = new HSImageView(this.mContext);
            hSImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(C1621630sBy.LIZJ(4.0f));
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(C1621630sBy.LJIJI());
            genericDraweeHierarchyBuilder.setRoundingParams(roundingParamsFromCornersRadius);
            hSImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            boolean z3 = true;
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i != this.mCurrentRules.size() - 1) {
                z3 = false;
            }
            if (z2) {
                iLIZJ = 0;
            } else {
                iLIZJ = C1621630sBy.LIZJ(4.25f);
            }
            if (z3) {
                iLIZJ2 = 0;
            } else {
                iLIZJ2 = C1621630sBy.LIZJ(4.25f);
            }
            layoutParams.setMargins(iLIZJ, 0, iLIZJ2, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, this);
            hSImageView.setTag(Integer.valueOf(i));
            ImageLoader.LJIIJ(hSImageView, str);
            this.mBottomImageContainer.addView(hSImageView);
            return;
        }
        HSImageView hSImageView2 = (HSImageView) this.mBottomImageContainer.getChildAt(i);
        if (hSImageView2 == null) {
            return;
        }
        ImageLoader.LJIIJ(hSImageView2, str);
    }
}
