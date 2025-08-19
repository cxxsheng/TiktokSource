package X;

import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215930hdc extends AbstractC1023460cdB<Aweme, FeedsResponse> {
    public static final /* synthetic */ int g = 0;
    public String a;
    public final InterfaceC1215940hdd b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    @Override // X.AbstractC1023460cdB
    public final boolean isPreHasMore() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return C0G0D.LIZIZ(((FeedsResponse) this.mData).getList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedsResponse) t2).getHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILIIL(false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILIIL(false);
    }

    public final void LJIILIIL(boolean z) throws JSONException {
        InterfaceC1215940hdd interfaceC1215940hdd = this.b;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("page", this.c + 1);
        jSONObject2.put("react_id", this.a);
        jSONObject.put("data", jSONObject2);
        jSONObject.put("eventName", "load_feeds_more");
        interfaceC1215940hdd.LIZ(jSONObject);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.d - 1 >= 0 || (this.f && this.e)) {
            InterfaceC1215940hdd interfaceC1215940hdd = this.b;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("previous_page", this.d - 1);
            jSONObject2.put("react_id", this.a);
            jSONObject.put("data", jSONObject2);
            jSONObject.put("eventName", "load_feeds_previous");
            interfaceC1215940hdd.LIZ(jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1215930hdc(FeedsResponse feedsResponse, String str, InterfaceC1215940hdd interfaceC1215940hdd) {
        this.a = str;
        this.b = interfaceC1215940hdd;
        this.mData = feedsResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI(List<? extends Aweme> feeds, int i, boolean z, boolean z2, Integer num, Boolean bool) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(feeds, "feeds");
        boolean zBooleanValue = true;
        if (bool != null) {
            this.f = true;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.d = iIntValue;
        this.c = i;
        FeedsResponse data = getData();
        if (data != null) {
            this.mIsNewDataEmpty = C0G0D.LIZIZ(data.getList()).isEmpty();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else if (num == null || num.intValue() <= 0) {
                zBooleanValue = false;
            }
            this.e = zBooleanValue;
            ((FeedsResponse) this.mData).setHasMore(z);
            if (z2) {
                C0G0D.LIZIZ(((FeedsResponse) this.mData).getList()).addAll(0, feeds);
            } else {
                C0G0D.LIZIZ(((FeedsResponse) this.mData).getList()).addAll(feeds);
            }
        }
        this.mIsLoading = false;
        if (feeds.isEmpty() && z) {
            this.mIsLoading = false;
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if (interfaceC410620Fwf != null) {
                        interfaceC410620Fwf.onFailed(new Exception());
                    }
                }
                return;
            }
            return;
        }
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf2 : list2) {
                if (interfaceC410620Fwf2 != null) {
                    interfaceC410620Fwf2.onSuccess();
                }
            }
        }
    }
}
