package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey(preciseExperiment = true, value = "ad_recommendation_entrance")
/* renamed from: X.0Ujx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784940Ujx {
    public static final C784940Ujx LIZ = new C784940Ujx();

    @Group(isDefault = true)
    public static final C784930Ujw LIZIZ = new C784930Ujw(Boolean.FALSE, Boolean.FALSE, "了解与管理广告推送", null);

    public static C784930Ujw LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C784930Ujw c784930Ujw = LIZIZ;
        C784930Ujw c784930Ujw2 = (C784930Ujw) aBManager.getValueSafely(true, "ad_recommendation_entrance", 31744, C784930Ujw.class, c784930Ujw);
        if (c784930Ujw2 != null) {
            return c784930Ujw2;
        }
        return c784930Ujw;
    }
}
