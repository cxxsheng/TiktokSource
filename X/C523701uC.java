package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.abmock.SettingsManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01uC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C523701uC {
    public final FragmentActivity LIZ;
    public WeakReference<DuxBasicPanel> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final DuxBasicPanel LIZ() {
        WeakReference<DuxBasicPanel> weakReference = this.LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public C523701uC(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
        String stringValue = SettingsManager.getInstance().getStringValue("mute_aweme_enhance_guidance_image_url", "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-server-static-resource/douyin_familiar_mute.gif");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        this.LIZJ = stringValue;
        String stringValue2 = SettingsManager.getInstance().getStringValue("mute_aweme_enhance_guidance_title", "设置无声进入抖音");
        Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
        this.LIZLLL = stringValue2;
        String stringValue3 = SettingsManager.getInstance().getStringValue("mute_aweme_enhance_guidance_detail", "打开抖音设置首页，可设置无声进入抖音");
        Intrinsics.checkNotNullExpressionValue(stringValue3, "getStringValue(...)");
        this.LJ = stringValue3;
    }
}
