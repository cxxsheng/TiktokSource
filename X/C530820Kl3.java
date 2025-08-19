package X;

import Y.AConsumerS179S0000000_12;
import Y.AOSubscribeS194S0300000_12;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.BizSceneEnum;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: X.0Kl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C530820Kl3 implements InterfaceC500140Jcf {
    public final /* synthetic */ HostUploadMultiFileWithProgressAbility LIZ;

    public /* synthetic */ C530820Kl3(HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility) {
        this.LIZ = hostUploadMultiFileWithProgressAbility;
    }

    public final void LIZ(ArrayList arrayList, ArrayList arrayList2, final String str, String str2) {
        final String str3;
        final HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility = this.LIZ;
        hostUploadMultiFileWithProgressAbility.getClass();
        if (str2.equals("photo_select")) {
            str3 = "album";
        } else {
            str3 = "camera";
        }
        if (C619602Nb.LIZIZ(arrayList) || C619602Nb.LIZIZ(arrayList2)) {
            if (hostUploadMultiFileWithProgressAbility.LJJIIZ && (hostUploadMultiFileWithProgressAbility.LJJIJ.equals(BizSceneEnum.EC_WRITE_COMMENT.getScene()) || hostUploadMultiFileWithProgressAbility.LJJIJ.equals(BizSceneEnum.EC_ADD_COMMENT.getScene()) || hostUploadMultiFileWithProgressAbility.LJJIJ.equals(BizSceneEnum.EC_INSTANT_ADD_COMMENT.getScene()))) {
                RunnableC530860Kl7 runnableC530860Kl7 = new RunnableC530860Kl7(hostUploadMultiFileWithProgressAbility, arrayList, arrayList2, str, str3);
                hostUploadMultiFileWithProgressAbility.LJJIJIIJI = runnableC530860Kl7;
                runnableC530860Kl7.run();
            } else {
                Disposable disposable = hostUploadMultiFileWithProgressAbility.LJJI;
                if (disposable != null && !disposable.isDisposed()) {
                    hostUploadMultiFileWithProgressAbility.LJJI.dispose();
                }
                hostUploadMultiFileWithProgressAbility.LJJI = Observable.create(new AOSubscribeS194S0300000_12(hostUploadMultiFileWithProgressAbility, arrayList, arrayList2, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0Kl4
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) throws JSONException {
                        HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility2 = hostUploadMultiFileWithProgressAbility;
                        String str4 = str;
                        String str5 = str3;
                        C530840Kl5 c530840Kl5 = (C530840Kl5) obj;
                        hostUploadMultiFileWithProgressAbility2.getClass();
                        hostUploadMultiFileWithProgressAbility2.LJIIIIZZ(c530840Kl5.LIZ, c530840Kl5.LIZIZ, str4, str5, Boolean.FALSE);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("copyFileAndUpload, copy success, image paths: ");
                        sb.append(c530840Kl5.LIZ);
                        sb.append(", video paths: ");
                        sb.append(c530840Kl5.LIZIZ);
                        ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
                    }
                }, new AConsumerS179S0000000_12(4));
            }
        }
    }
}
