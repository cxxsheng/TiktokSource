package X;

import X.C0V19;
import X.C0V1A;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;

/* renamed from: X.0Uye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC794050Uye<T extends C0V19<K>, K extends C0V1A> extends AbstractC795540V2n<T> {
    @Override // X.AbstractC795540V2n
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public abstract void LIZLLL(T t2, int i);

    @Override // X.AbstractC795540V2n
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public abstract void LJFF(T t2);

    @Override // X.AbstractC795540V2n
    public final String LIZ(BaseApiResponse baseApiResponse) {
        T t2;
        C0V19 c0v19 = (C0V19) baseApiResponse;
        if (c0v19 != null && (t2 = c0v19.LIZ) != 0) {
            return t2.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC795540V2n
    public final boolean LIZIZ(BaseApiResponse baseApiResponse) {
        T t2;
        int i;
        C0V19 c0v19 = (C0V19) baseApiResponse;
        if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (i = t2.LIZ) > 1100 && i < 1199) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC795540V2n
    public final boolean LIZJ(BaseApiResponse baseApiResponse) {
        T t2;
        C0V19 c0v19 = (C0V19) baseApiResponse;
        if (c0v19 != null && (t2 = c0v19.LIZ) != 0) {
            int i = t2.LIZ;
            if ((i == 1101 || i == 1102 || i == 1103) && !TextUtils.isEmpty(t2.LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
