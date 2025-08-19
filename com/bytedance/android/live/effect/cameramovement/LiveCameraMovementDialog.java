package com.bytedance.android.live.effect.cameramovement;

import X.AbstractC1432810nHQ;
import X.C071K;
import X.C1431870nFu;
import X.C1431930nG0;
import X.C1432530nGy;
import X.C1432540nGz;
import X.C1433130nHw;
import X.C1433160nHz;
import X.C1435400nLb;
import X.C183P;
import X.C183Q;
import X.C506050JmC;
import X.InterfaceC1461790o2A;
import Y.ACListenerS66S0100000_29;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveCameraMovementDialog extends LiveDialogFragment {
    public static final C1433130nHw Companion = new Object() { // from class: X.0nHw
    };
    public final LiveEffectScene liveEffectScene;
    public C1432540nGz stickerDataViewModel;
    public C1431930nG0 stickerRenderViewModel;
    public C1431870nFu stickerUIViewModel;
    public final LiveEffectContextFactoryDelegate$Type type;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        release();
    }

    private final void release() {
        C1431870nFu c1431870nFu = this.stickerUIViewModel;
        if (c1431870nFu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerUIViewModel");
            c1431870nFu = null;
        }
        c1431870nFu.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(c1431870nFu.c).LIZ().LLLLLLIL(c1431870nFu.d, c1431870nFu.h);
    }

    private final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Context context = getContext();
        if (context != null) {
            View view = getView();
            if (view != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._7b_res_0x7f0a058a)) != null) {
                viewGroup2.addView(new C1433160nHz(context, this.type, this.liveEffectScene, new WeakReference(this)));
            }
            View view2 = getView();
            if (view2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.content_layout)) != null) {
                viewGroup.addView(new C1432530nGy(context, this.liveEffectScene, this.type, new WeakReference(this)));
            }
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cca)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS66S0100000_29(this, 4));
        }
        C1431870nFu c1431870nFu = this.stickerUIViewModel;
        if (c1431870nFu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerUIViewModel");
            c1431870nFu = null;
        }
        c1431870nFu.g.observe(this, new C506050JmC(new ALambdaS896S0100000_12(this, 34)));
    }

    private final void initViewModel() {
        AbstractC1432810nHQ abstractC1432810nHQ = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 794)).LIZ(C1432540nGz.class);
        LiveEffectScene liveEffectScene = this.liveEffectScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(liveEffectScene.name());
        sb.append("live_camera_move");
        sb.append(C1432540nGz.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb), abstractC1432810nHQ);
        this.stickerDataViewModel = (C1432540nGz) abstractC1432810nHQ;
        AbstractC1432810nHQ abstractC1432810nHQ2 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 795)).LIZ(C1431930nG0.class);
        LiveEffectScene liveEffectScene2 = this.liveEffectScene;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(liveEffectScene2.name());
        sb2.append("live_camera_move");
        sb2.append(C1431930nG0.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb2), abstractC1432810nHQ2);
        this.stickerRenderViewModel = (C1431930nG0) abstractC1432810nHQ2;
        AbstractC1432810nHQ abstractC1432810nHQ3 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 796)).LIZ(C1431870nFu.class);
        LiveEffectScene liveEffectScene3 = this.liveEffectScene;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(liveEffectScene3.name());
        sb3.append("live_camera_move");
        sb3.append(C1431870nFu.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb3), abstractC1432810nHQ3);
        C1431870nFu c1431870nFu = (C1431870nFu) abstractC1432810nHQ3;
        this.stickerUIViewModel = c1431870nFu;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(c1431870nFu.c).LIZ().LLLLLILLIL(c1431870nFu.d, c1431870nFu.h);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bcf);
        setCancelable(true);
        initViewModel();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            window4.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public LiveCameraMovementDialog(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        this.type = type;
        this.liveEffectScene = liveEffectScene;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nHx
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3afc, viewGroup, false);
    }
}
