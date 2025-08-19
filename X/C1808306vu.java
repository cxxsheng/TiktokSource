package X;

import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.06vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1808306vu {
    public static void LIZ(Room room) {
        ToolBarControlMessage toolBarControlMessage = new ToolBarControlMessage();
        toolBarControlMessage.componentType = 20;
        toolBarControlMessage.eventType = 1;
        toolBarControlMessage.groupId = 1;
        toolBarControlMessage.opType = 1;
        toolBarControlMessage.showType = 3;
        toolBarControlMessage.text = C1621630sBy.LJJIII(R.string.__res_0x7f11af33);
        LIZIZ(room, toolBarControlMessage, false);
    }

    public static ToolbarComponentData LIZJ(ToolBarControlMessage toolBarControlMessage) {
        ToolbarComponentData toolbarComponentData = new ToolbarComponentData();
        toolbarComponentData.setId(toolBarControlMessage.componentType);
        toolbarComponentData.setGroupId(toolBarControlMessage.groupId);
        toolbarComponentData.setOperate(toolBarControlMessage.opType);
        String str = toolBarControlMessage.text;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        toolbarComponentData.setName(str);
        String str3 = toolBarControlMessage.extraData;
        if (str3 == null) {
            str3 = "";
        }
        toolbarComponentData.setExtraData(str3);
        toolbarComponentData.setShowType(toolBarControlMessage.showType);
        toolbarComponentData.setIcon(toolBarControlMessage.icon);
        String str4 = toolBarControlMessage.schema;
        if (str4 != null) {
            str2 = str4;
        }
        toolbarComponentData.setScheme(str2);
        return toolbarComponentData;
    }

    public static boolean LIZLLL(Room room) {
        LiveToolbarData liveToolbarData;
        List<ToolbarComponentData> landScapeTop;
        if (room != null && (liveToolbarData = room.toolbarData) != null && (landScapeTop = liveToolbarData.getLandScapeTop()) != null) {
            for (Object obj : landScapeTop) {
                if (((ToolbarComponentData) obj).getId() == 20) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(Room room) {
        LiveToolbarData liveToolbarData;
        List<ToolbarComponentData> morePanelDataList;
        if (room != null && (liveToolbarData = room.toolbarData) != null && (morePanelDataList = liveToolbarData.getMorePanelDataList()) != null) {
            for (Object obj : morePanelDataList) {
                if (((ToolbarComponentData) obj).getId() == 20) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(Room room) {
        LiveToolbarData liveToolbarData;
        List<IToolbarComponentData> toolbarDataList;
        if (room != null && (liveToolbarData = room.toolbarData) != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
            for (Object obj : toolbarDataList) {
                if (((IToolbarComponentData) obj).getId() == 20) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.android.livesdkapi.depend.model.live.Room r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L4
            goto L6
        L4:
            r3 = r5
            goto Le
        L6:
            com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData r0 = r6.toolbarData     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L4
            java.util.List r3 = r0.getMorePanelDataList()     // Catch: java.lang.Exception -> L70
        Le:
            boolean r0 = r3 instanceof java.util.ArrayList     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L6f
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch: java.lang.Exception -> L70
            if (r3 == 0) goto L6f
            java.util.Iterator r2 = r3.iterator()     // Catch: java.lang.Exception -> L70
        L1a:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L70
            r4 = 20
            if (r0 == 0) goto L37
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L70
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData) r0     // Catch: java.lang.Exception -> L70
            int r0 = r0.getId()     // Catch: java.lang.Exception -> L70
            if (r0 != r4) goto L1a
        L2f:
            com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData r1 = (com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData) r1     // Catch: java.lang.Exception -> L70
            if (r1 == 0) goto L39
            r3.remove(r1)     // Catch: java.lang.Exception -> L70
            goto L39
        L37:
            r1 = r5
            goto L2f
        L39:
            if (r6 == 0) goto L3c
            goto L3e
        L3c:
            r3 = r5
            goto L46
        L3e:
            com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData r0 = r6.toolbarData     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L3c
            java.util.List r3 = r0.getToolbarDataList()     // Catch: java.lang.Exception -> L70
        L46:
            boolean r0 = r3 instanceof java.util.ArrayList     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L6e
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch: java.lang.Exception -> L70
            if (r3 == 0) goto L6e
            java.util.Iterator r2 = r3.iterator()     // Catch: java.lang.Exception -> L70
        L52:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L66
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L70
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r0     // Catch: java.lang.Exception -> L70
            int r0 = r0.getId()     // Catch: java.lang.Exception -> L70
            if (r0 != r4) goto L52
            r5 = r1
        L66:
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r5 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r5     // Catch: java.lang.Exception -> L70
            if (r5 == 0) goto L83
            r3.remove(r5)     // Catch: java.lang.Exception -> L70
            return
        L6e:
            return
        L6f:
            return
        L70:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.vie2.to.dy.con1.too33"
            java.lang.String r2 = "remshd"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "ToolbarShareConfig"
            java.lang.String r0 = "remove room data error."
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1808306vu.LJFF(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    public static void LIZIZ(Room room, ToolBarControlMessage toolBarControlMessage, boolean z) {
        ArrayList arrayList;
        LiveToolbarData liveToolbarData;
        ArrayList arrayList2;
        LiveToolbarData liveToolbarData2;
        if (toolBarControlMessage == null) {
            return;
        }
        List<IToolbarComponentData> morePanelDataList = null;
        if (z) {
            if (room != null && (liveToolbarData2 = room.toolbarData) != null) {
                morePanelDataList = liveToolbarData2.getToolbarDataList();
            }
            if ((morePanelDataList instanceof ArrayList) && (arrayList2 = (ArrayList) morePanelDataList) != null) {
                arrayList2.add(LIZJ(toolBarControlMessage));
                return;
            }
            return;
        }
        if (room != null && (liveToolbarData = room.toolbarData) != null) {
            morePanelDataList = liveToolbarData.getMorePanelDataList();
        }
        if (!(morePanelDataList instanceof ArrayList) || (arrayList = (ArrayList) morePanelDataList) == null) {
            return;
        }
        arrayList.add(LIZJ(toolBarControlMessage));
    }
}
