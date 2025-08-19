package X;

import Y.AObjectS274S0000000_4;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailFeedPageSize;
import com.ss.android.ugc.aweme.sticker.prop.model.StickerPropAwemeList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332300kfJ extends AbstractC1023460cdB<Aweme, StickerPropAwemeList> {
    public int a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;

    public C1332300kfJ() {
        this.c = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((StickerPropAwemeList) t2).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 == 0 || ((StickerPropAwemeList) t2).c != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if ((t2 != 0 && ((StickerPropAwemeList) t2).c == 1) || !CollectionUtils.isEmpty(getItems())) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length >= 3) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    public C1332300kfJ(String str) {
        this.c = "";
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.sticker.prop.model.StickerPropAwemeList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        if (this.mData == 0) {
            this.mData = new StickerPropAwemeList();
        }
        T t2 = this.mData;
        ((StickerPropAwemeList) t2).c = 1;
        ((StickerPropAwemeList) t2).a = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long j;
        int iIntValue = ((Number) PropDetailFeedPageSize.LIZ.getValue()).intValue();
        String str = (String) objArr[1];
        if (isDataEmpty()) {
            j = 0;
        } else {
            j = ((StickerPropAwemeList) this.mData).b;
        }
        LJIIJJI(iIntValue, ((Integer) objArr[2]).intValue(), j, str);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        LJIIJJI(((Number) PropDetailFeedPageSize.LIZ.getValue()).intValue(), ((Integer) objArr[2]).intValue(), 0L, (String) objArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(StickerPropAwemeList stickerPropAwemeList) {
        boolean z;
        int i;
        if (stickerPropAwemeList != 0 && (!CollectionUtils.isEmpty(stickerPropAwemeList.a) || stickerPropAwemeList.c == 1)) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (this.mListQueryType == 1) {
            if (stickerPropAwemeList != 0) {
                i = stickerPropAwemeList.status_code;
            } else {
                i = 1;
            }
            String mPropId = this.c;
            long j = this.d;
            Intrinsics.checkNotNullParameter(mPropId, "mPropId");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            eventMapBuilderNewBuilder.appendParam("prop_Id", mPropId);
            eventMapBuilderNewBuilder.appendParam("status", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_prop_detail_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobPropDetailFirstFrame", "(ILjava/lang/String;J)V", "0");
        }
        if (!this.mIsNewDataEmpty) {
            List<Aweme> list = stickerPropAwemeList.a;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(stickerPropAwemeList.a.get(i2));
                    awemeLLIIIZ.setIsTop(stickerPropAwemeList.a.get(i2).getIsTop());
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(awemeLLIIIZ.getAid());
                    sb.append(this.a + 10000);
                    iRequestIdServiceLJ.LIZJ(i2, StringBuilderCache.release(sb), stickerPropAwemeList.d);
                    stickerPropAwemeList.a.set(i2, awemeLLIIIZ);
                    LogPbBean logPbBean = stickerPropAwemeList.e;
                    if (logPbBean != null) {
                        C1972707hK.LIZ.LJII(logPbBean, stickerPropAwemeList.d);
                    }
                }
            }
            int i3 = this.mListQueryType;
            if (i3 != 1) {
                if (i3 == 4) {
                    if (stickerPropAwemeList.a != null) {
                        if (CollectionUtils.isEmpty(((StickerPropAwemeList) this.mData).a)) {
                            ((StickerPropAwemeList) this.mData).a = stickerPropAwemeList.a;
                        } else {
                            List<Aweme> originList = ((StickerPropAwemeList) this.mData).a;
                            List<Aweme> addList = stickerPropAwemeList.a;
                            AObjectS274S0000000_4 aObjectS274S0000000_4 = new AObjectS274S0000000_4(2);
                            Intrinsics.checkNotNullParameter(originList, "originList");
                            Intrinsics.checkNotNullParameter(addList, "addList");
                            if (!CollectionUtils.isEmpty(addList)) {
                                for (Aweme aweme : addList) {
                                    if (aweme != null) {
                                        Iterator it = originList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Object next = it.next();
                                            if (((Boolean) aObjectS274S0000000_4.invoke(next, aweme)).booleanValue()) {
                                                if (next == null) {
                                                }
                                            }
                                        }
                                        originList.add(aweme);
                                    }
                                }
                            }
                        }
                    }
                    StickerPropAwemeList stickerPropAwemeList2 = (StickerPropAwemeList) this.mData;
                    stickerPropAwemeList2.b = stickerPropAwemeList.b;
                    stickerPropAwemeList2.c = stickerPropAwemeList.c & stickerPropAwemeList2.c;
                    return;
                }
                return;
            }
            this.mData = stickerPropAwemeList;
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((StickerPropAwemeList) t2).c = 0;
        }
    }

    public C1332300kfJ(String str, String str2, long j, String str3) {
        this.c = "";
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = str3;
    }

    public final void LJIIJJI(final int i, int i2, final long j, final String str) {
        if (C10W6.LJIIIZ()) {
            return;
        }
        this.a = i2;
        final int iLJIILLIIL = FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0kfK
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLIZIZ = C535370KsO.LIZIZ();
                if (TextUtils.equals(this.e.b, "from_sticker_master_profile")) {
                    return C1338580kpR.LJFF().queryStickerAwemeList(str, j, i, 1, iLJIILLIIL, strLIZIZ).get();
                }
                String str2 = "general_search";
                if (!TextUtils.equals(this.e.e, "general_search")) {
                    str2 = "";
                }
                return C1338580kpR.LJFF().queryStickerAwemeList(str, j, i, iLJIILLIIL, strLIZIZ, str2).get();
            }
        }, 0);
    }
}
