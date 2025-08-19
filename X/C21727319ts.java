package X;

import com.bytedance.applog.IDataObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.19ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21727319ts implements IDataObserver {
    public static volatile C21727319ts LIZ;

    @Override // com.bytedance.applog.IDataObserver
    public final void onAbVidsChange(String str, String str2) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
    }

    public static C21727319ts LIZ() {
        if (LIZ == null) {
            synchronized (C21727319ts.class) {
                if (LIZ == null) {
                    LIZ = new C21727319ts();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onIdLoaded(String str, String str2, String str3) {
        C462740HyX.LIZ("DeviceIdObserver", "HuaWeiReferrerHelper getReferrerAndUpload onIdLoaded");
        C462750HyY.LIZ(new Runnable() { // from class: X.19tt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21729319uC.LIZ.LIZ(C21722719t8.LIZ());
            }
        });
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        if (z) {
            C462740HyX.LIZ("DeviceIdObserver", "HuaWeiReferrerHelper getReferrerAndUpload onRemoteIdGet");
            C462750HyY.LIZ(new Runnable() { // from class: X.19tu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21729319uC.LIZ.LIZ(C21722719t8.LIZ());
                }
            });
        }
    }
}
