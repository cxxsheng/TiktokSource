package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395580mJN extends AbstractC1367260lZh<C1395640mJT> {
    public final Context o;
    public InterfaceC1395700mJZ p;
    public View q;
    public Integer r;
    public Function1<? super View, Unit> s;

    public final int LLLLLILLIL() {
        if (this.r == null) {
            return 0;
        }
        return 1;
    }

    @Override // X.AbstractC1367260lZh, X.AbstractC1367000lZH
    public final int getBasicItemCount() {
        return LLLLLILLIL() + super.getBasicItemCount();
    }

    public C1395580mJN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = context;
    }

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        if (i < LLLLLILLIL()) {
            return 1;
        }
        return 0;
    }

    public final boolean LLLLLJIL(int i) {
        int iLLLLLILLIL = LLLLLILLIL();
        if (i < iLLLLLILLIL || i == -1 || i - iLLLLLILLIL >= this.f3277m.size()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1367260lZh
    public final void setData(final List<C1395640mJT> list) {
        if (list != 0 && !list.isEmpty()) {
            final List listEmptyList = this.f3277m;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.f3277m = list;
            if (listEmptyList != null && !listEmptyList.isEmpty()) {
                final int iLLLLLILLIL = LLLLLILLIL();
                DiffUtil.calculateDiff(new DiffUtil.Callback(listEmptyList, list, iLLLLLILLIL) { // from class: X.0mJS
                    public final List<C1395640mJT> a;
                    public final List<C1395640mJT> b;
                    public final int c;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.b.size() + this.c;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return this.a.size() + this.c;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        int i3 = this.c;
                        if (i >= i3 && i2 >= i3) {
                            if (this.a.get(i - i3).LIZLLL == this.b.get(i2 - this.c).LIZLLL) {
                                return true;
                            }
                            return false;
                        }
                        if (i < i3 && i2 < i3) {
                            return true;
                        }
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        int i3 = this.c;
                        if (i >= i3 && i2 >= i3) {
                            C1395640mJT c1395640mJT = this.a.get(i - i3);
                            C1395640mJT c1395640mJT2 = this.b.get(i2 - this.c);
                            if (c1395640mJT.LJFF == c1395640mJT2.LJFF && Intrinsics.areEqual(c1395640mJT.LIZ, c1395640mJT2.LIZ) && Intrinsics.areEqual(c1395640mJT.LJ, c1395640mJT2.LJ) && TextUtils.equals(c1395640mJT2.LIZJ, c1395640mJT.LIZJ)) {
                                return true;
                            }
                            return false;
                        }
                        if (i < i3 && i2 < i3) {
                            return true;
                        }
                        return false;
                    }

                    {
                        Intrinsics.checkNotNullParameter(listEmptyList, "oldList");
                        Intrinsics.checkNotNullParameter(list, "newList");
                        this.a = listEmptyList;
                        this.b = list;
                        this.c = iLLLLLILLIL;
                    }
                }, false).dispatchUpdatesTo(this);
                return;
            } else {
                notifyDataSetChanged();
                return;
            }
        }
        List<T> list2 = this.f3277m;
        if (list2 != 0) {
            list2.clear();
        }
        notifyDataSetChanged();
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            Integer num = this.r;
            Intrinsics.checkNotNull(num);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, num.intValue(), parent, false);
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new RecyclerView.ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0mJV
                {
                    Function1<? super View, Unit> function1 = this.s;
                    if (function1 != null) {
                        View itemView = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        function1.invoke(itemView);
                    }
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1f15, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        final C1395650mJU c1395650mJU = new C1395650mJU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1395650mJU.itemView, new DebounceOnClickListener() { // from class: X.0mJR
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                Object next;
                C1395580mJN c1395580mJN = this.a;
                int adapterPosition = c1395650mJU.getAdapterPosition();
                if (c1395580mJN.LLLLLJIL(adapterPosition)) {
                    int iLLLLLILLIL = c1395580mJN.LLLLLILLIL();
                    C1395640mJT c1395640mJT = (C1395640mJT) c1395580mJN.f3277m.get(adapterPosition - iLLLLLILLIL);
                    long j = c1395640mJT.LIZLLL;
                    Collection mItems = c1395580mJN.f3277m;
                    Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
                    Iterator it = mItems.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1395640mJT c1395640mJT2 = (C1395640mJT) next;
                            if (c1395640mJT2.LJFF && c1395640mJT2.LIZLLL != j) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1395640mJT c1395640mJT3 = (C1395640mJT) next;
                    if (c1395640mJT3 != null) {
                        c1395640mJT3.LJFF = false;
                        c1395580mJN.notifyItemChanged(c1395580mJN.f3277m.indexOf(c1395640mJT3) + iLLLLLILLIL, Boolean.FALSE);
                    }
                    c1395640mJT.LJFF = true;
                    c1395580mJN.notifyItemChanged(adapterPosition, Boolean.TRUE);
                    InterfaceC1395700mJZ interfaceC1395700mJZ = c1395580mJN.p;
                    if (interfaceC1395700mJZ != null) {
                        Intrinsics.checkNotNull(c1395640mJT);
                        interfaceC1395700mJZ.onAlbumItemClick(c1395640mJT);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(500L);
            }
        });
        SmartImageView smartImageView = c1395650mJU.a;
        if (smartImageView == null) {
            return c1395650mJU;
        }
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builderNewBuilder.cornersRadius(UIUtils.dip2Px(context, 4.0f));
        smartImageView.setCircleOptions(builderNewBuilder.build());
        return c1395650mJU;
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1395650mJU c1395650mJU;
        if (!LLLLLJIL(i)) {
            return;
        }
        C1395640mJT c1395640mJT = (C1395640mJT) this.f3277m.get(i - LLLLLILLIL());
        if ((viewHolder instanceof C1395650mJU) && (c1395650mJU = (C1395650mJU) viewHolder) != null) {
            Flower.Builder builder = new Flower.Builder();
            builder.with(this.o);
            SmartImageView smartImageView = c1395650mJU.a;
            Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-cover>(...)");
            builder.into(smartImageView);
            builder.localPath(c1395640mJT.LIZ);
            builder.remoteUrl(c1395640mJT.LIZIZ);
            ScaleType scaleType = ScaleType.CENTER_CROP;
            builder.actualImageScaleType(scaleType);
            builder.placeholder(R.drawable.__res_0x7f081708);
            builder.placeholderScaleType(scaleType);
            builder.requestSize(c1395650mJU.a.getWidth(), c1395650mJU.a.getHeight());
            Context context = c1395650mJU.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builder.descriptor(C540160L0h.LIZIZ(context, c1395640mJT.LIZJ, c1395640mJT.LIZIZ));
            Flower flowerBuild = builder.build();
            FlowerLoader.LIZ.getClass();
            FlowerLoader.LIZ(flowerBuild);
            c1395650mJU.b.setText(c1395640mJT.LJ);
            c1395650mJU.itemView.setContentDescription(c1395640mJT.LJ);
            if (c1395640mJT.LJFF) {
                c1395650mJU.c.setVisibility(0);
            } else {
                c1395650mJU.c.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Boolean bool;
        C1395650mJU c1395650mJU;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && getItemViewType(i) != Integer.MIN_VALUE) {
            if (LLLLLJIL(i)) {
                Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) payloads);
                if ((objLast instanceof Boolean) && (bool = (Boolean) objLast) != null && (holder instanceof C1395650mJU) && (c1395650mJU = (C1395650mJU) holder) != null) {
                    if (bool.booleanValue()) {
                        c1395650mJU.c.setVisibility(0);
                        return;
                    } else {
                        c1395650mJU.c.setVisibility(8);
                        return;
                    }
                }
                return;
            }
            return;
        }
        onBindViewHolder(holder, i);
    }
}
