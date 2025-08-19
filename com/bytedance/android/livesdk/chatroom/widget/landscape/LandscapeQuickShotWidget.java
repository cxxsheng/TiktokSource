package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.AbstractC1443570nYm;
import X.AbstractC1767206pH;
import X.AnonymousClass0701;
import X.C06XK;
import X.C06YB;
import X.C07JV;
import X.C07NJ;
import X.C1767306pI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1668106Yi;
import X.InterfaceC1767806pN;
import X.InterfaceC1772606q9;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.QuickShotPresenter;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.QuickShotShotControl, needDynamicControl = true, type = PlayerViewControl.Type.ALPHA)
/* loaded from: classes34.dex */
public final class LandscapeQuickShotWidget extends AbstractC1767206pH implements InterfaceC1767806pN, Observer<KVData>, InterfaceC1668106Yi {
    public ImageView a;
    public IAnchorBacktrackService b;
    public QuickShotPresenter c;
    public IRoom d;
    public boolean e = true;
    public final CompositeDisposable f = new CompositeDisposable();
    public final CompositeDisposable g = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4092;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1767206pH, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        List listMutableListOf;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quick_shot_layer_show", "data_live_quick_shot_layer_hide", "data_audience_backtrace_service", "data_backtrack_service", "data_live_quick_record_start", "data_live_quick_record_finish")) != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                dataCenter.removeObserver((String) it.next(), this);
            }
        }
        this.f.clear();
        this.g.clear();
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.e;
    }

    public final void Jg(boolean z) {
        IRoomAuthStatus roomAuthStatus;
        IRoom iRoom = this.d;
        boolean z2 = false;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.enableLandscapeQuickShot()) {
            z2 = true;
        }
        ImageView imageView = null;
        if (!z2) {
            ImageView imageView2 = this.a;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
            } else {
                imageView = imageView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(imageView);
            return;
        }
        ImageView imageView3 = this.a;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
        } else {
            imageView = imageView3;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(imageView, !z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C06XK c06xkProvideVSPlayerViewControlService;
        C06XK c06xkProvideVSPlayerViewControlService2;
        C06XK c06xkProvideVSPlayerViewControlService3;
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        String key = t2.getKey();
        IAnchorBacktrackService.State state = null;
        boolean z = true;
        switch (key.hashCode()) {
            case -1956533084:
                if (key.equals("data_live_quick_record_start")) {
                    this.e = true;
                    InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
                    if (interfaceC1772606q9LIZ != null && (c06xkProvideVSPlayerViewControlService3 = interfaceC1772606q9LIZ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                        c06xkProvideVSPlayerViewControlService3.LJIIIZ(false);
                        break;
                    }
                }
                break;
            case -904942447:
                if (key.equals("data_live_quick_record_finish")) {
                    this.e = true;
                    break;
                }
                break;
            case 118051045:
                if (key.equals("data_backtrack_service")) {
                    IAnchorBacktrackService iAnchorBacktrackService = this.b;
                    if (iAnchorBacktrackService != null) {
                        state = iAnchorBacktrackService.getState();
                    }
                    if (state != IAnchorBacktrackService.State.BACKTRACK_DOING) {
                        z = false;
                    }
                    Jg(z);
                    break;
                }
                break;
            case 836394094:
                if (key.equals("data_audience_backtrace_service")) {
                    IAnchorBacktrackService iAnchorBacktrackService2 = this.b;
                    if (iAnchorBacktrackService2 != null) {
                        state = iAnchorBacktrackService2.getState();
                    }
                    if (state != IAnchorBacktrackService.State.BACKTRACK_DOING) {
                        z = false;
                    }
                    Jg(z);
                    break;
                }
                break;
            case 2132946469:
                if (key.equals("data_live_quick_shot_layer_hide")) {
                    this.e = true;
                    InterfaceC1772606q9 interfaceC1772606q9LIZ2 = C1767306pI.LIZ();
                    if (interfaceC1772606q9LIZ2 != null && (c06xkProvideVSPlayerViewControlService2 = interfaceC1772606q9LIZ2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                        c06xkProvideVSPlayerViewControlService2.LJIIIZ(false);
                        break;
                    }
                }
                break;
            case 2133273568:
                if (key.equals("data_live_quick_shot_layer_show")) {
                    this.e = false;
                    InterfaceC1772606q9 interfaceC1772606q9LIZ3 = C1767306pI.LIZ();
                    if (interfaceC1772606q9LIZ3 != null && (c06xkProvideVSPlayerViewControlService = interfaceC1772606q9LIZ3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                        c06xkProvideVSPlayerViewControlService.LJIIIZ(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IRoom iRoom;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        PadOrientation value;
        boolean z;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged2;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII2;
        C07JV c07jvLJIJI;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII3;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged3;
        InterfaceC918970Zue interfaceC918970Zue;
        List listMutableListOf;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Disposable disposableLIZ;
        ImageView imageView = null;
        this.b = (IAnchorBacktrackService) this.dataCenter.get("data_backtrack_service", (String) null);
        InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
        if (interfaceC1772606q9LIZ != null && (c06xkProvideVSPlayerViewControlService = interfaceC1772606q9LIZ.provideVSPlayerViewControlService(this.dataCenter)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtCl1, new ALambdaS887S0100000_3(this, 724))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.g);
        }
        View viewFindViewById = findViewById(R.id._1hh_res_0x7f0ab2ed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (ImageView) viewFindViewById;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room")) != null) {
            this.d = iRoom;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            this.c = new QuickShotPresenter(context, dataCenter2, iRoom, this);
            ImageView imageView2 = this.a;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
                imageView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS41S0100000_3(this, 168));
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null && (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quick_shot_layer_show", "data_live_quick_shot_layer_hide", "data_audience_backtrace_service", "data_backtrack_service", "data_live_quick_record_start", "data_live_quick_record_finish")) != null) {
                Iterator it = listMutableListOf.iterator();
                while (it.hasNext()) {
                    dataCenter3.observe((String) it.next(), this);
                }
            }
            Jg(false);
            if (PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(null, this)) != null && (interfaceC1162704ZyLJII3 = c07jvLJIJI.LJII()) != null && (observableOnValueChanged3 = interfaceC1162704ZyLJII3.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged3.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 723), 472));
            }
            ImageView imageView3 = this.a;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
                imageView3 = null;
            }
            LiveAccessibilityHelper.LIZIZ(imageView3, "快拍", true);
            if (PadConfigUtils.LIZJ()) {
                ImageView imageView4 = this.a;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
                    imageView4 = null;
                }
                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(null, this);
                if (c07jvLJIJI2 != null && (interfaceC1162704ZyLJII2 = c07jvLJIJI2.LJII()) != null) {
                    value = interfaceC1162704ZyLJII2.getValue();
                } else {
                    value = null;
                }
                if (value == PadOrientation.LANDSCAPE) {
                    z = true;
                } else {
                    z = false;
                }
                UtilityKotlinExtentionsKt.LJJIFFI(imageView4, z);
                C07JV c07jvLJIJI3 = AnonymousClass0701.LJIJI(null, this);
                if (c07jvLJIJI3 != null && (interfaceC1162704ZyLJII = c07jvLJIJI3.LJII()) != null && (observableOnValueChanged2 = interfaceC1162704ZyLJII.onValueChanged()) != null) {
                    observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 725), 472));
                }
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 726), 472))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode2 = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
            if (interfaceC1162204ZtCastScreenMode2 != null && interfaceC1162204ZtCastScreenMode2.getValue().booleanValue()) {
                ImageView imageView5 = this.a;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
                    imageView5 = null;
                }
                UtilityKotlinExtentionsKt.LJJIFFI(imageView5, false);
            }
            ImageView imageView6 = this.a;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickShotBtn");
            } else {
                imageView = imageView6;
            }
            imageView.setImageResource(R.drawable.__res_0x7f086b1f);
        }
    }

    @Override // X.InterfaceC1767806pN
    public final void i0(int i, long j, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        C07NJ.LIZIZ(i, j, failReason);
    }

    @Override // X.InterfaceC1767806pN
    public final PopupWindow Ga(long j, Bitmap bitmap, VideoViewParams videoParam) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(videoParam, "videoParam");
        QuickShotParam quickShotParam = new QuickShotParam(this.contentView, bitmap, "", j);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        dataCenter.lambda$put$1("data_live_quick_shot_bitmap", quickShotParam);
        return null;
    }

    @Override // X.InterfaceC1767806pN
    public final void r9(String path, long j, Bitmap bitmap, VideoViewParams videoParam) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(videoParam, "videoParam");
        QuickShotParam quickShotParam = new QuickShotParam(this.contentView, bitmap, path, j);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C07NJ.LIZJ(dataCenter, quickShotParam);
    }
}
