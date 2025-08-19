package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.backflow.ShareGenerateCommandApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* renamed from: X.15pS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20680715pS {
    public final InterfaceC20681015pV LIZ;
    public AbstractC1630430sQA<Long> LIZJ;
    public String LIZLLL;
    public boolean LJFF;
    public boolean LJI = true;
    public Map<String, String> LJII = new HashMap();
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public final ShareGenerateCommandApi LJ = (ShareGenerateCommandApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ShareGenerateCommandApi.class);

    public abstract String LIZ();

    public final void LIZJ() {
        AbstractC1630430sQA<Long> abstractC1630430sQA = this.LIZJ;
        if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
            this.LIZJ.dispose();
        }
        this.LJFF = false;
        Observable<Long> observableObserveOn = Observable.interval(0L, 100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
        AbstractC1630430sQA<Long> abstractC1630430sQA2 = new AbstractC1630430sQA<Long>() { // from class: X.15pU
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.b.LIZ.showTextToken("* * * * * * * * * * *");
                this.b.LIZ.setGenerateFailState(th);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                Long l = (Long) obj;
                InterfaceC20681015pV interfaceC20681015pV = this.b.LIZ;
                StringBuilder sb = new StringBuilder();
                Random random = new Random();
                int i = 0;
                do {
                    sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62)));
                    sb.append(" ");
                    i++;
                } while (i < 11);
                interfaceC20681015pV.showDummyTextToken(sb.toString());
                if (l.longValue() == 20) {
                    if (!TextUtils.isEmpty(this.b.LIZLLL)) {
                        this.b.LIZIZ();
                        this.b.LIZJ.dispose();
                    }
                    this.b.LJFF = true;
                }
            }
        };
        observableObserveOn.subscribeWith(abstractC1630430sQA2);
        this.LIZJ = abstractC1630430sQA2;
    }

    public final void LIZIZ() {
        this.LIZ.setGeneratedOKState();
        InterfaceC20681015pV interfaceC20681015pV = this.LIZ;
        String string = this.LIZLLL;
        if (!TextUtils.isEmpty(string)) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (char c : string.toCharArray()) {
                if (i != 0) {
                    sb.append(" ");
                }
                sb.append(c);
                i++;
            }
            string = sb.toString();
        }
        interfaceC20681015pV.showTextToken(string);
        String strLIZ = LIZ();
        try {
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            ClipData clipDataNewPlainText = ClipData.newPlainText(strLIZ, strLIZ);
            ClipboardManager clipboardManager = uGClipboardUtils.getClipboardManager();
            UGPermissionsCert.LIZ.getClass();
            UGClipboardUtils.LIZIZ(clipboardManager, clipDataNewPlainText, UGPermissionsCert.LIZIZ);
            if (!TextUtils.isEmpty(this.LIZLLL)) {
                ShareProxyService.extService().markLocalCommand(this.LIZ.getContext(), this.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.inv1.tex60", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public AbstractC20680715pS(InterfaceC20681015pV interfaceC20681015pV) {
        this.LIZ = interfaceC20681015pV;
    }
}
