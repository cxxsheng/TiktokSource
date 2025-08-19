package X;

import Y.ACListenerS46S0100000_9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.property.DraftBoxSupportsAIAndTemplateReshoot;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.draft.settings.DraftBoxChooseAllFlashAndManagerFlash;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.DraftBoxAdapter$deleteDraftInProgressV2$1;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.DraftHeaderViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0Gg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425840Gg7 extends AbstractC425960GgJ<BriefAwemeDraft> implements InterfaceC415940GCn<BriefAwemeDraft> {
    public final Fragment o;
    public final Map<ImageView, CloseableReference<CloseableImage>> p;
    public final InterfaceC415940GCn<? extends BriefAwemeDraft> q;
    public final boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1575t;
    public boolean u;
    public InterfaceC415830GCc v;
    public List<BriefAwemeDraft> w;
    public final Set<String> x;
    public DraftHeaderViewHolder y;

    @Override // X.InterfaceC415940GCn
    public final void Lw() {
    }

    public final int LLLLLILLIL() {
        Collection collection = this.f3277m;
        int i = 0;
        if (collection == null || collection.isEmpty()) {
            return 0;
        }
        Collection mItems = this.f3277m;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        if (!(mItems instanceof Collection) || !mItems.isEmpty()) {
            Iterator it = mItems.iterator();
            while (it.hasNext()) {
                if ((!(it.next() instanceof C0GHD)) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public final int LLLLLL() {
        Collection collection = this.f3277m;
        int i = 0;
        if (collection != null && (!(collection instanceof Collection) || !collection.isEmpty())) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if ((!(it.next() instanceof C0GHD)) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public final long LLLLLLJ() {
        Collection<BriefAwemeDraft> collection = this.f3277m;
        if (collection == null) {
            return 0L;
        }
        long jLIZJ = 0;
        for (BriefAwemeDraft briefAwemeDraft : collection) {
            if (!(briefAwemeDraft instanceof C0GHD)) {
                if (briefAwemeDraft.LIZJ() <= 0) {
                    C426890Gho.LIZ(briefAwemeDraft);
                }
                jLIZJ += briefAwemeDraft.LIZJ();
            }
        }
        return jLIZJ;
    }

    public final void LLLLLJIL() {
        ArrayList arrayList = new ArrayList(this.f3277m);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((BriefAwemeDraft) next).LJFF()) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Lifecycle lifecycle = this.o.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DraftBoxAdapter$deleteDraftInProgressV2$1(arrayList2, this, null, arrayList3, null), 2, null);
    }

    public final void LLLLLLLLL() {
        Object next;
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtil.isListEmpty(this.w)) {
            arrayList.add(new C426010GgO());
        }
        if (!CollectionUtil.isListEmpty(this.w)) {
            arrayList.addAll(this.w);
        }
        if (!CollectionUtil.isListEmpty(arrayList)) {
            arrayList.add(new C426020GgP());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BriefAwemeDraft briefAwemeDraft = (BriefAwemeDraft) it.next();
            Collection collection = this.f3277m;
            if (collection != null) {
                Iterator it2 = collection.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((BriefAwemeDraft) next).LIZIZ(), briefAwemeDraft.LIZIZ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                BriefAwemeDraft briefAwemeDraft2 = (BriefAwemeDraft) next;
                if (briefAwemeDraft2 != null) {
                    briefAwemeDraft.LJI(briefAwemeDraft2.LJFF());
                }
            }
        }
        List<T> list = this.f3277m;
        this.f3277m = arrayList;
        DiffUtil.calculateDiff(new C425850Gg8(arrayList, list)).dispatchUpdatesTo(this);
    }

    public final void LLLLLLL(C421530GYa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.v = listener;
    }

    @Override // X.InterfaceC415940GCn
    public final void Y2(int i) {
        this.q.Y2(i);
    }

    @Override // X.AbstractC1367010lZI, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // X.AbstractC1367010lZI, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
    }

    public final BriefAwemeDraft LLLLLJLJLL(int i) {
        if (i < this.f3277m.size()) {
            List<T> list = this.f3277m;
            if (list != 0) {
                return (BriefAwemeDraft) list.get(i);
            }
            return null;
        }
        return new AwemeDraft() { // from class: X.0GgQ
        };
    }

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        BriefAwemeDraft briefAwemeDraftLLLLLJLJLL = LLLLLJLJLL(i);
        if (briefAwemeDraftLLLLLJLJLL == null) {
            return 2;
        }
        if (briefAwemeDraftLLLLLJLJLL instanceof C426010GgO) {
            return 0;
        }
        if (briefAwemeDraftLLLLLJLJLL instanceof C426020GgP) {
            return 1;
        }
        if (briefAwemeDraftLLLLLJLJLL instanceof AwemeDraft) {
            return 2;
        }
        return 3;
    }

    @Override // X.InterfaceC415940GCn
    public final void aQ(View view, AwemeDraft data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC415940GCn
    public final void eE(BriefAwemeDraft data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.eE(data, z);
    }

    @Override // X.InterfaceC415940GCn
    public final void px(int i, AwemeDraft data) {
        AwemeDraft awemeDraft;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof AwemeDraft) {
            awemeDraft = data;
        } else {
            awemeDraft = null;
        }
        DraftBoxMob.LIZIZ(awemeDraft);
        this.q.px(i, data);
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (viewGroup != null) {
                        context = viewGroup.getContext();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1de7, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new AwemeDraftPreviewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.p, this.r, this.s, this);
                }
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1de7, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new BriefDraftPreviewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.p, this.r, this.s, this);
            }
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1dee, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0GgM
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                }
            };
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1de9, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
        return new DraftHeaderViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BriefAwemeDraft briefAwemeDraft;
        long jLIZLLL;
        C425890GgC c425890GgCLIZ;
        String strLIZ;
        BriefAwemeDraft briefAwemeDraft2;
        Long lValueOf;
        List<T> list;
        AwemeDraft awemeDraft = null;
        if (i > 0 && i < this.f3277m.size() && (list = this.f3277m) != 0) {
            briefAwemeDraft = (BriefAwemeDraft) list.get(i - 1);
        } else {
            briefAwemeDraft = null;
        }
        if (viewHolder instanceof DraftHeaderViewHolder) {
            DraftHeaderViewHolder draftHeaderViewHolder = (DraftHeaderViewHolder) viewHolder;
            this.y = draftHeaderViewHolder;
            View view = (View) draftHeaderViewHolder.a.getValue();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS46S0100000_9(this, 43));
                return;
            }
            return;
        }
        if (viewHolder instanceof C425990GgM) {
            return;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.IBaseDraftCell");
        InterfaceC426000GgN interfaceC426000GgN = (InterfaceC426000GgN) viewHolder;
        if (briefAwemeDraft != null) {
            jLIZLLL = briefAwemeDraft.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        interfaceC426000GgN.LLIIII(jLIZLLL);
        interfaceC426000GgN.t(this.u);
        BriefAwemeDraft briefAwemeDraftLLLLLJLJLL = LLLLLJLJLL(i);
        if (viewHolder instanceof AwemeDraftPreviewHolder) {
            AwemeDraftPreviewHolder awemeDraftPreviewHolder = (AwemeDraftPreviewHolder) viewHolder;
            if (briefAwemeDraftLLLLLJLJLL instanceof AwemeDraft) {
                briefAwemeDraft2 = briefAwemeDraftLLLLLJLJLL;
            } else {
                briefAwemeDraft2 = null;
            }
            awemeDraftPreviewHolder.getClass();
            if (!(briefAwemeDraft2 instanceof C426030GgQ)) {
                awemeDraftPreviewHolder.a = briefAwemeDraft2;
                if (DraftBoxSupportsAIAndTemplateReshoot.LIZIZ() && awemeDraftPreviewHolder.a != null) {
                    Pair<AVMusic, Integer> pairJ2 = awemeDraftPreviewHolder.j2();
                    AVMusic first = pairJ2.getFirst();
                    pairJ2.getSecond().intValue();
                    C425730Gfw c425730Gfw = awemeDraftPreviewHolder.y;
                    if (first != null) {
                        lValueOf = Long.valueOf(first.id);
                    } else {
                        lValueOf = null;
                    }
                    c425730Gfw.LIZJ = String.valueOf(lValueOf);
                    BriefAwemeDraft mData = awemeDraftPreviewHolder.a;
                    Intrinsics.checkNotNullExpressionValue(mData, "mData");
                    C425730Gfw c425730GfwLIZ = C425720Gfv.LIZ((AwemeDraft) mData);
                    C425730Gfw c425730Gfw2 = awemeDraftPreviewHolder.y;
                    String str = c425730GfwLIZ.LIZ;
                    c425730Gfw2.LIZ = str;
                    c425730Gfw2.LIZLLL = c425730GfwLIZ.LIZLLL;
                    c425730Gfw2.LJFF = c425730GfwLIZ.LJFF;
                    if (!StringExtKt.isNotNullOrEmpty(str) && !awemeDraftPreviewHolder.y.LJFF) {
                        BriefAwemeDraft mData2 = awemeDraftPreviewHolder.a;
                        Intrinsics.checkNotNullExpressionValue(mData2, "mData");
                        C425730Gfw c425730GfwLIZIZ = C425720Gfv.LIZIZ((AwemeDraft) mData2);
                        C425730Gfw c425730Gfw3 = awemeDraftPreviewHolder.y;
                        String str2 = c425730GfwLIZIZ.LIZIZ;
                        c425730Gfw3.LIZIZ = str2;
                        c425730Gfw3.LJ = c425730GfwLIZIZ.LJ;
                        c425730Gfw3.LJI = c425730GfwLIZIZ.LJI;
                        if (!StringExtKt.isNotNullOrEmpty(str2) && !awemeDraftPreviewHolder.y.LJI) {
                            BriefAwemeDraft mData3 = awemeDraftPreviewHolder.a;
                            Intrinsics.checkNotNullExpressionValue(mData3, "mData");
                            String strLIZJ = C425720Gfv.LIZJ((AwemeDraft) mData3);
                            if (strLIZJ != null) {
                                awemeDraftPreviewHolder.y.LIZ = strLIZJ;
                            }
                            if (!StringExtKt.isNotNullOrEmpty(awemeDraftPreviewHolder.y.LIZ)) {
                                BriefAwemeDraft mData4 = awemeDraftPreviewHolder.a;
                                Intrinsics.checkNotNullExpressionValue(mData4, "mData");
                                String strLIZLLL = C425720Gfv.LIZLLL((AwemeDraft) mData4);
                                if (strLIZLLL != null) {
                                    awemeDraftPreviewHolder.y.LIZIZ = strLIZLLL;
                                }
                            }
                        }
                    }
                }
                if (DraftBoxChooseAllFlashAndManagerFlash.LIZ()) {
                    awemeDraftPreviewHolder.h2();
                } else {
                    awemeDraftPreviewHolder.h2();
                }
                awemeDraftPreviewHolder.o2();
            }
        } else if (viewHolder instanceof BriefDraftPreviewHolder) {
            BriefDraftPreviewHolder briefDraftPreviewHolder = (BriefDraftPreviewHolder) viewHolder;
            briefDraftPreviewHolder.a = briefAwemeDraftLLLLLJLJLL;
            if (briefAwemeDraftLLLLLJLJLL != null) {
                c425890GgCLIZ = briefAwemeDraftLLLLLJLJLL.LIZ();
            } else {
                c425890GgCLIZ = null;
            }
            briefDraftPreviewHolder.F = c425890GgCLIZ;
            briefDraftPreviewHolder.G = null;
            if (!(briefAwemeDraftLLLLLJLJLL instanceof C426030GgQ)) {
                if (DraftBoxChooseAllFlashAndManagerFlash.LIZ()) {
                    C425890GgC c425890GgC = briefDraftPreviewHolder.F;
                    if (c425890GgC != null) {
                        strLIZ = c425890GgC.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    String str3 = briefDraftPreviewHolder.C;
                    if (str3 == null || (strLIZ != null && !Intrinsics.areEqual(strLIZ, str3))) {
                        briefDraftPreviewHolder.h2();
                        briefDraftPreviewHolder.C = strLIZ;
                    }
                } else {
                    briefDraftPreviewHolder.h2();
                }
                briefDraftPreviewHolder.o2();
            }
        }
        if (!this.u) {
            Set<String> set = DraftBoxMob.LIZ;
            if (briefAwemeDraftLLLLLJLJLL instanceof AwemeDraft) {
                awemeDraft = (AwemeDraft) briefAwemeDraftLLLLLJLJLL;
            }
            DraftBoxMob.LIZLLL(awemeDraft, this.s);
        }
    }

    @Override // X.InterfaceC415940GCn
    public final void qp(int i, BriefAwemeDraft data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.qp(i, data, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r5, int r6, java.util.List<java.lang.Object> r7) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L14
            r4.onBindBasicViewHolder(r5, r6)
        L13:
            return
        L14:
            boolean r0 = com.ss.android.ugc.aweme.tools.draft.settings.DraftBoxChooseAllFlashAndManagerFlash.LIZ()
            if (r0 == 0) goto L4a
            java.util.Iterator r3 = r7.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L13
            java.lang.Object r1 = r3.next()
            java.lang.String r0 = "CHECKBOX_PAYLOAD"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            boolean r0 = r5 instanceof X.InterfaceC426000GgN
            if (r0 == 0) goto L1e
            r2 = r5
            X.0GgN r2 = (X.InterfaceC426000GgN) r2
            com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft r0 = r4.LLLLLJLJLL(r6)
            if (r0 == 0) goto L48
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto L48
        L44:
            r2.G0(r0)
            goto L1e
        L48:
            r0 = 0
            goto L44
        L4a:
            r4.onBindBasicViewHolder(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C425840Gg7.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, java.util.List):void");
    }

    public C425840Gg7(Fragment mFragment, Map<ImageView, CloseableReference<CloseableImage>> mActiveBitmapRefMap, InterfaceC415940GCn<? extends BriefAwemeDraft> mOnDraftChangeListener, boolean z, boolean z2, String enterFrom) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(mActiveBitmapRefMap, "mActiveBitmapRefMap");
        Intrinsics.checkNotNullParameter(mOnDraftChangeListener, "mOnDraftChangeListener");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.o = mFragment;
        this.p = mActiveBitmapRefMap;
        this.q = mOnDraftChangeListener;
        this.r = z;
        this.s = z2;
        this.f1575t = enterFrom;
        this.w = new ArrayList();
        this.x = new LinkedHashSet();
        this.l = new GridLayoutManager.SpanSizeLookup() { // from class: X.0GgL
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                int itemViewType = this.LIZ.getItemViewType(i);
                if (itemViewType == 0 || itemViewType == 1) {
                    return 3;
                }
                return 1;
            }
        };
    }
}
