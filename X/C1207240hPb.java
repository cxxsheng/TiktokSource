package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207240hPb<T> implements QModel {
    public final Context a;
    public final Fragment b;
    public final T c;
    public final FeedStructModel d;
    public final C896600Yzf e;
    public final InterfaceC1206880hP1 f;
    public final InterfaceC1207480hPz g;
    public final InterfaceC1205450hMi h;
    public final InterfaceC1207410hPs i;
    public final C0Z6V j;
    public final InterfaceC1208200hR9 k;
    public final InterfaceC1208540hRh l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1208490hRc<C1208440hRX> f3071m;
    public final InterfaceC1203140hIz n;
    public final InterfaceC1209360hT1 o;
    public final JSONObject p;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String LIZ() {
        String strOptString;
        String strOptString2;
        LogPbBean logPbBean;
        JSONObject jSONObject = this.p;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("search_id");
        } else {
            strOptString = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strOptString)) {
            return strOptString;
        }
        JSONObject jSONObject2 = this.p;
        if (jSONObject2 != null) {
            strOptString2 = jSONObject2.optString("impr_id");
        } else {
            strOptString2 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strOptString2)) {
            return strOptString2;
        }
        FeedStructModel feedStructModel = this.d;
        if (feedStructModel == null || (logPbBean = feedStructModel.getLogPbBean()) == null) {
            return null;
        }
        return logPbBean.getImprId();
    }

    public C1207240hPb(Context context, Fragment fragment, T t2, FeedStructModel feedStructModel, C896600Yzf c896600Yzf, InterfaceC1206880hP1 interfaceC1206880hP1, InterfaceC1207480hPz interfaceC1207480hPz, InterfaceC1205450hMi interfaceC1205450hMi, InterfaceC1207410hPs interfaceC1207410hPs, C0Z6V c0z6v, InterfaceC1208200hR9 interfaceC1208200hR9, InterfaceC1208540hRh interfaceC1208540hRh, InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc, InterfaceC1203140hIz interfaceC1203140hIz, InterfaceC1209360hT1 interfaceC1209360hT1, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = fragment;
        this.c = t2;
        this.d = feedStructModel;
        this.e = c896600Yzf;
        this.f = interfaceC1206880hP1;
        this.g = interfaceC1207480hPz;
        this.h = interfaceC1205450hMi;
        this.i = interfaceC1207410hPs;
        this.j = c0z6v;
        this.k = interfaceC1208200hR9;
        this.l = interfaceC1208540hRh;
        this.f3071m = interfaceC1208490hRc;
        this.n = interfaceC1203140hIz;
        this.o = interfaceC1209360hT1;
        this.p = jSONObject;
    }
}
