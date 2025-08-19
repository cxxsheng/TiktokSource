package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.PaneViewCreator;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741230vIs extends RecyclerView.Adapter<C1741260vIv> {
    public final EmojiChooseParams a;
    public final RecyclerView b;
    public final PaneViewCreator c;
    public final Function0<Unit> d;
    public boolean e;
    public InterfaceC1741420vJB f;
    public final List<InterfaceC1741420vJB> g;
    public boolean h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.g).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((InterfaceC1741420vJB) ((ArrayList) this.g).get(i)).LJII();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.getClass();
    }

    public final void setData(List<? extends InterfaceC1741420vJB> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.g).clear();
        ((ArrayList) this.g).addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        boolean z;
        C1741260vIv holder = (C1741260vIv) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1741420vJB interfaceC1741420vJB = (InterfaceC1741420vJB) ((ArrayList) this.g).get(i);
        if (interfaceC1741420vJB == this.f) {
            z = true;
        } else {
            z = false;
        }
        holder.h2(interfaceC1741420vJB, z);
        if (this.e) {
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0vIt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager = this.a.b.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                    int i2 = i;
                    if (i2 > 0 && i2 == iFindLastVisibleItemPosition) {
                        C1741230vIs c1741230vIs = this.a;
                        c1741230vIs.e = false;
                        c1741230vIs.d.invoke();
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.a.hasChatWallpaperSet) {
            i2 = R.layout.__res_0x7f0d0f9a;
        } else {
            i2 = R.layout.__res_0x7f0d0f99;
        }
        final View viewLIZJ = this.c.LIZJ(parent, i2, "emoticon_panel_indicator_item");
        if (i != 2) {
            if (i != 4) {
                if (i != 5) {
                    return new C1741260vIv(viewLIZJ, this.h, this.a);
                }
                final boolean z = this.h;
                final EmojiChooseParams emojiChooseParams = this.a;
                return new C1741260vIv(viewLIZJ, z, emojiChooseParams) { // from class: X.0vJ0
                    @Override // X.C1741260vIv
                    public final void h2(InterfaceC1741420vJB indicatorPage, boolean z2) {
                        Intrinsics.checkNotNullParameter(indicatorPage, "indicatorPage");
                        super.h2(indicatorPage, false);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewLIZJ, z, emojiChooseParams);
                        Intrinsics.checkNotNullParameter(viewLIZJ, "view");
                        Intrinsics.checkNotNullParameter(emojiChooseParams, "params");
                    }
                };
            }
            final boolean z2 = this.h;
            final EmojiChooseParams emojiChooseParams2 = this.a;
            return new C1741260vIv(viewLIZJ, z2, emojiChooseParams2) { // from class: X.0vIu
                @Override // X.C1741260vIv
                public final void h2(InterfaceC1741420vJB indicatorPage, boolean z3) {
                    Intrinsics.checkNotNullParameter(indicatorPage, "indicatorPage");
                    super.h2(indicatorPage, z3);
                    RemoteImageView remoteImageView = this.b;
                    remoteImageView.setPadding(remoteImageView.getPaddingLeft(), 0, this.b.getPaddingRight(), 0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewLIZJ, z2, emojiChooseParams2);
                    Intrinsics.checkNotNullParameter(viewLIZJ, "view");
                    Intrinsics.checkNotNullParameter(emojiChooseParams2, "params");
                }
            };
        }
        final boolean z3 = this.h;
        final EmojiChooseParams emojiChooseParams3 = this.a;
        return new C1741260vIv(viewLIZJ, z3, emojiChooseParams3) { // from class: X.0vJ1
            @Override // X.C1741260vIv
            public final void h2(InterfaceC1741420vJB indicatorPage, boolean z4) {
                Intrinsics.checkNotNullParameter(indicatorPage, "indicatorPage");
                super.h2(indicatorPage, false);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZJ, z3, emojiChooseParams3);
                Intrinsics.checkNotNullParameter(viewLIZJ, "view");
                Intrinsics.checkNotNullParameter(emojiChooseParams3, "params");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C405800Fot c405800Fot;
        C1741260vIv holder = (C1741260vIv) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) payloads);
        if ((objFirstOrNull instanceof C405800Fot) && (c405800Fot = (C405800Fot) objFirstOrNull) != null) {
            boolean z = c405800Fot.LIZ;
            if (holder.a.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                holder.c.setBackgroundResource(R.drawable.__res_0x7f081c47);
            } else if (!z && holder.a.customIndicatorColor != null) {
                holder.c.setBackground(holder.j2());
            } else {
                holder.c.setBackgroundResource(R.drawable.__res_0x7f081c46);
            }
        }
    }

    public C1741230vIs(EmojiChooseParams params, RecyclerView recyclerView, PaneViewCreator panelViewCreator, Function0<Unit> initScrollAction) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(panelViewCreator, "panelViewCreator");
        Intrinsics.checkNotNullParameter(initScrollAction, "initScrollAction");
        this.a = params;
        this.b = recyclerView;
        this.c = panelViewCreator;
        this.d = initScrollAction;
        this.e = true;
        this.g = new ArrayList();
    }
}
