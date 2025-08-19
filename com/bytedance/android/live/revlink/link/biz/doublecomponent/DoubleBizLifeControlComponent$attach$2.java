package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C1419670mwE;
import X.C17PT;
import X.C20881316gi;
import X.C20900316jm;
import X.C20906816kp;
import X.C20906916kq;
import X.C20914816m7;
import X.C20924616nh;
import X.C20925416np;
import X.C20964416u7;
import X.C20991416yT;
import X.C20991716yW;
import X.C21000716zy;
import X.C21223317um;
import X.C21248617yr;
import X.C658270Pl8;
import X.InterfaceC20887716hk;
import X.InterfaceC20894716is;
import X.InterfaceC20905216kZ;
import X.InterfaceC20906416kl;
import X.InterfaceC20907116ks;
import X.InterfaceC20919616mt;
import X.InterfaceC20923716nY;
import X.InterfaceC20945216r1;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBanUser;
import com.bytedance.android.livesdk.link.model.ILinkerBanContent;
import com.bytedance.android.livesdk.link.model.ILinkerCloseContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchSceneContent;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleBizLifeControlComponent$attach$2 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
    public DoubleBizLifeControlComponent$attach$2(Object obj) {
        super(1, obj, DoubleBizLifeControlComponent.class, "onLinkerMsg", "onLinkerMsg(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
        invoke2(iLinkerMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkerMessage p0) {
        long messageId;
        String logId;
        String method;
        String method2;
        String logId2;
        String method3;
        String method4;
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ;
        List<IBanUser> banUsers;
        List<IBanUser> list;
        String idString;
        ISwitchSceneData switchSceneData;
        List<C20991716yW> listEmptyList;
        C20991716yW next;
        String str;
        String linkMicIdStr;
        InterfaceC20907116ks interfaceC20907116ksLJJIJIIJI;
        ArrayList arrayList;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        InterfaceC20906416kl interfaceC20906416klLJJJ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        DoubleBizLifeControlComponent doubleBizLifeControlComponent = (DoubleBizLifeControlComponent) this.receiver;
        doubleBizLifeControlComponent.getClass();
        if (((int) p0.getScene()) == 1) {
            int type = (int) p0.getType();
            C20925416np c20925416npQA0 = null;
            String str2 = "";
            if (type != 2) {
                if (type != 15) {
                    if (type == 31) {
                        C20900316jm.LJJJJI(doubleBizLifeControlComponent).LJJIJL(p0);
                        ILinkerSwitchSceneContent switchSceneContent = p0.getSwitchSceneContent();
                        if (switchSceneContent != null && (switchSceneData = switchSceneContent.getSwitchSceneData()) != null && switchSceneData.getToScene() == 7) {
                            C20906816kp c20906816kp = doubleBizLifeControlComponent.d;
                            c20906816kp.getClass();
                            c20906816kp.c.g = true;
                            IMultiAnchorExtra iMultiAnchorExtraLIZIZ = C20914816m7.LIZIZ(switchSceneData);
                            if (iMultiAnchorExtraLIZIZ != null && C20964416u7.LIZIZ(iMultiAnchorExtraLIZIZ.getInviteRole()) && C20964416u7.LJ((int) iMultiAnchorExtraLIZIZ.getMatchType()) && (interfaceC20906416klLJJJ = C20900316jm.LJJJ(c20906816kp)) != null) {
                                interfaceC20906416klLJJJ.rg();
                            }
                            C21000716zy c21000716zy = C21000716zy.LIZ;
                            c21000716zy.getClass();
                            if (((Boolean) C21000716zy.LJJIIJZLJL.getValue(c21000716zy, C21000716zy.LIZIZ[27])).booleanValue()) {
                                StringBuilder sb = new StringBuilder("crossTalkMute anchors: ");
                                InterfaceC20923716nY interfaceC20923716nY = c20906816kp.b;
                                if (interfaceC20923716nY != null && (c20991416yTLJJIFFI = interfaceC20923716nY.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
                                    arrayList = new ArrayList();
                                    for (Object obj : listLJIIIZ) {
                                        C20991716yW c20991716yW = (C20991716yW) obj;
                                        if (c20991716yW.LJFF && Intrinsics.areEqual(c20991716yW.LJIILIIL, "rtc_user_join_crosstalk_backup")) {
                                            arrayList.add(obj);
                                        }
                                    }
                                } else {
                                    arrayList = null;
                                }
                                sb.append(arrayList);
                                C21223317um.LJ("ttlive_pk_anchor", sb.toString(), null);
                            } else if (c21000716zy.LJIILL()) {
                                C20991416yT c20991416yTLJJIFFI2 = c20906816kp.b.LJJIFFI();
                                if (c20991416yTLJJIFFI2 == null || (listEmptyList = c20991416yTLJJIFFI2.LJIIIZ()) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                Iterator<C20991716yW> it = listEmptyList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (!Intrinsics.areEqual(next.LIZ, c20906816kp.a.Gc1()) && !Intrinsics.areEqual(next.LIZ, C20900316jm.LJJLIIIIJ(c20906816kp).LIZJ())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                List<IAnchorLinkUser> linkedUsers = switchSceneData.getLinkedUsers();
                                if (linkedUsers != null) {
                                    for (IAnchorLinkUser iAnchorLinkUser : linkedUsers) {
                                        String linkMicIdStr2 = iAnchorLinkUser.getLinkMicIdStr();
                                        if (next != null) {
                                            str = next.LIZ;
                                        } else {
                                            str = null;
                                        }
                                        if (Intrinsics.areEqual(linkMicIdStr2, str) && (linkMicIdStr = iAnchorLinkUser.getLinkMicIdStr()) != null) {
                                            c20906816kp.b.LJIIIZ(linkMicIdStr, false, "switch");
                                        }
                                    }
                                }
                            }
                            InterfaceC20919616mt interfaceC20919616mtLJJJLIIL = C20900316jm.LJJJLIIL(c20906816kp);
                            if (interfaceC20919616mtLJJJLIIL != null) {
                                interfaceC20919616mtLJJJLIIL.reset();
                            }
                            IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(c20906816kp);
                            if (iPKLinkBizDataServiceLJJJLL != null) {
                                c20925416npQA0 = iPKLinkBizDataServiceLJJJLL.QA0(switchSceneData);
                            }
                            c20906816kp.c.g = true;
                            ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).markSwitchToMulti(true);
                            c20906816kp.b.LIZJ(C20900316jm.LJJLL(c20906816kp).LJ());
                            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(c20906816kp);
                            if (interfaceC20887716hkLJJIFFI != null) {
                                InterfaceC20894716is interfaceC20894716isLJIIJ = C20900316jm.LJJLIIIIJ(c20906816kp).LJIIJ();
                                if (interfaceC20894716isLJIIJ != null) {
                                    interfaceC20894716isLJIIJ.S81(C20906916kq.LIZJ);
                                }
                                interfaceC20887716hkLJJIFFI.o4(4, true, true);
                                if (c20925416npQA0 != null && (interfaceC20907116ksLJJIJIIJI = C20900316jm.LJJIJIIJI(c20906816kp)) != null) {
                                    interfaceC20907116ksLJJIJIIJI.Zf(c20925416npQA0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
                if (currentUser != null && (idString = currentUser.getIdString()) != null) {
                    str2 = idString;
                }
                ILinkerBanContent linkerBanContent = p0.getLinkerBanContent();
                if (linkerBanContent != null && (banUsers = linkerBanContent.getBanUsers()) != null && (list = CollectionsKt___CollectionsKt.toList(banUsers)) != null) {
                    if (list.size() == doubleBizLifeControlComponent.h) {
                        doubleBizLifeControlComponent.c.LIZJ("ban");
                        for (IBanUser iBanUser : list) {
                            if (Intrinsics.areEqual(str2, iBanUser.getUserId())) {
                                doubleBizLifeControlComponent.a.mj0().LJFF(iBanUser);
                                return;
                            }
                        }
                        return;
                    }
                    if (list.size() == doubleBizLifeControlComponent.i) {
                        IBanUser iBanUser2 = (IBanUser) list.get(0);
                        if (Intrinsics.areEqual(iBanUser2.getUserId(), str2)) {
                            doubleBizLifeControlComponent.a.mj0().LJFF(iBanUser2);
                            doubleBizLifeControlComponent.c.LIZJ("cut_short_pk");
                            return;
                        }
                        IBanUser iBanUser3 = (IBanUser) ((FlexModel) C21248617yr.LIZLLL(IBanUser.class));
                        iBanUser3.setUserId(str2);
                        iBanUser3.setReason(C1419670mwE.LIZIZ(R.string.__res_0x7f11aa82, new Object[0]));
                        doubleBizLifeControlComponent.a.mj0().LJFF(iBanUser3);
                        doubleBizLifeControlComponent.c.LIZJ("ban_guest");
                        return;
                    }
                    return;
                }
                return;
            }
            C20900316jm.LJJJJI(doubleBizLifeControlComponent).LJJIJIIJIL(p0);
            ILinkerCloseContent close = p0.getClose();
            if (close == null || close.getSource() != 1) {
                doubleBizLifeControlComponent.c.LIZJ("receive_link_message_2");
            }
            C20924616nh c20924616nhLJJIIJZLJL = C20900316jm.LJJIIJZLJL(doubleBizLifeControlComponent);
            long linkerId = p0.getLinkerId();
            int type2 = (int) p0.getType();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c20924616nhLJJIIJZLJL.getClass();
            ICommonMessageData commonData = p0.getCommonData();
            if (commonData != null && (method4 = commonData.getMethod()) != null && (interfaceC20945216r1LJIIIIZZ = c20924616nhLJJIIJZLJL.LJIIIIZZ()) != null && interfaceC20945216r1LJIIIIZZ.LIZ(method4)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZJ(jSONObject, "server_message_type", type2);
            long createTime = 0;
            if (commonData != null) {
                messageId = commonData.getMessageId();
            } else {
                messageId = 0;
            }
            C20881316gi.LIZJ(jSONObject, "server_message_id", messageId);
            if (commonData != null) {
                createTime = commonData.getCreateTime();
            }
            C20881316gi.LIZJ(jSONObject, "server_message_fetch_time", createTime);
            C20881316gi.LIZJ(jSONObject, "server_message_process_time", jCurrentTimeMillis);
            if (commonData == null || (logId = commonData.getLogId()) == null) {
                logId = "";
            }
            C20881316gi.LIZLLL(jSONObject, "server_message_log_id", logId);
            C20881316gi.LIZJ(jSONObject, "server_message_channel_id", linkerId);
            if (commonData != null && (method3 = commonData.getMethod()) != null) {
                str2 = method3;
            }
            C20881316gi.LIZLLL(jSONObject, "server_message_name", str2);
            String json = GsonProtectorUtils.toJson(Json.getGson(), p0);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            C20881316gi.LIZLLL(jSONObject, "message_data", json);
            c20924616nhLJJIIJZLJL.LIZLLL(jSONObject);
            HashMap map = new HashMap();
            if (commonData != null) {
                method = commonData.getMethod();
            } else {
                method = null;
            }
            map.put("server_message_name", method);
            StringBuilder sb2 = StringBuilderCache.get();
            if (commonData != null) {
                method2 = commonData.getMethod();
            } else {
                method2 = null;
            }
            sb2.append(method2);
            sb2.append('_');
            sb2.append(Long.valueOf(p0.getType()));
            map.put("android_event_key", StringBuilderCache.release(sb2));
            InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ2 = c20924616nhLJJIIJZLJL.LJIIIIZZ();
            if (interfaceC20945216r1LJIIIIZZ2 != null) {
                LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.PK;
                if (commonData != null) {
                    logId2 = commonData.getLogId();
                } else {
                    logId2 = null;
                }
                interfaceC20945216r1LJIIIIZZ2.LIZIZ("ttlive_pk_server_message_receive", eventModule, logId2, map, jSONObject, 0L);
            }
        }
    }
}
