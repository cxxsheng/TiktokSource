package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C270860Acj;
import X.C655030Pfu;
import X.InterfaceC271390Ada;
import X.InterfaceC655140Pg5;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CustomSecondLevelTabFragment extends BaseTabFragment implements InterfaceC655140Pg5 {
    public static final C655030Pfu Companion = new C655030Pfu();
    public final InterfaceC271390Ada commonOrderSongViewModel;
    public FrameLayout customMusicList;
    public KtvCommonEmptyView emptyView;
    public final Function3<Fragment, FrameLayout, View, Unit> loadCustomViewAction;
    public final Function2<Integer, String, Unit> onSecondLevelTabSelectedAction;
    public final Function0<Unit> resetDataAction;
    public final C270860Acj secondLevelTabData;
    public ConstraintLayout swipeRefresh;

    @JvmStatic
    public static final InterfaceC655140Pg5 newInstance(InterfaceC271390Ada interfaceC271390Ada, C270860Acj c270860Acj, Function0<Unit> function0, Function3<? super Fragment, ? super FrameLayout, ? super View, Unit> function3, Function2<? super Integer, ? super String, Unit> function2) {
        Companion.getClass();
        return C655030Pfu.LIZ(interfaceC271390Ada, c270860Acj, function0, function3, function2);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d8e;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/secondleveltab/CustomSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomSecondLevelTabFragment";
    }

    @Override // X.InterfaceC655140Pg5
    public boolean isFragmentReady() {
        return false;
    }

    @Override // X.InterfaceC655140Pg5
    public void setFragmentReadyAction(Function0<Unit> function0) {
    }

    @Override // X.InterfaceC655140Pg5
    public String getSecondLevelTabName() {
        return this.secondLevelTabData.LIZ;
    }

    @Override // X.InterfaceC655140Pg5
    public void resetData() {
        Function0<Unit> function0 = this.resetDataAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() {
        Function3<Fragment, FrameLayout, View, Unit> function3 = this.loadCustomViewAction;
        if (function3 != null) {
            function3.invoke(this, this.customMusicList, getView());
        }
    }

    public CustomSecondLevelTabFragment() {
        this(null, new C270860Acj(0, 0, 65535), null, null, null);
    }

    @Override // X.InterfaceC655140Pg5
    public Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(List<? extends Object> list) {
        return AFLambdaS477S0000000_15.get$arr$(3);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        ConstraintLayout constraintLayout;
        FrameLayout frameLayout;
        KtvCommonEmptyView ktvCommonEmptyView = null;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zlz);
        } else {
            constraintLayout = null;
        }
        this.swipeRefresh = constraintLayout;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fi2);
        } else {
            frameLayout = null;
        }
        this.customMusicList = frameLayout;
        if (view != null) {
            ktvCommonEmptyView = (KtvCommonEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f83);
        }
        this.emptyView = ktvCommonEmptyView;
    }

    @Override // X.InterfaceC655140Pg5
    public void setDataAndNotify(C270860Acj secondLevelTabData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterDataAction) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        Intrinsics.checkNotNullParameter(fillAdapterDataAction, "fillAdapterDataAction");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    @Override // X.InterfaceC655140Pg5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSecondLevelTabSelectStateChange(boolean r5, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType r6, X.C270860Acj r7) {
        /*
            r4 = this;
            java.lang.String r0 = "secondLevelTabViewSelectedType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0Ada r0 = r4.commonOrderSongViewModel
            r3 = 0
            if (r0 == 0) goto L6d
            kotlin.Pair r0 = r0.GX()
            if (r0 == 0) goto L6d
            java.lang.Object r1 = r0.getFirst()
        L14:
            if (r7 == 0) goto L6b
            int r0 = r7.LJIIIIZZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L1c:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            X.0Ada r1 = r4.commonOrderSongViewModel
            if (r1 == 0) goto L69
            if (r7 == 0) goto L67
            int r0 = r7.LJIIIIZZ
        L28:
            X.0Acj r0 = r1.Tj(r0)
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.LIZ
        L30:
            if (r7 == 0) goto L34
            java.lang.String r3 = r7.LIZ
        L34:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r5 == 0) goto L66
            if (r2 == 0) goto L66
            if (r0 == 0) goto L66
            if (r7 == 0) goto L66
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onSecondLevelTabSelectStateChange ;; "
            r1.append(r0)
            java.lang.String r0 = r7.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CustomSecondLevelTabFragment"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> r2 = r4.onSecondLevelTabSelectedAction
            if (r2 == 0) goto L66
            int r0 = r7.LJIIIIZZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r7.LIZIZ
            r2.invoke(r1, r0)
        L66:
            return
        L67:
            r0 = 0
            goto L28
        L69:
            r0 = r3
            goto L30
        L6b:
            r0 = r3
            goto L1c
        L6d:
            r1 = r3
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CustomSecondLevelTabFragment.onSecondLevelTabSelectStateChange(boolean, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType, X.0Acj):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomSecondLevelTabFragment(InterfaceC271390Ada interfaceC271390Ada, C270860Acj secondLevelTabData, Function3<? super Fragment, ? super FrameLayout, ? super View, Unit> function3, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.commonOrderSongViewModel = interfaceC271390Ada;
        this.secondLevelTabData = secondLevelTabData;
        this.loadCustomViewAction = function3;
        this.resetDataAction = function0;
        this.onSecondLevelTabSelectedAction = function2;
    }
}
