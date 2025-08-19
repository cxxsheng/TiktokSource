package X;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.google.gson.JsonObject;
import java.util.Map;

/* renamed from: X.0jhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295130jhM implements InterfaceC1295030jhC, IService {
    public static volatile C1295130jhM a;

    @Override // X.InterfaceC1295030jhC
    public final Map<String, String> getSettingExtraParams() {
        return C14OE.a.getSettingExtraParams();
    }

    public static InterfaceC1295030jhC LIZIZ() {
        if (a == null) {
            synchronized (C1295130jhM.class) {
                if (a == null) {
                    a = new C1295130jhM();
                }
            }
        }
        return a;
    }

    @Override // X.InterfaceC1295030jhC
    public final boolean updateSettings(Context context, JsonObject jsonObject) {
        C14OE.LIZIZ(context, jsonObject);
        return true;
    }
}
