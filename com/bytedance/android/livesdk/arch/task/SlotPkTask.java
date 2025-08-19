package com.bytedance.android.livesdk.arch.task;

import X.AbstractC1622330sD6;
import X.AbstractC1622700sDh;
import X.C1622070sCg;
import X.C1622550sDS;
import X.C1622880sDz;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622870sDy;
import com.bytedance.android.livesdk.toolbarservice.utils.ToolbarRuleUtil;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SlotPkTask extends AbstractC1622700sDh {
    public final DataCenter LJ;
    public final Lazy LJFF;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIIIZZ() {
        /*
            r8 = this;
            kotlin.Lazy r0 = r8.LJFF
            java.lang.Object r6 = r0.getValue()
            com.bytedance.android.livesdk.toolbarservice.utils.ToolbarRuleUtil$Rule r6 = (com.bytedance.android.livesdk.toolbarservice.utils.ToolbarRuleUtil.Rule) r6
            r6.getClass()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r3 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r3
            r7 = 0
            if (r3 == 0) goto L32
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.LIZ
            r0 = 0
            X.0rPs r0 = r3.getRoomDataContext(r2, r0)
            if (r0 == 0) goto L32
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L32
            com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData r7 = r0.getToolbarData()
        L32:
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r6.LIZ
            r0 = 1
            r5 = 0
            if (r1 == 0) goto L80
            boolean r0 = X.C079C.LIZJ(r1, r0)
            if (r0 != 0) goto L80
            r0 = 1
        L3f:
            r4 = r0 ^ 1
            r3 = 4
            if (r4 == 0) goto L77
            if (r7 == 0) goto L75
            java.lang.Integer r0 = r7.getMaxCount()
            if (r0 == 0) goto L75
            int r2 = r0.intValue()
        L50:
            if (r2 != 0) goto L70
            kotlin.Lazy r0 = r6.LIZLLL
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L70
            java.lang.String r1 = "ToolbarRuleUtil"
            java.lang.String r0 = "max slot size is 0."
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            if (r4 != 0) goto L6f
            r3 = 5
        L6f:
            r2 = r3
        L70:
            int r0 = java.lang.Math.max(r2, r5)
            return r0
        L75:
            r2 = 4
            goto L70
        L77:
            if (r7 == 0) goto L7e
            int r2 = r7.getMaxCountLandscape()
            goto L50
        L7e:
            r2 = 5
            goto L70
        L80:
            r0 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.arch.task.SlotPkTask.LJIIIIZZ():int");
    }

    public SlotPkTask(DataCenter dataCenter) {
        super(TaskId.SlotPk);
        this.LJ = dataCenter;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 68));
    }

    @Override // X.AbstractC1622700sDh
    public final void LJFF(InterfaceC1622870sDy session) {
        Object next;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(session, "session");
        C1622070sCg c1622070sCg = (C1622070sCg) session.LJ();
        Collection<tbComp> collectionLLILLL = session.LIZJ().LX0(c1622070sCg.LJIILL()).LLILLL();
        Iterator it = collectionLLILLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) next).LIZLLL();
                if (toolbarMatchInterfaceLIZLLL != null) {
                    numValueOf3 = Integer.valueOf(toolbarMatchInterfaceLIZLLL.getComponentGroupId());
                } else {
                    numValueOf3 = null;
                }
                ToolbarMatchInterface toolbarMatchInterface = c1622070sCg.LJI;
                if (toolbarMatchInterface != null) {
                    numValueOf4 = Integer.valueOf(toolbarMatchInterface.getComponentGroupId());
                } else {
                    numValueOf4 = null;
                }
                if (Intrinsics.areEqual(numValueOf3, numValueOf4)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) next;
        if (abstractC1622330sD6 != null) {
            LJIIIZ(abstractC1622330sD6, c1622070sCg, "同槽位组件pk", session.LIZJ());
            return;
        }
        if (collectionLLILLL.size() < LJIIIIZZ()) {
            AbstractC1622700sDh.LIZLLL(this);
            return;
        }
        if (collectionLLILLL.size() == LJIIIIZZ()) {
            Iterator it2 = collectionLLILLL.iterator();
            if (it2.hasNext()) {
                Object next2 = it2.next();
                if (it2.hasNext()) {
                    ToolbarRuleUtil.Rule rule = (ToolbarRuleUtil.Rule) this.LJFF.getValue();
                    ToolbarMatchInterface toolbarMatchInterfaceLIZLLL2 = ((AbstractC1622330sD6) next2).LIZLLL();
                    if (toolbarMatchInterfaceLIZLLL2 != null) {
                        numValueOf = Integer.valueOf(toolbarMatchInterfaceLIZLLL2.getComponentGroupId());
                    } else {
                        numValueOf = null;
                    }
                    int iLIZ = rule.LIZ(numValueOf);
                    do {
                        Object next3 = it2.next();
                        ToolbarRuleUtil.Rule rule2 = (ToolbarRuleUtil.Rule) this.LJFF.getValue();
                        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL3 = ((AbstractC1622330sD6) next3).LIZLLL();
                        if (toolbarMatchInterfaceLIZLLL3 != null) {
                            numValueOf2 = Integer.valueOf(toolbarMatchInterfaceLIZLLL3.getComponentGroupId());
                        } else {
                            numValueOf2 = null;
                        }
                        int iLIZ2 = rule2.LIZ(numValueOf2);
                        if (iLIZ > iLIZ2) {
                            next2 = next3;
                            iLIZ = iLIZ2;
                        }
                    } while (it2.hasNext());
                }
                AbstractC1622330sD6 abstractC1622330sD62 = (AbstractC1622330sD6) next2;
                if (abstractC1622330sD62 != null) {
                    LJIIIZ(abstractC1622330sD62, c1622070sCg, "槽位数量不足", session.LIZJ());
                    return;
                } else {
                    LIZIZ("找不到可替换的低优先级组件", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("slot_size", Integer.valueOf(LJIIIIZZ()))), null);
                    return;
                }
            }
            throw new NoSuchElementException();
        }
        LIZIZ("槽位空间已满", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("slot_size", Integer.valueOf(LJIIIIZZ()))), null);
    }

    public final void LJIIIZ(AbstractC1622330sD6 abstractC1622330sD6, C1622070sCg c1622070sCg, String str, InterfaceC1622060sCf interfaceC1622060sCf) {
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        String strLIZIZ;
        String strLIZIZ2;
        ToolbarRuleUtil.Rule rule = (ToolbarRuleUtil.Rule) this.LJFF.getValue();
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = abstractC1622330sD6.LIZLLL();
        String strLIZIZ3 = null;
        if (toolbarMatchInterfaceLIZLLL != null) {
            numValueOf = Integer.valueOf(toolbarMatchInterfaceLIZLLL.getComponentGroupId());
        } else {
            numValueOf = null;
        }
        int iLIZ = rule.LIZ(numValueOf);
        ToolbarRuleUtil.Rule rule2 = (ToolbarRuleUtil.Rule) this.LJFF.getValue();
        ToolbarMatchInterface toolbarMatchInterface = c1622070sCg.LJI;
        if (toolbarMatchInterface != null) {
            numValueOf2 = Integer.valueOf(toolbarMatchInterface.getComponentGroupId());
        } else {
            numValueOf2 = null;
        }
        if (iLIZ <= rule2.LIZ(numValueOf2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!Intrinsics.areEqual(abstractC1622330sD6.LIZLLL(), c1622070sCg.LJI)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("，旧组件挂起");
                String strRelease = StringBuilderCache.release(sb);
                Pair[] pairArr = new Pair[3];
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL2 = abstractC1622330sD6.LIZLLL();
                if (toolbarMatchInterfaceLIZLLL2 != null) {
                    strLIZIZ2 = toolbarMatchInterfaceLIZLLL2.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                pairArr[0] = TuplesKt.to("old", String.valueOf(strLIZIZ2));
                ToolbarMatchInterface toolbarMatchInterface2 = c1622070sCg.LJI;
                if (toolbarMatchInterface2 != null) {
                    strLIZIZ3 = toolbarMatchInterface2.LIZIZ();
                }
                pairArr[1] = TuplesKt.to("new", String.valueOf(strLIZIZ3));
                pairArr[2] = TuplesKt.to("slot_size", String.valueOf(LJIIIIZZ()));
                AbstractC1622700sDh.LJII(strRelease, MapsKt__MapsKt.mapOf(pairArr));
                interfaceC1622060sCf.Ia1().LIZIZ(new C1622880sDz(C1622550sDS.LIZIZ, abstractC1622330sD6));
            }
            AbstractC1622700sDh.LIZLLL(this);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("，新组件挂起");
        String strRelease2 = StringBuilderCache.release(sb2);
        Pair[] pairArr2 = new Pair[3];
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL3 = abstractC1622330sD6.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL3 != null) {
            strLIZIZ = toolbarMatchInterfaceLIZLLL3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pairArr2[0] = TuplesKt.to("old", String.valueOf(strLIZIZ));
        ToolbarMatchInterface toolbarMatchInterface3 = c1622070sCg.LJI;
        if (toolbarMatchInterface3 != null) {
            strLIZIZ3 = toolbarMatchInterface3.LIZIZ();
        }
        pairArr2[1] = TuplesKt.to("new", String.valueOf(strLIZIZ3));
        pairArr2[2] = TuplesKt.to("slot_size", String.valueOf(LJIIIIZZ()));
        LIZIZ(strRelease2, MapsKt__MapsKt.mutableMapOf(pairArr2), null);
        interfaceC1622060sCf.Ia1().LIZIZ(new C1622880sDz(C1622550sDS.LIZIZ, c1622070sCg));
    }
}
