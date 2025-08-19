package X;

import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;

/* renamed from: X.0q5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540850q5g extends BaseBulletService implements ISettingService {
    @Override // com.bytedance.ies.bullet.service.base.ISettingService
    public final BulletSettings provideBulletSettings() {
        BulletSettings bulletSettings;
        C1540860q5h c1540860q5hLIZ;
        RifleSettingManager.LIZJ.getClass();
        RifleSettingManager rifleSettingManagerLIZ = C453280HjH.LIZ();
        synchronized (rifleSettingManagerLIZ) {
            bulletSettings = new BulletSettings();
            C1541180q6D c1541180q6DLIZIZ = rifleSettingManagerLIZ.LIZ.LIZIZ();
            if (c1541180q6DLIZIZ != null && (c1540860q5hLIZ = c1541180q6DLIZIZ.LIZ()) != null) {
                bulletSettings.setEnableAutoPlayBGMParam(c1540860q5hLIZ.LIZ());
            }
        }
        return bulletSettings;
    }
}
