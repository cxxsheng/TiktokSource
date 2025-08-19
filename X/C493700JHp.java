package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493700JHp {
    public final Boolean LIZ;

    public C493700JHp(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("withFullExtInfo", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = Boolean.FALSE;
        }
    }
}
