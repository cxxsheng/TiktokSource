package com.bytedance.android.live.broadcast.category.ui;

import X.C1295704vQ;
import X.C1445300nbZ;
import X.C1445390nbi;
import X.C1459505gk;
import X.C1621630sBy;
import X.InterfaceC1461790o2A;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AUListenerS209S0200000_2;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryEditFragment;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySearchFragment;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreviewCategoryDialog extends LiveDialogFragment {
    public static final C1459505gk Companion = new Object() { // from class: X.05gk
    };
    public DataCenter dataCenter;
    public ValueAnimator mDialogHeightAnimator;
    public boolean mKeyboardShown;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final ArrayList<Runnable> mPendingRunnableList = new ArrayList<>();
    public final Lazy mPreviewCategoryViewModel$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 29));
    public final Lazy mCategorySelectFragment$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(8));
    public final Lazy mCategorySearchFragment$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(7));
    public final Lazy mCategoryEditFragment$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(6));
    public final Lazy mLiveGameCategoryWidget$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 27));
    public final Lazy mLiveTagCategoryWidget$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 28));
    public Long selectedCategoryId = 0L;
    public final View.OnLayoutChangeListener mLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog$mLayoutChangeListener$1
        public Integer c;
        public int a = -1;
        public float b = -1.0f;
        public final Lazy d = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(9));

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Window window;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            Intrinsics.checkNotNullParameter(v, "v");
            if (this.e._$_findCachedViewById(R.id.hkp) == null) {
                return;
            }
            if (this.b < 0.0f) {
                int i9 = this.e.getResources().getDisplayMetrics().heightPixels;
                this.a = i9;
                this.b = i9 * 0.75f;
            }
            Rect rect = new Rect();
            Dialog dialog = this.e.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
            }
            int iHeight = rect.height();
            int i10 = this.a - iHeight;
            if (iHeight >= this.b && i10 <= ((Number) this.d.getValue()).intValue()) {
                PreviewCategoryDialog previewCategoryDialog = this.e;
                if (previewCategoryDialog.mKeyboardShown) {
                    previewCategoryDialog.mKeyboardShown = false;
                    Integer num = this.c;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        ViewGroup.LayoutParams layoutParams = previewCategoryDialog._$_findCachedViewById(R.id.hkp).getLayoutParams();
                        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                        layoutParams.height = iIntValue;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(previewCategoryDialog._$_findCachedViewById(R.id.hkp), layoutParams);
                        return;
                    }
                    return;
                }
                return;
            }
            PreviewCategoryDialog previewCategoryDialog2 = this.e;
            if (previewCategoryDialog2.mKeyboardShown) {
                return;
            }
            previewCategoryDialog2.mKeyboardShown = true;
            ViewGroup.LayoutParams layoutParams2 = previewCategoryDialog2._$_findCachedViewById(R.id.hkp).getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams2, "getLayoutParams(...)");
            if (this.c == null) {
                this.c = Integer.valueOf(layoutParams2.height);
            }
            int iLIZJ = C1621630sBy.LIZJ(270.0f) + i10;
            if (iLIZJ > layoutParams2.height) {
                layoutParams2.height = iLIZJ;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e._$_findCachedViewById(R.id.hkp), layoutParams2);
        }
    };

    public final Long getSelectedCategoryId() {
        return this.selectedCategoryId;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final PreviewCategorySelectFragment getMCategorySelectFragment() {
        return (PreviewCategorySelectFragment) this.mCategorySelectFragment$delegate.getValue();
    }

    private final C1445390nbi getMLiveGameCategoryWidget() {
        return (C1445390nbi) this.mLiveGameCategoryWidget$delegate.getValue();
    }

    private final C1445300nbZ getMLiveTagCategoryWidget() {
        return (C1445300nbZ) this.mLiveTagCategoryWidget$delegate.getValue();
    }

    private final PreviewCategoryViewModel getMPreviewCategoryViewModel() {
        return (PreviewCategoryViewModel) this.mPreviewCategoryViewModel$delegate.getValue();
    }

    public final void backToSelectFragment() {
        executeAfterResumed(new Runnable() { // from class: X.05gi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentManager childFragmentManager = this.a.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
                if ((fragmentFindFragmentById instanceof PreviewCategorySearchFragment) || (fragmentFindFragmentById instanceof PreviewCategoryEditFragment)) {
                    childFragmentManager.popBackStack();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
    }

    public final PreviewCategoryEditFragment getMCategoryEditFragment() {
        return (PreviewCategoryEditFragment) this.mCategoryEditFragment$delegate.getValue();
    }

    public final PreviewCategorySearchFragment getMCategorySearchFragment() {
        return (PreviewCategorySearchFragment) this.mCategorySearchFragment$delegate.getValue();
    }

    private final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.hkp);
        if (!(fragmentFindFragmentById instanceof PreviewCategorySearchFragment) && !(fragmentFindFragmentById instanceof PreviewCategoryEditFragment)) {
            return super.onBackPressed();
        }
        if (this.mKeyboardShown) {
            hideKeyBoard();
            return true;
        }
        backToSelectFragment();
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.removeOnLayoutChangeListener(this.mLayoutChangeListener);
        }
        super.onDestroyView();
        ValueAnimator valueAnimator = this.mDialogHeightAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        removeFragment();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!Lists.isEmpty(this.mPendingRunnableList)) {
            Iterator<Runnable> it = this.mPendingRunnableList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Runnable next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.run();
            }
        }
        this.mPendingRunnableList.clear();
    }

    private final void removeFragment() {
        FragmentActivity fragmentActivityLIZIZ;
        if (!isAdded()) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Context context = getContext();
            if (context != null && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context)) != null && !fragmentActivityLIZIZ.isFinishing() && !childFragmentManager.isStateSaved()) {
                childFragmentManager.popBackStack();
            }
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void setSelectedCategoryId(Long l) {
        this.selectedCategoryId = l;
    }

    private final void executeAfterResumed(Runnable runnable) {
        if (isResumed()) {
            runnable.run();
        } else {
            this.mPendingRunnableList.add(runnable);
        }
    }

    public final void goToFragment(final Fragment fragment) {
        if (getDialog() == null) {
            return;
        }
        executeAfterResumed(new Runnable() { // from class: X.05gj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.showFragment(fragment);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        removeFragment();
    }

    public final void showFragment(final Fragment fragment) {
        executeAfterResumed(new Runnable() { // from class: X.05gh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentManager childFragmentManager = this.a.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_bottom, R.anim.slide_out_bottom, R.anim.slide_in_bottom, R.anim.slide_out_bottom);
                if (!fragment.isAdded()) {
                    fragmentTransactionBeginTransaction.add(R.id.hkp, fragment);
                    fragmentTransactionBeginTransaction.addToBackStack("game_category_dialog");
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.a.updateHeight(fragment);
            }
        });
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Intrinsics.areEqual(getTag(), "enter_from_live_end")) {
            setStyle(1, R.style.__res_0x7f120c74);
        } else {
            setStyle(1, R.style.__res_0x7f120bdb);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.05gl
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return false;
            }
        });
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window2 = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.addOnLayoutChangeListener(this.mLayoutChangeListener);
            }
            if (LiveAccessibilityHelper.LJIIIZ(getContext()) && (dialog = getDialog()) != null) {
                dialog.setCanceledOnTouchOutside(false);
            }
        }
    }

    public final void updateHeight(Fragment fragment) {
        if (fragment instanceof PreviewCategorySelectFragment) {
            int iLIZJ = C1621630sBy.LIZJ(450.0f);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.hkp).getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            int i = layoutParams.height;
            ValueAnimator valueAnimator = this.mDialogHeightAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.mDialogHeightAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            ValueAnimator valueAnimator3 = this.mDialogHeightAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, iLIZJ);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0200000_2(layoutParams, this, 0));
            valueAnimatorOfInt.setDuration(300L).start();
            this.mDialogHeightAnimator = valueAnimatorOfInt;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 166));
        if (Intrinsics.areEqual("enter_from_live_end", getTag())) {
            WidgetManager.of(this, view).load(getMLiveTagCategoryWidget());
            getMCategorySelectFragment().setCurrentCategoryId(this.selectedCategoryId);
        }
        goToFragment(getMCategorySelectFragment());
        ((LiveData) getMPreviewCategoryViewModel().a.getValue()).observe(this, new AObjectS142S0100000_2(this, 3));
        ((LiveData) getMPreviewCategoryViewModel().b.getValue()).observe(this, new AObjectS142S0100000_2(this, 4));
        ((LiveData) getMPreviewCategoryViewModel().g.getValue()).observe(this, new AObjectS142S0100000_2(this, 5));
        if (Intrinsics.areEqual("enter_from_more_panel", getTag())) {
            ((LiveData) getMPreviewCategoryViewModel().f5595m.getValue()).setValue(LiveMode.SCREEN_RECORD);
            ((LiveData) getMPreviewCategoryViewModel().n.getValue()).setValue(Boolean.TRUE);
            WidgetManager widgetManagerOf = WidgetManager.of(this, view);
            widgetManagerOf.setDataCenter(this.dataCenter);
            widgetManagerOf.load(getMLiveGameCategoryWidget());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bf8, viewGroup, false);
    }
}
