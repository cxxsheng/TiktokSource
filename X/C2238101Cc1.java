package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.1Cc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2238101Cc1 {
    public final boolean LIZ;
    public final InterfaceC2238131Cc4 LIZIZ;

    public C2238101Cc1(boolean z, C2238121Cc3 c2238121Cc3) throws Throwable {
        this.LIZ = z;
        this.LIZIZ = c2238121Cc3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shake_settings, send ShakeRequest open =");
        sb.append(z);
        sb.append(",scene=");
        sb.append("SettingCommonProtocolActivity_switch");
        ALog.i("f2f_shake", StringBuilderCache.release(sb));
        Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.1Cbz
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                int i;
                try {
                    if (this.LIZ.LIZ) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    singleEmitter.onSuccess(PushSettingsApiManager.LJII("shake_status", i));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$ShakeRequest$2", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    singleEmitter.tryOnError(e);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.1Cc2
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                DmtToast.makeNegativeToast(((C2238121Cc3) this.a.LIZIZ).LIZIZ, R.string.__res_0x7f115484).show();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shake_settings, send ShakeRequest finish, update kv=");
                sb2.append(this.a.LIZ);
                sb2.append(",scene=");
                this.a.getClass();
                sb2.append("SettingCommonProtocolActivity_switch");
                ALog.i("f2f_shake", StringBuilderCache.release(sb2));
                C1465205hf.LIZLLL.LIZLLL(Integer.valueOf(!this.a.LIZ ? 1 : 0), AccountProxyService.userService().getCurUser().getUid());
                C2238121Cc3 c2238121Cc32 = (C2238121Cc3) this.a.LIZIZ;
                c2238121Cc32.LIZIZ.n.setChecked(c2238121Cc32.LIZ);
                EventBusWrapper.post(new C1465305hg(c2238121Cc32.LIZ));
            }
        });
    }
}
