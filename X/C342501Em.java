package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.LargeFontConfig;

@ABKey("view_zoom_mode_config")
/* renamed from: X.01Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342501Em {
    public static final boolean LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;

    static {
        boolean z;
        Integer numLIZ;
        int iIntValue = 0;
        LargeFontConfig largeFontConfig = new LargeFontConfig(0, 1, new C01KW(0));
        int iIntValue2 = 1;
        LargeFontConfig largeFontConfig2 = (LargeFontConfig) ABManager.getInstance().getValueSafely(true, "view_zoom_mode_config", 31744, LargeFontConfig.class, largeFontConfig);
        if (largeFontConfig2 != null) {
            largeFontConfig = largeFontConfig2;
        }
        Integer enable = largeFontConfig.getEnable();
        if (enable != null && enable.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        Integer homepageZoomType = largeFontConfig.getHomepageZoomType();
        if (homepageZoomType != null) {
            iIntValue2 = homepageZoomType.intValue();
        }
        LIZIZ = iIntValue2;
        C01KW controlParams = largeFontConfig.getControlParams();
        if (controlParams != null && (numLIZ = controlParams.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        }
        LIZJ = iIntValue;
    }
}
