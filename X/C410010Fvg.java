package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.privateForward.ForwardAwemeList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410010Fvg extends AbstractC1023460cdB<Aweme, ForwardAwemeList> {
    public String a = "";

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        ForwardAwemeList forwardAwemeList = (ForwardAwemeList) this.mData;
        if (forwardAwemeList != null) {
            return forwardAwemeList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        ForwardAwemeList forwardAwemeList = (ForwardAwemeList) this.mData;
        if (forwardAwemeList == null || forwardAwemeList.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.profile.privateForward.ForwardAwemeList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        super.setItems(list);
        T t2 = this.mData;
        if (t2 == 0) {
            ?? forwardAwemeList = new ForwardAwemeList();
            forwardAwemeList.setItems(list);
            this.mData = forwardAwemeList;
            return;
        }
        ((ForwardAwemeList) t2).setItems(list);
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
        this.a = str;
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((ForwardAwemeList) this.mData).getCursor();
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC410690Fwm(cursor), 0);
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
        this.a = str;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC410690Fwm(0), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.profile.privateForward.ForwardAwemeList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.profile.privateForward.ForwardAwemeList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        String str;
        ?? r5 = (ForwardAwemeList) obj;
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
                            if (CollectionUtils.isEmpty(((ForwardAwemeList) this.mData).getItems())) {
                                ((ForwardAwemeList) this.mData).setItems(items3);
                            } else {
                                List<Aweme> items4 = ((ForwardAwemeList) this.mData).getItems();
                                if (items4 != null) {
                                    C410200Fvz.LIZ(items4, items3, AFLambdaS414S0000000_1.get$arr$(103));
                                }
                            }
                        }
                        ((ForwardAwemeList) this.mData).setCursor(r5.getCursor());
                        ((ForwardAwemeList) this.mData).setHasMore(r5.getHasMore() & ((ForwardAwemeList) this.mData).getHasMore());
                        return;
                    }
                    return;
                }
                this.mData = r5;
                return;
            }
            if (this.mData == 0) {
                this.mData = new ForwardAwemeList();
            }
            ((ForwardAwemeList) this.mData).setCursor(r5.getCursor());
            ((ForwardAwemeList) this.mData).setHasMore(r5.getHasMore());
        }
    }
}
