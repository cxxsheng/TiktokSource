package X;

import Y.AConsumerS135S0100000_48;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.music.network.SearchMusicApiRx;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS128S1200000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DME, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DME implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchMusicDataModel a;

    public C1DME(SearchMusicDataModel searchMusicDataModel) {
        this.a = searchMusicDataModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchMusicDataModel searchMusicDataModel = this.a;
        String str = searchMusicDataModel.z;
        if (str != null) {
            String source = searchMusicDataModel.y;
            Intrinsics.checkNotNullParameter(source, "source");
            final C1DMM c1dmm = new C1DMM();
            c1dmm.LIZIZ = ((SearchMusicApiRx.API) SearchMusicApiRx.LIZ.getValue()).getSearchSugList(str, source).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS128S1200000_48(c1dmm, searchMusicDataModel, str, 1), 14), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(269), 14));
            final C1DML c1dml = searchMusicDataModel.B;
            c1dml.getClass();
            long j = c1dml.LIZ + 1;
            c1dml.LIZ = j;
            c1dmm.LIZ = j;
            c1dmm.LIZJ = new C1DMP() { // from class: X.1DMH
                @Override // X.C1DMP
                public final boolean finish() {
                    while (!c1dml.LIZIZ.isEmpty()) {
                        Object objPollFirst = ((LinkedList) c1dml.LIZIZ).pollFirst();
                        Intrinsics.checkNotNull(objPollFirst);
                        C1DMM c1dmm2 = (C1DMM) objPollFirst;
                        long j2 = c1dmm2.LIZ;
                        long j3 = c1dmm.LIZ;
                        if (j2 < j3) {
                            Disposable disposable = c1dmm2.LIZIZ;
                            if (disposable != null && !disposable.isDisposed()) {
                                disposable.dispose();
                            }
                        } else {
                            if (j2 == j3) {
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
            };
            ((LinkedList) c1dml.LIZIZ).addLast(c1dmm);
        }
    }
}
