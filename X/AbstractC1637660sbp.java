package X;

import okhttp3.Call;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* renamed from: X.0sbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1637660sbp<ResponseT, ReturnT> extends AbstractC19877812jF<ReturnT> {
    public final C19878212jJ LIZ;
    public final Call.Factory LIZIZ;
    public final Converter<ResponseBody, ResponseT> LIZJ;

    public abstract Object LIZJ(C19881312jo c19881312jo, Object[] objArr);

    @Override // X.AbstractC19877812jF
    public final ReturnT LIZ(Object[] objArr) {
        return (ReturnT) LIZJ(new C19881312jo(this.LIZ, objArr, this.LIZIZ, this.LIZJ), objArr);
    }

    public AbstractC1637660sbp(C19878212jJ c19878212jJ, Call.Factory factory, Converter<ResponseBody, ResponseT> converter) {
        this.LIZ = c19878212jJ;
        this.LIZIZ = factory;
        this.LIZJ = converter;
    }
}
