package X;

import Y.AOSubscribeS35S1000000_15;
import android.content.Context;
import android.text.TextUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;

/* renamed from: X.1EQL, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQL {
    public final void LIZ(final Context context, final AbstractC1384530m1Y abstractC1384530m1Y, final C1EQO c1eqo) {
        if (!TextUtils.isEmpty(abstractC1384530m1Y.LIZ) && new File(abstractC1384530m1Y.LIZ).exists()) {
            abstractC1384530m1Y.LIZIZ++;
            Observable.create(new AOSubscribeS35S1000000_15(abstractC1384530m1Y.LIZ, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.1EQM
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    C1EQL c1eql = this.a;
                    AbstractC1384530m1Y abstractC1384530m1Y2 = abstractC1384530m1Y;
                    C1EQO c1eqo2 = c1eqo;
                    Context context2 = context;
                    String str = (String) obj;
                    c1eql.getClass();
                    if (abstractC1384530m1Y2.LIZ()) {
                        if (c1eqo2 != null) {
                            c1eqo2.LIZ(abstractC1384530m1Y2);
                        }
                    } else {
                        if (abstractC1384530m1Y2.LIZIZ < 3) {
                            c1eql.LIZ(context2, abstractC1384530m1Y2, c1eqo2);
                            return;
                        }
                        if (c1eqo2 == null) {
                            return;
                        }
                        if (TextUtils.isEmpty(str)) {
                            c1eqo2.onFail();
                        } else if ("IOException".equals(str)) {
                            c1eqo2.onFail();
                        } else {
                            c1eqo2.onFail();
                        }
                    }
                }
            }, new C694602gf());
        } else if (c1eqo != null) {
            c1eqo.onFail();
        }
    }
}
