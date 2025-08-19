package com.bytedance.android.livesdk.gift.fastgift;

import X.C1644150smI;
import X.C1644220smP;
import X.C1644490smq;
import X.C658270Pl8;
import X.InterfaceC1461790o2A;
import X.InterfaceC1639050se4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0200000_32;
import android.app.Dialog;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class PopupGiftDialogFragment extends LiveDialogFragment {
    public static final C1644220smP Companion = new Object() { // from class: X.0smP
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public FastGiftViewModel viewModel;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/gift/fastgift/PopupGiftDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PopupGiftDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final FastGiftViewModel getViewModel() {
        FastGiftViewModel fastGiftViewModel = this.viewModel;
        if (fastGiftViewModel != null) {
            return fastGiftViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    private final void initViews() {
        List<C1644490smq> list;
        C1644490smq c1644490smq;
        final Ref.IntRef intRef = new Ref.IntRef();
        GiftManagerKt.LIZ.getClass();
        C1644150smI c1644150smILJIL = GiftManagerKt.LJIL();
        if (c1644150smILJIL != null && c1644150smILJIL.LIZIZ != null && c1644150smILJIL.LIZ != null && c1644150smILJIL.LIZJ != null && (list = c1644150smILJIL.LIZLLL) != null && list.size() == 2) {
            if (getViewModel().dl1() == 1) {
                c1644490smq = c1644150smILJIL.LIZLLL.get(0);
            } else {
                c1644490smq = c1644150smILJIL.LIZLLL.get(1);
            }
            BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0smH
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    DraweeController controller;
                    Animatable animatable2;
                    DraweeController controller2;
                    Animatable animatable3;
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (i == 2) {
                        DraweeView draweeView = (DraweeView) this._$_findCachedViewById(R.id.ua5);
                        if (draweeView != null && (controller2 = draweeView.getController()) != null && (animatable3 = controller2.getAnimatable()) != null) {
                            animatable3.start();
                        }
                        DraweeView draweeView2 = (DraweeView) this._$_findCachedViewById(R.id.ua4);
                        if (draweeView2 != null && (controller = draweeView2.getController()) != null && (animatable2 = controller.getAnimatable()) != null) {
                            animatable2.start();
                        }
                    }
                }
            };
            DraweeView draweeView = (DraweeView) _$_findCachedViewById(R.id.ua5);
            if (draweeView != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(c1644490smq.LIZ.getUrls().get(0));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
            DraweeView draweeView2 = (DraweeView) _$_findCachedViewById(R.id.ua4);
            if (draweeView2 != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(c1644490smq.LIZJ.getUrls().get(0));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(baseControllerListener);
                draweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.f0f);
            if (textView != null) {
                textView.setText(((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(c1644490smq.LIZIZ, ""));
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.ua4);
            if (view_$_findCachedViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS44S0200000_32(this, c1644490smq, 0));
            }
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.close);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 698));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.dw2);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 699));
        }
    }

    public final void setViewModel(FastGiftViewModel fastGiftViewModel) {
        Intrinsics.checkNotNullParameter(fastGiftViewModel, "<set-?>");
        this.viewModel = fastGiftViewModel;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bdd);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0smS
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return false;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @JvmStatic
    public static final PopupGiftDialogFragment newInstance(FastGiftViewModel vm) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(vm, "vm");
        PopupGiftDialogFragment popupGiftDialogFragment = new PopupGiftDialogFragment();
        popupGiftDialogFragment.setViewModel(vm);
        return popupGiftDialogFragment;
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            window.setAttributes(window.getAttributes());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3971, viewGroup, false);
    }
}
