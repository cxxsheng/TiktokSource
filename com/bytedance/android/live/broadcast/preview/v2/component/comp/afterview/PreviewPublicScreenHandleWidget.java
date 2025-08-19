package com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview;

import X.C1415705Zg;
import X.C1444670naY;
import X.C15791060c;
import X.C2359291HGy;
import X.C2538209qL;
import X.C302980BnR;
import X.C638160Otn;
import X.InterfaceC1162704Zy;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445230nbS;
import X.InterfaceC1485280oe3;
import X.InterfaceC1548805v9;
import X.InterfaceC16036069n;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.AnchorPublicScreenSettingDialog;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewPublicScreenHandleWidget extends AbsPreviewWidget {
    public final String p = "PreviewPublicScreenHandleWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C15791060c.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 230), 130));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1415705Zg.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 231), 130));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
    }

    public final void onOpenPublicScreenConfigEvent(C1415705Zg c1415705Zg) {
        StartLiveScene startLiveScene;
        Fragment fragment;
        FragmentManager parentFragmentManager;
        IPublicScreenService iPublicScreenService;
        InterfaceC1445230nbS interfaceC1445230nbS;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        Pair<Integer, Integer> value;
        boolean z = false;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screen_height_setting_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("page_from", c1415705Zg.LIZ), TuplesKt.to("anchor_id", currentUserIdStr), TuplesKt.to("live_type", C1444670naY.LJFF(Jg().gl1().getValue()))), new Object[0]);
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (fragment = startLiveScene.c) != null && (parentFragmentManager = fragment.getParentFragmentManager()) != null && (iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)) != null) {
            PreviewDataContext.c.getClass();
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
            if (startLiveViewModel != null && (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) != null && (value = interfaceC1162704ZyRl1.getValue()) != null && value.getFirst().intValue() > 0) {
                z = true;
            }
            InterfaceC1548805v9 interfaceC1548805v9CreateAnchorPublicScreenConfigDialog = iPublicScreenService.createAnchorPublicScreenConfigDialog(z, C638160Otn.LIZIZ());
            if (interfaceC1548805v9CreateAnchorPublicScreenConfigDialog != null) {
                PublicScreenStyleHelper.LJFF(true, Jg().gl1().getValue());
                InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
                if (interfaceC1445080nbD2 != null && (interfaceC1445230nbS = (InterfaceC1445230nbS) interfaceC1445080nbD2.getAbility(InterfaceC1445230nbS.class)) != null) {
                    interfaceC1445230nbS.JV();
                }
                interfaceC1548805v9CreateAnchorPublicScreenConfigDialog.setCallback(new InterfaceC16036069n() { // from class: X.0nbO
                    @Override // X.InterfaceC16036069n
                    public final void onCancel() {
                        InterfaceC1445230nbS interfaceC1445230nbS2;
                        PublicScreenStyleHelper.LJIILJJIL = false;
                        PublicScreenStyleHelper.LJIIJ = 0L;
                        InterfaceC1445080nbD interfaceC1445080nbD3 = this.LIZ.f;
                        if (interfaceC1445080nbD3 != null && (interfaceC1445230nbS2 = (InterfaceC1445230nbS) interfaceC1445080nbD3.getAbility(InterfaceC1445230nbS.class)) != null) {
                            interfaceC1445230nbS2.SZ();
                        }
                    }

                    @Override // X.InterfaceC16036069n
                    public final void LIZ(Integer num, Integer num2) {
                        InterfaceC1445230nbS interfaceC1445230nbS2;
                        PublicScreenStyleHelper.LJIILJJIL = false;
                        PublicScreenStyleHelper.LJIIJ = 0L;
                        InterfaceC1445080nbD interfaceC1445080nbD3 = this.LIZ.f;
                        if (interfaceC1445080nbD3 != null && (interfaceC1445230nbS2 = (InterfaceC1445230nbS) interfaceC1445080nbD3.getAbility(InterfaceC1445230nbS.class)) != null) {
                            interfaceC1445230nbS2.SZ();
                        }
                    }
                });
                interfaceC1548805v9CreateAnchorPublicScreenConfigDialog.openDialog(parentFragmentManager);
            }
        }
    }

    public final void onOpenPublicScreenSettingDialogEvent(C15791060c c15791060c) {
        boolean z;
        boolean z2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        StartLiveScene startLiveScene;
        Fragment fragment;
        FragmentManager parentFragmentManager;
        C2538209qL c2538209qL;
        LiveMode value = Jg().gl1().getValue();
        int i = PublicScreenStyleHelper.LIZ;
        RoomCreateInfo value2 = Jg().kl1().getValue();
        if (value2 != null && (c2538209qL = value2.S) != null && c2538209qL.a == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        PublicScreenStyleHelper.LJIILIIL = z3;
        if (PublicScreenStyleHelper.LJIILJJIL && !z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        PublicScreenStyleHelper.LJIILJJIL = z2;
        AnchorPublicScreenSettingDialog anchorPublicScreenSettingDialog = new AnchorPublicScreenSettingDialog(c15791060c.LIZ, value, new ALambdaS834S0100000_3(value, 8));
        anchorPublicScreenSettingDialog.setCommentControlSettingItemProvider(new ALambdaS914S0100000_30(this, 232));
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        String currentUserIdStr = null;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (fragment = startLiveScene.c) != null && (parentFragmentManager = fragment.getParentFragmentManager()) != null) {
            anchorPublicScreenSettingDialog.open(parentFragmentManager);
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("page_from", c15791060c.LIZ);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        pairArr[1] = TuplesKt.to("anchor_id", String.valueOf(currentUserIdStr));
        pairArr[2] = TuplesKt.to("live_type", C1444670naY.LJFF(Jg().gl1().getValue()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screen_message_setting_click", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
    }
}
