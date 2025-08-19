package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.exception.NitaRuntimeException;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.picker.preload.PickerNitaPreloader;
import com.ss.android.ugc.aweme.im.picker.preload.PickerPreloadManager;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.PayloadType;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* renamed from: X.0MR7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MR7 extends BaseAdapter<C1842120xvb> implements CoroutineScope, InterfaceC572550MQw<C572330MQa> {
    public final CoroutineContext A;
    public final C0MR9 B;
    public InterfaceC572390MQg C;
    public Map<String, C0MQN> D;
    public boolean E;
    public WeakReference<LinearLayoutManager> F;
    public final C1841180xu5 x;
    public boolean y;
    public final InterfaceC1838040xp1 z;

    @Override // X.InterfaceC572550MQw
    public final void LLJI() {
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        if (this.y) {
            return super.getBasicItemCount() + 1;
        }
        return super.getBasicItemCount();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.y && i == 0) {
            return 6;
        }
        return this.B.LJIIIIZZ();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.F = null;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            layoutManager = null;
        }
        this.F = new WeakReference<>(layoutManager);
    }

    @Override // X.InterfaceC572550MQw
    public final String LJIIJJI(int i) {
        C1842120xvb first;
        String str;
        if (this.x.LJIIIIZZ.LIZJ == null || this.mItems == null || i < 0 || (first = LLLLZIL(i).getFirst()) == null || (str = first.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        ContentViewHolder contentViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof ContentViewHolder) && (contentViewHolder = (ContentViewHolder) holder) != null) {
            contentViewHolder.o2();
            InterfaceC1838620xpx interfaceC1838620xpxLIZ = contentViewHolder.b.LJIIIIZZ.LIZIZ.LIZ();
            if (interfaceC1838620xpxLIZ != null) {
                ContentViewHolder.p2(contentViewHolder.l, 50331649, interfaceC1838620xpxLIZ);
            }
            InterfaceC1838620xpx interfaceC1838620xpxLJ = contentViewHolder.b.LJIIIIZZ.LIZIZ.LJ();
            if (interfaceC1838620xpxLJ != null) {
                ContentViewHolder.p2(contentViewHolder.l2(), 50331650, interfaceC1838620xpxLJ);
            }
        }
    }

    public final Pair<C1842120xvb, Integer> LLLLZIL(int i) {
        boolean z;
        int i2;
        Collection collection = this.mItems;
        if (collection != null && !collection.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new Pair<>(null, Integer.valueOf(i));
        }
        if (this.y) {
            if (i == 0) {
                return new Pair<>(null, Integer.valueOf(i));
            }
            i2 = i - 1;
        } else {
            i2 = i;
        }
        if (i2 >= 0 && i2 < this.mItems.size()) {
            return new Pair<>(this.mItems.get(i2), Integer.valueOf(i2));
        }
        return new Pair<>(null, Integer.valueOf(i));
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C0MR6 c0mr6;
        Function1<? super View, Unit> function1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof ContentViewHolder) {
            ContentViewHolder contentViewHolder = (ContentViewHolder) holder;
            contentViewHolder.b.LJIIIIZZ.LIZIZ.LJIIJJI(contentViewHolder.f, contentViewHolder.e);
            InterfaceC1838620xpx interfaceC1838620xpxLIZ = contentViewHolder.b.LJIIIIZZ.LIZIZ.LIZ();
            if (interfaceC1838620xpxLIZ != null) {
                interfaceC1838620xpxLIZ.LIZIZ(contentViewHolder.e, contentViewHolder.l);
            }
            InterfaceC1838620xpx interfaceC1838620xpxLJ = contentViewHolder.b.LJIIIIZZ.LIZIZ.LJ();
            if (interfaceC1838620xpxLJ != null) {
                interfaceC1838620xpxLJ.LIZIZ(contentViewHolder.e, contentViewHolder.l);
            }
        } else if (holder instanceof C0MRA) {
        }
        if (isShowFooter() && holder.getAdapterPosition() == getItemCount() - 1) {
            View view = holder.itemView;
            if ((view instanceof DmtStatusView) && view != null && (c0mr6 = this.x.LJIIIIZZ.LIZLLL) != null && (function1 = c0mr6.LIZLLL) != null) {
                function1.invoke(view);
            }
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof ContentViewHolder) {
            ContentViewHolder contentViewHolder = (ContentViewHolder) holder;
            contentViewHolder.b.LJIIIIZZ.LIZIZ.getClass();
            InterfaceC1838620xpx interfaceC1838620xpxLIZ = contentViewHolder.b.LJIIIIZZ.LIZIZ.LIZ();
            if (interfaceC1838620xpxLIZ != null) {
                interfaceC1838620xpxLIZ.LIZJ(contentViewHolder.l);
            }
            InterfaceC1838620xpx interfaceC1838620xpxLJ = contentViewHolder.b.LJIIIIZZ.LIZIZ.LJ();
            if (interfaceC1838620xpxLJ != null) {
                interfaceC1838620xpxLJ.LIZJ(contentViewHolder.l);
                return;
            }
            return;
        }
        if (!(holder instanceof C0MRA)) {
            return;
        }
        holder.getClass();
    }

    @Override // X.InterfaceC572550MQw
    public final void LJIJJ(int i, RecyclerView.ViewHolder viewHolder) {
        C0MQN c0mqn;
        C572330MQa c572330MQa = (C572330MQa) viewHolder;
        String strLJIIJJI = LJIIJJI(i);
        Map<String, C0MQN> map = this.D;
        if (map != null && (c0mqn = map.get(strLJIIJJI)) != null && c572330MQa != null) {
            c572330MQa.h2(c0mqn);
        }
    }

    @Override // X.InterfaceC572550MQw
    public final C572330MQa LLLF(ViewGroup viewGroup, String headerId) throws Throwable {
        Intrinsics.checkNotNullParameter(headerId, "headerId");
        Intrinsics.checkNotNull(viewGroup);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ZoomUtils.LJIILL(context, C1846810y3A.LIZ, true)), R.layout.__res_0x7f0d1739, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C572330MQa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x.LJIIIIZZ.LIZJ);
    }

    public final void LLLLZLL(List list, Map map) {
        boolean z;
        RecyclerView.ViewHolder viewHolderLIZIZ;
        C572330MQa c572330MQa;
        Intrinsics.checkNotNullParameter(list, "list");
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" setData: ");
        sb.append(list.size());
        sb.append(' ');
        Collection collection = this.mItems;
        if (collection != null && !collection.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.D = map;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                InterfaceC572390MQg interfaceC572390MQg = this.C;
                if (interfaceC572390MQg != null) {
                    viewHolderLIZIZ = interfaceC572390MQg.LIZIZ(((C0MQN) entry.getValue()).LIZ);
                } else {
                    viewHolderLIZIZ = null;
                }
                if ((viewHolderLIZIZ instanceof C572330MQa) && (c572330MQa = (C572330MQa) viewHolderLIZIZ) != null) {
                    c572330MQa.h2((C0MQN) entry.getValue());
                }
            }
        }
        Collection collection2 = this.mItems;
        if (collection2 != null) {
            collection2.isEmpty();
        }
        setData(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        ContentViewHolder contentViewHolder;
        View view;
        C0MRA c0mra;
        List<? extends AbstractC1838680xq3> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.y && i == 0) {
            if ((viewHolder instanceof C0MRA) && (c0mra = (C0MRA) viewHolder) != null && !c0mra.c) {
                c0mra.c = true;
                C1841760xv1 c1841760xv1 = c0mra.a;
                if (c1841760xv1 != null && (list = c1841760xv1.LIZ) != null) {
                    for (AbstractC1838680xq3 abstractC1838680xq3 : list) {
                        Context context = c0mra.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        View viewLIZ = abstractC1838680xq3.LIZ(context);
                        if (viewLIZ != null) {
                            c0mra.b.addView(viewLIZ);
                        }
                    }
                }
            }
            ContactSelectPanelMonitor.LJFF(6, System.currentTimeMillis() - jCurrentTimeMillis);
        } else {
            Pair<C1842120xvb, Integer> pairLLLLZIL = LLLLZIL(i);
            C1842120xvb first = pairLLLLZIL.getFirst();
            if (first != null && (viewHolder instanceof ContentViewHolder) && (contentViewHolder = (ContentViewHolder) viewHolder) != null) {
                contentViewHolder.j2(pairLLLLZIL.getSecond().intValue(), first);
            }
            ContactSelectPanelMonitor.LJFF(this.B.LJIIIIZZ(), System.currentTimeMillis() - jCurrentTimeMillis);
        }
        if (this.E && viewHolder != null && (view = viewHolder.itemView) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0MR8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0MR7 c0mr7 = this.a;
                    WeakReference<LinearLayoutManager> weakReference = c0mr7.F;
                    if (weakReference != null) {
                        int i2 = i;
                        LinearLayoutManager linearLayoutManager = weakReference.get();
                        if (linearLayoutManager != null && linearLayoutManager.findLastVisibleItemPosition() == i2 && c0mr7.getItemCount() > 1) {
                            ContactSelectPanelMonitor.LIZ(i2 + 1);
                            c0mr7.E = false;
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerView.ViewHolder c1838570xps;
        long j;
        Pair pair;
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context contextLJIILL = ZoomUtils.LJIILL(context, C1846810y3A.LIZ, true);
        int iLIZ = C3304019v.LIZ(i);
        Nita nita = Nita.INSTANCE;
        PickerNitaPreloader.PreloadTag preloadTag = PickerNitaPreloader.PreloadTag.VIEW_HOLDER;
        String tag = preloadTag.getTag();
        Context context2 = parent.getContext();
        nita.getClass();
        if (Nita.LJIIJJI(iLIZ, context2, tag)) {
            Lazy lazy = PickerPreloadManager.LIZ;
            PickerPreloadManager.LIZ.getValue().getClass();
            try {
                AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView(preloadTag.getTag());
                Context context3 = parent.getContext();
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                View reuseViewWithActvity = absGlobalNitaView.getReuseViewWithActvity(iLIZ, (Activity) context3, false);
                if (Nita.LJIIJJI(iLIZ, parent.getContext(), preloadTag.getTag())) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                pair = new Pair(reuseViewWithActvity, Integer.valueOf(i2));
            } catch (NitaRuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.pre1.PickerNitaPreloader", "gprev", "com/bytedance/nita/exception/NitaRuntimeException", ProfileManager.VERSION);
                pair = new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), iLIZ, parent, false), -1);
            } catch (NitaViewNotFindException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.pic.pre1.PickerNitaPreloader", "gprev", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
                pair = new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), iLIZ, parent, false), -1);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = (View) pair.getFirst();
            IMModuleTag iMModuleTag = IMModuleTag.PICKER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layoutInflater hasCachedView viewType = ");
            sb.append(i);
            sb.append(" inCache = ");
            sb.append(((Number) pair.getSecond()).intValue());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), parent.getContext())) {
                IMLog2.LJIIJ(IMModuleTag.PRELOAD, "layoutInflater hasCachedView replaceNitaContextToActivity", null);
                Context context4 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context4);
                if (activityLIZIZ != null) {
                    C2305501F6b.LIZLLL(activityLIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextLJIILL), iLIZ, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        switch (i) {
            case 1:
            case 3:
                C0MR9 c0mr9 = this.B;
                Intrinsics.checkNotNull(c0mr9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.params.cell.SelectCellRender");
                c1838570xps = new C1838570xps(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (AbstractC549510La6) c0mr9, this.x, this.z);
                break;
            case 2:
            case 4:
                C0MR9 c0mr92 = this.B;
                Intrinsics.checkNotNull(c0mr92, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.params.cell.SelectCellRender");
                c1838570xps = new C1838570xps(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (AbstractC549510La6) c0mr92, this.x, this.z);
                break;
            case 5:
                C0MR9 c0mr93 = this.B;
                Intrinsics.checkNotNull(c0mr93, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.params.cell.ButtonCellRender");
                c1838570xps = new C1838560xpr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (AbstractC549530La8) c0mr93, this.x, this.z);
                break;
            case 6:
                c1838570xps = new C0MRA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x.LJIIIIZZ.LIZ);
                break;
            default:
                C0MR9 c0mr94 = this.B;
                Intrinsics.checkNotNull(c0mr94, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.params.cell.NoActionCellRender");
                final C0MRE c0mre = (C0MRE) c0mr94;
                final C1841180xu5 c1841180xu5 = this.x;
                final InterfaceC1838040xp1 interfaceC1838040xp1 = this.z;
                c1838570xps = new ContentViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0mre, c1841180xu5, interfaceC1838040xp1) { // from class: X.0MRB
                    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder
                    public final void j2(int i3, C1842120xvb model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        super.j2(i3, model);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0mre, c1841180xu5, interfaceC1838040xp1);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        Intrinsics.checkNotNullParameter(c0mre, "cellRender");
                        Intrinsics.checkNotNullParameter(c1841180xu5, "params");
                    }
                };
                break;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (ContactSelectPanelMonitor.LJ) {
            Map<String, String> map = ContactSelectPanelMonitor.LIZ;
            String str = (String) ((LinkedHashMap) map).get("create_total_time");
            long j2 = 0;
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            map.put("create_total_time", String.valueOf(j + jCurrentTimeMillis2));
            String str2 = (String) ((LinkedHashMap) map).get("max_create_time");
            if (str2 != null) {
                j2 = Long.parseLong(str2);
            }
            if (j2 < jCurrentTimeMillis2) {
                map.put("max_create_time", String.valueOf(jCurrentTimeMillis2));
                map.put("max_create_type", String.valueOf(i));
            }
        }
        return c1838570xps;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        List arrayList;
        C1842120xvb first;
        C1838560xpr c1838560xpr;
        C1842120xvb first2;
        C0MRC c0mrc;
        C1842120xvb first3;
        C1838570xps c1838570xps;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 1) {
            Object obj = payloads.get(0);
            if (!(obj instanceof List) || (arrayList = (List) obj) == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.contains(PayloadType.CHECKBOX) && (first3 = LLLLZIL(i).getFirst()) != null && (holder instanceof C1838570xps) && (c1838570xps = (C1838570xps) holder) != null) {
                c1838570xps.e = first3;
                c1838570xps.u.setChecked(first3.LJ);
                c1838570xps.u.setEnabled(first3.LJFF);
            }
            if (arrayList.contains(PayloadType.IS_ENABLE) && (first2 = LLLLZIL(i).getFirst()) != null && (holder instanceof C1838570xps) && (c0mrc = (C0MRC) holder) != null) {
                c0mrc.d = first2.LJ;
            }
            if (arrayList.contains(PayloadType.BUTTON_STATE) && (first = LLLLZIL(i).getFirst()) != null && (holder instanceof C1838560xpr) && (c1838560xpr = (C1838560xpr) holder) != null) {
                c1838560xpr.q2(first);
                return;
            }
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }

    public C0MR7(Context context, C1841180xu5 params, boolean z, InterfaceC1838040xp1 interfaceC1838040xp1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.x = params;
        this.y = z;
        this.z = interfaceC1838040xp1;
        this.A = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.B = params.LJIIIIZZ.LIZIZ;
        setShowFooter(false);
        this.b = C0MRG.LIZIZ(params, context, R.color.__res_0x7f060187);
        this.E = true;
    }
}
