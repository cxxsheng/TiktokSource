package X;

import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.FileUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0ods, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485170ods {
    public static void LIZ(long j, final LottieAnimationView lottieAnimationView, final LifecycleOwner lifecycleOwner) {
        ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager().Kg0(j, new C1580330r7M() { // from class: X.0odr
            @Override // X.C1580330r7M
            public final String LIZIZ() {
                return "LottieResourceUtils.loadLottie";
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void onFailed(Throwable th) {
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void LIZLLL(long j2, final String str) {
                super.LIZLLL(j2, str);
                ((InterfaceC1419010mvA) Single.create(new SingleOnSubscribe() { // from class: X.0rkf
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter singleEmitter) throws Throwable {
                        String strLIZ;
                        C1603950rjS c1603950rjSLIZ = C1606720rnv.LIZ(str);
                        if (c1603950rjSLIZ != null) {
                            strLIZ = c1603950rjSLIZ.LIZ(C1606010rmm.LIZ);
                        } else {
                            strLIZ = null;
                        }
                        singleEmitter.onSuccess(new JSONObject(FileUtils.readFromFile(new File(strLIZ))));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS117S0100000_30(lottieAnimationView, 375));
            }
        }, 2);
    }
}
