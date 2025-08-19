package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLoadingType;
import com.ss.android.ugc.aweme.longervideo.filter.LandscapeFilterReason;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheHelper;
import com.ss.android.ugc.aweme.longervideo.landscape.home.datasource.LandscapeDataCenter$beforeListUpdate$1;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.optimize.LandscapeFilterVRExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;

/* renamed from: X.09Bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2372909Bk extends C09JI<LandscapeFeedItem> {
    public LandscapeFeedItem LJIIIZ;
    public LandscapeActivityVM LJIIJ;
    public final LinkedHashSet<String> LJIIIIZZ = new LinkedHashSet<>();
    public final C09IQ LJIIJJI = new DiffUtil.ItemCallback<QModel>() { // from class: X.09IQ
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(QModel qModel, QModel qModel2) {
            String aid;
            LandscapeFeedItem landscapeFeedItem;
            Aweme aweme;
            LandscapeFeedItem landscapeFeedItem2;
            Aweme aweme2;
            QModel oldItem = qModel;
            QModel newItem = qModel2;
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            String aid2 = null;
            if ((oldItem instanceof LandscapeFeedItem) && (landscapeFeedItem2 = (LandscapeFeedItem) oldItem) != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if ((newItem instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) newItem) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
            return Intrinsics.areEqual(aid, aid2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(QModel qModel, QModel qModel2) {
            String aid;
            LandscapeFeedItem landscapeFeedItem;
            Aweme aweme;
            LandscapeFeedItem landscapeFeedItem2;
            Aweme aweme2;
            QModel oldItem = qModel;
            QModel newItem = qModel2;
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            String aid2 = null;
            if ((oldItem instanceof LandscapeFeedItem) && (landscapeFeedItem2 = (LandscapeFeedItem) oldItem) != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if ((newItem instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) newItem) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
            return Intrinsics.areEqual(aid, aid2);
        }
    };

    @Override // X.C09JI
    public final void LJIIZILJ(QListDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        LandscapeActivityVM landscapeActivityVM = this.LJIIJ;
        if (landscapeActivityVM != null) {
            landscapeActivityVM.Gl1(dataSource.hasMore());
        }
    }

    @Override // X.C09JI
    public final void LJIJJ(QLoadingType type) {
        InterfaceC2373109Bm interfaceC2373109Bm;
        Intrinsics.checkNotNullParameter(type, "type");
        LandscapeActivityVM landscapeActivityVM = this.LJIIJ;
        if (landscapeActivityVM != null && (interfaceC2373109Bm = landscapeActivityVM.k) != null) {
            interfaceC2373109Bm.LIZLLL(type);
        }
    }

    @Override // X.C09JI
    public final void LJIJJLI(List<LandscapeFeedItem> list) {
        MutableLiveData<List<LandscapeFeedItem>> mutableLiveData;
        Intrinsics.checkNotNullParameter(list, "list");
        LandscapeActivityVM landscapeActivityVM = this.LJIIJ;
        if (landscapeActivityVM != null && (mutableLiveData = landscapeActivityVM.r) != null) {
            mutableLiveData.setValue(list);
        }
    }

    public final LandscapeFeedItem LJJIII(String aId) {
        String aid;
        String sourceId;
        Aweme aweme;
        String aid2;
        Intrinsics.checkNotNullParameter(aId, "aId");
        if (!this.LJII) {
            return null;
        }
        for (LandscapeFeedItem landscapeFeedItem : getList()) {
            Aweme aweme2 = landscapeFeedItem.getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, aId)) {
                return landscapeFeedItem;
            }
            if (Intrinsics.areEqual(landscapeFeedItem.getSourceId(), aId)) {
                return landscapeFeedItem;
            }
        }
        LandscapeFeedItem landscapeFeedItem2 = this.LJIIIZ;
        if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, aId)) {
            LandscapeFeedItem landscapeFeedItem3 = this.LJIIIZ;
            if (landscapeFeedItem3 != null) {
                sourceId = landscapeFeedItem3.getSourceId();
            } else {
                sourceId = null;
            }
            if (!Intrinsics.areEqual(sourceId, aId)) {
                return null;
            }
        }
        return this.LJIIIZ;
    }

    public final int LJJII(Runnable runnable, String aId) {
        String aid;
        Intrinsics.checkNotNullParameter(aId, "aId");
        LandscapeFeedItem landscapeFeedItemLJJIII = LJJIII(aId);
        if (landscapeFeedItemLJJIII != null) {
            int iLJIILLIIL = LJIILLIIL(landscapeFeedItemLJJIII);
            LinkedHashSet<String> linkedHashSet = this.LJIIIIZZ;
            Aweme aweme = landscapeFeedItemLJJIII.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            TypeIntrinsics.asMutableCollection(linkedHashSet).remove(aid);
            this.LJIIIZ = landscapeFeedItemLJJIII;
            List<LandscapeFeedItem> listLJIIL = LJIIL();
            listLJIIL.remove(landscapeFeedItemLJJIII);
            LJJIFFI(listLJIIL, QDataChangeType.REMOVE, runnable);
            return iLJIILLIIL;
        }
        return -1;
    }

    @Override // X.C09JI
    public final void LJIJI(QLoadingType type, List<LandscapeFeedItem> list, Object obj) {
        Integer numValueOf;
        Boolean boolValueOf;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Unit> mutableLiveData3;
        InterfaceC2373109Bm interfaceC2373109Bm;
        Intrinsics.checkNotNullParameter(type, "type");
        super.LJIJI(type, list, obj);
        LandscapeActivityVM landscapeActivityVM = this.LJIIJ;
        if (landscapeActivityVM != null && (interfaceC2373109Bm = landscapeActivityVM.k) != null) {
            QListDataSource qListDataSource = this.LIZJ;
            if (qListDataSource != null) {
                qListDataSource.hasMore();
            }
            QListDataSource qListDataSource2 = this.LIZJ;
            if (qListDataSource2 != null) {
                qListDataSource2.hasPre();
            }
            interfaceC2373109Bm.LIZ(type);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadComplete: ");
        sb.append(type);
        sb.append("  items: ");
        Boolean boolValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  key(");
        sb.append(obj);
        sb.append(") hasNext(");
        QListDataSource qListDataSource3 = this.LIZJ;
        if (qListDataSource3 != null) {
            boolValueOf = Boolean.valueOf(qListDataSource3.hasMore());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(") hasPre(");
        QListDataSource qListDataSource4 = this.LIZJ;
        if (qListDataSource4 != null) {
            boolValueOf2 = Boolean.valueOf(qListDataSource4.hasPre());
        }
        sb.append(boolValueOf2);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (list == null) {
            LandscapeActivityVM landscapeActivityVM2 = this.LJIIJ;
            if (landscapeActivityVM2 != null && (mutableLiveData3 = landscapeActivityVM2.R) != null) {
                mutableLiveData3.postValue(Unit.INSTANCE);
                return;
            }
            return;
        }
        if (list.isEmpty()) {
            LandscapeActivityVM landscapeActivityVM3 = this.LJIIJ;
            if (landscapeActivityVM3 == null || (mutableLiveData2 = landscapeActivityVM3.S) == null) {
                return;
            }
            mutableLiveData2.postValue(Boolean.FALSE);
            return;
        }
        int i = C09JL.LIZ[type.ordinal()];
        boolean zHasMore = false;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LandscapeActivityVM landscapeActivityVM4 = this.LJIIJ;
                    if (landscapeActivityVM4 != null) {
                        QListDataSource qListDataSource5 = this.LIZJ;
                        if (qListDataSource5 != null) {
                            zHasMore = qListDataSource5.hasMore();
                        }
                        landscapeActivityVM4.Gl1(zHasMore);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LandscapeActivityVM landscapeActivityVM5 = this.LJIIJ;
                if (landscapeActivityVM5 != null) {
                    landscapeActivityVM5.Il1();
                }
            }
        } else {
            LandscapeActivityVM landscapeActivityVM6 = this.LJIIJ;
            if (landscapeActivityVM6 != null) {
                landscapeActivityVM6.q.postValue(landscapeActivityVM6.jl1().getList());
            }
            LandscapeActivityVM landscapeActivityVM7 = this.LJIIJ;
            if (landscapeActivityVM7 != null) {
                QListDataSource qListDataSource6 = this.LIZJ;
                if (qListDataSource6 != null) {
                    zHasMore = qListDataSource6.hasMore();
                }
                landscapeActivityVM7.Gl1(zHasMore);
            }
        }
        LandscapeActivityVM landscapeActivityVM8 = this.LJIIJ;
        if (landscapeActivityVM8 == null || (mutableLiveData = landscapeActivityVM8.S) == null) {
            return;
        }
        mutableLiveData.postValue(Boolean.TRUE);
    }

    @Override // X.C09JI
    public final List LJIIJJI(QDataChangeType type, List newList, List oldList) {
        InterfaceC2373109Bm interfaceC2373109Bm;
        String str;
        LandscapeFilterReason landscapeFilterReason;
        String str2;
        String str3;
        String str4;
        LandscapeEnterParams landscapeEnterParams;
        String str5;
        LandscapeActivityVM landscapeActivityVM;
        LandscapeActivityVM landscapeActivityVM2;
        C2373009Bl c2373009Bl;
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Intrinsics.checkNotNullExpressionValue(iAwemeServiceLJIJI, "getService(...)");
        Iterator it = newList.iterator();
        int i = 0;
        while (it.hasNext()) {
            LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) it.next();
            Aweme aweme = landscapeFeedItem.getAweme();
            if (aweme == null) {
                LandscapeFilterReason landscapeFilterReason2 = LandscapeFilterReason.AWEME_NULL;
                LandscapeActivityVM landscapeActivityVM3 = this.LJIIJ;
                if (landscapeActivityVM3 != null) {
                    str = landscapeActivityVM3.g1;
                } else {
                    str = null;
                }
                LongerVideoProxyService.mobService().mobStructFilterReason(str, null, null, landscapeFilterReason2);
            } else {
                LandscapeActivityVM landscapeActivityVM4 = this.LJIIJ;
                String str6 = "";
                if (landscapeActivityVM4 != null && landscapeActivityVM4.C3 && landscapeActivityVM4.xl1() && Intrinsics.areEqual(aweme.getMixId(), landscapeActivityVM4.V2)) {
                    C2373009Bl c2373009Bl2 = landscapeActivityVM4.n;
                    c2373009Bl2.getClass();
                    Long lLIZ = C23691099y.LIZ(aweme);
                    if (lLIZ != null) {
                        long jLongValue = lLIZ.longValue();
                        if (!c2373009Bl2.LIZJ.containsKey(Long.valueOf(jLongValue))) {
                            Long lValueOf = Long.valueOf(jLongValue);
                            Map<Long, String> map = c2373009Bl2.LIZJ;
                            String aid = aweme.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            map.put(lValueOf, aid);
                            if (jLongValue <= c2373009Bl2.LIZ) {
                                c2373009Bl2.LIZ = jLongValue;
                            }
                            if (jLongValue >= c2373009Bl2.LIZIZ) {
                                c2373009Bl2.LIZIZ = jLongValue;
                            }
                        }
                    }
                }
                if (landscapeFeedItem.isFirst()) {
                    landscapeFilterReason = LandscapeFilterReason.PASSED;
                } else {
                    Aweme aweme2 = landscapeFeedItem.getAweme();
                    if (aweme2 == null) {
                        landscapeFilterReason = LandscapeFilterReason.AWEME_NULL;
                    } else if (C21629519e6.LJJJIL(aweme2)) {
                        landscapeFilterReason = LandscapeFilterReason.AWEME_TYPE_PHOTO;
                    } else if (C21629519e6.LJIILIIL(aweme2)) {
                        landscapeFilterReason = LandscapeFilterReason.AWEME_TYPE_AD;
                    } else if (aweme2.isLive()) {
                        landscapeFilterReason = LandscapeFilterReason.AWEME_TYPE_LIVE;
                    } else if (((Boolean) LandscapeFilterVRExperiment.LIZ.getValue()).booleanValue() && C21629519e6.LJJLIIIJLLLLLLLZ(aweme2)) {
                        landscapeFilterReason = LandscapeFilterReason.AWEME_TYPE_VR;
                    } else {
                        landscapeFilterReason = LandscapeFilterReason.PASSED;
                    }
                }
                if (landscapeFilterReason == LandscapeFilterReason.AWEME_TYPE_PHOTO && (landscapeActivityVM2 = this.LJIIJ) != null && (c2373009Bl = landscapeActivityVM2.n) != null) {
                    c2373009Bl.LIZ(C23691099y.LIZ(aweme), aweme.getMixId());
                }
                if (landscapeFilterReason != LandscapeFilterReason.PASSED) {
                    LandscapeActivityVM landscapeActivityVM5 = this.LJIIJ;
                    if (landscapeActivityVM5 != null) {
                        str2 = landscapeActivityVM5.g1;
                    } else {
                        str2 = null;
                    }
                    LongerVideoProxyService.mobService().mobStructFilterReason(str2, aweme.getRequestId(), aweme.getAid(), landscapeFilterReason);
                } else if (type != QDataChangeType.LOAD_MORE || !landscapeFeedItem.getFromCache() || !((Boolean) LandscapeCacheHelper.LJI.getValue()).booleanValue() || landscapeFeedItem.getStartPlay() || (landscapeActivityVM = this.LJIIJ) == null || landscapeActivityVM.y4 != 0) {
                    if (!CollectionsKt___CollectionsKt.contains(hashSet, aweme.getAid())) {
                        String aid2 = aweme.getAid();
                        Intrinsics.checkNotNull(aid2);
                        hashSet.add(aid2);
                        arrayList.add(landscapeFeedItem);
                        LandscapeActivityVM landscapeActivityVM6 = this.LJIIJ;
                        if (landscapeActivityVM6 == null || (str3 = landscapeActivityVM6.p1) == null) {
                            str3 = "";
                        }
                        landscapeFeedItem.setFromPage(str3);
                        LandscapeActivityVM landscapeActivityVM7 = this.LJIIJ;
                        if (landscapeActivityVM7 == null || (str4 = landscapeActivityVM7.u1) == null) {
                            str4 = "";
                        }
                        landscapeFeedItem.setAncestorPage(str4);
                        LandscapeActivityVM landscapeActivityVM8 = this.LJIIJ;
                        if (landscapeActivityVM8 != null && (str5 = landscapeActivityVM8.u2) != null) {
                            str6 = str5;
                        }
                        landscapeFeedItem.setPlayletSchemaTransferParams(str6);
                        LandscapeActivityVM landscapeActivityVM9 = this.LJIIJ;
                        if (landscapeActivityVM9 != null) {
                            landscapeEnterParams = landscapeActivityVM9.a;
                        } else {
                            landscapeEnterParams = null;
                        }
                        landscapeFeedItem.setEnterParams(landscapeEnterParams);
                        LandscapeActivityVM landscapeActivityVM10 = this.LJIIJ;
                        if (landscapeActivityVM10 != null && landscapeActivityVM10.xl1()) {
                            landscapeFeedItem.setFeedGroupId(landscapeActivityVM10.P3);
                            landscapeFeedItem.setFeedAuthorId(landscapeActivityVM10.V3);
                        }
                        LandscapeActivityVM landscapeActivityVM11 = this.LJIIJ;
                        if (landscapeActivityVM11 != null) {
                            CoroutineDispatcher coroutineContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                            LandscapeDataCenter$beforeListUpdate$1 landscapeDataCenter$beforeListUpdate$1 = new LandscapeDataCenter$beforeListUpdate$1(landscapeFeedItem, iAwemeServiceLJIJI, aweme, null);
                            CoroutineStart start = CoroutineStart.DEFAULT;
                            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
                            Intrinsics.checkNotNullParameter(start, "start");
                            C097Y.LIZ(ViewModelKt.getViewModelScope(landscapeActivityVM11), coroutineContext, start, landscapeDataCenter$beforeListUpdate$1);
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aweme.getAid());
                        sb.append('0');
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), aweme.getRequestId());
                        i++;
                    }
                }
            }
        }
        LandscapeActivityVM landscapeActivityVM12 = this.LJIIJ;
        if (landscapeActivityVM12 != null && (interfaceC2373109Bm = landscapeActivityVM12.k) != null) {
            interfaceC2373109Bm.LIZJ(type, arrayList, oldList);
            boolean z = arrayList instanceof List;
        }
        return arrayList;
    }
}
