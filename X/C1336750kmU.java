package X;

import Y.ACallableS415S0100000_28;
import android.os.Message;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedPageSize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicDetailAwemeModel;
import com.ss.android.ugc.aweme.music.model.MusicRelatedDetailInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0kmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336750kmU extends AbstractC1023460cdB<C1336790kmY, MusicRelatedDetailInfo> implements C0LMX {
    public final InterfaceC1336960kmp a;
    public int b;
    public long c;
    public String d;
    public int e;
    public final List<C1336790kmY> f;
    public List<MusicDetail> g;
    public String h;
    public long i;
    public int j;

    @Override // X.AbstractC1023460cdB
    public final List<C1336790kmY> getItems() {
        return this.f;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (this.j == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        if (!isHasMore() && CollectionUtils.isEmpty(this.f)) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        Aweme awemeLIZ;
        List<C1336790kmY> list = this.f;
        ArrayList arrayList = new ArrayList();
        for (C1336790kmY c1336790kmY : list) {
            c1336790kmY.getClass();
            MusicDetailAwemeModel musicDetailAwemeModelLIZ = C1336830kmc.LIZ(c1336790kmY);
            if (musicDetailAwemeModelLIZ != null && (awemeLIZ = musicDetailAwemeModelLIZ.LIZ()) != null) {
                arrayList.add(awemeLIZ);
            }
        }
        return arrayList;
    }

    public C1336750kmU(InterfaceC1336960kmp feedDataOwner) {
        Intrinsics.checkNotNullParameter(feedDataOwner, "feedDataOwner");
        this.a = feedDataOwner;
        this.c = -1L;
        this.f = new ArrayList();
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && (params[1] instanceof C1338870kpu)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.api.MusicAwemeReqParam");
        C1338870kpu c1338870kpu = (C1338870kpu) obj;
        c1338870kpu.LJII(0L);
        LJIIJJI(c1338870kpu);
    }

    public final void LJIIJJI(C1338870kpu c1338870kpu) {
        String str = c1338870kpu.LJFF;
        this.b = c1338870kpu.LJI();
        this.c = System.currentTimeMillis();
        this.d = str;
        Boolean boolValueOf = null;
        if (str != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.endsWith$default(str, " ", false, 2, null));
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            C1336760kmV.LJIILL(str);
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS415S0100000_28(c1338870kpu, 19), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long j;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.api.MusicAwemeReqParam");
        C1338870kpu c1338870kpu = (C1338870kpu) obj;
        if (isDataEmpty()) {
            j = 0;
        } else {
            j = this.i;
        }
        c1338870kpu.LJII(Long.valueOf(j));
        LJIIJJI(c1338870kpu);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int i;
        if (this.c > 0) {
            Intrinsics.checkNotNull(message);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("fetch_duration", Long.valueOf(jCurrentTimeMillis));
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair("music_id", this.d);
            Object obj = message.obj;
            if (obj instanceof Exception) {
                eventJsonBuilderNewBuilder2.addValuePair("error_code", (Integer) (-1));
                Object obj2 = message.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Exception");
                eventJsonBuilderNewBuilder2.addValuePair("error_msg", ((Throwable) obj2).getMessage());
            } else {
                if (obj instanceof BaseResponse) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
                    if (((BaseResponse) obj).status_code != 0) {
                        Object obj3 = message.obj;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
                        eventJsonBuilderNewBuilder2.addValuePair("error_code", Integer.valueOf(((BaseResponse) obj3).status_code));
                        Object obj4 = message.obj;
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
                        eventJsonBuilderNewBuilder2.addValuePair("error_msg", ((BaseResponse) obj4).status_msg);
                    }
                }
                i = 0;
                TerminalMonitor.monitorStatusAndDuration("request_music_detail_aweme_list_rate", i, eventJsonBuilderNewBuilder.build(), eventJsonBuilderNewBuilder2.build());
                this.c = -1L;
            }
            i = 1;
            TerminalMonitor.monitorStatusAndDuration("request_music_detail_aweme_list_rate", i, eventJsonBuilderNewBuilder.build(), eventJsonBuilderNewBuilder2.build());
            this.c = -1L;
        }
        super.handleMsg(message);
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        String aid;
        Aweme awemeLIZ;
        String aid2;
        String aid3;
        Aweme awemeLIZ2;
        String aid4;
        MusicRelatedDetailInfo musicRelatedDetailInfo = (MusicRelatedDetailInfo) obj;
        if (musicRelatedDetailInfo != null && musicRelatedDetailInfo.getItems() != null) {
            List<Aweme> items = musicRelatedDetailInfo.getItems();
            Intrinsics.checkNotNull(items);
            C1972707hK.LIZ.LJII(musicRelatedDetailInfo.getLogPb(), musicRelatedDetailInfo.getRequestId());
            if (CollectionUtils.isEmpty(items) && musicRelatedDetailInfo.getHasMore() != 1) {
                z = true;
            } else {
                z = false;
            }
            this.g = musicRelatedDetailInfo.getMusicList();
            this.h = musicRelatedDetailInfo.getBackupMusicIds();
            if (!z) {
                int size = items.size();
                for (int i = 0; i < size; i++) {
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(items.get(i));
                    if (awemeLLIIIZ != null) {
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append(this.b + ReportExperiment.REPORT_RANDOM_MAX);
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), musicRelatedDetailInfo.getRequestId());
                    }
                    items.set(i, awemeLLIIIZ);
                }
                int i2 = this.mListQueryType;
                if (i2 != 1) {
                    if (i2 == 4) {
                        this.e++;
                        int size2 = ((ArrayList) this.f).size();
                        List<InterfaceC1336850kme> listLIZ = this.a.LIZ();
                        List<Aweme> items2 = musicRelatedDetailInfo.getItems();
                        if (items2 != null) {
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : items2) {
                                Aweme aweme = (Aweme) obj2;
                                if (aweme != null) {
                                    aid4 = aweme.getAid();
                                } else {
                                    aid4 = null;
                                }
                                if (hashSet.add(aid4)) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Aweme aweme2 = (Aweme) it.next();
                                if (aweme2 != null) {
                                    Iterator<T> it2 = listLIZ.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        Object next = it2.next();
                                        String aid5 = aweme2.getAid();
                                        MusicDetailAwemeModel musicDetailAwemeModelLIZ = ((InterfaceC1336850kme) next).LIZ();
                                        if (musicDetailAwemeModelLIZ != null && (awemeLIZ2 = musicDetailAwemeModelLIZ.LIZ()) != null) {
                                            aid3 = awemeLIZ2.getAid();
                                        } else {
                                            aid3 = null;
                                        }
                                        if (Intrinsics.areEqual(aid5, aid3)) {
                                            if (next == null) {
                                                break;
                                            }
                                        }
                                    }
                                    ((ArrayList) this.f).add(new C1336790kmY(new MusicDetailAwemeModel(aweme2)));
                                }
                                arrayList2.add(Unit.INSTANCE);
                            }
                        }
                        this.i = musicRelatedDetailInfo.getCursor();
                        this.j = musicRelatedDetailInfo.getHasMore() & this.j;
                        LJIILIIL(musicRelatedDetailInfo.getHasMore(), ((ArrayList) this.f).size() - size2, ((ArrayList) this.f).size(), false);
                        return;
                    }
                    return;
                }
                if (musicRelatedDetailInfo.getItems() != null) {
                    this.e++;
                    List<InterfaceC1336850kme> listLIZ2 = this.a.LIZ();
                    List<Aweme> items3 = musicRelatedDetailInfo.getItems();
                    if (items3 != null) {
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : items3) {
                            Aweme aweme3 = (Aweme) obj3;
                            if (aweme3 != null) {
                                aid2 = aweme3.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (hashSet2.add(aid2)) {
                                arrayList3.add(obj3);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Aweme aweme4 = (Aweme) it3.next();
                            if (aweme4 != null) {
                                Iterator<T> it4 = listLIZ2.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    Object next2 = it4.next();
                                    String aid6 = aweme4.getAid();
                                    MusicDetailAwemeModel musicDetailAwemeModelLIZ2 = ((InterfaceC1336850kme) next2).LIZ();
                                    if (musicDetailAwemeModelLIZ2 != null && (awemeLIZ = musicDetailAwemeModelLIZ2.LIZ()) != null) {
                                        aid = awemeLIZ.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    if (Intrinsics.areEqual(aid6, aid)) {
                                        if (next2 == null) {
                                            break;
                                        }
                                    }
                                }
                                ((ArrayList) this.f).add(new C1336790kmY(new MusicDetailAwemeModel(aweme4)));
                            }
                            arrayList4.add(Unit.INSTANCE);
                        }
                    }
                    this.i = musicRelatedDetailInfo.getCursor();
                    this.j = musicRelatedDetailInfo.getHasMore();
                    int hasMore = musicRelatedDetailInfo.getHasMore();
                    List<Aweme> items4 = musicRelatedDetailInfo.getItems();
                    Intrinsics.checkNotNull(items4);
                    int size3 = items4.size();
                    List<Aweme> items5 = musicRelatedDetailInfo.getItems();
                    Intrinsics.checkNotNull(items5);
                    LJIILIIL(hasMore, size3, items5.size(), true);
                    return;
                }
                return;
            }
            this.i = musicRelatedDetailInfo.getCursor();
            this.j = musicRelatedDetailInfo.getHasMore();
        }
    }

    public final void LJIILIIL(int i, int i2, int i3, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", this.d);
        eventMapBuilderNewBuilder.appendParam("is_initial", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("has_load_more", i);
        eventMapBuilderNewBuilder.appendParam("current_fetch_aweme_count", ((Number) DetailFeedPageSize.LIZ.getValue()).intValue());
        eventMapBuilderNewBuilder.appendParam("current_fetch_filtered_aweme_count", i2);
        eventMapBuilderNewBuilder.appendParam("current_fetch_number", this.e);
        eventMapBuilderNewBuilder.appendParam("total_aweme_count", i3);
        eventMapBuilderNewBuilder.appendParam("from_detail_page", "music_detail_load_more");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_music_detail_aweme_load_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.presenter.MusicRelatedAwemeModel", "com.ss.android.ugc.aweme.music.presenter.MusicRelatedAwemeModel", "mobMusicDetailAwemeListLoadPerformance", "(ZIII)V", "0");
    }
}
