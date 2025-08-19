package X;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import cn.everphoto.onekey.ScanState;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.base.LoadingBaseViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674360QQl extends LoadingBaseViewModel {
    public InterfaceC674390QQo A;
    public int B;
    public final MutableLiveData<String> C;
    public final MutableLiveData D;
    public final MutableLiveData<ScanState> z;

    @Override // com.ss.android.ugc.aweme.tools.moment.smartvideo.base.LoadingBaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        InterfaceC674390QQo interfaceC674390QQo = this.A;
        if (interfaceC674390QQo != null) {
            interfaceC674390QQo.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C674360QQl(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.z = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.C = mutableLiveData;
        this.D = mutableLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0TgW] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(java.util.ArrayList<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r37, cn.everphoto.model.MusicInfo r38) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C674360QQl.Yk1(java.util.ArrayList, cn.everphoto.model.MusicInfo):void");
    }
}
