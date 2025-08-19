package X;

import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0lsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379220lsz implements LoadMoreRecyclerViewAdapter.ILoadMore, InterfaceC1380260luf {
    public boolean a;
    public final /* synthetic */ C1379210lsy b;

    public C1379220lsz(C1379210lsy c1379210lsy) {
        this.b = c1379210lsy;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter.ILoadMore
    public final void loadMore(boolean z) {
        String str;
        if (!this.b.getHasMore() || this.a) {
            return;
        }
        boolean z2 = true;
        this.a = true;
        C1379260lt3 pageInfo = this.b.getPageInfo();
        String str2 = pageInfo.LIZ;
        String str3 = pageInfo.LIZIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ = new C1378960lsZ();
        C1379210lsy c1379210lsy = this.b;
        C1379050lsi category = c1379210lsy.getCategory();
        if (category == null || (str = category.LIZIZ) == null) {
            str = "表情";
        }
        c1378960lsZ.LIZIZ = str;
        String creationId = c1379210lsy.c.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZ = "tab_more";
        final C1379210lsy c1379210lsy2 = this.b;
        C0G1A c0g1a = new C0G1A() { // from class: X.0lt1
            @Override // X.C0G1A
            public final void onFail(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = false;
                c1378960lsZ2.LJ = i;
                c1378960lsZ2.LJFF = errorMessage;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
                this.a = false;
            }

            @Override // X.C0G1A
            public final void LIZ(List stickers, int i, boolean z3, int i2) {
                InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter;
                Intrinsics.checkNotNullParameter(stickers, "stickers");
                c1379210lsy2.setCursor(i);
                c1379210lsy2.setSortingPostion(i2);
                c1379210lsy2.setHasMore(z3);
                c1379210lsy2.getStickers().addAll(stickers);
                C1379210lsy c1379210lsy3 = c1379210lsy2;
                ArrayList arrayList = new ArrayList();
                for (Object obj : stickers) {
                    if (c1379210lsy3.d.l4((InfoStickerEffect) obj)) {
                        arrayList.add(obj);
                    }
                }
                RecyclerView.Adapter adapter = c1379210lsy2.getRv().getAdapter();
                if ((adapter instanceof InfoStickerRecyclerViewAdapter) && (infoStickerRecyclerViewAdapter = (InfoStickerRecyclerViewAdapter) adapter) != null) {
                    int size = ((ArrayList) infoStickerRecyclerViewAdapter.k).size();
                    ((ArrayList) infoStickerRecyclerViewAdapter.k).addAll(arrayList);
                    infoStickerRecyclerViewAdapter.notifyItemRangeInserted(size, arrayList.size());
                }
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = true;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
                this.a = false;
            }
        };
        C1379050lsi category2 = c1379210lsy2.getCategory();
        if (category2 == null || !category2.LJ) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        String imageUri = this.b.c.getImageUri();
        String creationId2 = this.b.c.getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = "";
        }
        Object objLIZ = C23659098s.LIZ(boolValueOf, TuplesKt.to(imageUri, creationId2));
        Pair pair = TuplesKt.to("", "");
        if (objLIZ == null) {
            objLIZ = pair;
        }
        Pair pair2 = (Pair) objLIZ;
        this.b.d.LIZ().LJIJI(str2, str3, this.b.getCursor(), this.b.getSortingPostion(), (String) pair2.getFirst(), (String) pair2.getSecond(), c0g1a);
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        int itemCount;
        int iRoundToInt;
        int itemCount2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.b.x == null) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (layoutParams == null || (iRoundToInt = layoutParams.height) <= 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 93.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            int height = this.b.getRv().getHeight() / iRoundToInt;
            RecyclerView.Adapter adapter = this.b.getRv().getAdapter();
            if (adapter instanceof InfoStickerRecyclerViewAdapter) {
                itemCount2 = ((RecyclerViewWithFooterAdapter) adapter).getBasicItemCount();
            } else {
                itemCount2 = this.b.getLayoutManager().getItemCount();
            }
            int iMin = Math.min(this.b.h * height, itemCount2) - 1;
            if (iMin < 0) {
                iMin = 0;
            }
            this.b.x = Integer.valueOf(iMin);
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("itemHeight:");
            sb.append(iRoundToInt);
            sb.append(" rowCount:");
            sb.append(height);
            sb.append(" lastVisibleItemIndex:");
            sb.append(this.b.x);
            c743850Szs.LJIILIIL("mobPanelLoad", "onBindBasicViewHolder", StringBuilderCache.release(sb));
        }
        int childCount = i + this.b.getRv().getChildCount();
        C1379210lsy c1379210lsy = this.b;
        int i2 = childCount + c1379210lsy.h;
        RecyclerView.Adapter adapter2 = c1379210lsy.getRv().getAdapter();
        if (adapter2 != null) {
            itemCount = adapter2.getItemCount();
        } else {
            itemCount = UserPublishActiveness.INVALID_VALUE;
        }
        if (i2 >= itemCount) {
            loadMore(true);
        }
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder) {
        Integer num;
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1379210lsy c1379210lsy = this.b;
        if (!c1379210lsy.w && (num = c1379210lsy.x) != null && i == num.intValue()) {
            C470550IQo c470550IQoLJI = this.b.c.LJI(this.b.getPosition() - 1);
            if (c470550IQoLJI != null && (lValueOf = Long.valueOf(c470550IQoLJI.LIZ)) != null) {
                C1379210lsy c1379210lsy2 = this.b;
                long jLongValue = lValueOf.longValue();
                c1379210lsy2.w = true;
                C1378960lsZ c1378960lsZ = new C1378960lsZ();
                C1379050lsi category = c1379210lsy2.getCategory();
                if (category == null || (str = category.LIZIZ) == null) {
                    str = "表情";
                }
                c1378960lsZ.LIZIZ = str;
                String creationId = c1379210lsy2.c.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = "";
                }
                c1378960lsZ.LJI = creationId;
                c1378960lsZ.LIZ = "tab";
                c1378960lsZ.LIZJ = System.currentTimeMillis() - jLongValue;
                c1378960lsZ.LIZLLL = true;
                c1378960lsZ.LJIIIIZZ = true;
                c1378960lsZ.LJIIIZ = c1379210lsy2.c.LIZIZ();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1(c1378960lsZ, null), 3, null);
            }
        }
    }
}
