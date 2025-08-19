package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeFirstPageLoadNum;
import com.ss.android.ugc.aweme.challenge.ab.ChallengePreloadCover;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApi;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailFirstFetchSuccessEvent;
import com.ss.android.ugc.aweme.challenge.model.MixCardStruct;
import com.ss.android.ugc.aweme.challenge.model.RoomStructV2;
import com.ss.android.ugc.aweme.challenge.utils.ChallengeCoverPreloadHelper;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C414130G5o extends AbstractC1023460cdB<Aweme, ChallengeAwemeList> {
    public static final HashMap<String, String> o = new HashMap<>();
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;
    public String f;
    public String g;
    public String h;
    public long i;
    public boolean j;
    public String k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1563m;
    public List<Aweme> n;

    @Override // X.AbstractC1023460cdB
    public boolean needCheckEmptyForQueryType() {
        return this instanceof C414140G5p;
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... objArr) {
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return CollectionUtils.isEmpty(LJIILIIL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((ChallengeAwemeList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtils.isEmpty(this.n)) {
            arrayList.addAll(this.n);
        }
        List<Aweme> listLJIILIIL = LJIILIIL();
        if (!CollectionUtils.isEmpty(listLJIILIIL)) {
            arrayList.addAll(listLJIILIIL);
        }
        return arrayList;
    }

    public C414130G5o() {
        Lazy lazy = ChallengeFirstPageLoadNum.LIZ;
        this.d = ((Number) ChallengeFirstPageLoadNum.LIZ.getValue()).intValue();
        this.e = 0;
        this.f = "challenge_video";
        this.g = "";
        this.h = "";
        this.i = 0L;
        this.j = false;
        this.l = false;
        this.f1563m = false;
        this.n = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Aweme> LJIILIIL() {
        T t2 = this.mData;
        if (t2 == 0) {
            return new ArrayList();
        }
        if (((ChallengeAwemeList) t2).getItems() == null) {
            return new ArrayList();
        }
        return ((ChallengeAwemeList) this.mData).getItems();
    }

    @Override // X.AbstractC1023460cdB
    public final /* bridge */ /* synthetic */ boolean deleteItem(Aweme aweme) {
        return false;
    }

    @Override // X.C0G80
    public boolean checkParams(Object... objArr) {
        if (objArr.length < 1 || ((Integer) objArr[0]).intValue() != 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long cursor;
        T t2 = this.mData;
        if (t2 != 0) {
            cursor = ((ChallengeAwemeList) t2).getCursor();
        } else {
            cursor = 0;
        }
        String str = (String) objArr[1];
        String str2 = this.h;
        LJIIJJI(20, ((Integer) objArr[2]).intValue(), str, str2, ((Boolean) objArr[3]).booleanValue(), this.a, cursor, this.c, this.f1563m, this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        if (this.mData == 0) {
            this.mData = new ChallengeAwemeList();
        }
        ((ChallengeAwemeList) this.mData).setHasMore(1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Aweme aweme = list.get(i);
            if (i < this.n.size()) {
                arrayList.add(aweme);
            } else {
                arrayList2.add(aweme);
            }
        }
        this.n = arrayList;
        ((ChallengeAwemeList) this.mData).setItems(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62, types: [T, com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        Aweme aweme;
        String rawdata;
        Long lValueOf;
        boolean z2;
        ?? r12 = (ChallengeAwemeList) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markFirstRequest : ");
        sb.append(this.l);
        ALog.i("ChallengeDetailFirstFetchSuccessEvent", StringBuilderCache.release(sb));
        boolean z3 = true;
        if (!this.l) {
            this.l = true;
            String str = this.k;
            if (str != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("markFirstRequest send ");
                sb2.append(str);
                ALog.i("ChallengeDetailFirstFetchSuccessEvent", StringBuilderCache.release(sb2));
                EventBusWrapper.post(new ChallengeDetailFirstFetchSuccessEvent(str, this.g));
            }
        }
        if (r12 != 0 && getListQueryType() == 1) {
            if (r12.getLogPb() == null) {
                this.a = "";
            } else {
                this.a = r12.getLogPb().getImprId();
            }
        }
        C1972707hK.LIZ.LJII(r12.getLogPb(), r12.getRequestId());
        List<MixCardStruct> listLJJLIIIJLJLI = r12.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        List<Aweme> mutableList = null;
        if (z) {
            List<Aweme> items = r12.getItems();
            if (items != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
            }
        } else {
            List<MixCardStruct> listLJJLIIIJLJLI2 = r12.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLJJLIIIJLJLI2) {
                    MixCardStruct mixCardStruct = (MixCardStruct) obj2;
                    if (!C1330790kcs.LIZ.enableLiveChallenge()) {
                        if (mixCardStruct.getType() == 1) {
                            arrayList.add(obj2);
                        }
                    } else if (mixCardStruct.getType() == 1 || mixCardStruct.getType() == 2) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MixCardStruct mixCardStruct2 = (MixCardStruct) it.next();
                    if (mixCardStruct2.isLive()) {
                        aweme = new Aweme();
                        aweme.setAwemeType(101);
                        RoomStructV2 roomInfo = mixCardStruct2.getRoomInfo();
                        if (roomInfo != null) {
                            rawdata = roomInfo.getRawdata();
                        } else {
                            rawdata = null;
                        }
                        aweme.setNewLiveRoomDataStr(rawdata);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("");
                        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                        if (roomLIZ != null) {
                            lValueOf = Long.valueOf(roomLIZ.getId());
                        } else {
                            lValueOf = null;
                        }
                        sb3.append(lValueOf);
                        aweme.setAid(StringBuilderCache.release(sb3));
                        aweme.setRequestId(r12.getRequestId());
                        aweme.setGroupId(mixCardStruct2.getSearchResultId());
                    } else {
                        aweme = mixCardStruct2.getAweme();
                        Intrinsics.checkNotNull(aweme);
                    }
                    arrayList2.add(aweme);
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
        }
        r12.setItems(mutableList);
        if (CollectionUtils.isEmpty(mutableList) && !r12.isHasMore()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mIsNewDataEmpty = z2;
        if (!z2) {
            if (mutableList != null) {
                int size = mutableList.size();
                for (int i = 0; i < size; i++) {
                    Aweme aweme2 = mutableList.get(i);
                    if (aweme2.isAd()) {
                        CommerceChallengeServiceImpl.LJJ().LIZJ(aweme2);
                    }
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme2);
                    awemeLLIIIZ.setIsTop(mutableList.get(i).getIsTop());
                    if (awemeLLIIIZ.getAid() != null) {
                        o.put(awemeLLIIIZ.getAid(), this.a);
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(awemeLLIIIZ.getAid());
                    sb4.append(this.e + 3000);
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb4), r12.getRequestId());
                    mutableList.set(i, awemeLLIIIZ);
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    if (this.mData == 0) {
                        this.mData = new ChallengeAwemeList();
                    }
                    if (mutableList != null) {
                        if (CollectionUtils.isEmpty(((ChallengeAwemeList) this.mData).getItems())) {
                            ((ChallengeAwemeList) this.mData).setItems(mutableList);
                        } else {
                            C410200Fvz.LIZ(((ChallengeAwemeList) this.mData).getItems(), mutableList, new Function2() { // from class: X.01cX
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    return Boolean.valueOf(TextUtils.equals(((Aweme) obj3).getAid(), ((Aweme) obj4).getAid()));
                                }
                            });
                            Lazy lazy = ChallengePreloadCover.LIZ;
                            if (((Boolean) ChallengePreloadCover.LIZ.getValue()).booleanValue() && getListQueryType() == 4) {
                                if (((ChallengeAwemeList) this.mData).getCursor() != this.d) {
                                    z3 = false;
                                }
                                ChallengeCoverPreloadHelper.LIZJ(mutableList, z3);
                            }
                        }
                    }
                    ((ChallengeAwemeList) this.mData).setCursor(r12.getCursor());
                    ((ChallengeAwemeList) this.mData).setHasMore(r12.getHasMore() & ((ChallengeAwemeList) this.mData).getHasMore());
                    return;
                }
                return;
            }
            this.mData = r12;
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((ChallengeAwemeList) t2).setHasMore(0);
        }
    }

    public final void LJIILL(Boolean bool, String str, String str2) {
        this.mListQueryType = 1;
        this.mIsLoading = true;
        LJIIJJI(this.d, 2, str, str2, bool.booleanValue(), null, 0L, this.c, this.f1563m, this.b);
    }

    public final void LJIIJJI(final int i, final int i2, final String str, final String str2, final boolean z, final String str3, final long j, final int i3, final boolean z2, final String str4) {
        this.e = i2;
        this.k = str;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0G5r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str5 = str;
                String str6 = str2;
                long j2 = j;
                int i4 = i;
                int i5 = i2;
                boolean z3 = z;
                C414130G5o c414130G5o = this.k;
                return ChallengeApi.LIZ(str5, str6, j2, i4, i5, z3, c414130G5o.f, str3, i3, str4, c414130G5o.g, c414130G5o.i, c414130G5o.j, z2);
            }
        }, 0);
    }
}
