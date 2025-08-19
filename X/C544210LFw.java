package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigBean;
import kotlin.collections.ArraysKt___ArraysKt;

@SettingsKey("openplatform_config")
/* renamed from: X.0LFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544210LFw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        OpenConfigBean openConfigBean = (OpenConfigBean) SettingsManager.getInstance().getValueSafely("openplatform_config", OpenConfigBean.class, null);
        if (openConfigBean == null) {
            openConfigBean = new OpenConfigBean(new int[]{10, 13005}, new C0LG0());
        }
        return ArraysKt___ArraysKt.contains(openConfigBean.getSupportAnchors(), i);
    }
}
