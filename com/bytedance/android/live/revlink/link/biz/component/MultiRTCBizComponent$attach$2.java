package com.bytedance.android.live.revlink.link.biz.component;

import X.C20876516fw;
import X.C20937516pm;
import X.InterfaceC20923716nY;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.livesdk.link.model.IMultiChannelData;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.revenue.platform.api.core.MapKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiRTCBizComponent$attach$2 extends FunctionReferenceImpl implements Function1<IMultiChannelDataBridge, Unit> {
    public MultiRTCBizComponent$attach$2(Object obj) {
        super(1, obj, MultiRTCBizComponent.class, "onMultiChannelInfoChange", "onMultiChannelInfoChange(Lcom/bytedance/android/livesdk/link/model/bridge/IMultiChannelDataBridge;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMultiChannelDataBridge iMultiChannelDataBridge) {
        invoke2(iMultiChannelDataBridge);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IMultiChannelDataBridge iMultiChannelDataBridge) {
        IMultiChannelInfo iMultiChannelInfo;
        UnexpectedFrameMonitor unexpectedFrameMonitor;
        MultiRTCBizComponent multiRTCBizComponent = (MultiRTCBizComponent) this.receiver;
        multiRTCBizComponent.getClass();
        if (iMultiChannelDataBridge != null) {
            IMultiChannelData iMultiChannelData = (IMultiChannelData) iMultiChannelDataBridge;
            IMultiChannelInfoBridge multiChannel = iMultiChannelData.getMultiChannel();
            if (multiChannel != null) {
                iMultiChannelInfo = (IMultiChannelInfo) multiChannel;
            } else {
                iMultiChannelInfo = null;
            }
            C20876516fw c20876516fwD1 = multiRTCBizComponent.a.d1();
            if (c20876516fwD1 != null && (unexpectedFrameMonitor = c20876516fwD1.n) != null) {
                unexpectedFrameMonitor.LJIJI(iMultiChannelData.getPreRtcInfo());
            }
            if (multiRTCBizComponent.o) {
                C20937516pm c20937516pmLJIILL = multiRTCBizComponent.LJIILL();
                if (c20937516pmLJIILL != null) {
                    c20937516pmLJIILL.el1(iMultiChannelData.getPreRtcInfo(), iMultiChannelInfo, "getCrossRoomRtcInfo");
                    return;
                }
                return;
            }
            multiRTCBizComponent.h.bl1(iMultiChannelInfo, true);
            if (iMultiChannelInfo == null || !iMultiChannelInfo.getUseMultiChannel()) {
                return;
            }
            if (multiRTCBizComponent.c.LJJIII()) {
                InterfaceC20923716nY interfaceC20923716nY = multiRTCBizComponent.c;
                Map<Long, String> channelMap = iMultiChannelInfo.getChannelMap();
                if (channelMap == null) {
                    channelMap = MapKt.kmpMapOf(new Pair[0]);
                }
                interfaceC20923716nY.LJJJ(channelMap, "getCrossRoomRtcInfo", String.valueOf(multiRTCBizComponent.a.getChannelID()));
                return;
            }
            InterfaceC20923716nY interfaceC20923716nY2 = multiRTCBizComponent.c;
            Map<Long, String> channelMap2 = iMultiChannelInfo.getChannelMap();
            if (channelMap2 == null) {
                channelMap2 = MapKt.kmpMapOf(new Pair[0]);
            }
            interfaceC20923716nY2.LLILLIZIL(channelMap2, "getCrossRoomRtcInfo", String.valueOf(multiRTCBizComponent.a.getChannelID()));
        }
    }
}
