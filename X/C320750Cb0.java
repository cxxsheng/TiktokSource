package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.EffectPanelCategory;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("social_camera_effect_config")
/* renamed from: X.0Cb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320750Cb0 {

    @Group(isDefault = true)
    public static final C0CXS LIZ = new C0CXS("", CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap());
    public static final List<EffectPanelCategory> LIZIZ = new ArrayList();

    public static C0CXS LIZ() {
        return (C0CXS) SettingsManager.getInstance().getValueSafely("social_camera_effect_config", C0CXS.class, LIZ);
    }
}
