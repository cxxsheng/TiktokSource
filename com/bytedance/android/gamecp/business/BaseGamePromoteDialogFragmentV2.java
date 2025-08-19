package com.bytedance.android.gamecp.business;

import X.C0PLD;
import X.C0WPS;
import X.C1478570oTE;
import X.C19599911fW;
import X.C826900WPd;
import Y.AConsumerS107S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogFragmentV2;
import com.bytedance.android.gamecp.common.ui.LiveLoadingDialog;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseGamePromoteDialogFragmentV2 extends BottomSheetDialogFragment implements SceneInterface {
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public View mContentView;
    public LiveLoadingDialog mLoadingDialog;
    public final boolean isPortrait = !C0WPS.LIZ();
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public int[] defaultSize = {-1, -2, C826900WPd.LIZIZ(393.0f), -1};

    public boolean enableSlide() {
        return true;
    }

    public Integer getBackgroundId() {
        return null;
    }

    public abstract int getLayoutId();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/BaseGamePromoteDialogFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseGamePromoteDialogFragmentV2";
    }

    public abstract void initView();

    public boolean isBgDim() {
        return true;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final View getMContentView() {
        return this.mContentView;
    }

    public int[] initDialogSize() {
        return this.defaultSize;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(null);
        }
    }

    public final LiveLoadingDialog getLoadingDialog() {
        if (this.mLoadingDialog == null) {
            this.mLoadingDialog = new LiveLoadingDialog(C0PLD.LIZ(getContext()));
        }
        LiveLoadingDialog liveLoadingDialog = this.mLoadingDialog;
        Intrinsics.checkNotNull(liveLoadingDialog);
        return liveLoadingDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (!this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.mCompositeDisposable.add(C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 4), 0)));
    }

    public final void setMContentView(View view) {
        this.mContentView = view;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0WPZ
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) throws Resources.NotFoundException {
                    BaseGamePromoteDialogFragmentV2 baseGamePromoteDialogFragmentV2 = this.a;
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    baseGamePromoteDialogFragmentV2.initBottomSheet((BottomSheetDialog) dialogInterface);
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        if (this.isPortrait) {
            Context context = getContext();
            if (context != null) {
                context.setTheme(R.style.__res_0x7f12080e);
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                context2.setTheme(R.style.__res_0x7f120819);
            }
        }
        super.onCreate(bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (!isBgDim()) {
            Window window2 = dialogOnCreateDialog.getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawable(new ColorDrawable(0));
            }
            Window window3 = dialogOnCreateDialog.getWindow();
            if (window3 != null) {
                window3.setDimAmount(0.0f);
            }
        }
        if (C0WPS.LIZ() && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setType(1000);
        }
        int[] iArrInitDialogSize = initDialogSize();
        if (this.isPortrait) {
            Window window4 = dialogOnCreateDialog.getWindow();
            if (window4 != null) {
                window4.setLayout(C826900WPd.LJIIIIZZ(), iArrInitDialogSize[1]);
            }
            Window window5 = dialogOnCreateDialog.getWindow();
            if (window5 != null) {
                window5.setGravity(80);
            }
        } else {
            Window window6 = dialogOnCreateDialog.getWindow();
            if (window6 != null) {
                window6.setLayout(iArrInitDialogSize[2], iArrInitDialogSize[3]);
            }
            Window window7 = dialogOnCreateDialog.getWindow();
            if (window7 != null) {
                window7.setGravity(8388613);
                return dialogOnCreateDialog;
            }
        }
        return dialogOnCreateDialog;
    }

    public final void initBottomSheet(BottomSheetDialog bottomSheetDialog) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int[] iArrInitDialogSize = initDialogSize();
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
            final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
            int dimensionPixelSize2 = 0;
            if (this.isPortrait) {
                bottomSheetBehaviorFrom.setHideable(enableSlide());
                bottomSheetBehaviorFrom.setPeekHeight(iArrInitDialogSize[1]);
            } else {
                bottomSheetBehaviorFrom.setHideable(false);
                bottomSheetBehaviorFrom.setPeekHeight(C826900WPd.LJII());
            }
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WPY
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.dismiss();
                            return;
                        }
                        return;
                    }
                    bottomSheetBehaviorFrom.setState(3);
                }
            });
            this.mBehavior = bottomSheetBehaviorFrom;
            if ((viewFindViewById.getParent() instanceof CoordinatorLayout) && (viewFindViewById.getParent().getParent() instanceof FrameLayout)) {
                Object parent = viewFindViewById.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
                View view = (View) parent;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                Object parent2 = view.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.FrameLayout");
                View view2 = (View) parent2;
                if (!this.isPortrait) {
                    layoutParams2.width = C826900WPd.LIZIZ(393.0f);
                    layoutParams2.height = iArrInitDialogSize[3];
                    layoutParams2.gravity = 8388613;
                    Resources resourcesLJI = C826900WPd.LJI();
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJI, "navigation_bar_height", "dimen", "android");
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                        dimensionPixelSize = resourcesLJI.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    } else {
                        dimensionPixelSize = 0;
                    }
                    view2.setPadding(0, 0, 0, dimensionPixelSize);
                } else {
                    layoutParams2.width = iArrInitDialogSize[0];
                    int i = iArrInitDialogSize[1];
                    if (i != -1 && i != -2) {
                        Resources resourcesLJI2 = C826900WPd.LJI();
                        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJI2, "navigation_bar_height", "dimen", "android");
                        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 != 0) {
                            dimensionPixelSize2 = resourcesLJI2.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
                        }
                        layoutParams2.height = i - dimensionPixelSize2;
                    } else {
                        layoutParams2.height = i;
                    }
                    layoutParams2.gravity = 80;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            }
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, new View.OnTouchListener() { // from class: X.0WPa
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    view3.performClick();
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        View view;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1400, viewGroup, false);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int layoutId = getLayoutId();
        View view2 = this.mContentView;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.izy);
        } else {
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, layoutId, viewGroup2, true);
        if (getBackgroundId() != null && (view = this.mContentView) != null) {
            Integer backgroundId = getBackgroundId();
            Intrinsics.checkNotNull(backgroundId);
            view.setBackgroundResource(backgroundId.intValue());
        }
        initView();
        View view3 = this.mContentView;
        Intrinsics.checkNotNull(view3);
        return view3;
    }
}
