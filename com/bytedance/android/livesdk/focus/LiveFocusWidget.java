package com.bytedance.android.livesdk.focus;

import X.AnonymousClass0681;
import X.C04C2;
import X.C04YG;
import X.C062U;
import X.C1621630sBy;
import X.C1713006gX;
import X.C309360Bxj;
import X.C629250OfQ;
import X.C638160Otn;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC312150C5i;
import X.InterfaceC637670Ot0;
import X.InterfaceC639430Ovq;
import X.InterfaceC639450Ovs;
import X.InterfaceC639470Ovu;
import Y.AConsumerS102S0100000_15;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.focus.LiveFocusWidget;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S0001000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveFocusWidget extends LiveWidget implements InterfaceC639430Ovq, AnonymousClass0681 {
    public static final int g = UtilityKotlinExtentionsKt.LJIIJ(134) + UtilityKotlinExtentionsKt.LJIIJ(8);
    public static final int h = UtilityKotlinExtentionsKt.LJIIJ(340) + UtilityKotlinExtentionsKt.LJIIJ(8);
    public static final int i = UtilityKotlinExtentionsKt.LJIIJ(12);
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 263));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 262));
    public FocusAndExposureManager c;
    public Disposable d;
    public Disposable e;
    public boolean f;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC639430Ovq
    public final boolean n1() {
        FocusAndExposureManager focusAndExposureManager = this.c;
        if (focusAndExposureManager == null || !focusAndExposureManager.LJIIIZ) {
            return false;
        }
        return true;
    }

    public static InterfaceC637670Ot0 Jg() {
        InterfaceC639450Ovs value;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream = C309360Bxj.LJIIJ().getLiveStream();
        if (liveStream != null && (value = liveStream.getValue()) != null) {
            return value.LJFF();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1713006gX.LIZLLL().LJ().removeRecordStatsChangeListener(this);
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void Ig() {
        Long value = new SSettingKey<Long>() { // from class: X.04VE
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.e = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 395), 172));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IFocusContext value;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Rect rectLIZ;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC1702406ep<IFocusContext> interfaceC1702406epGo1;
        super.onCreate();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epGo1 = roomContextLIZLLL.go1()) != null) {
            value = interfaceC1702406epGo1.getValue();
            if (value != null) {
                value.SM(this);
            }
        } else {
            value = null;
        }
        if (C062U.LIZ.getValue().booleanValue() && (liveStream = C309360Bxj.LJIIJ().getLiveStream()) != null && liveStream.getValue() != null && value != null) {
            Ig();
        }
        InterfaceC639470Ovu interfaceC639470Ovu = new InterfaceC639470Ovu() { // from class: X.0Osz
            @Override // X.InterfaceC639470Ovu
            public final C637690Ot2 getCameraECInfo() {
                int i2;
                C629190OfK c629190OfKLIZ;
                C629190OfK c629190OfKLIZ2;
                C637690Ot2 c637690Ot2 = new C637690Ot2();
                this.LIZ.getClass();
                InterfaceC637670Ot0 interfaceC637670Ot0Jg = LiveFocusWidget.Jg();
                int i3 = 0;
                if (interfaceC637670Ot0Jg != null && (c629190OfKLIZ2 = interfaceC637670Ot0Jg.LIZ()) != null) {
                    i2 = c629190OfKLIZ2.LIZJ;
                } else {
                    i2 = 0;
                }
                c637690Ot2.LIZJ = i2;
                InterfaceC637670Ot0 interfaceC637670Ot0Jg2 = LiveFocusWidget.Jg();
                if (interfaceC637670Ot0Jg2 != null && (c629190OfKLIZ = interfaceC637670Ot0Jg2.LIZ()) != null) {
                    i3 = c629190OfKLIZ.LIZ;
                }
                c637690Ot2.LIZ = i3;
                return c637690Ot2;
            }

            @Override // X.InterfaceC639470Ovu
            public final void x2(int i2) {
                Disposable disposable;
                this.LIZ.getClass();
                InterfaceC637670Ot0 interfaceC637670Ot0Jg = LiveFocusWidget.Jg();
                if (interfaceC637670Ot0Jg != null) {
                    interfaceC637670Ot0Jg.setExposureCompensation(i2);
                }
                LiveFocusWidget liveFocusWidget = this.LIZ;
                Disposable disposable2 = liveFocusWidget.d;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = liveFocusWidget.d) != null) {
                    disposable.dispose();
                }
                Long value3 = C637640Osx.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                liveFocusWidget.d = Observable.timer(value3.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS30S0001000_15(i2, 6), 172));
            }
        };
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        this.c = new FocusAndExposureManager(containerView, (ImageView) this.a.getValue(), (C04C2) this.b.getValue(), interfaceC639470Ovu);
        if (C629250OfQ.LIZ.getValue().booleanValue()) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_SET_EXPOSURE, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LJIIIIZZ("LiveFocusWidget set exposure listener", "status_msg");
            c944660aa5LIZJ.LJIILJJIL("success");
            c944660aa5LIZJ.LIZ().LIZ();
        }
        int i2 = g;
        int iLJIL = h;
        C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value2 = room.getValue()) != null && (roomSpecificSceneTypeInfo = value2.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLandscapeVertical() && (rectLIZ = C638160Otn.LIZ()) != null) {
            i2 = rectLIZ.top;
            iLJIL = C1621630sBy.LJIL() - rectLIZ.bottom;
        }
        int i3 = i;
        FocusAndExposureManager focusAndExposureManager = this.c;
        if (focusAndExposureManager != null) {
            focusAndExposureManager.LJI = i3;
            focusAndExposureManager.LJ = i2;
            focusAndExposureManager.LJII = i3;
            focusAndExposureManager.LJFF = iLJIL;
        }
    }

    @Override // X.AnonymousClass0681
    public final void onChange(ILiveRecordService.RecordStatus status) {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == ILiveRecordService.RecordStatus.RECORDING) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }

    @Override // X.InterfaceC639430Ovq
    public final boolean G3(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FocusAndExposureManager focusAndExposureManager = this.c;
        if (focusAndExposureManager != null && focusAndExposureManager.LIZIZ(event) && !this.f) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC639430Ovq
    public final void fe(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
            return;
        }
        FocusAndExposureManager focusAndExposureManager = this.c;
        if (focusAndExposureManager != null) {
            focusAndExposureManager.LJFF(event.getX(), event.getY());
            focusAndExposureManager.LJ(event.getX(), event.getY());
            FocusAndExposureManager.LIZJ(false);
        }
        InterfaceC637670Ot0 interfaceC637670Ot0Jg = Jg();
        if (interfaceC637670Ot0Jg != null) {
            interfaceC637670Ot0Jg.setFocusAreas(this.containerView.getWidth(), this.containerView.getHeight(), (int) event.getX(), (int) event.getY());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("focus on ");
        sb.append(event.getX());
        sb.append(", ");
        sb.append(event.getY());
        ALogger.d("FocusWidget", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(event.getX());
        sb2.append('-');
        sb2.append(event.getY());
        linkedHashMap.put("point", StringBuilderCache.release(sb2));
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_CAMERA_CLICK_EXPOSURE, linkedHashMap);
    }

    @Override // X.InterfaceC639430Ovq
    public final void ta(MotionEvent e1, MotionEvent e2, float f) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        FocusAndExposureManager focusAndExposureManager = this.c;
        if (focusAndExposureManager != null) {
            focusAndExposureManager.LIZLLL(f);
        }
    }
}
