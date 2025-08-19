package X;

import android.os.Trace;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2290571EeS extends AbstractC2288921Ebn<CommodityGridData> {
    public final UIList b;
    public final CommodityGridData c;

    public final void LLLLLILLIL(int i) {
        LynxContext lynxContext = this.b.getLynxContext();
        if (lynxContext != null) {
            if (lynxContext.getContextData() == null) {
                lynxContext.setContextData(MapsKt__MapsKt.hashMapOf(TuplesKt.to("sessionId", Integer.valueOf(i))));
                return;
            }
            HashMap contextData = lynxContext.getContextData();
            Intrinsics.checkNotNullExpressionValue(contextData, "getContextData(...)");
            contextData.put("sessionId", Integer.valueOf(i));
        }
    }

    public final void LLLLLIL(int i) {
        int iLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setChildSessionIdToComponent(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("CommodityGridAdapter", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initChildSessionId(");
        sb2.append(i);
        sb2.append(')');
        C1181120gjT.LIZLLL("CommodityGridAdapter", StringBuilderCache.release(sb2));
        int i2 = this.c.LJII;
        C876030YIc c876030YIc = C876030YIc.LIZ;
        C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(i2);
        if (c0yd0LIZIZ != null) {
            Integer num = (Integer) ((LinkedHashMap) c0yd0LIZIZ.LJIIIZ).get(Integer.valueOf(i));
            if (num != null) {
                iLIZLLL = num.intValue();
            } else {
                iLIZLLL = c876030YIc.LIZLLL(new C0YD0(c0yd0LIZIZ.LIZ));
            }
            C0YD0 c0yd0LIZIZ2 = c876030YIc.LIZIZ(iLIZLLL);
            if (c0yd0LIZIZ2 != null) {
                Integer numValueOf = Integer.valueOf(i2);
                c0yd0LIZIZ2.LJII = numValueOf;
                C0YD0.LJIIJ(numValueOf, c0yd0LIZIZ2.LJIILIIL);
                ItemMobParam.LJLIL.getClass();
                c0yd0LIZIZ2.LIZLLL = new ItemMobParam();
                c0yd0LIZIZ2.LJIIJ = c0yd0LIZIZ.LJIIJ;
                c0yd0LIZIZ2.LJIIJJI = c0yd0LIZIZ.LJIIJJI;
                c0yd0LIZIZ2.LJIIL = i;
                c0yd0LIZIZ2.LJIILL = c0yd0LIZIZ.LJIILL;
                c0yd0LIZIZ2.LJIJ = Integer.valueOf(i);
                c0yd0LIZIZ2.LJIJJLI = c0yd0LIZIZ.LJIJJLI;
            }
            ((ArrayList) c0yd0LIZIZ.LJIIIIZZ).add(Integer.valueOf(iLIZLLL));
            c0yd0LIZIZ.LJIIIZ.put(Integer.valueOf(i), Integer.valueOf(iLIZLLL));
            Integer numValueOf2 = Integer.valueOf(iLIZLLL);
            if (numValueOf2 != null) {
                LLLLLILLIL(numValueOf2.intValue());
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
    public final void bindViewHolderOnNewArch(ListViewHolder listViewHolder, int i) {
        LLLLLIL(i);
        super.bindViewHolderOnNewArch(listViewHolder, i);
        if (listViewHolder != null) {
            LLLLL(listViewHolder, i);
        }
    }

    @Override // X.AbstractC2288921Ebn, com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final ListViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ListViewHolder listViewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNullExpressionValue(listViewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        ViewGroup.LayoutParams layoutParams = listViewHolderOnCreateViewHolder.itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
        }
        listViewHolderOnCreateViewHolder.setEstimatedWidth(400);
        return listViewHolderOnCreateViewHolder;
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
    public final void onBindViewHolder(ListViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder(");
        sb.append(holder);
        sb.append(", ");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("CommodityGridAdapter", StringBuilderCache.release(sb));
        LLLLLIL(i);
        super.onBindViewHolder(holder, i);
        LLLLL(holder, i);
    }

    public final void LLLLL(final ListViewHolder listViewHolder, int i) {
        Object obj;
        int iIntValue;
        final UIComponent uIComponent;
        UIComponent uIComponent2;
        HashMap contextData;
        LynxContext lynxContext = this.b.getLynxContext();
        Integer num = null;
        if (lynxContext != null && (contextData = lynxContext.getContextData()) != null) {
            obj = contextData.get("sessionId");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue != -1 && (uIComponent2 = listViewHolder.getUIComponent()) != null && uIComponent2.getChildCount() > 0) {
            LynxBaseUI childAt = uIComponent2.getChildAt(0);
            EventEmitter eventEmitter = childAt.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(childAt.getSign(), "updateSessionId");
            lynxDetailEvent.addDetail("sessionId", String.valueOf(iIntValue));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        C1181120gjT.LIZLLL("CommodityGridAdapter", "removeTemporarySessionId()");
        LLLLLILLIL(-1);
        JavaOnlyArray javaOnlyArray = this.c.LJIJI;
        if (javaOnlyArray != null && javaOnlyArray.contains(Integer.valueOf(i)) && !this.c.LJJII && (uIComponent = listViewHolder.getUIComponent()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(listViewHolder.itemView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.1AO5
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (uIComponent.getWidth() != 0) {
                        CommodityGridData commodityGridData = this.c;
                        if (!commodityGridData.LJJII) {
                            commodityGridData.LJJI = uIComponent.getWidth();
                            uIComponent.setWidth(0);
                            this.c.LJJII = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(listViewHolder.itemView.getViewTreeObserver(), this);
                            String strCheckClassName = OnPreDrawLancet.checkClassName(C1AO5.class.getName());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("predraw false ");
                            sb.append(strCheckClassName);
                            Trace.beginSection(StringBuilderCache.release(sb));
                            OnPreDrawLancet.cancelCount++;
                            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("predraw false ");
                            sb2.append(strCheckClassName);
                            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                OnPreDrawLancet.cancelCount = 0;
                                int i2 = OnPreDrawLancet.reportCount;
                                OnPreDrawLancet.reportCount = i2 + 1;
                                if (i2 % ReportExperiment.MASK_REPORT == 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("OnPreDrawLancet ");
                                    sb3.append(strCheckClassName);
                                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                }
                            }
                            Trace.endSection();
                            return false;
                        }
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2290571EeS(UIList list, AppearEventCourier eventManager, CommodityGridData commodityGridData) {
        super(list, eventManager, commodityGridData);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(commodityGridData, "commodityGridData");
        this.b = list;
        this.c = commodityGridData;
    }
}
