package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.update.settings.FavoriteSettingStruct;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("favorite_on_item_permission")
/* renamed from: X.0FrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407240FrD {

    @Group
    public static final FavoriteSettingStruct LIZ = FavoriteSettingStruct.LJIILIIL;
    public static final FavoriteSettingStruct LIZIZ;

    static {
        FavoriteSettingStruct favoriteSettingStruct;
        try {
            Object value = SettingsManager.getInstance().getValue("favorite_on_item_permission", FavoriteSettingStruct.class);
            Intrinsics.checkNotNull(value);
            favoriteSettingStruct = (FavoriteSettingStruct) value;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.set1.FavoriteItemSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            favoriteSettingStruct = LIZ;
        }
        LIZIZ = favoriteSettingStruct;
    }

    @JvmStatic
    public static final String LIZ(String key, String defaultString) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultString, "defaultString");
        String str = (String) ((Map) LIZIZ.LJIIL.getValue()).get(key);
        if (!TextUtils.isEmpty(str) && str != null) {
            return str;
        }
        return defaultString;
    }
}
