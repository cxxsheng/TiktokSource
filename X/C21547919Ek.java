package X;

import Y.ACallableS137S0200000_44;
import Y.ACallableS399S0100000_12;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21547919Ek extends AbstractC21547119Ec {
    public C2354571GzU e;
    public ViewGroup f;
    public volatile DataSource g;

    @Override // X.AbstractC21547119Ec
    public final boolean b0(C1570610qrg model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.a == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC21547119Ec
    public final void V(C1570610qrg model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C2354571GzU c2354571GzU = this.e;
        if (c2354571GzU != null) {
            c2354571GzU.LIZJ(this.f);
        }
        C2354571GzU c2354571GzU2 = this.e;
        if (c2354571GzU2 != null) {
            c2354571GzU2.release();
        }
        this.e = null;
    }

    @Override // X.AbstractC21547119Ec
    public final void W(C1570610qrg model) {
        C2354571GzU c2354571GzU;
        Intrinsics.checkNotNullParameter(model, "model");
        C2354571GzU c2354571GzU2 = this.e;
        if (c2354571GzU2 != null) {
            c2354571GzU2.LIZ(this.f);
        }
        DataSource dataSource = this.g;
        if (dataSource != null && (c2354571GzU = this.e) != null) {
            c2354571GzU.LJII(dataSource, false);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.19El] */
    @Override // X.AbstractC21547119Ec
    public final void T(final C1570610qrg model) {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(model, "model");
        FragmentActivity activity = model.d.getActivity();
        if (activity == null) {
            return;
        }
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hkr);
        C21547619Eh c21547619Eh = this.a;
        if (c21547619Eh != null && (qLiveData3 = c21547619Eh.c) != null) {
            qLiveData3.setValue(Boolean.TRUE);
        }
        if (C19779412Kf.LIZJ(activity, model.b, model.e)) {
            a0(true);
            C21547619Eh c21547619Eh2 = this.a;
            if (c21547619Eh2 != null && (qLiveData2 = c21547619Eh2.e) != null) {
                qLiveData2.setValue(1);
            }
            Task.callInBackground(new ACallableS137S0200000_44(model, this, 16));
            return;
        }
        C21547619Eh c21547619Eh3 = this.a;
        if (c21547619Eh3 != null && (qLiveData = c21547619Eh3.e) != null) {
            qLiveData.setValue(0);
        }
        Y(null, "preload_start", null);
        final FragmentActivity activity2 = model.d.getActivity();
        final String str = model.b;
        final String str2 = model.o;
        final String str3 = model.e;
        final ?? r4 = new InterfaceC19588511dg() { // from class: X.19El
            @Override // X.InterfaceC19588511dg
            public final void onSuccess() {
                this.LIZ.a0(true);
                this.LIZ.Y(1, "preload_result", null);
                C21547919Ek c21547919Ek = this.LIZ;
                C1570610qrg c1570610qrg = model;
                c21547919Ek.getClass();
                Task.callInBackground(new ACallableS137S0200000_44(c1570610qrg, c21547919Ek, 16));
            }

            @Override // X.InterfaceC19588511dg
            public final void LIZ(BaseException baseException) {
                String errorMessage;
                this.LIZ.a0(false);
                if (baseException == null || (errorMessage = baseException.getErrorMessage()) == null) {
                    errorMessage = "alphaplayer load fail";
                }
                C21547919Ek c21547919Ek = this.LIZ;
                c21547919Ek.getClass();
                ThreadUtils.runOnUiThread(new RunnableC21547219Ed(c21547919Ek, errorMessage));
                this.LIZ.Y(0, "preload_result", errorMessage);
            }
        };
        if (str != null && str.length() != 0 && activity2 != null && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            Task.callInBackground(new ACallableS399S0100000_12(activity2, 52)).continueWith(new Continuation() { // from class: X.11dc
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                    AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(str);
                    absDownloadTaskWith.savePath(C19779412Kf.LIZ(activity2));
                    absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0KCS
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            super.onSuccessed(downloadInfo);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                        }
                    });
                    absDownloadTaskWith.name(str2);
                    absDownloadTaskWith.autoDeleteAfterFailed(true);
                    absDownloadTaskWith.monitorScene("search_3d_resource");
                    absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
                    String absolutePath = C19779412Kf.LIZIZ(activity2, str3).getAbsolutePath();
                    absDownloadTaskWith.LJJIIZ = true;
                    absDownloadTaskWith.LJJIJ = absolutePath;
                    absDownloadTaskWith.LJJIIZI = true;
                    absDownloadTaskWith.LJJIJIIJI = null;
                    absDownloadTaskWith.LJIJ = null;
                    final InterfaceC19588511dg interfaceC19588511dg = r4;
                    absDownloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.11de
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            interfaceC19588511dg.onSuccess();
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            interfaceC19588511dg.LIZ(baseException);
                        }
                    });
                    return Integer.valueOf(absDownloadTaskWith.download(DownloadScene.ZIP));
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
