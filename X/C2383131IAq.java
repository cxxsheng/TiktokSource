package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("visual_search_image_guide_config_scan")
/* renamed from: X.1IAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383131IAq {
    public static final C2383111IAo LIZ;

    static {
        C2383111IAo c2383111IAo = new C2383111IAo(300, new C2383121IAp("点击搜索图片", "点击搜图片", "点击搜图"), 7, 10000);
        C2383111IAo c2383111IAo2 = (C2383111IAo) ABManager.getInstance().getValueSafely(true, "visual_search_image_guide_config_scan", 31744, C2383111IAo.class, c2383111IAo);
        if (c2383111IAo2 != null) {
            c2383111IAo = c2383111IAo2;
        }
        LIZ = c2383111IAo;
    }
}
