package com.bytedance.android.live.revlink.impl.multianchor.connect;

import X.AbstractC20938816pz;
import X.C20881316gi;
import X.C20901916k2;
import X.C20937516pm;
import X.C20937716po;
import X.C20939316q4;
import X.C20940616qH;
import X.C21000816zz;
import X.C210024170p;
import X.C21223317um;
import X.C263050ACm;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638720sdX;
import X.InterfaceC20901816k1;
import X.InterfaceC20938316pu;
import X.InterfaceC20941316qO;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ICrossRoomRTCInfoContent;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public /* synthetic */ class AnchorRtcConnectManager$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public AnchorRtcConnectManager$attach$1(Object obj) {
        super(1, obj, AnchorRtcConnectManager.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
        ILinkerLeaveContent iLinkerLeaveContent;
        InterfaceC20941316qO interfaceC20941316qOI0;
        IAnchorLinkUser guestInfo;
        String linkMicIdStr;
        String strLIZ;
        String strSimpleString;
        AnchorRtcConnectManager anchorRtcConnectManager = (AnchorRtcConnectManager) this.receiver;
        anchorRtcConnectManager.getClass();
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) interfaceC1638720sdX).castTo(ILinkerMessage.class);
            int type = (int) iLinkerMessage.getType();
            C20937516pm c20937516pm = null;
            if (type != 7) {
                if (type == 49) {
                    C20939316q4 c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL();
                    if (c20939316q4LJJIIJZLJL != null) {
                        JSONObject jSONObject = new JSONObject();
                        ICrossRoomRTCInfoContent crossRoomRTCInfoContent = iLinkerMessage.getCrossRoomRTCInfoContent();
                        if (crossRoomRTCInfoContent != null) {
                            IMultiChannelInfo multiChannelInfo = crossRoomRTCInfoContent.getMultiChannelInfo();
                            if (multiChannelInfo != null) {
                                strLIZ = C263050ACm.LIZ(multiChannelInfo);
                            } else {
                                strLIZ = null;
                            }
                            C20881316gi.LIZLLL(jSONObject, "multi_channel_info", strLIZ);
                            IPreRtcInfo preRtcInfo = crossRoomRTCInfoContent.getPreRtcInfo();
                            if (preRtcInfo != null) {
                                strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo);
                            } else {
                                strSimpleString = null;
                            }
                            C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
                        }
                        C20939316q4.LJIIL(iLinkerMessage, jSONObject);
                        c20939316q4LJJIIJZLJL.LIZJ(jSONObject);
                        c20939316q4LJJIIJZLJL.LJJJJJ("receive_cross_room_rtc_info_msg", jSONObject, false);
                    }
                    InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
                    if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.U1()) {
                        C210024170p c210024170p = C210024170p.LIZ;
                        if (c210024170p.getValue().booleanValue() || ((int) iLinkerMessage.getScene()) == 7) {
                            if (c210024170p.getValue().booleanValue()) {
                                int scene = (int) iLinkerMessage.getScene();
                                Integer[] value = new SSettingKey<Integer[]>() { // from class: X.01jY
                                    {
                                        Integer[] numArr = {7, 1};
                                        Integer[] numArr2 = {7, 1};
                                    }
                                }.getValue();
                                Intrinsics.checkNotNull(value);
                                if (!ArraysKt___ArraysKt.contains(value, Integer.valueOf(scene))) {
                                    return;
                                }
                            }
                            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20901916k2.LIZIZ();
                            if (interfaceC20938316puLIZIZ2 != null && interfaceC20938316puLIZIZ2.S1() && !c210024170p.getValue().booleanValue()) {
                                return;
                            }
                            InterfaceC20938316pu interfaceC20938316puLIZIZ3 = C20901916k2.LIZIZ();
                            if (interfaceC20938316puLIZIZ3 != null && iLinkerMessage.getLinkerId() == interfaceC20938316puLIZIZ3.getChannelId()) {
                                ICrossRoomRTCInfoContent crossRoomRTCInfoContent2 = iLinkerMessage.getCrossRoomRTCInfoContent();
                                if (crossRoomRTCInfoContent2 == null) {
                                    return;
                                }
                                anchorRtcConnectManager.LIZIZ.el1(crossRoomRTCInfoContent2.getPreRtcInfo(), crossRoomRTCInfoContent2.getMultiChannelInfo(), "crossRoomRtcInfoMsg");
                                return;
                            }
                            C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", "unexpected crossRoomRtcInfoMsg from different channel", null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC20938316pu interfaceC20938316puLIZIZ4 = C20901916k2.LIZIZ();
            if (interfaceC20938316puLIZIZ4 == null || !interfaceC20938316puLIZIZ4.U1()) {
                return;
            }
            C210024170p c210024170p2 = C210024170p.LIZ;
            if (!c210024170p2.getValue().booleanValue() && ((int) iLinkerMessage.getScene()) != 7) {
                return;
            }
            if (c210024170p2.getValue().booleanValue()) {
                int scene2 = (int) iLinkerMessage.getScene();
                Integer[] value2 = new SSettingKey<Integer[]>() { // from class: X.01jY
                    {
                        Integer[] numArr = {7, 1};
                        Integer[] numArr2 = {7, 1};
                    }
                }.getValue();
                Intrinsics.checkNotNull(value2);
                if (!ArraysKt___ArraysKt.contains(value2, Integer.valueOf(scene2))) {
                    return;
                }
            }
            InterfaceC20938316pu interfaceC20938316puLIZIZ5 = C20901916k2.LIZIZ();
            if (interfaceC20938316puLIZIZ5 != null && iLinkerMessage.getLinkerId() == interfaceC20938316puLIZIZ5.getChannelId()) {
                Lazy lazy = C20940616qH.LIZ;
                ILinkerLeaveContentBridge leave = iLinkerMessage.getLeave();
                if (leave == null || (iLinkerLeaveContent = (ILinkerLeaveContent) leave.castTo(ILinkerLeaveContent.class)) == null) {
                    return;
                }
                C20937516pm c20937516pm2 = anchorRtcConnectManager.LIZIZ;
                c20937516pm2.getClass();
                c20937516pm2.el1(iLinkerLeaveContent.getPreRtcInfo(), iLinkerLeaveContent.getMultiChannelInfo(), "leaveMsg");
                InterfaceC20901816k1 interfaceC20901816k1 = c20937516pm2.c;
                if (interfaceC20901816k1 == null || (interfaceC20941316qOI0 = interfaceC20901816k1.I0()) == null || (guestInfo = interfaceC20941316qOI0.getGuestInfo(iLinkerLeaveContent.getUserIdStr(), null)) == null || (linkMicIdStr = guestInfo.getLinkMicIdStr()) == null) {
                    return;
                }
                C20937716po c20937716po = c20937516pm2.e;
                IPreRtcInfo preRtcInfo2 = iLinkerLeaveContent.getPreRtcInfo();
                c20937716po.getClass();
                if (Intrinsics.areEqual(linkMicIdStr, c20937716po.LIZIZ())) {
                    return;
                }
                AbstractC20938816pz abstractC20938816pz = c20937716po.LIZJ.get(linkMicIdStr);
                if (abstractC20938816pz != null && abstractC20938816pz.LIZIZ && preRtcInfo2 != null && !C20940616qH.LJ(preRtcInfo2, linkMicIdStr)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rendered frame ");
                    sb.append(linkMicIdStr);
                    sb.append(" become invalid since leaveMsg");
                    C21223317um.LJ("ttlive_anchor_connect_frame", StringBuilderCache.release(sb), null);
                    C21000816zz c21000816zz = C21000816zz.LIZ;
                    c21000816zz.getClass();
                    if (((Boolean) C21000816zz.LJIIIZ.getValue(c21000816zz, C21000816zz.LIZIZ[7])).booleanValue()) {
                        c20937716po.LIZJ.remove(linkMicIdStr);
                        C20937516pm c20937516pm3 = c20937716po.LIZIZ;
                        if (c20937516pm3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
                        } else {
                            c20937516pm = c20937516pm3;
                        }
                        ((InterfaceC1616790s4A) c20937516pm.l.LIZ(c20937516pm, C20937516pm.p[6])).LIZ(linkMicIdStr);
                    }
                }
                c20937716po.LIZLLL();
                return;
            }
            C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", "unexpected leaveMsg from different channel", null);
        }
    }
}
