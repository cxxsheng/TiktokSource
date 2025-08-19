package X;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* renamed from: X.0IZT, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IZT implements ErrorCode {
    public static final C0IZT d;
    public static final C0IZT e;
    public static final C0IZT f;
    public static final C0IZT g;
    public static final C0IZT h;
    public final String a;
    public final int b;
    public final String c;

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getCode() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final int getMonitorStatus() {
        return -1;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getDesc() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final int getLoadErrorCode() {
        return this.b;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getLoadFailedTypeName() {
        return this.c;
    }

    static {
        LoadFailedType.OtherFailed otherFailed = LoadFailedType.OtherFailed.INSTANCE;
        d = new C0IZT(0, "no_error cancel or close", otherFailed);
        e = new C0IZT(10006009, "unknown error", otherFailed);
        f = new C0IZT(10006010, "first page launch error", LoadFailedType.FirstPageLaunchErr.INSTANCE);
        LoadFailedType.SubPageRouteErr subPageRouteErr = LoadFailedType.SubPageRouteErr.INSTANCE;
        g = new C0IZT(10006011, "sub page route error", subPageRouteErr);
        h = new C0IZT(10006012, "js exe after app is release", subPageRouteErr);
    }

    public C0IZT(int i, String str, LoadFailedType loadFailedType) {
        this.c = "";
        this.b = i;
        this.a = str;
        this.c = loadFailedType.name;
    }
}
