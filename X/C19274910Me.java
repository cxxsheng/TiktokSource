package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMPoiStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiRequestData;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19274910Me extends AbstractC1023460cdB<IMPoiStruct, IMSearchPoiResponse> {
    public IMSearchPoiRequestData a;
    public ListenableFuture<IMSearchPoiResponse> b;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    public C19274910Me() {
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.10Mg
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("e = ");
                sb.append(e);
                IMLog.e("IMSearchPoiModel", StringBuilderCache.release(sb));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<IMPoiStruct> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((IMSearchPoiResponse) t2).getPoiList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((IMSearchPoiResponse) t2).getHasMore()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int page;
        Intrinsics.checkNotNullParameter(params, "params");
        IMSearchPoiRequestData iMSearchPoiRequestData = this.a;
        if (iMSearchPoiRequestData != null) {
            if (isDataEmpty()) {
                page = 0;
            } else {
                page = ((IMSearchPoiResponse) this.mData).getPage();
            }
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC19275010Mf(this, page, iMSearchPoiRequestData), 0);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSearchPoiModel refreshList params = ");
        sb.append(params);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<IMPoiStruct> poiList;
        ?? r4 = (IMSearchPoiResponse) obj;
        int i = this.mListQueryType;
        boolean z = true;
        if (i != 1) {
            if (i == 4 && this.mData != 0) {
                if (r4 != 0 && !CollectionUtils.isEmpty(r4.getPoiList())) {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (z) {
                    ((IMSearchPoiResponse) this.mData).setHasMore(false);
                    return;
                }
                if (r4 != 0) {
                    List<IMPoiStruct> poiList2 = r4.getPoiList();
                    if (poiList2 != null && (poiList = ((IMSearchPoiResponse) this.mData).getPoiList()) != null) {
                        poiList.addAll(poiList2);
                    }
                    ((IMSearchPoiResponse) this.mData).setHasMore(r4.getHasMore());
                    ((IMSearchPoiResponse) this.mData).setPage(r4.getPage());
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMSearchPoiModel data = null mData = ");
                sb.append(this.mData);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        this.mData = r4;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        boolean z;
        IMSearchPoiRequestData iMSearchPoiRequestData;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && params.length >= 2) {
            Object obj = params[1];
            if ((obj instanceof IMSearchPoiRequestData) && (iMSearchPoiRequestData = (IMSearchPoiRequestData) obj) != null) {
                this.a = iMSearchPoiRequestData;
                iMSearchPoiRequestData.getKeyword();
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC19275010Mf(this, 1, iMSearchPoiRequestData), 0);
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMSearchPoiModel refreshList params = ");
                sb.append(params);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSearchPoiModel refreshList params = ");
        sb2.append(params);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }
}
