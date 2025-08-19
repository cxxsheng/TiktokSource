package X;

import android.os.Message;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.ttuploader.BDUploaderManager;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.0KvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class RunnableC537260KvR implements Runnable {
    public final /* synthetic */ C537270KvS a;
    public final /* synthetic */ String b;

    public /* synthetic */ RunnableC537260KvR(C537270KvS c537270KvS, String str) {
        this.a = c537270KvS;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final C537270KvS c537270KvS = this.a;
        final String str = this.b;
        c537270KvS.getClass();
        c537270KvS.e = System.currentTimeMillis();
        BDUploaderManager.LIZIZ.LIZIZ(str, 2, false, new InterfaceC21441818ov() { // from class: X.0KvQ
            @Override // X.InterfaceC21441718ou
            public final void LIZ() {
            }

            @Override // X.InterfaceC21441718ou
            public final void onFailed(String str2) {
                Message messageObtainMessage = c537270KvS.a.obtainMessage(111);
                messageObtainMessage.obj = new Exception(str2);
                c537270KvS.a.sendMessage(messageObtainMessage);
            }

            @Override // X.InterfaceC21441818ov
            public final void onSuccess(String str2) {
                Message messageObtainMessage = c537270KvS.a.obtainMessage(111);
                AvatarUri avatarUri = new AvatarUri();
                avatarUri.setUri(str2);
                avatarUri.setLocalUrlList(new ArrayList(Collections.singletonList(str)));
                messageObtainMessage.obj = avatarUri;
                c537270KvS.a.sendMessage(messageObtainMessage);
            }
        });
    }
}
