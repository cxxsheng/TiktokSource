package com.bytedance.android.live.broadcast.widget.livepreview;

import X.C1300804wF;
import X.C1301004wH;
import X.C1442190nWY;
import X.C1442200nWZ;
import X.C1442210nWa;
import X.C1445270nbW;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702406ep;
import X.InterfaceC312150C5i;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.dialog.PreviewToolbarButton;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewLiveLeftBottomWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public PreviewAudioInteractModeViewModel q;
    public C1300804wF r;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLivePkWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, s[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewLiveLeftBottomWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        s = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        PreviewAudioInteractModeViewModel value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        super.onCreate();
        StartLiveViewModel startLiveViewModelZh = zh();
        RecyclerView recyclerView = null;
        if (startLiveViewModelZh != null && (interfaceC1702406epAl1 = startLiveViewModelZh.al1()) != null) {
            value = interfaceC1702406epAl1.getValue();
        } else {
            value = null;
        }
        this.q = value;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup instanceof RecyclerView) {
            recyclerView = (RecyclerView) viewGroup;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f = 110;
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.TALK_ROOM_MODE, new C1442210nWa((int) UtilityKotlinExtentionsKt.LJIIIZ(f), (int) UtilityKotlinExtentionsKt.LJIIIZ(f), new ALambdaS861S0100000_30(this, 326), Integer.valueOf(R.drawable.__res_0x7f086316), 4), new ALambdaS914S0100000_30(this, 498), false, 8));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.KTV_MODE, new C1442210nWa((int) UtilityKotlinExtentionsKt.LJIIIZ(f), (int) UtilityKotlinExtentionsKt.LJIIIZ(f), new ALambdaS861S0100000_30(this, 327), Integer.valueOf(R.drawable.__res_0x7f086316), 4), new ALambdaS914S0100000_30(this, 499), false, 8));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.CHORUS_MODE, new C1442210nWa((int) UtilityKotlinExtentionsKt.LJIIIZ(f), (int) UtilityKotlinExtentionsKt.LJIIIZ(f), new ALambdaS861S0100000_30(this, 328), Integer.valueOf(R.drawable.__res_0x7f086316), 4), new ALambdaS914S0100000_30(this, LivePhotoEditExperiments.DEFAULT), false, 8));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.RADIO_MODE, new C1442210nWa((int) UtilityKotlinExtentionsKt.LJIIIZ(f), (int) UtilityKotlinExtentionsKt.LJIIIZ(f), new ALambdaS861S0100000_30(this, 329), Integer.valueOf(R.drawable.__res_0x7f086316), 4), new ALambdaS914S0100000_30(this, 501), false, 8));
        StartLiveViewModel startLiveViewModelZh2 = zh();
        if (startLiveViewModelZh2 != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh2.vl1()) != null) {
            DataContextExtensionKt.LIZ(interfaceC1162204ZtVl1, new ALambdaS503S0200000_30((List) arrayList, (List<C1301004wH>) this, (PreviewLiveLeftBottomWidget) 49));
        }
        C1300804wF c1300804wF = new C1300804wF(arrayList, new ALambdaS503S0200000_30(this, (PreviewLiveLeftBottomWidget) arrayList2, (List<C1442200nWZ>) 50));
        this.r = c1300804wF;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1300804wF);
        }
    }

    public final void Ah(AudioInteractMode audioInteractMode) {
        Object obj;
        String str;
        String str2;
        String currentUserIdStr;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        PropertyOwner propertyOwner;
        PropertyOwner propertyOwner2;
        PreviewAudioInteractModeViewModel value2;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
            ToastUtil.centerToast("相机连接过程中暂不支持设置");
            return;
        }
        String str3 = null;
        if (this.q == null) {
            StartLiveViewModel startLiveViewModelZh = zh();
            if (startLiveViewModelZh != null && (interfaceC1702406epAl1 = startLiveViewModelZh.al1()) != null) {
                value2 = interfaceC1702406epAl1.getValue();
            } else {
                value2 = null;
            }
            this.q = value2;
        }
        PreviewAudioInteractModeViewModel previewAudioInteractModeViewModel = this.q;
        if (previewAudioInteractModeViewModel != null && (propertyOwner2 = previewAudioInteractModeViewModel.b) != null) {
            obj = propertyOwner2.c;
        } else {
            obj = null;
        }
        if (obj == audioInteractMode) {
            return;
        }
        if (previewAudioInteractModeViewModel != null && (propertyOwner = previewAudioInteractModeViewModel.b) != null) {
            propertyOwner.LIZJ(audioInteractMode);
        }
        Pair[] pairArr = new Pair[2];
        StartLiveViewModel startLiveViewModelZh2 = zh();
        if (startLiveViewModelZh2 != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh2.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
            str3 = value.sceneName;
        }
        String str4 = "";
        if (Intrinsics.areEqual(str3, UGCMonitor.TYPE_VIDEO)) {
            str = "video_live";
        } else if (!Intrinsics.areEqual(str3, "audio")) {
            str = "";
        } else {
            str = "voice_live";
        }
        pairArr[0] = TuplesKt.to("live_type", str);
        int i = C1442190nWY.LIZ[audioInteractMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str2 = "";
                    } else {
                        str2 = "chorus";
                    }
                } else {
                    str2 = "ktv";
                }
            } else {
                str2 = "live";
            }
        } else {
            str2 = "radio";
        }
        pairArr[1] = TuplesKt.to("function_type", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("shoot_way", C1445270nbW.LIZ);
        pairArr2[1] = TuplesKt.to("request_page", "live_take_preview");
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            str4 = currentUserIdStr;
        }
        pairArr2[2] = TuplesKt.to("anchor_id", str4);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr2);
        if (mapMapOf != null) {
            mapHashMapOf.putAll(mapMapOf);
        }
        C2359291HGy.LIZLLL().sendLogAsync("livesdk_takepage_play_icon_click", mapHashMapOf, new Object[0]);
    }
}
