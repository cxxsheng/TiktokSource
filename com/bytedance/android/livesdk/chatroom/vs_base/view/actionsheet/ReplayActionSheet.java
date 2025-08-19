package com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet;

import X.C1621630sBy;
import X.C1734306jy;
import X.C1735606kB;
import X.C1735706kC;
import X.C1735906kE;
import X.C1736806kN;
import X.C1737206kR;
import X.InterfaceC1735506kA;
import X.InterfaceC1736106kG;
import Y.ACListenerS40S0100000_2;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayDialogUIStyle;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ReplayActionSheet extends ReplayAdaptiveDialogFragment {
    public static final C1735906kE Companion = new C1735906kE();
    public View mActionSheetCancel;
    public View mActionSheetContainer;
    public View mActionSheetEmptyView;
    public RecyclerView mActionSheetListView;
    public int mCommonItemColor;
    public View mContainer;
    public DataCenter mDataCenter;
    public InterfaceC1735506kA mItemSelectedListener;
    public List<? extends C1734306jy> mItems;
    public InterfaceC1736106kG mLifecycleCallback;
    public Integer mListContentWidth;
    public int mSelectedItemColor;
    public final int mStyle;
    public Float mTextItemHeight;
    public View mView;
    public Integer mViewHolderPadding;

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment
    public DataCenter getDataCenter() {
        return this.mDataCenter;
    }

    public final RecyclerView getMActionSheetListView() {
        return this.mActionSheetListView;
    }

    public final int getMCommonItemColor() {
        return this.mCommonItemColor;
    }

    public final InterfaceC1735506kA getMItemSelectedListener() {
        return this.mItemSelectedListener;
    }

    public final List<C1734306jy> getMItems() {
        return this.mItems;
    }

    public final InterfaceC1736106kG getMLifecycleCallback() {
        return this.mLifecycleCallback;
    }

    public final int getMSelectedItemColor() {
        return this.mSelectedItemColor;
    }

    public final Float getMTextItemHeight() {
        return this.mTextItemHeight;
    }

    public Integer getMViewHolderPadding() {
        return this.mViewHolderPadding;
    }

    public ReplayActionSheet() {
        this(1);
    }

    public C1735606kB getAdapter() {
        return new C1735606kB(this);
    }

    public final View getMContainer() {
        View view = this.mContainer;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContainer");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC1736106kG interfaceC1736106kG = this.mLifecycleCallback;
        if (interfaceC1736106kG != null) {
            interfaceC1736106kG.onDismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC1736106kG interfaceC1736106kG = this.mLifecycleCallback;
        if (interfaceC1736106kG != null) {
            interfaceC1736106kG.onShow();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment, X.C07FE
    public int getActualContentWidth() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (((C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class)).LJIILLIIL() == ReplayDialogUIStyle.RightStyle) {
            return UtilityKotlinExtentionsKt.LIZJ(250);
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment
    public String getDialogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayActionSheet[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final boolean isPortrait() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (!ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class).LJIIIZ()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
                return true;
            }
            return false;
        }
        return true;
    }

    public int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        int i = C1736806kN.LIZ[((C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class)).LJIILLIIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.layout.__res_0x7f0d40bc;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d40bd;
        }
        return R.layout.__res_0x7f0d40be;
    }

    private final void initView() {
        Drawable drawableLJIIJJI;
        View view = this.mView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._424_res_0x7f0ac93b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        this.mActionSheetListView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._428_res_0x7f0ac93f);
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._426_res_0x7f0ac93d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mActionSheetContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        this.mActionSheetCancel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._425_res_0x7f0ac93c);
        View view6 = this.mView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._427_res_0x7f0ac93e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mActionSheetEmptyView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        C1737206kR c1737206kR = (C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class);
        int i = this.mStyle;
        int i2 = C1736806kN.LIZ[c1737206kR.LJIILLIIL().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    drawableLJIIJJI = null;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Companion.getClass();
                drawableLJIIJJI = C1735906kE.LIZ(i);
            }
        } else {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864bf);
        }
        if (drawableLJIIJJI != null) {
            View view7 = this.mActionSheetContainer;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActionSheetContainer");
                view7 = null;
            }
            view7.setBackground(drawableLJIIJJI);
        }
        C1737206kR c1737206kR2 = (C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class);
        View view8 = this.mActionSheetContainer;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionSheetContainer");
            view8 = null;
        }
        c1737206kR2.getClass();
        Intrinsics.checkNotNullParameter(view8, "view");
        ViewGroup.LayoutParams layoutParams = view8.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = c1737206kR2.LJIILL();
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams);
        View view9 = this.mActionSheetEmptyView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActionSheetEmptyView");
        } else {
            view2 = view9;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 659));
        View view10 = this.mActionSheetCancel;
        if (view10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view10, new ACListenerS40S0100000_2(this, 660));
        }
        RecyclerView recyclerView = this.mActionSheetListView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        RecyclerView recyclerView2 = this.mActionSheetListView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapter());
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    public final void setMActionSheetListView(RecyclerView recyclerView) {
        this.mActionSheetListView = recyclerView;
    }

    public final void setMCommonItemColor(int i) {
        this.mCommonItemColor = i;
    }

    public final void setMItemSelectedListener(InterfaceC1735506kA interfaceC1735506kA) {
        this.mItemSelectedListener = interfaceC1735506kA;
    }

    public final void setMLifecycleCallback(InterfaceC1736106kG interfaceC1736106kG) {
        this.mLifecycleCallback = interfaceC1736106kG;
    }

    public final void setMSelectedItemColor(int i) {
        this.mSelectedItemColor = i;
    }

    public final void setMTextItemHeight(Float f) {
        this.mTextItemHeight = f;
    }

    public void setMViewHolderPadding(Integer num) {
        this.mViewHolderPadding = num;
    }

    public final void setLandscapeContentWidth(int i) {
        this.mListContentWidth = Integer.valueOf(i);
    }

    public final void setMContainer(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mContainer = view;
    }

    public final void setMItems(List<? extends C1734306jy> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mItems = list;
    }

    public final void setTextItemHeight(float f) {
        this.mTextItemHeight = Float.valueOf(f);
    }

    public final void setViewHolderPadding(int i) {
        setMViewHolderPadding(Integer.valueOf(i));
    }

    public ReplayActionSheet(int i) {
        this.mStyle = i;
        this.mItems = new ArrayList();
        this.mCommonItemColor = R.color.__res_0x7f06220d;
        this.mSelectedItemColor = R.color.__res_0x7f06220e;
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
