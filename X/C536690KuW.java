package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.teen.profile.util.TeenBDUploaderManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536690KuW implements InterfaceC536720KuZ, WeakHandler.IHandler {
    public C536640KuR a;
    public InterfaceC536710KuY b;
    public String c;

    @Override // X.InterfaceC536720KuZ
    public final void onUploadAvatar() {
    }

    public final void dismissProgressDialog() {
        C536640KuR c536640KuR = this.a;
        if (c536640KuR != null) {
            Intrinsics.checkNotNull(c536640KuR);
        }
    }

    public final void uploadAvatar() {
        String str = this.c;
        Intrinsics.checkNotNull(str);
        this.c = str;
        final C536640KuR c536640KuR = this.a;
        if (c536640KuR != null) {
            Intrinsics.checkNotNull(c536640KuR);
            InterfaceC536720KuZ interfaceC536720KuZ = c536640KuR.LIZLLL;
            if (interfaceC536720KuZ != null) {
                interfaceC536720KuZ.onUploadAvatar();
            }
            TeenBDUploaderManager.LIZIZ.LIZIZ(str, 2, false, new C0L08() { // from class: X.0KuX
                @Override // X.C0L0A
                public final void LIZ() {
                }

                @Override // X.C0L0A
                public final void onFailed(String str2) {
                    Message messageObtainMessage = c536640KuR.LIZJ.obtainMessage(111);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    messageObtainMessage.obj = new Exception(str2);
                    c536640KuR.LIZJ.sendMessage(messageObtainMessage);
                }

                @Override // X.C0L08
                public final void LIZIZ(UrlModel urlModel) {
                    Message messageObtainMessage = c536640KuR.LIZJ.obtainMessage(111);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    AvatarUri avatarUri = new AvatarUri();
                    Intrinsics.checkNotNull(urlModel);
                    avatarUri.setUri(urlModel.getUri());
                    avatarUri.setUrlList(urlModel.getUrlList());
                    messageObtainMessage.obj = avatarUri;
                    c536640KuR.LIZJ.sendMessage(messageObtainMessage);
                }
            });
        }
    }

    @Override // X.InterfaceC536720KuZ
    public final void onChooseAvatar(String str) {
        this.c = str;
        InterfaceC536710KuY interfaceC536710KuY = this.b;
        if (interfaceC536710KuY != null) {
            Intrinsics.checkNotNull(interfaceC536710KuY);
            interfaceC536710KuY.onChooseAvatarSuccess(str);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC536710KuY interfaceC536710KuY = this.b;
        if (interfaceC536710KuY != null) {
            Object obj = msg.obj;
            if (obj instanceof Exception) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Exception");
                CrashlyticsWrapper.logException((Throwable) obj2);
                InterfaceC536710KuY interfaceC536710KuY2 = this.b;
                Intrinsics.checkNotNull(interfaceC536710KuY2);
                Object obj3 = msg.obj;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.Exception");
                interfaceC536710KuY2.onAvatarUploadFailed((Exception) obj3);
                return;
            }
            if (!(obj instanceof AvatarUri)) {
                return;
            }
            Intrinsics.checkNotNull(interfaceC536710KuY);
            Object obj4 = msg.obj;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            interfaceC536710KuY.onAvatarUploadSuccess((AvatarUri) obj4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01c6, code lost:
    
        if (r1 != false) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e2  */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.dmt.ui.toast.DmtToast] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r8v12, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onActivityResult(int r17, int r18, android.content.Intent r19) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C536690KuW.onActivityResult(int, int, android.content.Intent):boolean");
    }
}
