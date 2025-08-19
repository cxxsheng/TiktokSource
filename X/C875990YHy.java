package X;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875990YHy extends C0YI4 {
    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJFF() {
        this.c = false;
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.C0YI4
    public final C0YI3 LJIJJ(C898510Z6o data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new C0YI3() { // from class: X.0YHz
            @Override // X.C0LMX
            public final List<Aweme> getAwemeList() {
                return LJIILL(this.e.LJIILLIIL().LJIIIZ);
            }

            @Override // X.AbstractC901320ZHj
            public final boolean LJIIJJI() {
                List<Aweme> listLJIILL = LJIILL(this.e.LJIILLIIL().LJIIIZ);
                if (listLJIILL != null && !listLJIILL.isEmpty()) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC901320ZHj
            public final boolean LJIILIIL() {
                List<Aweme> listLJIILL = LJIILL(this.e.LJIILLIIL().LJIIJ);
                if (listLJIILL != null && !listLJIILL.isEmpty()) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1023460cdB
            public final List<Aweme> getItems() {
                List<Aweme> listLJIILL = LJIILL(this.e.LJIILLIIL().LJIIIZ);
                if (listLJIILL == null) {
                    return new ArrayList();
                }
                return listLJIILL;
            }

            public final List<Aweme> LJIILL(Object obj) {
                C1194880h5f c1194880h5f;
                C875990YHy c875990YHy = this.e;
                if (obj instanceof C1194880h5f) {
                    c1194880h5f = (C1194880h5f) obj;
                } else {
                    c1194880h5f = null;
                }
                c875990YHy.getClass();
                return C875990YHy.LJIJJLI(c1194880h5f);
            }
        };
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            Object obj = event.LIZIZ;
            C1194880h5f c1194880h5f = null;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
            if (awemeById == null) {
                return;
            }
            Object obj2 = LJIILLIIL().LJIIIZ;
            if (obj2 instanceof C1194880h5f) {
                c1194880h5f = (C1194880h5f) obj2;
            }
            List listLJIJJLI = LJIJJLI(c1194880h5f);
            if (listLJIJJLI != null) {
                Iterator it = ((ArrayList) listLJIJJLI).iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (Intrinsics.areEqual(aweme.getAid(), str)) {
                        aweme.setUserDigg(awemeById.getUserDigg());
                        aweme.setStatistics(awemeById.getStatistics());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006f A[PHI: r1
      0x006f: PHI (r1v22 com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) = 
      (r1v19 com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed)
      (r1v24 com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed)
     binds: [B:32:0x006d, B:23:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d0 A[PHI: r1
      0x00d0: PHI (r1v11 X.0XxR) = (r1v8 X.0XxR), (r1v13 X.0XxR) binds: [B:63:0x00ce, B:54:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x001e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x001e A[SYNTHETIC] */
    @Override // X.C0YI4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.cachalot.core.model.FeedStructModel LJIJI(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0ZHk r0 = r5.LJIILLIIL()
            java.lang.Object r1 = r0.LJIIIZ
            boolean r0 = r1 instanceof X.C1194880h5f
            r4 = 0
            if (r0 == 0) goto Leb
            com.ss.ugc.android.cachalot.core.model.FeedModel r1 = (com.ss.ugc.android.cachalot.core.model.FeedModel) r1
            if (r1 == 0) goto Leb
            java.util.List r0 = r1.getFlatList()
            if (r0 == 0) goto Leb
            java.util.Iterator r3 = r0.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Leb
            java.lang.Object r2 = r3.next()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r2
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            r1 = 1
            if (r0 == 0) goto L8a
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L8a
            int r0 = r0.intValue()
            if (r0 != r1) goto L8a
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            if (r0 == 0) goto L88
            java.lang.Object r1 = r0.getData()
        L47:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r1 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r1
            if (r1 != 0) goto L6f
        L4f:
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r0.getData()
        L59:
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
            if (r1 == 0) goto L84
            int r0 = r1.length()
            if (r0 <= 0) goto L84
            java.lang.Class<com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed> r0 = com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r1 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r1
            if (r1 == 0) goto L84
        L6f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto L84
            java.lang.String r1 = r0.getAid()
        L79:
            java.lang.String r0 = r6.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            return r2
        L84:
            r1 = r4
            goto L79
        L86:
            r0 = r4
            goto L59
        L88:
            r1 = r4
            goto L47
        L8a:
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            if (r0 == 0) goto L1e
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L1e
            int r1 = r0.intValue()
            r0 = 11
            if (r1 != r0) goto L1e
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            if (r0 == 0) goto Le9
            java.lang.Object r1 = r0.getData()
        La8:
            boolean r0 = r1 instanceof X.C0Y0H
            if (r0 == 0) goto Lb0
            X.0XxR r1 = (X.C869740XxR) r1
            if (r1 != 0) goto Ld0
        Lb0:
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r2.getBusinessDataItem()
            if (r0 == 0) goto Le7
            java.lang.Object r0 = r0.getData()
        Lba:
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
            if (r1 == 0) goto Le5
            int r0 = r1.length()
            if (r0 <= 0) goto Le5
            java.lang.Class<X.0Y0H> r0 = X.C0Y0H.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)
            X.0XxR r1 = (X.C869740XxR) r1
            if (r1 == 0) goto Le5
        Ld0:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ()
            if (r0 == 0) goto Le5
            java.lang.String r1 = r0.getAid()
        Lda:
            java.lang.String r0 = r6.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            return r2
        Le5:
            r1 = r4
            goto Lda
        Le7:
            r0 = r4
            goto Lba
        Le9:
            r1 = r4
            goto La8
        Leb:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C875990YHy.LJIJI(com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.ugc.android.cachalot.core.model.FeedStructModel");
    }

    public static List LJIJJLI(C1194880h5f c1194880h5f) {
        Integer type;
        Object data;
        SearchDynamicPatch searchDynamicPatch;
        Integer type2;
        Object data2;
        Object data3;
        C869740XxR c869740XxR;
        C869740XxR c869740XxR2;
        Aweme awemeLIZ;
        Integer type3;
        Object data4;
        Object data5;
        BaseFlowFeed baseFlowFeed;
        BaseFlowFeed baseFlowFeed2;
        Aweme aweme;
        if (c1194880h5f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FeedStructModel feedStructModel : c1194880h5f.getFlatList()) {
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null && (type3 = businessDataItem.getType()) != null && type3.intValue() == 1) {
                BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data4 = businessDataItem2.getData();
                } else {
                    data4 = null;
                }
                if ((data4 instanceof SearchMixFeed) && (baseFlowFeed2 = (BaseFlowFeed) data4) != null && (aweme = baseFlowFeed2.getAweme()) != null) {
                    arrayList.add(aweme);
                } else {
                    BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem3 != null) {
                        data5 = businessDataItem3.getData();
                    } else {
                        data5 = null;
                    }
                    String json = GsonUtil.toJson(data5);
                    if (json != null && json.length() > 0 && (baseFlowFeed = (BaseFlowFeed) GsonUtil.fromJson(json, SearchMixFeed.class)) != null) {
                        Aweme aweme2 = baseFlowFeed.getAweme();
                        if (aweme2 != null) {
                            arrayList.add(aweme2);
                        }
                        BusinessDataItem businessDataItem4 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem4 != null) {
                            businessDataItem4.setData(baseFlowFeed);
                        }
                    }
                }
            } else {
                BusinessDataItem businessDataItem5 = feedStructModel.getBusinessDataItem();
                if (businessDataItem5 != null && (type2 = businessDataItem5.getType()) != null && type2.intValue() == 11) {
                    BusinessDataItem businessDataItem6 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem6 != null) {
                        data2 = businessDataItem6.getData();
                    } else {
                        data2 = null;
                    }
                    if ((data2 instanceof C0Y0H) && (c869740XxR2 = (C869740XxR) data2) != null && (awemeLIZ = c869740XxR2.LIZ()) != null) {
                        arrayList.add(awemeLIZ);
                    } else {
                        BusinessDataItem businessDataItem7 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem7 != null) {
                            data3 = businessDataItem7.getData();
                        } else {
                            data3 = null;
                        }
                        String json2 = GsonUtil.toJson(data3);
                        if (json2 != null && json2.length() > 0 && (c869740XxR = (C869740XxR) GsonUtil.fromJson(json2, C0Y0H.class)) != null) {
                            Aweme awemeLIZ2 = c869740XxR.LIZ();
                            if (awemeLIZ2 != null) {
                                arrayList.add(awemeLIZ2);
                            }
                            BusinessDataItem businessDataItem8 = feedStructModel.getBusinessDataItem();
                            if (businessDataItem8 != null) {
                                businessDataItem8.setData(c869740XxR);
                            }
                        }
                    }
                } else {
                    BusinessDataItem businessDataItem9 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem9 != null && (type = businessDataItem9.getType()) != null && type.intValue() == 999) {
                        BusinessDataItem businessDataItem10 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem10 != null) {
                            data = businessDataItem10.getData();
                        } else {
                            data = null;
                        }
                        if ((data instanceof SearchDynamicPatch) && (searchDynamicPatch = (SearchDynamicPatch) data) != null && searchDynamicPatch.getAwemeList() != null && !searchDynamicPatch.getAwemeList().isEmpty()) {
                            Aweme aweme3 = searchDynamicPatch.getAwemeList().get(0);
                            searchDynamicPatch.setAwemeIndex(arrayList.size());
                            Intrinsics.checkNotNull(aweme3);
                            arrayList.add(aweme3);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // X.C0YI4, X.InterfaceC884600YgJ
    public final void LJIILIIL(RecyclerView.ViewHolder holder, Object obj) throws JSONException {
        String str;
        String aid;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str2;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILIIL(holder, obj);
        if (obj instanceof C0Y0H) {
            Aweme awemeLIZ = ((C869740XxR) obj).LIZ();
            C0YXW c0yxwLIZ = SearchRouter.LIZ(SearchRouter.LIZ, LJIILLIIL().LIZ, "//aweme/detail");
            Bundle bundle = new Bundle();
            bundle.putString("refer", "search_image");
            bundle.putString("video_from", "from_search_module_detail");
            bundle.putInt("page_type", 9);
            C1178580gfN c1178580gfN = C1178580gfN.LIZ;
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
            String str3 = "";
            if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ2.LIZ) == null) {
                str = "";
            }
            bundle.putString("search_id", str);
            JSONObject jSONObject = new JSONObject();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
            if (iSearchCommonMobParamProviderLIZ2 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ2.LIZ()) != null && (str2 = searchCommonMobParamLIZ.LIZ) != null) {
                str3 = str2;
            }
            jSONObject.put("search_id", str3);
            jSONObject.put("pipeline_version", ProfileManager.VERSION);
            bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_result_id", "aweme_id");
            bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            if (awemeLIZ != null) {
                aid = awemeLIZ.getAid();
            } else {
                aid = null;
            }
            bundle.putString("id", aid);
            View view = holder.itemView;
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "let(...)");
            c0yxwLIZ.LIZIZ(bundle);
            c0yxwLIZ.LIZLLL.withBundleAnimation(c1eaqLIZ.toBundle());
            c0yxwLIZ.LIZ();
        }
    }
}
