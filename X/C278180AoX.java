package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.live.model.LiveConvergeInnerUrl;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* renamed from: X.0AoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278180AoX extends SSettingKey<List<? extends LiveConvergeInnerUrl>> {
    public static final C278180AoX LIZ;

    static {
        C278180AoX c278180AoX = new C278180AoX();
        LIZ = c278180AoX;
        c278180AoX.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C278180AoX() {
        super("converge_draw_urls", new TypeToken<List<? extends LiveConvergeInnerUrl>>() { // from class: X.0AoY
        }.getType(), (Object) null);
    }
}
