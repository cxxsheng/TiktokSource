package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C1409105Ws;
import X.C1409505Ww;
import X.C1409605Wx;
import X.C1621630sBy;
import X.InterfaceC1409305Wu;
import X.InterfaceC1409405Wv;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BaseActionSheet extends AdaptiveDialogFragment {
    public static final C1409605Wx Companion = new Object() { // from class: X.05Wx
    };
    public View mActionSheetCancel;
    public View mActionSheetContainer;
    public View mActionSheetEmptyView;
    public RecyclerView mActionSheetListView;
    public View mContainer;
    public DataCenter mDataCenter;
    public InterfaceC1409405Wv mItemSelectedListener;
    public InterfaceC1409305Wu mLifecycleCallback;
    public View mView;
    public List<C1409505Ww> mItems = new ArrayList();
    public int mCommonItemColor = R.color.__res_0x7f062368;
    public int mSelectedItemColor = R.color.__res_0x7f062369;

    public final int getMCommonItemColor() {
        return this.mCommonItemColor;
    }

    public final InterfaceC1409405Wv getMItemSelectedListener() {
        return this.mItemSelectedListener;
    }

    public final List<C1409505Ww> getMItems() {
        return this.mItems;
    }

    public final InterfaceC1409305Wu getMLifecycleCallback() {
        return this.mLifecycleCallback;
    }

    public final int getMSelectedItemColor() {
        return this.mSelectedItemColor;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC1409305Wu interfaceC1409305Wu = this.mLifecycleCallback;
        if (interfaceC1409305Wu != null) {
            interfaceC1409305Wu.onDismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC1409305Wu interfaceC1409305Wu = this.mLifecycleCallback;
        if (interfaceC1409305Wu != null) {
            interfaceC1409305Wu.onShow();
        }
    }

    private final int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            PadConfigUtils.LIZJ();
            return R.layout.__res_0x7f0d434a;
        }
        return R.layout.__res_0x7f0d4349;
    }

    private final void initView() {
        View view = this.mView;
        RecyclerView recyclerView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._424_res_0x7f0ac93b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.mView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._428_res_0x7f0ac93f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mActionSheetListView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._426_res_0x7f0ac93d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mActionSheetContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        this.mActionSheetCancel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._425_res_0x7f0ac93c);
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._427_res_0x7f0ac93e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mActionSheetEmptyView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (!isVertical()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
            } else {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f0872c3);
                View view6 = this.mActionSheetContainer;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActionSheetContainer");
                    view6 = null;
                }
                view6.setBackgroundDrawable(drawable);
                View view7 = this.mActionSheetContainer;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActionSheetContainer");
                    view7 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS40S0100000_2(this, 635));
            }
        }
        View view8 = this.mActionSheetEmptyView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionSheetEmptyView");
            view8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS40S0100000_2(this, 636));
        View view9 = this.mActionSheetCancel;
        if (view9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, new ACListenerS40S0100000_2(this, 637));
        }
        RecyclerView recyclerView2 = this.mActionSheetListView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionSheetListView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        RecyclerView recyclerView3 = this.mActionSheetListView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionSheetListView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setAdapter(new C1409105Ws(this));
    }

    private final void updateSheetLayout() {
        Drawable drawableLJIIJJI;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int screenWidth;
        Window window;
        if (PadConfigUtils.LIZJ()) {
            PadConfigUtils.LIZJ();
            View view = this.mActionSheetContainer;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActionSheetContainer");
                view = null;
            }
            C1409605Wx c1409605Wx = Companion;
            c1409605Wx.getClass();
            if (PadConfigUtils.LIZJ()) {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860ff);
                Intrinsics.checkNotNull(drawableLJIIJJI);
            } else {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860fc);
                Intrinsics.checkNotNull(drawableLJIIJJI);
            }
            view.setBackgroundDrawable(drawableLJIIJJI);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.height = ScreenUtils.getApplicationScreenHeight(getContext());
                window.setAttributes(attributes);
            }
            View view3 = this.mContainer;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                view3 = null;
            }
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = -1;
                c1409605Wx.getClass();
                if (PadConfigUtils.LIZJ()) {
                    screenWidth = C1621630sBy.LIZJ(375.0f);
                } else {
                    screenWidth = ScreenUtils.getScreenWidth();
                }
                marginLayoutParams.width = screenWidth;
                View view4 = this.mContainer;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                    view4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
            }
            View view5 = this.mContainer;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            } else {
                view2 = view5;
            }
            LayoutParamExtensionsKt.LJIIIZ(view2, 8388613);
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    public final void setMCommonItemColor(int i) {
        this.mCommonItemColor = i;
    }

    public final void setMItemSelectedListener(InterfaceC1409405Wv interfaceC1409405Wv) {
        this.mItemSelectedListener = interfaceC1409405Wv;
    }

    public final void setMLifecycleCallback(InterfaceC1409305Wu interfaceC1409305Wu) {
        this.mLifecycleCallback = interfaceC1409305Wu;
    }

    public final void setMSelectedItemColor(int i) {
        this.mSelectedItemColor = i;
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        updateSheetLayout();
    }

    public final void setMItems(List<C1409505Ww> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mItems = list;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (PadConfigUtils.LIZJ()) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initView();
        View view = this.mView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            return null;
        }
        return view;
    }
}
