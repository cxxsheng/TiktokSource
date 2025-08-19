package X;

import android.os.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.teen.profile.util.TeenBDUploaderManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC537190KvK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C537200KvL b;

    public RunnableC537190KvK(String str, C537200KvL c537200KvL) {
        this.a = str;
        this.b = c537200KvL;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TeenBDUploaderManager teenBDUploaderManager = TeenBDUploaderManager.LIZIZ;
        TeenBDUploaderManager teenBDUploaderManager2 = TeenBDUploaderManager.LIZIZ;
        String str = this.a;
        final C537200KvL c537200KvL = this.b;
        teenBDUploaderManager2.LIZIZ(str, 2, false, new C0L08() { // from class: X.0KvJ
            @Override // X.C0L0A
            public final void LIZ() {
            }

            @Override // X.C0L0A
            public final void onFailed(String str2) {
                Message messageObtainMessage = c537200KvL.a.obtainMessage(111);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.obj = new Exception(str2);
                c537200KvL.a.sendMessage(messageObtainMessage);
            }

            @Override // X.C0L08
            public final void LIZIZ(UrlModel urlModel) {
                Message messageObtainMessage = c537200KvL.a.obtainMessage(111);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                AvatarUri avatarUri = new AvatarUri();
                Intrinsics.checkNotNull(urlModel);
                avatarUri.setUri(urlModel.getUri());
                avatarUri.setUrlList(urlModel.getUrlList());
                messageObtainMessage.obj = avatarUri;
                c537200KvL.a.sendMessage(messageObtainMessage);
            }
        });
    }
}
