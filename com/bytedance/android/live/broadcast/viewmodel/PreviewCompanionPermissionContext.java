package com.bytedance.android.live.broadcast.viewmodel;

import X.C08UG;
import X.C1420800my3;
import X.C1420870myA;
import X.C1440050nT6;
import X.C1440060nT7;
import X.C1445410nbk;
import X.C1448410nga;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C2359291HGy;
import X.C261910A8c;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewCompanionPermissionContext extends PreviewDataContext {
    public static final /* synthetic */ KProperty<Object>[] q;
    public C1448410nga j;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5667m;
    public Disposable n;
    public boolean o;
    public final String p;
    public final C951570alE e = C1606420rnR.LIZ(this, new C1420800my3(0), AFLambdaS390S0000000_32.get$arr$(332));
    public final InterfaceC1162204Zt<? extends C1420800my3> f = dl1();
    public final C951570alE g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE k = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final InterfaceC1162704Zy<? extends ArrayList<C08UG>> l = cl1();

    public final InterfaceC1616790s4A<C1440060nT7> bl1() {
        return (InterfaceC1616790s4A) this.g.LIZ(this, q[1]);
    }

    public final InterfaceC1162704Zy<ArrayList<C08UG>> cl1() {
        return (InterfaceC1162704Zy) this.k.LIZ(this, q[4]);
    }

    public final InterfaceC1162204Zt<C1420800my3> dl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, q[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCompanionPermissionContext.class, "_buttonStatus", "get_buttonStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewCompanionPermissionContext.class, "showProgressDialogEvent", "getShowProgressDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PreviewCompanionPermissionContext.class, "showFansCountDialogEvent", "getShowFansCountDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PreviewCompanionPermissionContext.class, "showBanHistoryDialogEvent", "getShowBanHistoryDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PreviewCompanionPermissionContext.class, "_applyItems", "get_applyItems()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public PreviewCompanionPermissionContext() throws Throwable {
        Yk1().subscribe(new AActionS591S0100000_30(this, 7));
        this.p = "PreviewCompanionPermissionContext";
    }

    public final void al1() {
        bl1().LIZ(new C1440050nT6(true));
        Disposable disposable = this.f5667m;
        if (disposable != null && (true ^ disposable.isDisposed())) {
            disposable.dispose();
        }
        this.j = null;
        C1445410nbk.LIZJ().LIZ().getClass();
        this.f5667m = C1420870myA.LIZ().getPCLivePermissionStatus("pc_live", Boolean.TRUE).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 313), 168), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 314), 168));
    }

    public final void hl1(ArrayList<C08UG> arrayList) {
        ArrayList<C08UG> value;
        cl1().setValue(arrayList);
        if (arrayList != null && (value = cl1().getValue()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<C08UG> it = value.iterator();
            while (it.hasNext()) {
                C08UG next = it.next();
                if (next.LJIIIIZZ == 0) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C08UG c08ug = (C08UG) it2.next();
                HashMap map = new HashMap();
                int i = c08ug.LIZ;
                if (i == C261910A8c.g) {
                    map.put("btn_type", "fans");
                } else if (i == C261910A8c.h) {
                    map.put("btn_type", "violence");
                }
                fl1(true, map);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af A[EDGE_INSN: B:57:0x00af->B:40:0x00af BREAK  A[LOOP:1: B:35:0x0099->B:59:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(boolean r11) {
        /*
            r10 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r2 = r0.getCurrentUserIdStr()
            X.04Zt r0 = r10.dl1()
            java.lang.Object r0 = r0.getValue()
            X.0my3 r0 = (X.C1420800my3) r0
            boolean r0 = r0.LIZIZ
            java.lang.String r9 = "1"
            java.lang.String r8 = "0"
            if (r0 == 0) goto Ld8
            r1 = r9
        L28:
            java.lang.String r0 = "btn_status"
            r3.put(r0, r1)
            java.lang.String r0 = "anchor_id"
            r2.toString()
            r3.put(r0, r2)
            if (r11 == 0) goto Ld4
            java.lang.String r1 = "show"
        L39:
            java.lang.String r0 = "action_type"
            r3.put(r0, r1)
            r4 = 0
            if (r11 == 0) goto Lc2
            X.04Zt r0 = r10.dl1()
            java.lang.Object r0 = r0.getValue()
            X.0my3 r0 = (X.C1420800my3) r0
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto Lc2
            X.0nga r0 = r10.j
            r7 = 0
            java.lang.String r6 = "99"
            if (r0 == 0) goto Ld2
            com.bytedance.android.live.broadcast.api.model.AnchorApplyDetail r0 = r0.LIZJ
            if (r0 == 0) goto Ld2
            java.util.List<X.0A8c> r0 = r0.b
            if (r0 == 0) goto Ld2
            java.util.Iterator r5 = r0.iterator()
        L62:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0A8c r0 = (X.C261910A8c) r0
            int r1 = r0.b
            X.17yi r0 = X.C261910A8c.f
            int r0 = X.C261910A8c.g
            if (r1 != r0) goto L62
        L77:
            X.0A8c r2 = (X.C261910A8c) r2
            if (r2 == 0) goto Ld2
            int r1 = r2.c
            X.17yi r0 = X.C261910A8c.f
            int r0 = X.C261910A8c.i
            if (r1 != r0) goto Lce
            r1 = r9
        L84:
            java.lang.String r0 = "unsatisfied_condition1"
            r3.put(r0, r1)
            X.0nga r0 = r10.j
            if (r0 == 0) goto Lbd
            com.bytedance.android.live.broadcast.api.model.AnchorApplyDetail r0 = r0.LIZJ
            if (r0 == 0) goto Lbd
            java.util.List<X.0A8c> r0 = r0.b
            if (r0 == 0) goto Lbd
            java.util.Iterator r5 = r0.iterator()
        L99:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0A8c r0 = (X.C261910A8c) r0
            int r1 = r0.b
            X.17yi r0 = X.C261910A8c.f
            int r0 = X.C261910A8c.h
            if (r1 != r0) goto L99
            r7 = r2
        Laf:
            X.0A8c r7 = (X.C261910A8c) r7
            if (r7 == 0) goto Lbd
            int r1 = r7.c
            X.17yi r0 = X.C261910A8c.f
            int r0 = X.C261910A8c.i
            if (r1 == r0) goto Lbc
            r9 = r8
        Lbc:
            r6 = r9
        Lbd:
            java.lang.String r0 = "unsatisfied_condition2"
            r3.put(r0, r6)
        Lc2:
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.String r1 = "livesdk_anchor_live_permission_request_btn"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.sendLog(r1, r3, r0)
            return
        Lce:
            r1 = r8
            goto L84
        Ld0:
            r2 = r7
            goto L77
        Ld2:
            r1 = r6
            goto L84
        Ld4:
            java.lang.String r1 = "click"
            goto L39
        Ld8:
            r1 = r8
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionPermissionContext.el1(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(X.C08UF r13) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionPermissionContext.gl1(X.08UF):void");
    }

    public static void fl1(boolean z, HashMap map) {
        String str;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = "show";
        } else {
            str = "click";
        }
        map.put("action_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_live_permission_apply_unsatisfied_details_click", map, new Object[0]);
    }

    public final void il1(int i, String str, boolean z) {
        dl1().setValue(new C1420800my3(str, z, i));
        if (i == 0) {
            el1(true);
        }
    }
}
