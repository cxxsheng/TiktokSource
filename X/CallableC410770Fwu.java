package X;

import com.ss.android.ugc.aweme.poi.api.PoiApi;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeList;
import java.util.concurrent.Callable;

/* renamed from: X.0Fwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC410770Fwu implements Callable<PoiAwemeList> {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b = 20;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    @Override // java.util.concurrent.Callable
    public final PoiAwemeList call() {
        return PoiApi.LIZ.queryPoiAwemeList(this.a, this.b, this.c, this.d).get();
    }

    public CallableC410770Fwu(String str, int i, int i2) {
        this.a = str;
        this.c = i;
        this.d = i2;
    }
}
