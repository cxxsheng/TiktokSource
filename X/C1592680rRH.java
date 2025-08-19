package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592680rRH extends BaseStyleSettingModel<AbstractC1592790rRS> {
    public static final C1592680rRH LIZIZ = new C1592680rRH();
    public static final String LIZJ = "public_screen_style_audience_height";

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    public final AbstractC1592930rRg LIZ() {
        return C1592900rRd.LIZ;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    public final String LIZJ() {
        return LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final AbstractC1592790rRS LIZIZ() {
        int i;
        T tLIZ = new PluginProperty("audience_public_screen_setting_saved", Boolean.FALSE).LIZ();
        Intrinsics.checkNotNullExpressionValue(tLIZ, "getValue(...)");
        if (!((Boolean) tLIZ).booleanValue()) {
            String str = InterfaceC1584170rDY.LIZIZ.LIZ().get("public_screen_operate_freq");
            if (str == null) {
                str = "0";
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                i = new SettingKey<C1592810rRU>() { // from class: X.0rRT
                    {
                        new C1592810rRU();
                        new C1592810rRU();
                    }
                }.getValue().LIZLLL;
            } else if (Intrinsics.areEqual(str, "3")) {
                i = new SettingKey<C1592810rRU>() { // from class: X.0rRT
                    {
                        new C1592810rRU();
                        new C1592810rRU();
                    }
                }.getValue().LIZIZ;
            } else {
                i = new SettingKey<C1592810rRU>() { // from class: X.0rRT
                    {
                        new C1592810rRU();
                        new C1592810rRU();
                    }
                }.getValue().LIZJ;
            }
            if (i != 1) {
                if (i != 2) {
                    return C1592890rRc.LIZ;
                }
                return C1592880rRb.LIZ;
            }
            return C1592900rRd.LIZ;
        }
        return (AbstractC1592790rRS) super.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel
    public final AbstractC1592930rRg LIZLLL(int i) {
        if (i != 1) {
            if (i != 2) {
                return C1592890rRc.LIZ;
            }
            return C1592880rRb.LIZ;
        }
        return C1592900rRd.LIZ;
    }
}
