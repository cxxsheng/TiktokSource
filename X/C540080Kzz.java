package X;

import Y.AConsumerS179S0000000_12;
import Y.AConsumerS99S0100000_12;
import android.os.Message;
import com.ss.android.ugc.aweme.profile.api.BuildImageUrLApi;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0Kzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540080Kzz implements InterfaceC21441818ov {
    public final /* synthetic */ C540020Kzt LIZ;

    @Override // X.InterfaceC21441718ou
    public final void LIZ() {
    }

    public C540080Kzz(C540020Kzt c540020Kzt) {
        this.LIZ = c540020Kzt;
    }

    @Override // X.InterfaceC21441718ou
    public final void onFailed(String str) {
        Message messageObtainMessage = this.LIZ.LJII.obtainMessage(111);
        messageObtainMessage.obj = new Exception(str);
        this.LIZ.LJII.sendMessage(messageObtainMessage);
        C540020Kzt.LJFF();
    }

    @Override // X.InterfaceC21441818ov
    public final void onSuccess(String str) {
        final Message messageObtainMessage = this.LIZ.LJII.obtainMessage(111);
        final AvatarUri avatarUri = new AvatarUri();
        avatarUri.setUri(str);
        BuildImageUrLApi.LIZ(new C0L01(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS99S0100000_12(avatarUri, 87)).doFinally(new Action() { // from class: X.0Kzy
            @Override // io.reactivex.functions.Action
            public final void run() {
                C540080Kzz c540080Kzz = this.a;
                Message message = messageObtainMessage;
                AvatarUri avatarUri2 = avatarUri;
                c540080Kzz.getClass();
                message.obj = avatarUri2;
                c540080Kzz.LIZ.LJII.sendMessage(message);
                C540020Kzt.LJFF();
            }
        }).subscribe(new AConsumerS179S0000000_12(8), new C694602gf());
    }
}
