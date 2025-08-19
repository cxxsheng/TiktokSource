package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537200KvL implements WeakHandler.IHandler {
    public final WeakHandler a;
    public InterfaceC537210KvM b;
    public int c;
    public String d;

    public C537200KvL() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "TeenProfileCoverPresenter_<init>_mHandler");
        this.a = weakHandler;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC537210KvM interfaceC537210KvM = this.b;
        if (interfaceC537210KvM != null) {
            Object obj = msg.obj;
            if (obj instanceof Exception) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
                int i = this.c;
                if (i < 4 && !(msg.obj instanceof ApiServerException)) {
                    int i2 = i + 1;
                    this.c = i2;
                    Worker.postMain(new RunnableC537190KvK(this.d, this), (i2 << 1) * 1000);
                    return;
                }
                Object obj2 = msg.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Exception");
                CrashlyticsWrapper.logException((Throwable) obj2);
                InterfaceC537210KvM interfaceC537210KvM2 = this.b;
                Intrinsics.checkNotNull(interfaceC537210KvM2);
                Object obj3 = msg.obj;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.Exception");
                interfaceC537210KvM2.LJJIJLIJ((Exception) obj3);
                return;
            }
            if (obj instanceof AvatarUri) {
                Intrinsics.checkNotNull(interfaceC537210KvM);
                Object obj4 = msg.obj;
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
                interfaceC537210KvM.LJJIIZI((AvatarUri) obj4);
            }
        }
    }
}
