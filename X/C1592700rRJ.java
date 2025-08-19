package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel;

/* renamed from: X.0rRJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592700rRJ extends BaseStyleSettingModel<AbstractC1592780rRR> {
    public static final C1592700rRJ LIZIZ = new C1592700rRJ();
    public static final String LIZJ = "public_screen_style_audience_font_size";

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    public final String LIZJ() {
        return LIZJ;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    public final AbstractC1592930rRg LIZ() {
        float fLJIIIIZZ = C1592520rR1.LJIIIIZZ();
        if (fLJIIIIZZ == 1.15f) {
            return C1592850rRY.LIZ;
        }
        if (fLJIIIIZZ == 1.3f) {
            return C1592860rRZ.LIZ;
        }
        return C1592870rRa.LIZ;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    public final AbstractC1592930rRg LIZLLL(int i) {
        if (i != 1) {
            if (i != 2) {
                return C1592870rRa.LIZ;
            }
            return C1592860rRZ.LIZ;
        }
        return C1592850rRY.LIZ;
    }
}
