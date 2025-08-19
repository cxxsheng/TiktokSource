package X;

import Y.ACListenerS7S0201000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraDynamicFooterStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraDynamicStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LiveUserAdapter;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y83, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y83 extends AbstractC873230Y7i {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2542m = 0;
    public final Context d;
    public final boolean e;
    public final InterfaceC549410LZw f;
    public final InterfaceC549410LZw g;
    public final InterfaceC872300Y3t h;
    public final a0 i;
    public ItemMobParam j;
    public String k;
    public int l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws JSONException, Resources.NotFoundException {
        SearchVideoDataProvider searchVideoDataProviderT0;
        Aweme aweme;
        char c;
        float f;
        int i2;
        Aweme aweme2;
        C875950YHu c875950YHu;
        String userDisplayName;
        Room roomLIZ;
        float fDip2Px;
        User owner;
        com.ss.android.ugc.aweme.profile.model.User userLiveUserToDouyinUser;
        SearchExtraDynamicFooterStruct dynamicFooter;
        FrameLayout frameLayout;
        SearchExtraDynamicStruct dynamicBody;
        SearchExtraDynamicFooterStruct dynamicFooter2;
        FrameLayout frameLayout2;
        SearchVideoDataProvider searchVideoDataProviderT02;
        Aweme aweme3;
        char c2;
        float f2;
        int i3;
        Aweme aweme4;
        C875950YHu c875950YHu2;
        Room roomLIZ2;
        InterfaceC909240Zex interfaceC909240Zex;
        SearchVideoDataProvider searchVideoDataProviderT03;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        final Aweme item = this.c.get(i);
        ACListenerS7S0201000_13 aCListenerS7S0201000_13 = new ACListenerS7S0201000_13(this, item, i, 6);
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1) {
            if (viewHolder instanceof C873400Y7z) {
                final C873400Y7z c873400Y7z = (C873400Y7z) viewHolder;
                String docId = this.k;
                ItemMobParam itemMobParam = this.j;
                boolean z = this.c.size() == 1;
                boolean z2 = i == getItemCount() + (-1);
                c873400Y7z.getClass();
                Intrinsics.checkNotNullParameter(docId, "docId");
                Intrinsics.checkNotNullParameter(item, "item");
                Context context = c873400Y7z.itemView.getContext();
                SearchVideoDataProvider searchVideoDataProviderT04 = c873400Y7z.T0();
                if (searchVideoDataProviderT04 != null) {
                    searchVideoDataProviderT04.A = i;
                }
                SearchVideoDataProvider searchVideoDataProviderT05 = c873400Y7z.T0();
                if (searchVideoDataProviderT05 != null) {
                    searchVideoDataProviderT05.x = itemMobParam;
                }
                SearchVideoDataProvider searchVideoDataProviderT06 = c873400Y7z.T0();
                if (searchVideoDataProviderT06 != null) {
                    searchVideoDataProviderT06.LJIIIZ(docId);
                }
                SearchVideoDataProvider searchVideoDataProviderT07 = c873400Y7z.T0();
                if (searchVideoDataProviderT07 != null) {
                    final SearchVideoDataProvider searchVideoDataProviderT08 = c873400Y7z.T0();
                    searchVideoDataProviderT07.s = new SearchVideoMob(searchVideoDataProviderT08) { // from class: X.0Y33
                        @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                        public final VideoPlayFinishMobEvent LIZIZ() {
                            String strValueOf;
                            VideoPlayFinishMobEvent videoPlayFinishMobEventLIZIZ = super.LIZIZ();
                            SearchVideoDataProvider searchVideoDataProvider = this.a;
                            if (searchVideoDataProvider != null) {
                                strValueOf = String.valueOf(searchVideoDataProvider.A + 1);
                            } else {
                                strValueOf = "";
                            }
                            videoPlayFinishMobEventLIZIZ.LLD = strValueOf;
                            return videoPlayFinishMobEventLIZIZ;
                        }

                        @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                        public final VideoPlayMobEvent LIZJ() {
                            String strValueOf;
                            VideoPlayMobEvent videoPlayMobEventLIZJ = super.LIZJ();
                            SearchVideoDataProvider searchVideoDataProvider = this.a;
                            if (searchVideoDataProvider != null) {
                                strValueOf = String.valueOf(searchVideoDataProvider.A + 1);
                            } else {
                                strValueOf = "";
                            }
                            videoPlayMobEventLIZJ.LLJI = strValueOf;
                            return videoPlayMobEventLIZJ;
                        }

                        @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                        public final void LJIILIIL(long j) {
                            super.LJIILIIL(j);
                        }

                        @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                        public final VideoPlayTimeMobEvent LJ(long j) {
                            String strValueOf;
                            VideoPlayTimeMobEvent videoPlayTimeMobEventLJ = super.LJ(j);
                            SearchVideoDataProvider searchVideoDataProvider = this.a;
                            if (searchVideoDataProvider != null) {
                                strValueOf = String.valueOf(searchVideoDataProvider.A + 1);
                            } else {
                                strValueOf = "";
                            }
                            videoPlayTimeMobEventLJ.LLILLJJLI = strValueOf;
                            return videoPlayTimeMobEventLJ;
                        }
                    };
                }
                SearchVideoDataProvider searchVideoDataProviderT09 = c873400Y7z.T0();
                if (searchVideoDataProviderT09 != null) {
                    C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(searchVideoDataProviderT09.E);
                    C875950YHu c875950YHu3 = new C875950YHu();
                    c875950YHu3.LJIIIIZZ(UGCMonitor.TYPE_VIDEO);
                    c875950YHu3.LJI("horizontal-list");
                    c875950YHu3.LJFF("sub_card");
                    c875950YHu3.LJ();
                    c875950YHu3.LJII((c0yd0LIZIZ == null || (c875950YHu = c0yd0LIZIZ.LJIIJJI) == null) ? 0 : c875950YHu.LJ);
                    if (!c875950YHu3.LJIILLIIL) {
                        c875950YHu3.LJIIIIZZ = i;
                    }
                    c875950YHu3.LJIIJ(c0yd0LIZIZ != null ? c0yd0LIZIZ.LJIIL : -1);
                    c875950YHu3.LJIIIZ();
                    c875950YHu3.LIZIZ();
                    InterfaceC872100Y2z interfaceC872100Y2z = searchVideoDataProviderT09.s;
                    if (interfaceC872100Y2z instanceof C872570Y4u) {
                        ((C872570Y4u) interfaceC872100Y2z).e = c875950YHu3;
                    }
                }
                C0Y82 c0y82LLJL = c873400Y7z.LLJL();
                if (c0y82LLJL != null) {
                    c0y82LLJL.l = c873400Y7z.getAdapterPosition();
                }
                c873400Y7z.n.bind(item);
                if (!z || (searchVideoDataProviderT0 = c873400Y7z.T0()) == null || (aweme = searchVideoDataProviderT0.d) == null || aweme.getVideo() == null) {
                    Context context2 = c873400Y7z.itemView.getContext();
                    ViewGroup.LayoutParams layoutParams = c873400Y7z.itemView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    float screenWidth = UIUtils.getScreenWidth(context2);
                    boolean z3 = screenWidth > UIUtils.dip2Px(context2, 375.0f);
                    int iDip2Px = (int) UIUtils.dip2Px(context2, z2 ? 16.0f : 8.0f);
                    int iDip2Px2 = z3 ? (int) (screenWidth * 0.53333336f) : (int) UIUtils.dip2Px(context2, 200.0f);
                    int i4 = (int) (iDip2Px2 * 1.6f);
                    marginLayoutParams.width = iDip2Px2;
                    marginLayoutParams.height = i4;
                    marginLayoutParams.rightMargin = iDip2Px;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c873400Y7z.itemView, marginLayoutParams);
                    c873400Y7z.o.getLayoutParams().width = iDip2Px2;
                    c873400Y7z.o.getLayoutParams().height = i4;
                } else {
                    SearchVideoDataProvider searchVideoDataProviderT010 = c873400Y7z.T0();
                    Video video = (searchVideoDataProviderT010 == null || (aweme2 = searchVideoDataProviderT010.d) == null) ? null : aweme2.getVideo();
                    Intrinsics.checkNotNull(video);
                    int width = video.getWidth();
                    int height = video.getHeight();
                    Context context3 = c873400Y7z.itemView.getContext();
                    ViewGroup.LayoutParams layoutParams2 = c873400Y7z.itemView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int[] iArr = new int[2];
                    int screenWidth2 = UIUtils.getScreenWidth(context3);
                    int screenHeight = UIUtils.getScreenHeight(context3);
                    if (C860380XiL.LIZ()) {
                        screenHeight = C860380XiL.LIZIZ();
                        screenWidth2 = C860380XiL.LIZJ();
                    }
                    float fDip2Px2 = UIUtils.dip2Px(context3, 16.0f);
                    float f3 = height / width;
                    if (width > height) {
                        int i5 = (int) (screenWidth2 - (fDip2Px2 * 2));
                        iArr[0] = i5;
                        c = 1;
                        iArr[1] = (int) (i5 * f3);
                        f = 0.72f;
                    } else {
                        c = 1;
                        f = 0.72f;
                        int i6 = (int) (screenWidth2 * 0.72f);
                        iArr[0] = i6;
                        iArr[1] = (int) (i6 * f3);
                    }
                    float f4 = screenHeight * f;
                    if (iArr[c] > f4) {
                        int i7 = (int) f4;
                        iArr[c] = i7;
                        int i8 = (int) (i7 / f3);
                        i2 = 0;
                        iArr[0] = i8;
                    } else {
                        i2 = 0;
                    }
                    int i9 = iArr[i2];
                    int i10 = iArr[c];
                    marginLayoutParams2.width = i9;
                    marginLayoutParams2.height = i10;
                    marginLayoutParams2.rightMargin = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c873400Y7z.itemView, marginLayoutParams2);
                    c873400Y7z.o.getLayoutParams().width = i9;
                    c873400Y7z.o.getLayoutParams().height = i10;
                }
                C872590Y4w c872590Y4w = (C872590Y4w) c873400Y7z.LJJJJL();
                if (c872590Y4w != null) {
                    c872590Y4w.c = aCListenerS7S0201000_13;
                }
                DmtTextView dmtTextView = c873400Y7z.p;
                AwemeStatistics statistics = item.getStatistics();
                dmtTextView.setText(C865630Xqo.LIZ(C0G0D.LJII(statistics != null ? Long.valueOf(statistics.getDiggCount()) : null)));
                Drawable drawable = c873400Y7z.itemView.getResources().getDrawable(R.drawable.__res_0x7f085656);
                drawable.setBounds(0, (int) UIUtils.dip2Px(context, 0.5f), (int) UIUtils.dip2Px(context, 15.0f), (int) UIUtils.dip2Px(context, 15.5f));
                c873400Y7z.p.setCompoundDrawables(drawable, null, null, null);
                c873400Y7z.h2(item, c873400Y7z.o, item.getVideo(), "SearchAladdinVideoItemViewHolder");
                if (c873400Y7z.l) {
                    String strLIZJ = C207520162h.LIZJ(item.getCreateTime() * 1000, context);
                    c873400Y7z.q.setVisibility(0);
                    c873400Y7z.q.setText(strLIZJ);
                } else {
                    c873400Y7z.q.setVisibility(8);
                }
                c873400Y7z.r.setText(item.getDesc());
                C1192970h2a.LIZ(c873400Y7z.itemView, new Runnable() { // from class: X.0Y81
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C873400Y7z c873400Y7z2 = c873400Y7z;
                        InterfaceC549410LZw interfaceC549410LZw = c873400Y7z2.f2539m;
                        if (interfaceC549410LZw != null) {
                            int i11 = i;
                            View itemView = c873400Y7z2.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            interfaceC549410LZw.LIZ(i11, itemView, item, new ArrayList());
                        }
                    }
                });
                SearchExtraStruct searchExtraStruct = item.getSearchExtraStruct();
                if (TextUtils.isEmpty(searchExtraStruct != null ? searchExtraStruct.getSearchTag() : null)) {
                    c873400Y7z.s.setVisibility(8);
                    return;
                }
                c873400Y7z.s.setVisibility(0);
                DmtTextView dmtTextView2 = c873400Y7z.f2540t;
                SearchExtraStruct searchExtraStruct2 = item.getSearchExtraStruct();
                dmtTextView2.setText(searchExtraStruct2 != null ? searchExtraStruct2.getSearchTag() : null);
                return;
            }
            return;
        }
        if (itemViewType == 2 && (viewHolder instanceof C0Y87)) {
            final C0Y87 c0y87 = (C0Y87) viewHolder;
            String docId2 = this.k;
            ItemMobParam itemMobParam2 = this.j;
            boolean z4 = this.c.size() == 1;
            boolean z5 = i == getItemCount() + (-1);
            c0y87.getClass();
            Intrinsics.checkNotNullParameter(docId2, "docId");
            Intrinsics.checkNotNullParameter(item, "item");
            c0y87.itemView.getContext();
            c0y87.n = item;
            C0Y82 c0y82LLJL2 = c0y87.LLJL();
            if (c0y82LLJL2 != null) {
                c0y82LLJL2.l = i;
            }
            if (SearchItemParamsWeakMapRemoveOpt.LIZ() && (searchVideoDataProviderT03 = c0y87.T0()) != null) {
                searchVideoDataProviderT03.x = itemMobParam2;
            }
            View view = c0y87.x.a;
            if (view != null) {
                if (itemMobParam2 == null) {
                    return;
                } else {
                    C1184410gom.LIZIZ(view, itemMobParam2);
                }
            }
            SearchLiveCoreOld searchLiveCoreOld = c0y87.x;
            searchLiveCoreOld.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bind data ");
            com.ss.android.ugc.aweme.profile.model.User author = item.getAuthor();
            if (author == null || (userDisplayName = author.getUserDisplayName()) == null) {
                userDisplayName = "null";
            }
            sb.append(userDisplayName);
            StringBuilderCache.release(sb);
            searchLiveCoreOld.l = true;
            searchLiveCoreOld.f9428m = false;
            searchLiveCoreOld.i = item;
            searchLiveCoreOld.j = docId2;
            View view2 = searchLiveCoreOld.a;
            if (view2 != null) {
                view2.setTag(item);
            }
            Room roomLIZ3 = AwemeUtilsKt.LIZ(item);
            searchLiveCoreOld.D = roomLIZ3;
            if (roomLIZ3 != null && (interfaceC909240Zex = searchLiveCoreOld.f9429t) != null) {
                interfaceC909240Zex.LJJIJIIJI(roomLIZ3, searchLiveCoreOld.y);
            }
            FrameLayout frameLayout3 = searchLiveCoreOld.y;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(0);
            }
            View view3 = searchLiveCoreOld.a;
            Intrinsics.checkNotNull(view3);
            ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(view3);
            Aweme aweme5 = searchLiveCoreOld.i;
            if (!C860360XiJ.LIZ || aweme5 == null) {
                LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
                livesdkLiveShowMobEvent.LJLJLJ(itemMobParamLIZ.LJII);
                livesdkLiveShowMobEvent.LJJJLZIJ(itemMobParamLIZ.LJIIIIZZ);
                Aweme aweme6 = searchLiveCoreOld.i;
                livesdkLiveShowMobEvent.LJJJJIZL(SearchLiveCoreOld.LIZ(aweme6 != null ? AwemeUtilsKt.LIZ(aweme6) : null));
                Aweme aweme7 = searchLiveCoreOld.i;
                livesdkLiveShowMobEvent.LJLJLLL(String.valueOf((aweme7 == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme7)) == null) ? null : Long.valueOf(roomLIZ.getId())));
                livesdkLiveShowMobEvent.LJLJL();
                livesdkLiveShowMobEvent.LJJJJI("click");
                livesdkLiveShowMobEvent.LJJLL(itemMobParamLIZ.LJIIL);
                livesdkLiveShowMobEvent.LJLIIIL(itemMobParamLIZ.LIZLLL);
                Aweme aweme8 = searchLiveCoreOld.i;
                livesdkLiveShowMobEvent.LJJJI(aweme8 != null ? aweme8.getRequestId() : null);
                Aweme aweme9 = searchLiveCoreOld.i;
                livesdkLiveShowMobEvent.LJJLIIIJJIZ(SearchLiveCoreOld.LIZIZ(aweme9 != null ? AwemeUtilsKt.LIZ(aweme9) : null));
                livesdkLiveShowMobEvent.LJJZ(itemMobParamLIZ.LJFF);
                Aweme aweme10 = searchLiveCoreOld.i;
                livesdkLiveShowMobEvent.LJLL(aweme10 != null ? AwemeUtilsKt.LIZ(aweme10) : null);
                JSONObject jSONObject = new JSONObject();
                if (!itemMobParamLIZ.LJJIIJZLJL.isEmpty()) {
                    Map<String, String> map = itemMobParamLIZ.LJJIIJZLJL;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey(), "search_id") || Intrinsics.areEqual(entry.getKey(), "search_result_id")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        jSONObject.put((String) entry2.getKey(), entry2.getValue());
                    }
                } else {
                    jSONObject.put("search_id", itemMobParamLIZ.LJIIL);
                    jSONObject.put("search_result_id", itemMobParamLIZ.LJIL.invoke(searchLiveCoreOld.i));
                    jSONObject.put("list_item_id", itemMobParamLIZ.LJJIFFI.invoke(searchLiveCoreOld.i));
                }
                livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                livesdkLiveShowMobEvent.appendExtraParams(itemMobParamLIZ.LJJIIJZLJL);
                livesdkLiveShowMobEvent.post();
            } else {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme5);
                liveLogParamLJFF.LIZ = itemMobParamLIZ.LJII;
                liveLogParamLJFF.LIZIZ = itemMobParamLIZ.LJIIIIZZ;
                Aweme aweme11 = searchLiveCoreOld.i;
                liveLogParamLJFF.LIZJ("anchor_id", SearchLiveCoreOld.LIZ(aweme11 != null ? AwemeUtilsKt.LIZ(aweme11) : null));
                Aweme aweme12 = searchLiveCoreOld.i;
                liveLogParamLJFF.LIZJ("room_id", String.valueOf((aweme12 == null || (roomLIZ2 = AwemeUtilsKt.LIZ(aweme12)) == null) ? null : Long.valueOf(roomLIZ2.getId())));
                liveLogParamLJFF.LIZJ("account_type", "click");
                liveLogParamLJFF.LJ = "click";
                liveLogParamLJFF.LIZJ("search_id", itemMobParamLIZ.LJIIL);
                liveLogParamLJFF.LIZJ("search_type", itemMobParamLIZ.LIZLLL);
                Aweme aweme13 = searchLiveCoreOld.i;
                liveLogParamLJFF.LIZJ("request_id", aweme13 != null ? aweme13.getRequestId() : null);
                Aweme aweme14 = searchLiveCoreOld.i;
                liveLogParamLJFF.LIZJ("live_id", SearchLiveCoreOld.LIZIZ(aweme14 != null ? AwemeUtilsKt.LIZ(aweme14) : null));
                liveLogParamLJFF.LIZJ("search_keyword", itemMobParamLIZ.LJFF);
                JSONObject jSONObject2 = new JSONObject();
                if (!itemMobParamLIZ.LJJIIJZLJL.isEmpty()) {
                    Map<String, String> map2 = itemMobParamLIZ.LJJIIJZLJL;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, String> entry3 : map2.entrySet()) {
                        if (Intrinsics.areEqual(entry3.getKey(), "search_id") || Intrinsics.areEqual(entry3.getKey(), "search_result_id")) {
                            linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        jSONObject2.put((String) entry4.getKey(), entry4.getValue());
                    }
                } else {
                    jSONObject2.put("search_id", itemMobParamLIZ.LJIIL);
                    jSONObject2.put("search_result_id", itemMobParamLIZ.LJIL.invoke(searchLiveCoreOld.i));
                    jSONObject2.put("list_item_id", itemMobParamLIZ.LJJIFFI.invoke(searchLiveCoreOld.i));
                }
                liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                liveLogParamLJFF.LIZLLL(itemMobParamLIZ.LJJIIJZLJL);
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
            }
            C0YD0 c0yd0LIZIZ2 = C876030YIc.LIZ.LIZIZ(c0y87.x.v);
            C875950YHu c875950YHu4 = new C875950YHu();
            c875950YHu4.LJIIIIZZ("live");
            c875950YHu4.LJI("horizontal-list");
            c875950YHu4.LJFF("sub_card");
            c875950YHu4.LJ();
            c875950YHu4.LJII((c0yd0LIZIZ2 == null || (c875950YHu2 = c0yd0LIZIZ2.LJIIJJI) == null) ? 0 : c875950YHu2.LJ);
            if (!c875950YHu4.LJIILLIIL) {
                c875950YHu4.LJIIIIZZ = i;
            }
            c875950YHu4.LJIIJ(c0yd0LIZIZ2 != null ? c0yd0LIZIZ2.LJIIL : -1);
            c875950YHu4.LJIIIZ();
            c875950YHu4.LIZIZ();
            c0y87.x.w = c875950YHu4;
            C0Y86 c0y86 = (C0Y86) c0y87.LJJJJL();
            if (c0y86 != null) {
                c0y86.b = aCListenerS7S0201000_13;
            }
            if (!z4 || (searchVideoDataProviderT02 = c0y87.T0()) == null || (aweme3 = searchVideoDataProviderT02.d) == null || aweme3.getVideo() == null) {
                View itemView = c0y87.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                Context context4 = c0y87.itemView.getContext();
                ViewGroup.LayoutParams layoutParams3 = itemView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                int iDip2Px3 = (int) UIUtils.dip2Px(context4, z5 ? 16.0f : 8.0f);
                float screenWidth3 = UIUtils.getScreenWidth(context4);
                if (screenWidth3 < UIUtils.dip2Px(context4, 375.0f)) {
                    marginLayoutParams3.width = (int) UIUtils.dip2Px(context4, 200.0f);
                    marginLayoutParams3.height = (int) UIUtils.dip2Px(context4, 320.0f);
                } else {
                    float f5 = screenWidth3 * 0.53333336f;
                    marginLayoutParams3.width = (int) f5;
                    marginLayoutParams3.height = (int) (f5 * 1.6f);
                }
                marginLayoutParams3.rightMargin = iDip2Px3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams3);
            } else {
                SearchVideoDataProvider searchVideoDataProviderT011 = c0y87.T0();
                Video video2 = (searchVideoDataProviderT011 == null || (aweme4 = searchVideoDataProviderT011.d) == null) ? null : aweme4.getVideo();
                Intrinsics.checkNotNull(video2);
                View itemView2 = c0y87.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                int width2 = video2.getWidth();
                int height2 = video2.getHeight();
                Context context5 = c0y87.itemView.getContext();
                ViewGroup.LayoutParams layoutParams4 = itemView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                int[] iArr2 = new int[2];
                int screenWidth4 = UIUtils.getScreenWidth(context5);
                int screenHeight2 = UIUtils.getScreenHeight(context5);
                if (C860380XiL.LIZ()) {
                    screenHeight2 = C860380XiL.LIZIZ();
                    screenWidth4 = C860380XiL.LIZJ();
                }
                float fDip2Px3 = UIUtils.dip2Px(context5, 16.0f);
                float f6 = height2 / width2;
                if (width2 > height2) {
                    int i11 = (int) (screenWidth4 - (fDip2Px3 * 2));
                    iArr2[0] = i11;
                    c2 = 1;
                    iArr2[1] = (int) (i11 * f6);
                    f2 = 0.72f;
                } else {
                    c2 = 1;
                    f2 = 0.72f;
                    int i12 = (int) (screenWidth4 * 0.72f);
                    iArr2[0] = i12;
                    iArr2[1] = (int) (i12 * f6);
                }
                float f7 = screenHeight2 * f2;
                if (iArr2[c2] > f7) {
                    int i13 = (int) f7;
                    iArr2[c2] = i13;
                    i3 = 0;
                    iArr2[0] = (int) (i13 / f6);
                } else {
                    i3 = 0;
                }
                marginLayoutParams4.width = iArr2[i3];
                marginLayoutParams4.height = iArr2[c2];
                marginLayoutParams4.rightMargin = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, marginLayoutParams4);
            }
            if (c0y87.u == null && (frameLayout2 = c0y87.s) != null) {
                c0y87.u = C860070Xhq.LIZ(frameLayout2);
            }
            UIUtils.dip2Px(c0y87.itemView.getContext(), 200.0f);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = UIUtils.dip2Px(c0y87.itemView.getContext(), 320.0f);
            float screenWidth5 = UIUtils.getScreenWidth(c0y87.itemView.getContext());
            if (screenWidth5 < UIUtils.dip2Px(c0y87.itemView.getContext(), 375.0f)) {
                fDip2Px = UIUtils.dip2Px(c0y87.itemView.getContext(), 200.0f);
                floatRef.element = UIUtils.dip2Px(c0y87.itemView.getContext(), 320.0f);
            } else {
                fDip2Px = screenWidth5 * 0.53333336f;
                floatRef.element = fDip2Px * 1.6f;
            }
            SearchExtraStruct searchExtraStruct3 = item.getSearchExtraStruct();
            if ((searchExtraStruct3 != null ? searchExtraStruct3.getDynamicBody() : null) != null) {
                SearchExtraStruct searchExtraStruct4 = item.getSearchExtraStruct();
                if (searchExtraStruct4 != null && (dynamicBody = searchExtraStruct4.getDynamicBody()) != null) {
                    SearchExtraStruct searchExtraStruct5 = item.getSearchExtraStruct();
                    int height3 = (searchExtraStruct5 == null || (dynamicFooter2 = searchExtraStruct5.getDynamicFooter()) == null) ? 0 : dynamicFooter2.getHeight();
                    SearchLynxViewHolder searchLynxViewHolder = c0y87.u;
                    if (searchLynxViewHolder != null) {
                        String schema = dynamicBody.getSchema();
                        if (schema == null) {
                            schema = "";
                        }
                        String rawData = dynamicBody.getRawData();
                        if (rawData == null) {
                            rawData = "";
                        }
                        searchLynxViewHolder.LIZ(new C894790Ywk(schema, rawData, null, c0y87.getAdapterPosition(), item, (int) fDip2Px, ((int) floatRef.element) - ((int) UIUtils.dip2Px(c0y87.itemView.getContext(), height3)), System.currentTimeMillis(), null, null, 1664));
                    }
                    c0y87.r.LIZIZ.setVisibility(8);
                    c0y87.o.setVisibility(8);
                    c0y87.p.setVisibility(8);
                }
            } else {
                SearchLynxViewHolder searchLynxViewHolder2 = c0y87.u;
                if (searchLynxViewHolder2 != null) {
                    searchLynxViewHolder2.hide();
                }
                if (item.getAuthor() != null) {
                    userLiveUserToDouyinUser = item.getAuthor();
                } else {
                    Room roomLIZ4 = AwemeUtilsKt.LIZ(item);
                    if (roomLIZ4 != null && (owner = roomLIZ4.getOwner()) != null) {
                        userLiveUserToDouyinUser = LiveUserAdapter.LIZ().liveUserToDouyinUser(owner);
                    }
                    c0y87.o.setVisibility(8);
                    c0y87.p.setVisibility(8);
                    c0y87.r.LIZ(item);
                }
                if (userLiveUserToDouyinUser != null) {
                    c0y87.o.setVisibility(0);
                    c0y87.p.setVisibility(0);
                    c0y87.p.setText(userLiveUserToDouyinUser.getNickname());
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(userLiveUserToDouyinUser.getAvatarThumb()));
                    int[] iArrLIZ = C10K4.LIZ(100);
                    Intrinsics.checkNotNull(iArrLIZ);
                    lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
                    lightenImageRequestBuilderLoad.callerId("AbsCellViewHolder");
                    lightenImageRequestBuilderLoad.into(c0y87.o);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    c0y87.o.setVisibility(8);
                    c0y87.p.setVisibility(8);
                }
                c0y87.r.LIZ(item);
            }
            if (c0y87.v == null && (frameLayout = c0y87.f2544t) != null) {
                c0y87.v = C860070Xhq.LIZ(frameLayout);
            }
            SearchExtraStruct searchExtraStruct6 = item.getSearchExtraStruct();
            if (searchExtraStruct6 == null || searchExtraStruct6.getDynamicFooter() == null) {
                SearchLynxViewHolder searchLynxViewHolder3 = c0y87.v;
                if (searchLynxViewHolder3 != null) {
                    searchLynxViewHolder3.hide();
                }
            } else {
                SearchExtraStruct searchExtraStruct7 = item.getSearchExtraStruct();
                if (searchExtraStruct7 != null && (dynamicFooter = searchExtraStruct7.getDynamicFooter()) != null) {
                    int height4 = dynamicFooter.getHeight();
                    SearchLynxViewHolder searchLynxViewHolder4 = c0y87.v;
                    if (searchLynxViewHolder4 != null) {
                        String schema2 = dynamicFooter.getSchema();
                        if (schema2 == null) {
                            schema2 = "";
                        }
                        String rawData2 = dynamicFooter.getRawData();
                        searchLynxViewHolder4.LIZ(new C894790Ywk(schema2, rawData2 != null ? rawData2 : "", null, c0y87.getAdapterPosition(), item, (int) fDip2Px, ((int) floatRef.element) - ((int) UIUtils.dip2Px(c0y87.itemView.getContext(), height4)), System.currentTimeMillis(), null, null, 1664));
                    }
                    SearchLynxViewHolder searchLynxViewHolder5 = c0y87.v;
                    if (searchLynxViewHolder5 != null) {
                        searchLynxViewHolder5.b = new C0YT9() { // from class: X.0YIv
                            @Override // X.C0YT9
                            public final void LIZ() {
                            }

                            @Override // X.C0YT9
                            public final void onLoadSuccess() {
                            }

                            @Override // X.C0YT9
                            public final void LIZIZ(int i14) {
                                IKitViewService iKitViewService;
                                int iPx2dip = UIUtils.px2dip(c0y87.itemView.getContext(), i14);
                                LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
                                lynxInitDataWrapper.put("video_height", Integer.valueOf(UIUtils.px2dip(c0y87.itemView.getContext(), floatRef.element) - iPx2dip));
                                SearchLynxViewHolder searchLynxViewHolder6 = c0y87.u;
                                if (searchLynxViewHolder6 != null && (iKitViewService = searchLynxViewHolder6.j) != null) {
                                    iKitViewService.sendEvent("__updateTemplateData", lynxInitDataWrapper);
                                }
                            }
                        };
                    }
                }
            }
            C1192970h2a.LIZ(c0y87.itemView, new Runnable() { // from class: X.0Y85
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0Y87 c0y872 = c0y87;
                    InterfaceC549410LZw interfaceC549410LZw = c0y872.w;
                    if (interfaceC549410LZw != null) {
                        int i14 = i;
                        View itemView3 = c0y872.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                        interfaceC549410LZw.LIZ(i14, itemView3, item, new ArrayList());
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.c.size() == 1) {
            return 1;
        }
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.c.get(i).isLive()) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            int i2 = C0Y87.z;
            InterfaceC872300Y3t provider = this.h;
            a0 scrollStateManager = this.i;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
            C0Y87 c0y87 = new C0Y87(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d324a, parent), provider, scrollStateManager, this, parent);
            c0y87.w = this.f;
            c0y87.x.v = this.l;
            return c0y87;
        }
        int i3 = C873400Y7z.v;
        InterfaceC872300Y3t provider2 = this.h;
        a0 scrollStateManager2 = this.i;
        Intrinsics.checkNotNullParameter(provider2, "provider");
        Intrinsics.checkNotNullParameter(scrollStateManager2, "scrollStateManager");
        C873400Y7z c873400Y7z = new C873400Y7z(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3249, parent), provider2, scrollStateManager2, this, parent);
        c873400Y7z.l = this.e;
        c873400Y7z.f2539m = this.f;
        SearchVideoDataProvider searchVideoDataProviderT0 = c873400Y7z.T0();
        if (searchVideoDataProviderT0 == null) {
            return c873400Y7z;
        }
        searchVideoDataProviderT0.LJIIJ(this.l);
        return c873400Y7z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y83(Context context, InterfaceC549410LZw awemeClickListener, InterfaceC549410LZw listener, InterfaceC872300Y3t mContainerStatusProvider, a0 mScrollStateManager, RecyclerView mRecyclerView) {
        super(mRecyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeClickListener, "awemeClickListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(mScrollStateManager, "mScrollStateManager");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.d = context;
        this.e = true;
        this.f = awemeClickListener;
        this.g = listener;
        this.h = mContainerStatusProvider;
        this.i = mScrollStateManager;
        this.k = "";
        this.l = -1;
    }
}
