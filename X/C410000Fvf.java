package X;

import Y.ACallableS0S1101000_9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.duet.model.DuetAwemeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410000Fvf extends AbstractC1023460cdB<Aweme, DuetAwemeList> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        DuetAwemeList duetAwemeList = (DuetAwemeList) this.mData;
        if (duetAwemeList != null) {
            return duetAwemeList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        DuetAwemeList duetAwemeList = (DuetAwemeList) this.mData;
        if (duetAwemeList == null || duetAwemeList.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length >= 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        String str;
        int cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((DuetAwemeList) this.mData).getCursor();
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S1101000_9(str, this, cursor, 0), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S1101000_9(str, this, 0, 0), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.duet.model.DuetAwemeList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.duet.model.DuetAwemeList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        String str;
        ?? r5 = (DuetAwemeList) obj;
        if (r5 != 0) {
            if (!CollectionUtils.isEmpty(r5.getItems())) {
                List<Aweme> items = r5.getItems();
                if (items != null) {
                    for (int i = 0; i < items.size(); i++) {
                        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(items.get(i));
                        if (awemeLLIIIZ != null) {
                            BaseResponse.ServerTimeExtra serverTimeExtra = r5.extra;
                            if (serverTimeExtra != null) {
                                str = serverTimeExtra.logid;
                            } else {
                                str = null;
                            }
                            awemeLLIIIZ.setRequestId(str);
                            List<Aweme> items2 = r5.getItems();
                            if (items2 != null) {
                                items2.set(i, awemeLLIIIZ);
                            }
                        }
                    }
                }
                int i2 = this.mListQueryType;
                if (i2 != 1) {
                    if (i2 == 4) {
                        List<Aweme> items3 = r5.getItems();
                        if (items3 != null) {
                            if (CollectionUtils.isEmpty(((DuetAwemeList) this.mData).getItems())) {
                                ((DuetAwemeList) this.mData).setItems(items3);
                            } else {
                                List<Aweme> items4 = ((DuetAwemeList) this.mData).getItems();
                                if (items4 != null) {
                                    C410200Fvz.LIZ(items4, items3, AFLambdaS414S0000000_1.get$arr$(72));
                                }
                            }
                        }
                        ((DuetAwemeList) this.mData).setCursor(r5.getCursor());
                        ((DuetAwemeList) this.mData).setHasMore(r5.getHasMore() & ((DuetAwemeList) this.mData).getHasMore());
                        return;
                    }
                    return;
                }
                this.mData = r5;
                return;
            }
            if (this.mData == 0) {
                this.mData = new DuetAwemeList();
            }
            ((DuetAwemeList) this.mData).setCursor(r5.getCursor());
            ((DuetAwemeList) this.mData).setHasMore(r5.getHasMore());
        }
    }
}
