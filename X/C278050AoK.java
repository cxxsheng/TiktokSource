package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.live.model.LiveDrawerUrl;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* renamed from: X.0AoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278050AoK extends SSettingKey<List<? extends LiveDrawerUrl>> {
    public static final C278050AoK LIZ = new C278050AoK();

    public C278050AoK() {
        super("feed_drawer_urls", new TypeToken<List<? extends LiveDrawerUrl>>() { // from class: X.0AoL
        }.getType(), (Object) null);
    }
}
