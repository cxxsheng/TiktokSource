package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;

/* renamed from: X.0xix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1834280xix<T> implements IRequestListener<T> {
    public final String a;

    public abstract C1834290xiy LIZ();

    public AbstractC1834280xix(String str) {
        this.a = str;
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public void onFailure(IMError iMError) {
        int code;
        C1834290xiy c1834290xiyLIZ = LIZ();
        C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
        String str = c1834290xiyLIZ.LIZLLL;
        String str2 = c1834290xiyLIZ.LIZIZ;
        String str3 = c1834290xiyLIZ.LIZ;
        String str4 = this.a;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - c1834290xiyLIZ.LIZJ);
        int i = -1;
        if (iMError != null) {
            code = iMError.getCode();
        } else {
            code = -1;
        }
        Integer numValueOf = Integer.valueOf(code);
        if (iMError != null) {
            i = C1835800xlP.LJI(iMError).LJFF;
        }
        c561310Lt8.LIZJ(str, str2, str3, str4, "0", lValueOf, numValueOf, Integer.valueOf(i), c1834290xiyLIZ.LJ);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public void onSuccess(T t2) {
        C1834290xiy c1834290xiyLIZ = LIZ();
        C561310Lt8.LIZIZ.LIZJ(c1834290xiyLIZ.LIZLLL, c1834290xiyLIZ.LIZIZ, c1834290xiyLIZ.LIZ, this.a, ProfileManager.VERSION, Long.valueOf(System.currentTimeMillis() - c1834290xiyLIZ.LIZJ), null, null, c1834290xiyLIZ.LJ);
    }
}
