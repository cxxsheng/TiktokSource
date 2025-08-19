package Y;

import X.AbstractC21124617er;
import X.C1621630sBy;
import X.C1646290spk;
import X.C17MI;
import X.C17NE;
import X.C20942416qZ;
import X.C20944116qq;
import X.C20974616vl;
import X.C21000716zy;
import X.C21031917By;
import X.C21092317Ze;
import X.C21128817fX;
import X.C21215217tT;
import X.C21215517tW;
import X.C21215617tX;
import X.C21215717tY;
import X.InterfaceC21125117ew;
import X.InterfaceC21126117f6;
import X.InterfaceC21216417tf;
import X.InterfaceC21216517tg;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS159S0300000_43 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object invoke$4(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        return C20974616vl.LJIILIIL((C20974616vl) aObjectS159S0300000_43.l0, (Function0) aObjectS159S0300000_43.l1, (Function0) aObjectS159S0300000_43.l2);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        ((C20942416qZ) aObjectS159S0300000_43.l0).LIZ((C20944116qq) aObjectS159S0300000_43.l1, (List) aObjectS159S0300000_43.l2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        ((C20942416qZ) aObjectS159S0300000_43.l0).LIZ((C20944116qq) aObjectS159S0300000_43.l1, (List) aObjectS159S0300000_43.l2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        ((C20942416qZ) aObjectS159S0300000_43.l0).LIZ((C20944116qq) aObjectS159S0300000_43.l1, (List) aObjectS159S0300000_43.l2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS159S0300000_43.l0;
        AbstractC21124617er abstractC21124617er = (AbstractC21124617er) aObjectS159S0300000_43.l1;
        InterfaceC21125117ew interfaceC21125117ew = (InterfaceC21125117ew) aObjectS159S0300000_43.l2;
        UIHandleStatus.HybridStatus.HybridStatusType hybridStatusType = UIHandleStatus.HybridStatus.HybridStatusType.RELEASED;
        abstractC21124617er.getClass();
        behaviorSubject.onNext(AbstractC21124617er.LIZ(hybridStatusType, null));
        abstractC21124617er.b.remove(interfaceC21125117ew.getId());
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        FrameLayout frameLayout = (FrameLayout) aObjectS159S0300000_43.l0;
        RectF rectF = (RectF) aObjectS159S0300000_43.l1;
        C21031917By c21031917By = (C21031917By) aObjectS159S0300000_43.l2;
        MultiFeedUtils.LIZJ(frameLayout, (int) rectF.top, (int) rectF.bottom, MultiFeedUtils.ViewIndex.INDEX_FRONT, c21031917By.LIZIZ, c21031917By.LIZJ, true, c21031917By.LIZLLL);
        c21031917By.LJFF = c21031917By.LIZIZ;
        c21031917By.LJI = c21031917By.LIZJ;
        c21031917By.LJII = c21031917By.LIZLLL;
        c21031917By.LJIIIIZZ = c21031917By.LJ;
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        FrameLayout frameLayout = (FrameLayout) aObjectS159S0300000_43.l0;
        RectF rectF = (RectF) aObjectS159S0300000_43.l1;
        C21031917By c21031917By = (C21031917By) aObjectS159S0300000_43.l2;
        int i = (int) rectF.top;
        int i2 = (int) rectF.bottom;
        MultiFeedUtils.ViewIndex viewIndex = MultiFeedUtils.ViewIndex.INDEX_FRONT;
        C21000716zy c21000716zy = C21000716zy.LIZ;
        MultiFeedUtils.LIZJ(frameLayout, i, i2, viewIndex, c21000716zy.LJIIIZ(), c21000716zy.LJIIIIZZ(), true, false);
        c21031917By.LJFF = c21031917By.LIZIZ;
        c21031917By.LJI = c21031917By.LIZJ;
        c21031917By.LJII = c21031917By.LIZLLL;
        c21031917By.LJIIIIZZ = c21031917By.LJ;
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        String aioRouterKey;
        C17MI c17mi;
        LynxView lynxView;
        C17NE<?> c17neM8;
        AbstractC21124617er abstractC21124617er = (AbstractC21124617er) aObjectS159S0300000_43.l0;
        InterfaceC21125117ew interfaceC21125117ew = (InterfaceC21125117ew) aObjectS159S0300000_43.l1;
        InterfaceC21126117f6 interfaceC21126117f6 = (InterfaceC21126117f6) aObjectS159S0300000_43.l2;
        abstractC21124617er.b.remove(interfaceC21125117ew.getId());
        if (interfaceC21126117f6 != null && (aioRouterKey = interfaceC21126117f6.getAioRouterKey()) != null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            scopeManager.getClass();
            C21092317Ze c21092317Ze = (C21092317Ze) ScopeManager.LJFF(companion, C21092317Ze.class);
            View hybridView = null;
            if (c21092317Ze != null) {
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                c17mi = c21092317Ze.LJIIJ(contextLJI, null).LIZIZ;
            } else {
                c17mi = null;
            }
            if ((c17mi instanceof C17MI) && c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                hybridView = c17neM8.getHybridView();
            }
            if ((hybridView instanceof LynxView) && (lynxView = (LynxView) hybridView) != null) {
                lynxView.setSessionStorageItem(aioRouterKey, TemplateData.empty());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        C21215617tX c21215617tX = (C21215617tX) aObjectS159S0300000_43.l0;
        C21215217tT c21215217tT = (C21215217tT) aObjectS159S0300000_43.l1;
        BaseGetResourceException baseGetResourceException = (BaseGetResourceException) aObjectS159S0300000_43.l2;
        C21215717tY c21215717tY = (C21215717tY) ((ConcurrentHashMap) c21215617tX.c).get(Long.valueOf(c21215217tT.LIZ));
        if (c21215717tY != null) {
            if (c21215217tT.LJI < Math.max(c21215217tT.LIZIZ.length, c21215617tX.a.LIZJ) - 1) {
                c21215617tX.LJIIL(Long.valueOf(c21215617tX.a.LIZLLL * 1000), new AObjectS345S0200000_43(c21215217tT, c21215617tX, 2));
                return Unit.INSTANCE;
            }
            Iterator<T> it = c21215717tY.LIZIZ().iterator();
            while (it.hasNext()) {
                ((InterfaceC21216517tg) it.next()).LIZIZ(baseGetResourceException);
            }
        }
        ((ConcurrentHashMap) c21215617tX.c).remove(Long.valueOf(c21215217tT.LIZ));
        Iterator it2 = ((ArrayList) c21215617tX.d).iterator();
        while (it2.hasNext()) {
            ((InterfaceC21216417tf) it2.next()).LIZIZ(baseGetResourceException);
        }
        c21215617tX.e--;
        c21215617tX.f++;
        c21215617tX.LJIIJJI();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS159S0300000_43 aObjectS159S0300000_43) {
        C21215517tW c21215517tW = (C21215517tW) aObjectS159S0300000_43.l0;
        C21215217tT c21215217tT = (C21215217tT) aObjectS159S0300000_43.l1;
        BaseGetResourceException baseGetResourceException = (BaseGetResourceException) aObjectS159S0300000_43.l2;
        C21215717tY c21215717tY = c21215517tW.a.get(Long.valueOf(c21215217tT.LIZ));
        if (c21215717tY != null) {
            if (c21215517tW.g.getRetryOpt()) {
                C1646290spk c1646290spk = c21215517tW.b;
                Intrinsics.checkNotNull(c1646290spk);
                int iMax = Math.max(c21215217tT.LIZIZ.length, c1646290spk.LIZJ + c21215217tT.LJI);
                if (c21215217tT instanceof C21128817fX) {
                    C21128817fX c21128817fX = (C21128817fX) c21215217tT;
                    int i = c21128817fX.LJIILIIL;
                    if (i < iMax - 1) {
                        c21128817fX.LJIILIIL = i + 1;
                        c21215517tW.LJIILJJIL(c21215217tT);
                        return Unit.INSTANCE;
                    }
                } else if (c21215217tT.LJI < iMax - 1) {
                    c21215517tW.LJIILJJIL(c21215217tT);
                    return Unit.INSTANCE;
                }
            } else {
                int length = c21215217tT.LIZIZ.length;
                Intrinsics.checkNotNull(c21215517tW.b);
                if (c21215217tT.LJI < Math.max(length, r0.LIZJ) - 1) {
                    c21215517tW.LJIILJJIL(c21215217tT);
                    return Unit.INSTANCE;
                }
            }
            Iterator<InterfaceC21216517tg> it = c21215717tY.LIZIZ().iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(baseGetResourceException);
            }
        }
        c21215517tW.a.remove(Long.valueOf(c21215217tT.LIZ));
        Iterator it2 = ((ArrayList) c21215517tW.c).iterator();
        while (it2.hasNext()) {
            ((InterfaceC21216417tf) it2.next()).LIZIZ(baseGetResourceException);
        }
        c21215517tW.e--;
        c21215517tW.f++;
        c21215517tW.LJIILLIIL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$8(Y.AObjectS159S0300000_43 r5) {
        /*
            java.lang.Object r2 = r5.l0
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r2 = (com.bytedance.android.live.revlink.impl.behavior.PkPanelType) r2
            java.lang.Object r4 = r5.l1
            com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder r4 = (com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder) r4
            java.lang.Object r3 = r5.l2
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r3 = (com.bytedance.android.live.revlink.impl.behavior.PkPanelType) r3
            X.16jA r0 = X.C20868716eg.LIZ()
            if (r0 == 0) goto L24
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.MV()
            if (r1 == 0) goto L24
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r0 = com.bytedance.android.live.revlink.impl.behavior.PkPanelType.PK
            if (r2 != r0) goto Lc0
            r0 = 3
        L1d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setValue(r0)
        L24:
            X.16zH r1 = X.C210139175a.LIZ()
            X.17A1 r0 = r4.LIZ
            r0.getClass()
            java.lang.String r0 = X.C17A1.LJ(r2)
            r1.LJIIIIZZ(r0)
            X.16jA r0 = X.C20868716eg.LIZ()
            if (r0 == 0) goto L4c
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.Ct0()
            if (r1 == 0) goto L4c
            X.17A1 r0 = r4.LIZ
            r0.getClass()
            java.lang.String r0 = X.C17A1.LJFF(r2)
            r1.setValue(r0)
        L4c:
            X.17A4 r4 = r4.LIZJ
            r4.getClass()
            java.lang.String r0 = "lastType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r1 = com.bytedance.android.live.revlink.impl.behavior.PkPanelType.PK
            if (r3 != r1) goto L90
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r0 = com.bytedance.android.live.revlink.impl.behavior.PkPanelType.Anchor
            if (r2 != r0) goto L90
            X.17A1 r0 = r4.LIZIZ
            r0.getClass()
            com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo r0 = X.C17A1.LIZJ()
            if (r0 == 0) goto Lbe
            java.util.Map r3 = r0.getLeadBubbleMap()
            if (r3 == 0) goto Lbe
            r1 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto Lbe
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r3.get(r0)
            com.bytedance.android.livesdk.link.model.ILeadInfo r0 = (com.bytedance.android.livesdk.link.model.ILeadInfo) r0
        L8a:
            r4.LIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L90:
            com.bytedance.android.live.revlink.impl.behavior.PkPanelType r0 = com.bytedance.android.live.revlink.impl.behavior.PkPanelType.Anchor
            if (r3 != r0) goto Lbe
            if (r2 != r1) goto Lbe
            X.17A1 r0 = r4.LIZIZ
            r0.getClass()
            com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo r0 = X.C17A1.LIZJ()
            if (r0 == 0) goto Lbe
            java.util.Map r3 = r0.getLeadBubbleMap()
            if (r3 == 0) goto Lbe
            r1 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto Lbe
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r3.get(r0)
            com.bytedance.android.livesdk.link.model.ILeadInfo r0 = (com.bytedance.android.livesdk.link.model.ILeadInfo) r0
            goto L8a
        Lbe:
            r0 = 0
            goto L8a
        Lc0:
            r0 = 4
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS159S0300000_43.invoke$8(Y.AObjectS159S0300000_43):java.lang.Object");
    }

    public AObjectS159S0300000_43(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
