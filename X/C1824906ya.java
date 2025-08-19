package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* renamed from: X.06ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final /* synthetic */ class C1824906ya implements ObservableOnSubscribe {
    public final /* synthetic */ C1HO6 LIZ;
    public final /* synthetic */ String[] LIZIZ;
    public final /* synthetic */ String LIZJ;

    public /* synthetic */ C1824906ya(C1HO6 c1ho6, String[] strArr, String str) {
        this.LIZ = c1ho6;
        this.LIZIZ = strArr;
        this.LIZJ = str;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        C1HO6 c1ho6 = this.LIZ;
        String[] strArr = this.LIZIZ;
        String str = this.LIZJ;
        c1ho6.getClass();
        try {
            int iConcatVideo = ((IHostAction) ServiceManager.getService(IHostAction.class)).concatVideo(strArr, str);
            if (iConcatVideo == 0) {
                observableEmitter.onNext(95);
                observableEmitter.onComplete();
            } else {
                observableEmitter.onError(new RuntimeException("concat failed with result " + iConcatVideo + "."));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.liv32", "lam11con86vitas8", "java/lang/Exception", ProfileManager.VERSION);
            observableEmitter.onError(e);
        }
    }
}
