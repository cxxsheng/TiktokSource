package X;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.google.gson.JsonObject;
import java.util.Map;

/* renamed from: X.0jhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public interface InterfaceC1295030jhC extends IService {
    Map<String, String> getSettingExtraParams();

    boolean updateSettings(Context context, JsonObject jsonObject);
}
