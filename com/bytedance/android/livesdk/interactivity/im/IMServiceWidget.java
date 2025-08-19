package com.bytedance.android.livesdk.interactivity.im;

import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1861907Aw;
import X.C945080aal;
import X.InterfaceC1579120r5P;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IMServiceWidget extends RoomRecyclableWidget {
    public final int a = C1621630sBy.LIZJ(20.0f);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        final Room room;
        Boolean bool;
        IMIndustryServiceInfo imIndustryServiceInfo;
        IMIndustryServiceInfo imIndustryServiceInfo2;
        IMIndustryServiceInfo imIndustryServiceInfo3;
        IMIndustryServiceInfo imIndustryServiceInfo4;
        ConsultInfo consultInfo;
        ImageModel imageModel;
        ConsultInfo consultInfo2;
        InterfaceC1579120r5P hostIMService;
        if (Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.0OqI
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue(), Boolean.FALSE)) {
            ALogger.d("TTLIVE_IM_INDUSTRY", "IM entrance disabled by setting live_im_consult_switch");
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        IMIndustryServiceInfo iMIndustryServiceInfo = null;
        if (dataCenter != null) {
            Object obj = dataCenter.get("data_room", (String) null);
            if (!(obj instanceof Room)) {
                obj = null;
            }
            room = (Room) obj;
        } else {
            room = null;
        }
        if (ToolbarDynamicConfig.isV1Open()) {
            Lazy lazy = ToolbarComponentCheckManager.LIZ;
            ToolbarComponentCheckManager.LJ(this.dataCenter, C1861907Aw.LJ, new ToolbarComponentCheckInterface() { // from class: com.bytedance.android.livesdk.interactivity.im.IMServiceWidget.onLoad.1
                /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
                @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r11) {
                    /*
                        Method dump skipped, instructions count: 320
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.im.IMServiceWidget.AnonymousClass1.LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
                }
            });
            return;
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
            ((IMServiceWrapper) hostIMService).LIZLLL();
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (room != null && (imIndustryServiceInfo = room.getImIndustryServiceInfo()) != null && imIndustryServiceInfo.isEntranceOpen && (imIndustryServiceInfo2 = room.getImIndustryServiceInfo()) != null && imIndustryServiceInfo2.icon != null && Intrinsics.areEqual(bool, Boolean.TRUE) && (((imIndustryServiceInfo3 = room.getImIndustryServiceInfo()) != null && (consultInfo2 = imIndustryServiceInfo3.getConsultInfo()) != null && consultInfo2.roles == 2) || ((imIndustryServiceInfo4 = room.getImIndustryServiceInfo()) != null && (consultInfo = imIndustryServiceInfo4.getConsultInfo()) != null && consultInfo.roles == 1))) {
            IMIndustryServiceInfo imIndustryServiceInfo5 = room.getImIndustryServiceInfo();
            if (imIndustryServiceInfo5 != null && (imageModel = imIndustryServiceInfo5.icon) != null) {
                int i = this.a;
                Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(imageModel, i, i, true, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC918970Zue) observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS119S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(475), 334), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(270), 334));
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM entrance disabled, ");
        if (room != null) {
            iMIndustryServiceInfo = room.imIndustryServiceInfo;
        }
        sb.append(iMIndustryServiceInfo);
        sb.append(", service state : ");
        sb.append(bool);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.d("TTLIVE_IM_INDUSTRY", msg);
    }
}
