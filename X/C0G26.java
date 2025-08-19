package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model.VideoCutDetailAwemeList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G26, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G26 extends AbstractC1023460cdB<Aweme, VideoCutDetailAwemeList> {
    public int a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((VideoCutDetailAwemeList) t2).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((VideoCutDetailAwemeList) t2).c) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if (t2 != 0) {
            if (!((VideoCutDetailAwemeList) t2).c && CollectionUtils.isEmpty(getItems())) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        Aweme deleteItem = aweme;
        Intrinsics.checkNotNullParameter(deleteItem, "deleteItem");
        return C21629519e6.LIZIZ(getItems(), deleteItem, this.mNotifyListeners);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model.VideoCutDetailAwemeList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        if (this.mData == 0) {
            this.mData = new VideoCutDetailAwemeList();
        }
        T t2 = this.mData;
        ((VideoCutDetailAwemeList) t2).c = true;
        ((VideoCutDetailAwemeList) t2).a = list;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        long j = Long.parseLong((String) obj);
        Object obj2 = params[2];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        if (!C10W6.LJIIIZ()) {
            this.a = iIntValue;
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC1325040kTb(j, 0L), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) throws NumberFormatException {
        long j;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        long j2 = Long.parseLong((String) obj);
        if (isDataEmpty()) {
            j = 0;
        } else {
            j = ((VideoCutDetailAwemeList) this.mData).b;
        }
        Object obj2 = params[2];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        if (!C10W6.LJIIIZ()) {
            this.a = iIntValue;
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC1325040kTb(j2, j), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final void handleData(VideoCutDetailAwemeList videoCutDetailAwemeList) {
        boolean z;
        List<Aweme> list;
        List<Aweme> list2;
        Aweme aweme;
        Aweme aweme2;
        if (videoCutDetailAwemeList == 0 || (CollectionUtils.isEmpty(videoCutDetailAwemeList.a) && !videoCutDetailAwemeList.c)) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (videoCutDetailAwemeList != 0 && (list = videoCutDetailAwemeList.a) != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    List<Aweme> list3 = videoCutDetailAwemeList.a;
                    if (list3 != null) {
                        aweme = list3.get(i);
                    } else {
                        aweme = null;
                    }
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    if (awemeLLIIIZ != null) {
                        List<Aweme> list4 = videoCutDetailAwemeList.a;
                        if (list4 != null && (aweme2 = list4.get(i)) != null) {
                            awemeLLIIIZ.setIsTop(aweme2.getIsTop());
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append(this.a + 11000);
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), videoCutDetailAwemeList.d);
                        List<Aweme> list5 = videoCutDetailAwemeList.a;
                        if (list5 != null) {
                            list5.set(i, awemeLLIIIZ);
                        }
                        if (videoCutDetailAwemeList.getLogPb() != null) {
                            C1972707hK.LIZ.LJII(videoCutDetailAwemeList.getLogPb(), videoCutDetailAwemeList.d);
                        }
                    }
                }
                int i2 = this.mListQueryType;
                if (i2 != 1) {
                    if (i2 == 4) {
                        List<Aweme> list6 = videoCutDetailAwemeList.a;
                        if (list6 != null && (list2 = ((VideoCutDetailAwemeList) this.mData).a) != null) {
                            list2.addAll(list6);
                        }
                        VideoCutDetailAwemeList videoCutDetailAwemeList2 = (VideoCutDetailAwemeList) this.mData;
                        videoCutDetailAwemeList2.b = videoCutDetailAwemeList.b;
                        videoCutDetailAwemeList2.c = videoCutDetailAwemeList.c;
                        return;
                    }
                    return;
                }
                this.mData = videoCutDetailAwemeList;
                return;
            }
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((VideoCutDetailAwemeList) t2).c = false;
        }
    }
}
