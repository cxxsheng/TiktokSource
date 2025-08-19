package X;

import com.bytedance.applog.IDataObserver;
import org.json.JSONObject;

/* renamed from: X.19tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21726519tk implements IDataObserver {
    public static volatile C21726519tk LIZ;

    @Override // com.bytedance.applog.IDataObserver
    public final void onAbVidsChange(String str, String str2) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
    }

    public static C21726519tk LIZ() {
        if (LIZ == null) {
            synchronized (C21726519tk.class) {
                if (LIZ == null) {
                    LIZ = new C21726519tk();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onIdLoaded(String str, String str2, String str3) {
        C462740HyX.LIZJ("DataObserver", "SchemeClipboardChecker doReCheck onIdLoaded");
        C21724219tN.LJI().LJFF(C21724219tN.LIZ, C21724219tN.LIZIZ, true);
    }

    @Override // com.bytedance.applog.IDataObserver
    public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        if (z) {
            C462740HyX.LIZJ("DataObserver", "SchemeClipboardChecker doReCheck onRemoteIdGet");
            C21724219tN.LJI().LJFF(C21724219tN.LIZ, C21724219tN.LIZIZ, true);
        }
    }
}
