package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C07PU;
import X.C0BVO;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC303280Bnv;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveMultiCameraStatusWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public View a;
    public TextView b;
    public final CompositeDisposable c = new CompositeDisposable();
    public final C07PU d = new InterfaceC303280Bnv() { // from class: X.07PU
        @Override // X.InterfaceC303280Bnv
        public final void LIZ(String[] strArr, int[] iArr) {
        }

        @Override // X.InterfaceC303280Bnv
        public final void onError(int i) {
            InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
            C0BVO value;
            if (i == -1) {
                PadOrientationHelperKt.centerToast("连接失败，请重试");
                this.LIZ.contentView.setVisibility(8);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ.dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null && (value = interfaceC1162704ZyPo1.getValue()) != null) {
                    value.LIZIZ();
                }
            }
        }

        @Override // X.InterfaceC303280Bnv
        public final void onInfo(int i, Object... params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4382;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.c.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int i;
        View view = this.contentView;
        if (((Boolean) this.dataCenter.get("data_multi_camera_stauts_visiable", (String) Boolean.FALSE)).booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        this.dataCenter.observe("data_switch_camera_view", this);
        this.dataCenter.observe("data_multi_camera_stauts_visiable", this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Object[] objArr;
        String str;
        KVData kVData = (KVData) obj;
        Long lValueOf = null;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1336064369) {
                if (iHashCode == 1548720553 && key.equals("data_switch_camera_view") && (objArr = (Object[]) kVData.getData(new String[0])) != null && (str = (String) ArraysKt___ArraysKt.getOrNull(objArr, 1)) != null) {
                    TextView textView = this.b;
                    if (str.length() > 5) {
                        if (textView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring = str.substring(0, 5);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append("...");
                            textView.setText(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (textView == null) {
                        return;
                    }
                    textView.setText(str);
                    return;
                }
                return;
            }
            if (!key.equals("data_multi_camera_stauts_visiable")) {
                return;
            }
            if (Intrinsics.areEqual(kVData.getData(), Boolean.TRUE) && this.contentView.getVisibility() != 0) {
                this.contentView.setVisibility(0);
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getRoomId());
                }
                iLiveLoggerLIZLLL.sendLog("multi_device_control_page_entrance_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("room_id", String.valueOf(lValueOf))), new Object[0]);
                return;
            }
            if (!Intrinsics.areEqual(kVData.getData(), Boolean.FALSE)) {
                return;
            }
            this.contentView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) throws Resources.NotFoundException {
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        C0BVO value;
        this.a = findViewById(R.id.tja);
        this.b = (TextView) findViewById(R.id.f1b);
        View view = this.a;
        if (view != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f061e8b);
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            } else if (background instanceof ShapeDrawable) {
                ((ShapeDrawable) background).getPaint().setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            } else if (background instanceof ColorDrawable) {
                ((ColorDrawable) background).setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS41S0100000_3(this, 18));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null && (value = interfaceC1162704ZyPo1.getValue()) != null) {
            value.LJIIIIZZ(this.d);
        }
        DisposableKt.bind(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS906S0100000_22(this, 54), 3)), this.c);
    }
}
