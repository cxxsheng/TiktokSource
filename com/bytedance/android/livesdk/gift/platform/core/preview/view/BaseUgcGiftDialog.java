package com.bytedance.android.livesdk.gift.platform.core.preview.view;

import X.AbstractC21232717wI;
import X.C1621630sBy;
import X.InterfaceC1461790o2A;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class BaseUgcGiftDialog extends LiveDialogFragment {
    public View backBtn;
    public Function0<Unit> cameraAction;
    public View cameraContainer;
    public View cameraView;
    public String clickFrom = "";
    public View closeView;
    public DialogInterface.OnDismissListener dismissListener;
    public AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter;
    public RecyclerView recyclerView;
    public int sourceFrom;
    public TextView subTitleView;
    public TextView titleView;

    public abstract AbstractC21232717wI<? extends RecyclerView.ViewHolder> createAdapter();

    public final View getBackBtn() {
        return this.backBtn;
    }

    public final Function0<Unit> getCameraAction() {
        return this.cameraAction;
    }

    public final View getCameraContainer() {
        return this.cameraContainer;
    }

    public final View getCameraView() {
        return this.cameraView;
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final View getCloseView() {
        return this.closeView;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.dismissListener;
    }

    public final AbstractC21232717wI<? extends RecyclerView.ViewHolder> getGiftAdapter() {
        return this.giftAdapter;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final int getSourceFrom() {
        return this.sourceFrom;
    }

    public final TextView getSubTitleView() {
        return this.subTitleView;
    }

    public final TextView getTitleView() {
        return this.titleView;
    }

    public final void cameraReverseAnim() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        View view = this.cameraView;
        if (view != null) {
            view.startAnimation(rotateAnimation);
        }
    }

    public final void setBackBtn(View view) {
        this.backBtn = view;
    }

    public final void setCameraAction(Function0<Unit> function0) {
        this.cameraAction = function0;
    }

    public final void setCameraContainer(View view) {
        this.cameraContainer = view;
    }

    public final void setCameraView(View view) {
        this.cameraView = view;
    }

    public final void setCloseView(View view) {
        this.closeView = view;
    }

    public final void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public final void setGiftAdapter(AbstractC21232717wI<? extends RecyclerView.ViewHolder> abstractC21232717wI) {
        this.giftAdapter = abstractC21232717wI;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setSourceFrom(int i) {
        this.sourceFrom = i;
    }

    public final void setSubTitleView(TextView textView) {
        this.subTitleView = textView;
    }

    public final void setTitleView(TextView textView) {
        this.titleView = textView;
    }

    public final void setClickFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickFrom = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bed);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.17wK
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    private final RecyclerView create(RecyclerView recyclerView) {
        recyclerView.setItemViewCacheSize(12);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new SSGridLayoutManager(recyclerView.getContext(), 4, 1));
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Uu
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, UtilityKotlinExtentionsKt.LJIIJ(4), 0, UtilityKotlinExtentionsKt.LJIIJ(4));
            }
        });
        return recyclerView;
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j0w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        create(recyclerView);
        this.recyclerView = recyclerView;
        AbstractC21232717wI<? extends RecyclerView.ViewHolder> abstractC21232717wICreateAdapter = createAdapter();
        this.giftAdapter = abstractC21232717wICreateAdapter;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(abstractC21232717wICreateAdapter);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (this.cameraAction != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.cameraContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.cameraView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1d);
        View view2 = this.cameraContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 708));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View bottomSheetView;
        LiveBottomSheetDialog liveBottomSheetDialog;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        ViewGroup.LayoutParams layoutParams = null;
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null) {
            bottomSheetView = liveBottomSheetDialog.getBottomSheetView();
            if (bottomSheetView != null) {
                layoutParams = bottomSheetView.getLayoutParams();
            }
        } else {
            bottomSheetView = null;
        }
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        if (bottomSheetView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheetView, layoutParams);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            Window window = dialog2.getWindow();
            if (window != null) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                window.setAttributes(attributes);
                window.setGravity(80);
            }
            dialog2.setCanceledOnTouchOutside(true);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c6f, viewGroup, false);
    }
}
