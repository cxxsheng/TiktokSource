package X;

import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.google.gson.Gson;

/* renamed from: X.06gX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1713006gX {
    public static volatile C1713006gX LIZ;

    public final ILiveActionHandler LIZ() {
        return (ILiveActionHandler) C19845312e0.LIZIZ(ILiveActionHandler.class);
    }

    public final C04T1 LIZIZ() {
        return (C04T1) C19845312e0.LIZIZ(C04T1.class);
    }

    public final Gson LIZJ() {
        return (Gson) C19845312e0.LIZIZ(Gson.class);
    }

    public final ILiveRecordService LJ() {
        return (ILiveRecordService) C19845312e0.LIZIZ(ILiveRecordService.class);
    }

    public final InterfaceC1795706ts LJFF() {
        return (InterfaceC1795706ts) C19845312e0.LIZIZ(InterfaceC1795706ts.class);
    }

    public static C1713006gX LIZLLL() {
        if (LIZ == null) {
            synchronized (C1713006gX.class) {
                if (LIZ == null) {
                    LIZ = new C1713006gX();
                }
            }
        }
        return LIZ;
    }
}
