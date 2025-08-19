package X;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1481805kL extends ViewModel {
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final C1487805lJ e = new C1487805lJ();
    public String f = "";
    public String g = "";
    public String h = "";

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.e.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a.setValue(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.05kM] */
    public final void Yk1() {
        String queryParameter = Uri.parse(this.f).getQueryParameter(Constants.APP_ID);
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.length() == 0) {
            Zk1(3, "当前账号不在白名单中，无法进入直播场景调试");
        } else {
            if (this.e.LIZ(queryParameter, new InterfaceC1487905lK() { // from class: X.05kM
                @Override // X.InterfaceC1487905lK
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.LIZ.Zk1(0, "未知错误");
                }

                @Override // X.InterfaceC1487905lK
                public final void onSuccess(int i, String tipMsg) {
                    Intrinsics.checkNotNullParameter(tipMsg, "tipMsg");
                    if (i == 1) {
                        this.LIZ.e.getClass();
                        if (AccountProxyService.userService().getCurUser().isSecret()) {
                            if (tipMsg.length() <= 0) {
                                tipMsg = "我们会先进行开播认证流程，若通过则开始调试。调试过程会以本账号开播，私密状态下互相关注的「调试成员」可进入直播间。若尚未通过开播认证，请遵循引导完成开播认证后再进入调试。";
                            }
                        } else {
                            tipMsg = "当前账号并非私密账号，会导致直播调试过程公开，需要将账号设置成私密状态后方可开播调试";
                        }
                    } else if (tipMsg.length() <= 0) {
                        tipMsg = "当前账号不在白名单中，无法进入直播场景调试";
                    }
                    this.LIZ.Zk1(i, tipMsg);
                }
            })) {
                return;
            }
            Zk1(0, "未知错误");
        }
    }

    public final void Zk1(int i, String str) {
        this.a.setValue(Integer.valueOf(i));
        this.b.setValue(str);
    }
}
