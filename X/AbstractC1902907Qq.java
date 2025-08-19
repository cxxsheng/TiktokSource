package X;

import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1902907Qq implements InterfaceC1903107Qs {
    public InterfaceC1903307Qu a;
    public final InterfaceC1903207Qt b = ((IScreenRotateService) ServiceManager.LJIIJ(IScreenRotateService.class)).entranceVisibleNotify();
    public final CompositeDisposable c = new CompositeDisposable();

    public void LIZLLL(InterfaceC1903307Qu session) {
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // X.InterfaceC1903107Qs
    public void onUnload() {
        this.c.clear();
    }

    @Override // X.InterfaceC1903107Qs
    public boolean LIZJ(IRotateEntrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        return true;
    }

    @Override // X.InterfaceC1903107Qs
    public final void LIZ(InterfaceC1903307Qu session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        LIZLLL(session);
    }
}
