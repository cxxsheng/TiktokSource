package com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse;

import X.C0DRH;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ASListenerS1S0300000_7;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.MainCommentLinearLayoutManager;
import com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class CommentPagePhotoViewerDialog extends Dialog implements ByteXGenericLifecycleObserver {
    public float backgroundAlphaFactor;
    public float backgroundAlphaFactorWhenDragEnd;
    public int currentPosInternal;
    public Rect defaultStartRect;
    public ArrayList<IIndicatorView> indicatorViews;
    public boolean isAnimatedShow;
    public OnDismissListener onDismissListener;
    public OnPageSelectedListener onPageSelectedListener;
    public final List<C0DRH> onScrollListeners;
    public RecyclerView pager;
    public int prePosition;
    public final FrameLayout rootContainer;
    public final TransitionPagerAdapter<?> transitionAdapter;

    public void com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog__onStop$___twin___() {
        super.onStop();
    }

    public boolean enableBigPicOpt() {
        return false;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public void onPageSelected(int i) {
    }

    public void onPageUnSelected(int i) {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final int getCurrentPosition() {
        return this.currentPosInternal;
    }

    public final Rect getDefaultStartRect() {
        return this.defaultStartRect;
    }

    public final OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final OnPageSelectedListener getOnPageSelectedListener() {
        return this.onPageSelectedListener;
    }

    public final List<C0DRH> getOnScrollListeners() {
        return this.onScrollListeners;
    }

    public final RecyclerView getPager() {
        return this.pager;
    }

    public final int getPrePosition() {
        return this.prePosition;
    }

    public final FrameLayout getRootContainer() {
        return this.rootContainer;
    }

    public final TransitionPagerAdapter<?> getTransitionAdapter() {
        return this.transitionAdapter;
    }

    private final void dispatchOnPageUnSelected() {
        onPageUnSelected(this.prePosition);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (isShowing()) {
            dismiss();
        } else {
            this.transitionAdapter.onDestroy();
        }
    }

    private final void initAdapter() {
        this.pager.setAdapter(this.transitionAdapter);
        this.transitionAdapter.setInternalTransitionListener(new TransitionListener() { // from class: X.0DRE
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                if (i != 2) {
                    if (i == 3) {
                        CommentPagePhotoViewerDialog commentPagePhotoViewerDialog = this.a;
                        commentPagePhotoViewerDialog.backgroundAlphaFactorWhenDragEnd = commentPagePhotoViewerDialog.backgroundAlphaFactor;
                    }
                } else {
                    this.a.dismiss();
                }
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
                float fMax;
                CommentPagePhotoViewerDialog commentPagePhotoViewerDialog = this.a;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                fMax = 1.0f;
                            } else {
                                fMax = 1 - Math.max(f, 0.0f);
                            }
                        } else {
                            fMax = (1 - f) * commentPagePhotoViewerDialog.backgroundAlphaFactorWhenDragEnd;
                        }
                    } else {
                        float f2 = commentPagePhotoViewerDialog.backgroundAlphaFactorWhenDragEnd;
                        fMax = ((1 - f2) * f) + f2;
                    }
                } else {
                    fMax = f;
                }
                commentPagePhotoViewerDialog.backgroundAlphaFactor = fMax;
                if (this.a.enableBigPicOpt()) {
                    CommentPagePhotoViewerDialog commentPagePhotoViewerDialog2 = this.a;
                    if (commentPagePhotoViewerDialog2.backgroundAlphaFactor > 1.0f) {
                        commentPagePhotoViewerDialog2.backgroundAlphaFactor = 1.0f;
                    }
                    if (commentPagePhotoViewerDialog2.backgroundAlphaFactor < 0.0f) {
                        commentPagePhotoViewerDialog2.backgroundAlphaFactor = 0.0f;
                    }
                }
                this.a.getRootContainer().getBackground().setAlpha((int) (this.a.backgroundAlphaFactor * 255));
                Iterator<IIndicatorView> it = this.a.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i, f);
                }
            }
        });
        this.transitionAdapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Di8
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                CommentPagePhotoViewerDialog commentPagePhotoViewerDialog = this.LIZ;
                Iterator<IIndicatorView> it = commentPagePhotoViewerDialog.indicatorViews.iterator();
                while (it.hasNext()) {
                    it.next().onDataChanged(commentPagePhotoViewerDialog.getTransitionAdapter());
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                super.onItemRangeChanged(i, i2, obj);
            }
        });
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.transitionAdapter.onDestroy();
        OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this.currentPosInternal);
        }
        super.dismiss();
    }

    public final void dispatchOnPageSelected() {
        Iterator<IIndicatorView> it = this.indicatorViews.iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(this.currentPosInternal);
        }
        onPageSelected(this.currentPosInternal);
        OnPageSelectedListener onPageSelectedListener = this.onPageSelectedListener;
        if (onPageSelectedListener != null) {
            onPageSelectedListener.onPageSelected(this.currentPosInternal);
        }
    }

    public final void setOnDismissListener(OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    public final void setOnPageSelectedListener(OnPageSelectedListener onPageSelectedListener) {
        this.onPageSelectedListener = onPageSelectedListener;
    }

    public final void setPrePosition(int i) {
        this.prePosition = i;
    }

    public final void setDefaultStartRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.defaultStartRect = rect;
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommentPagePhotoViewerDialog commentPagePhotoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentPagePhotoViewerDialog, false);
        }
        commentPagePhotoViewerDialog.com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog__hide$___twin___();
    }

    public static void com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommentPagePhotoViewerDialog commentPagePhotoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentPagePhotoViewerDialog, true);
        }
        commentPagePhotoViewerDialog.com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommentPagePhotoViewerDialog commentPagePhotoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentPagePhotoViewerDialog, false);
        }
        commentPagePhotoViewerDialog.com_bytedance_android_ec_core_photodraweeview_commentpagespecialuse_CommentPagePhotoViewerDialog__onStop$___twin___();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addIndicatorView(IIndicatorView indicatorView) {
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.indicatorViews.add(indicatorView);
        this.rootContainer.addView((View) indicatorView);
        indicatorView.onAttach(this.currentPosInternal, this.transitionAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void removeIndicatorView(IIndicatorView indicatorView) {
        Intrinsics.checkNotNullParameter(indicatorView, "indicatorView");
        this.indicatorViews.remove(indicatorView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.rootContainer, (View) indicatorView);
        indicatorView.onDetach(this.currentPosInternal, this.transitionAdapter);
    }

    public final void show(int i) {
        if (!isShowing()) {
            this.pager.scrollToPosition(Math.min(i, this.transitionAdapter.getItemCount()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    public final void setCurrentPosInternal(int i) {
        Direction direction;
        int i2 = this.currentPosInternal;
        if (i2 != i) {
            if (i > i2) {
                direction = Direction.RIGHT;
            } else {
                direction = Direction.LEFT;
            }
            this.prePosition = i2;
            dispatchOnPageUnSelected();
            this.currentPosInternal = i;
            dispatchOnPageSelected();
            if (this.prePosition != -1) {
                Iterator<T> it = this.onScrollListeners.iterator();
                while (it.hasNext()) {
                    ((C0DRH) it.next()).LIZ(direction);
                }
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        setContentView(this.rootContainer);
        Window window2 = getWindow();
        if (window2 == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window2.getAttributes();
        window2.setLayout(-1, -1);
        window2.setBackgroundDrawable(new ColorDrawable(0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        int i = Build.VERSION.SDK_INT;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        if (enableBigPicOpt()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), CameraPositionConfigMaxFrameSize.DEFAULT);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), OpenOptimizeTakePhotoMaxH.OPTION_H);
        }
        if (i > 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        this.rootContainer.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.black));
        if (this.isAnimatedShow) {
            this.rootContainer.getBackground().setAlpha(0);
            this.backgroundAlphaFactor = 0.0f;
        }
    }

    public final void showAnimated(int i, Rect rect) {
        try {
            if (!isShowing()) {
                if (i >= this.transitionAdapter.getItemCount()) {
                    setCurrentPosInternal(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
                    return;
                }
                setCurrentPosInternal(i);
                this.pager.scrollToPosition(i);
                TransitionPagerAdapter<?> transitionPagerAdapter = this.transitionAdapter;
                if (rect == null) {
                    rect = this.defaultStartRect;
                }
                transitionPagerAdapter.setEnterAnimationParams(i, rect);
                this.isAnimatedShow = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.pho1.com374.com375", "sani2", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showAnimated(int r6, android.view.View r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7 instanceof com.facebook.drawee.view.GenericDraweeView
            if (r0 == 0) goto L45
            r0 = r7
            com.facebook.drawee.view.DraweeView r0 = (com.facebook.drawee.view.DraweeView) r0
        Lc:
            r4 = 0
            if (r0 == 0) goto L2d
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L2d
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.getActualImageBounds(r1)
            float r0 = r1.width()
            int r3 = (int) r0
            float r0 = r1.height()
            int r2 = (int) r0
            if (r2 == 0) goto L2d
            if (r3 != 0) goto L35
        L2d:
            int r3 = r7.getWidth()
            int r2 = r7.getHeight()
        L35:
            r0 = 2
            int[] r1 = new int[r0]
            r1[r4] = r3
            r0 = 1
            r1[r0] = r2
            android.graphics.Rect r0 = com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionUtils.calculateStartRect(r7, r1)
            r5.showAnimated(r6, r0)
            return
        L45:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog.showAnimated(int, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, androidx.recyclerview.widget.LinearLayoutManager] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, com.bytedance.android.ec.core.MainCommentLinearLayoutManager] */
    public CommentPagePhotoViewerDialog(Context context, TransitionPagerAdapter<?> transitionAdapter) {
        int width;
        int height;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        WindowManager windowManager;
        Display defaultDisplay;
        WindowManager windowManager2;
        Display defaultDisplay2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transitionAdapter, "transitionAdapter");
        this.transitionAdapter = transitionAdapter;
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.rootContainer = frameLayout;
        this.onScrollListeners = new ArrayList();
        this.prePosition = -1;
        this.currentPosInternal = -1;
        Rect rect = new Rect();
        Window window = getWindow();
        if (window != null && (windowManager2 = window.getWindowManager()) != null && (defaultDisplay2 = windowManager2.getDefaultDisplay()) != null) {
            width = defaultDisplay2.getWidth();
        } else {
            width = 0;
        }
        Window window2 = getWindow();
        if (window2 != null && (windowManager = window2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            height = defaultDisplay.getHeight();
        } else {
            height = 0;
        }
        int i = width / 2;
        rect.left = i;
        int i2 = height / 2;
        rect.top = i2;
        rect.right = i;
        rect.bottom = i2;
        this.defaultStartRect = rect;
        this.indicatorViews = new ArrayList<>();
        this.backgroundAlphaFactor = 1.0f;
        this.backgroundAlphaFactorWhenDragEnd = 1.0f;
        RecyclerView recyclerView = new RecyclerView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        this.pager = recyclerView;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinearLayoutManager(context);
        if (ECAppInfoService.INSTANCE.isDouyinAndDefault()) {
            objectRef.element = new MainCommentLinearLayoutManager(context, this.pager);
        }
        RecyclerView recyclerView2 = this.pager;
        T t2 = objectRef.element;
        ((LinearLayoutManager) t2).setOrientation(0);
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) t2);
        new PagerSnapHelper().attachToRecyclerView(this.pager);
        frameLayout.addView(this.pager, 0);
        this.pager.addOnScrollListener(new ASListenerS1S0300000_7(this, (CommentPagePhotoViewerDialog) objectRef, (Ref.ObjectRef<LinearLayoutManager>) 0));
        initAdapter();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
