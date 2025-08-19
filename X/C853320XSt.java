package X;

import com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgServiceImpl;
import com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853320XSt implements IHomeSyncMsgService {
    public static final C853320XSt LIZIZ = new C853320XSt();
    public final /* synthetic */ IHomeSyncMsgService LIZ = HomeSyncMsgServiceImpl.LJ();

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final void LIZ(InterfaceC852610XQa manager, String string) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(string, "string");
        this.LIZ.LIZ(manager, string);
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final Map<String, InterfaceC852610XQa> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService
    public final InterfaceC852610XQa LIZLLL(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        return this.LIZ.LIZLLL(biz);
    }
}
