package X;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* renamed from: X.0IZR, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IZR implements ErrorCode {
    public static final C0IZR b = new C0IZR(LoadFailedType.OtherFailed.INSTANCE);
    public final String a;

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getCode() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getDesc() {
        return "server error";
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final int getLoadErrorCode() {
        return 28001001;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final int getMonitorStatus() {
        return -1;
    }

    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
    public final String getLoadFailedTypeName() {
        return this.a;
    }

    public C0IZR(LoadFailedType.OtherFailed otherFailed) {
        this.a = "";
        this.a = otherFailed.name;
    }
}
