package com.bytedance.android.livesdk.interactivity.interactive;

import X.AnonymousClass0701;
import X.C07JV;
import X.C07VH;
import X.C1020003s3;
import X.C1756906nc;
import X.C18383071u;
import X.C18384071v;
import X.InterfaceC1607800rpf;
import X.InterfaceC1613306Dg;
import X.InterfaceC1702406ep;
import X.InterfaceC1753706n6;
import X.InterfaceC1815206x1;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class VSMsgBoardService implements InterfaceC1613306Dg, InterfaceC1815206x1, C07VH {
    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // X.InterfaceC1613306Dg
    public Class<? extends Widget> getLiveElementClass() {
        return C18384071v.class;
    }

    @Override // X.InterfaceC1613306Dg
    public Class<? extends Widget> getReplayElementClass() {
        return C18383071u.class;
    }

    @Override // X.InterfaceC1815206x1
    public String getVsMsgBoardLiveEpisodeId(DataCenter dataCenter) {
        Episode episodeLIZ;
        EpisodeBasicInfo episodeBasicInfo;
        if (dataCenter != null && DataCenterExtensionsKt.LIZ(dataCenter) != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (episodeBasicInfo = episodeLIZ.episodeBasicInfo) != null) {
            return Long.valueOf(episodeBasicInfo.getOriginEpisodeId()).toString();
        }
        return null;
    }

    @Override // X.InterfaceC1613306Dg, X.InterfaceC1815206x1
    public void paidStatusChanged(DataCenter dataCenter) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        InterfaceC1607800rpf interfaceC1607800rpf;
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        InterfaceC1607800rpf interfaceC1607800rpfLJJI = null;
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(dataCenter)) != null) {
            interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if ((interfaceC1702406epSl1 instanceof InterfaceC1702406ep) && interfaceC1702406epSl1 != null && (interfaceC1607800rpf = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) != null) {
            interfaceC1607800rpfLJJI = interfaceC1607800rpf;
        } else {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI != null) {
                interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
            }
            if (!(interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf) || interfaceC1607800rpfLJJI == null) {
                return;
            }
        }
        interfaceC1607800rpfLJJI.Ps();
    }

    @Override // X.InterfaceC1613306Dg, X.InterfaceC1815206x1
    public String getMsgBoardSchema(DataCenter dataCenter) {
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        ReplayDataContext replayDataContextLJFF;
        List<IVSToolbarConfigData> pannelToolbarList;
        Object next2;
        if (dataCenter == null) {
            return "";
        }
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(dataCenter)) != null && replayDataContextLJFF.sl1() != null) {
            Episode episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter);
            if (episodeLIZ == null || (pannelToolbarList = episodeLIZ.getPannelToolbarList()) == null) {
                return null;
            }
            Iterator<T> it = pannelToolbarList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((IVSToolbarConfigData) next2).getToolbarType() == 12) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            IVSToolbarConfigData iVSToolbarConfigData = (IVSToolbarConfigData) next2;
            if (iVSToolbarConfigData == null) {
                return null;
            }
            return iVSToolbarConfigData.getSchema();
        }
        ILiveToolbarData toolbarData = DataCenterExtensionsKt.LJ(dataCenter).getToolbarData();
        if (toolbarData == null || (toolbarDataList = toolbarData.getToolbarDataList()) == null) {
            return null;
        }
        Iterator<T> it2 = toolbarDataList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((IToolbarComponentData) next).getId() == 27) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
        if (iToolbarComponentData == null) {
            return null;
        }
        return iToolbarComponentData.getScheme();
    }

    @Override // X.InterfaceC1815206x1
    public IImageModel getVsMsgBoardIcon(DataCenter dataCenter) {
        Episode episodeLIZ;
        List<IVSToolbarConfigData> pannelToolbarList;
        Object next;
        if (dataCenter == null || DataCenterExtensionsKt.LIZ(dataCenter) == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || (pannelToolbarList = episodeLIZ.getPannelToolbarList()) == null) {
            return null;
        }
        Iterator<T> it = pannelToolbarList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IVSToolbarConfigData) next).getToolbarType() == 12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IVSToolbarConfigData iVSToolbarConfigData = (IVSToolbarConfigData) next;
        if (iVSToolbarConfigData == null) {
            return null;
        }
        IImageModel icon = iVSToolbarConfigData.getIcon();
        if (icon == null && (icon = iVSToolbarConfigData.getVerticalIcon()) == null) {
            if (iVSToolbarConfigData == null) {
                return null;
            }
            icon = iVSToolbarConfigData.getBottomIcon();
            if (icon == null) {
                if (iVSToolbarConfigData == null) {
                    return null;
                }
                icon = iVSToolbarConfigData.getDynamicBottomIcon();
                if (icon == null) {
                    if (iVSToolbarConfigData == null) {
                        return null;
                    }
                    return iVSToolbarConfigData.getDynamicIcon();
                }
            }
        }
        return icon;
    }

    @Override // X.InterfaceC1815206x1
    public boolean replayToolbarDataHasDress(Episode episode) {
        Object next;
        IMainVSToolbarConfigData iMainVSToolbarConfigData;
        if (episode == null) {
            return false;
        }
        List<IVSToolbarConfigData> pannelToolbarList = episode.getPannelToolbarList();
        String extra = null;
        if (pannelToolbarList != null) {
            Iterator<T> it = pannelToolbarList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IVSToolbarConfigData iVSToolbarConfigData = (IVSToolbarConfigData) next;
                    if (iVSToolbarConfigData.getToolbarType() == 12 && (iVSToolbarConfigData.getDisplayType() == 1 || iVSToolbarConfigData.getDisplayType() == 3)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IVSToolbarConfigData iVSToolbarConfigData2 = (IVSToolbarConfigData) next;
            if (iVSToolbarConfigData2 != null && (iMainVSToolbarConfigData = (IMainVSToolbarConfigData) iVSToolbarConfigData2.castToOrNull(IMainVSToolbarConfigData.class)) != null) {
                extra = iMainVSToolbarConfigData.getExtra();
            }
        }
        if (C1020003s3.LIZIZ(extra)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject(extra);
        if (!jSONObject.has("has_dress")) {
            return false;
        }
        return jSONObject.optBoolean("has_dress");
    }

    public void requestDressData(DataCenter dataCenter) {
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        Observable<String> observableEt;
        InterfaceC1607800rpf interfaceC1607800rpf;
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        InterfaceC1607800rpf interfaceC1607800rpfLJJI = null;
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(null)) != null) {
            interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if ((interfaceC1702406epSl1 instanceof InterfaceC1702406ep) && interfaceC1702406epSl1 != null && (interfaceC1607800rpf = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) != null) {
            interfaceC1607800rpfLJJI = interfaceC1607800rpf;
        } else {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI != null) {
                interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
            }
            if (!(interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf) || interfaceC1607800rpfLJJI == null) {
                return;
            }
        }
        if (!interfaceC1607800rpfLJJI.mZ0() && (observableEt = interfaceC1607800rpfLJJI.et()) != null) {
            observableEt.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(492), 516), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interfaceC1607800rpfLJJI, 783), 516));
        }
    }

    @Override // X.InterfaceC1613306Dg
    public boolean roomToolbarDataHasDress(IRoom iRoom) {
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        if (iRoom == null) {
            return false;
        }
        ILiveToolbarData toolbarData = iRoom.getToolbarData();
        String extraData = null;
        if (toolbarData != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IToolbarComponentData) next).getId() == 27) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
            if (iToolbarComponentData != null) {
                extraData = iToolbarComponentData.getExtraData();
            }
        }
        if (C1020003s3.LIZIZ(extraData)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject(extraData);
        if (!jSONObject.has("has_dress")) {
            return false;
        }
        return jSONObject.optBoolean("has_dress");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r3 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0080, code lost:
    
        if (r2 != null) goto L26;
     */
    @Override // X.InterfaceC1613306Dg, X.InterfaceC1815206x1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean canShowMsgBoard(com.bytedance.ies.sdk.widgets.DataCenter r9) {
        /*
            r8 = this;
            r5 = 0
            r7 = 0
            if (r9 == 0) goto L83
            boolean r0 = X.C2308711FIk.LIZIZ
            if (r0 != 0) goto L83
            X.06n6 r0 = X.C1756906nc.LIZJ()
            if (r0 == 0) goto L51
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r0 = r0.LJFF(r9)
            if (r0 == 0) goto L51
            X.06ep r0 = r0.sl1()
            r6 = 1
            if (r0 == 0) goto L51
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r9)
            if (r0 == 0) goto L83
            java.util.List r0 = r0.getPannelToolbarList()
            if (r0 == 0) goto L83
            java.util.Iterator r4 = r0.iterator()
        L2b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData r2 = (com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData) r2
            int r1 = r2.getToolbarType()
            r0 = 12
            if (r1 != r0) goto L2b
            int r0 = r2.getDisplayType()
            if (r0 == r6) goto L4d
            int r1 = r2.getDisplayType()
            r0 = 3
            if (r1 != r0) goto L2b
        L4d:
            if (r3 == 0) goto L83
        L4f:
            r7 = 1
        L50:
            return r7
        L51:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LJ(r9)
            boolean r0 = r1.isMergeVSRoom()
            if (r0 == 0) goto L83
            com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r0 = r1.getToolbarData()
            if (r0 == 0) goto L83
            java.util.List r0 = r0.getToolbarDataList()
            if (r0 == 0) goto L83
            java.util.Iterator r3 = r0.iterator()
        L6b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r0
            int r1 = r0.getId()
            r0 = 27
            if (r1 != r0) goto L6b
            if (r2 == 0) goto L83
            goto L4f
        L83:
            java.lang.String r1 = "comment_id"
            if (r9 == 0) goto L8d
            java.lang.Object r5 = r9.get(r1)
            java.lang.String r5 = (java.lang.String) r5
        L8d:
            boolean r0 = X.C1020003s3.LIZIZ(r5)
            if (r0 != 0) goto L50
            java.lang.String r0 = "当前留言活动已结束"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            if (r9 == 0) goto L50
            java.lang.String r0 = ""
            r9.lambda$put$1(r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardService.canShowMsgBoard(com.bytedance.ies.sdk.widgets.DataCenter):boolean");
    }
}
