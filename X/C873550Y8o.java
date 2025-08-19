package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchMusicPosition;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.music.video.SearchMusicMultiVideoSubHolder;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Y8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873550Y8o extends AbstractC873230Y7i {
    public final InterfaceC549410LZw d;
    public final InterfaceC872300Y3t e;
    public final a0 f;
    public final C0JY2 g;
    public final C873610Y8u h;
    public SearchAdData i;
    public String j;
    public ItemMobParam k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C873560Y8p.y;
        InterfaceC872300Y3t provider = this.e;
        a0 scrollStateManager = this.f;
        C873610Y8u c873610Y8u = this.h;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        C873560Y8p c873560Y8p = new C873560Y8p(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3182, parent), provider, scrollStateManager, this, parent, c873610Y8u);
        c873560Y8p.f2545m = this.d;
        c873560Y8p.n = this.g;
        return c873560Y8p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws JSONException {
        String str;
        String ownerNickName;
        ItemMobParam itemMobParam;
        String aid;
        String ownerNickName2;
        CharSequence string;
        Position positionTransfer;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (!(viewHolder instanceof C873560Y8p)) {
            return;
        }
        final Aweme item = this.c.get(i);
        final C873560Y8p c873560Y8p = (C873560Y8p) viewHolder;
        String docId = this.j;
        SearchAdData searchAdData = this.i;
        ItemMobParam itemMobParam2 = this.k;
        c873560Y8p.getClass();
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(item, "item");
        c873560Y8p.v = item;
        Context context = c873560Y8p.itemView.getContext();
        SearchVideoDataProvider searchVideoDataProviderT0 = c873560Y8p.T0();
        if (searchVideoDataProviderT0 != null) {
            searchVideoDataProviderT0.A = i;
        }
        SearchVideoDataProvider searchVideoDataProviderT02 = c873560Y8p.T0();
        if (searchVideoDataProviderT02 != null) {
            searchVideoDataProviderT02.x = itemMobParam2;
        }
        SearchVideoDataProvider searchVideoDataProviderT03 = c873560Y8p.T0();
        if (searchVideoDataProviderT03 != null) {
            searchVideoDataProviderT03.LJIIIZ(docId);
        }
        SearchVideoDataProvider searchVideoDataProviderT04 = c873560Y8p.T0();
        if (searchVideoDataProviderT04 != null) {
            searchVideoDataProviderT04.v = "search_music";
        }
        SearchVideoDataProvider searchVideoDataProviderT05 = c873560Y8p.T0();
        if (searchVideoDataProviderT05 != null) {
            searchVideoDataProviderT05.q = false;
        }
        JSONObject jSONObject = new JSONObject();
        String str2 = null;
        if (itemMobParam2 != null) {
            str = itemMobParam2.LJIIL;
        } else {
            str = null;
        }
        jSONObject.put("search_id", str);
        jSONObject.put("search_result_id", docId);
        jSONObject.put("list_item_id", item.getAid());
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        SearchVideoDataProvider searchVideoDataProviderT06 = c873560Y8p.T0();
        if (searchVideoDataProviderT06 != null) {
            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
            searchVideoDataProviderT06.u = mapMutableMapOf;
        }
        C0Y82 c0y82LLJL = c873560Y8p.LLJL();
        if (c0y82LLJL != null) {
            c0y82LLJL.l = c873560Y8p.getAdapterPosition();
        }
        if (C873630Y8w.LIZIZ) {
            c873560Y8p.u.setVisibility(0);
            c873560Y8p.f2546t.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
            C10838045p c10838045p = new C10838045p(SearchTools.LIZ(8.0f));
            for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{c873560Y8p.o, c873560Y8p.p})) {
                view.setOutlineProvider(c10838045p);
                view.setClipToOutline(true);
            }
            int i2 = C873630Y8w.LIZ;
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    DmtTextView dmtTextView = c873560Y8p.u;
                    Resources resources = c873560Y8p.itemView.getResources();
                    Object[] objArr = new Object[2];
                    Music music = item.getMusic();
                    Intrinsics.checkNotNull(music);
                    objArr[0] = C0QY6.LIZ(music.getDuration() * 1000);
                    Music music2 = item.getMusic();
                    if (music2 != null) {
                        numValueOf = Integer.valueOf(music2.getUserCount());
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    objArr[1] = C1HGL.LIZIZ(numValueOf.intValue());
                    dmtTextView.setText(resources.getString(R.string.__res_0x7f11601a, objArr));
                }
            } else {
                DmtTextView dmtTextView2 = c873560Y8p.u;
                Music music3 = item.getMusic();
                Intrinsics.checkNotNull(music3);
                dmtTextView2.setText(C0QY6.LIZ(music3.getDuration() * 1000));
            }
            DmtTextView dmtTextView3 = c873560Y8p.f2546t;
            String desc = item.getDesc();
            if (desc != null && desc.length() != 0) {
                String desc2 = item.getDesc();
                Intrinsics.checkNotNull(desc2);
                Position[] positionArr = new Position[1];
                SearchMusicPosition searchMusicPosition = item.musicPos;
                if (searchMusicPosition != null) {
                    positionTransfer = searchMusicPosition.transfer();
                } else {
                    positionTransfer = null;
                }
                positionArr[0] = positionTransfer;
                string = C1345890l1E.LJ(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), desc2, CollectionsKt__CollectionsKt.arrayListOf(positionArr));
                Intrinsics.checkNotNull(string);
            } else {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Object[] objArr2 = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                Music music4 = item.getMusic();
                if (music4 != null) {
                    ownerNickName2 = music4.getOwnerNickName();
                } else {
                    ownerNickName2 = null;
                }
                sb.append(ownerNickName2);
                objArr2[0] = StringBuilderCache.release(sb);
                string = applicationContext.getString(R.string.__res_0x7f117934, objArr2);
                Intrinsics.checkNotNull(string);
            }
            dmtTextView3.setText(string);
            TimonTransmit.android_view_View_postOnAnimation(c873560Y8p.f2546t, new Runnable() { // from class: X.0Y8t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c873560Y8p.f2546t.setHeight(MathKt__MathJVMKt.roundToInt(r4.getLineHeight() * 2.2d));
                    c873560Y8p.f2546t.setEllipsize(TextUtils.TruncateAt.END);
                    c873560Y8p.f2546t.setMaxLines(2);
                }
            });
        } else {
            c873560Y8p.u.setVisibility(8);
            DmtTextView dmtTextView4 = c873560Y8p.f2546t;
            String desc3 = item.getDesc();
            if (desc3 == null) {
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                Object[] objArr3 = new Object[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('@');
                Music music5 = item.getMusic();
                if (music5 != null) {
                    ownerNickName = music5.getOwnerNickName();
                } else {
                    ownerNickName = null;
                }
                sb2.append(ownerNickName);
                objArr3[0] = StringBuilderCache.release(sb2);
                desc3 = applicationContext2.getString(R.string.__res_0x7f117934, objArr3);
                Intrinsics.checkNotNullExpressionValue(desc3, "getString(...)");
            }
            dmtTextView4.setText(desc3);
        }
        C1192970h2a.LIZ(c873560Y8p.itemView, new Runnable() { // from class: X.0Y8m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C873560Y8p c873560Y8p2 = c873560Y8p;
                InterfaceC549410LZw interfaceC549410LZw = c873560Y8p2.f2545m;
                if (interfaceC549410LZw != null) {
                    int i3 = i;
                    View itemView = c873560Y8p2.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    interfaceC549410LZw.LIZ(i3, itemView, item, new ArrayList());
                }
            }
        });
        if (searchAdData != null) {
            FeedRawAdLogServiceImpl.LJLLI().LJJIJLIJ(context, String.valueOf(searchAdData.getCreativeId()), searchAdData.logExtra, String.valueOf(1 + i));
        }
        c873560Y8p.x.LIZ();
        SearchVideoDataProvider searchVideoDataProviderT07 = c873560Y8p.T0();
        if (searchVideoDataProviderT07 == null || (itemMobParam = searchVideoDataProviderT07.x) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
        searchResultShowMobEventLIZJ.LJZ("music_with_video");
        SearchVideoDataProvider searchVideoDataProviderT08 = c873560Y8p.T0();
        if (searchVideoDataProviderT08 != null) {
            str2 = searchVideoDataProviderT08.y;
        }
        searchResultShowMobEventLIZJ.LJLI(str2);
        searchResultShowMobEventLIZJ.LJJI("direction", "horizontal");
        Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        searchResultShowMobEventLIZJ.LJLLJ(UGCMonitor.TYPE_VIDEO);
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(c873560Y8p.getAdapterPosition()));
        Aweme aweme = c873560Y8p.v;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        searchResultShowMobEventLIZJ.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873550Y8o(Context context, SearchMusicMultiVideoSubHolder awemeClickListener, InterfaceC872300Y3t mContainerStatusProvider, a0 mScrollStateManager, RecyclerView mRecyclerView, C0JY2 c0jy2, C873610Y8u c873610Y8u) {
        super(mRecyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeClickListener, "awemeClickListener");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(mScrollStateManager, "mScrollStateManager");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.d = awemeClickListener;
        this.e = mContainerStatusProvider;
        this.f = mScrollStateManager;
        this.g = c0jy2;
        this.h = c873610Y8u;
        this.j = "";
    }
}
