package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.audio.ThemeShowArea;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.0oX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480930oX2 implements InterfaceC2295071Eli {
    public final /* synthetic */ C1480900oWz LIZ;

    @Override // X.InterfaceC2295071Eli
    public final /* synthetic */ void LJ(Drawable drawable, String str) {
        C1480990oX8.LIZIZ(drawable, str);
    }

    @Override // X.InterfaceC2295071Eli
    public final /* synthetic */ void LJFF(String str, String str2, String str3) {
        C1480990oX8.LIZ(str, str2, str3);
    }

    public C1480930oX2(C1480900oWz c1480900oWz) {
        this.LIZ = c1480900oWz;
    }

    @Override // X.InterfaceC2295071Eli
    public final void LIZJ(Throwable th) {
        ALogger.e("ImagePicker", "CustomThemeCropFragment callback error", th);
    }

    @Override // X.InterfaceC2295071Eli
    public final void LIZ(boolean z) {
        if (z) {
            C1480900oWz c1480900oWz = this.LIZ;
            C1480860oWv.LJIIJJI(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40003, C1480860oWv.LIZ, null);
        } else {
            this.LIZ.LJIILL();
        }
    }

    @Override // X.InterfaceC2295071Eli
    public final void LIZIZ(String str, ThemeShowArea themeShowArea, C1481060oXF c1481060oXF) {
        C1480900oWz c1480900oWz = this.LIZ;
        c1480900oWz.LJIILLIIL(str, (String) ((HashMap) c1480900oWz.LJIIL).remove(c1480900oWz.LJFF), themeShowArea, c1481060oXF);
    }

    @Override // X.InterfaceC2295071Eli
    public final void LIZLLL(File file, C0QAJ c0qaj, int i) {
        String str;
        if (this.LIZ.LJIILLIIL != null) {
            HashMap map = new HashMap();
            if (this.LIZ.LJIILLIIL.isPreviewScene()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_live", str);
            map.put(Scene.SCENE_SERVICE, "cover_cut");
            map.put("live_type", this.LIZ.LJIILLIIL.getLiveType());
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZ.LJIIZILJ));
            C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_bhv_monitor", map, new Object[0]);
        }
        if (file.exists()) {
            C1480900oWz c1480900oWz = this.LIZ;
            String absolutePath = file.getAbsolutePath();
            c1480900oWz.getClass();
            if (!C1480900oWz.LJIIIZ(-1, -1, 20971520, absolutePath)) {
                C1480900oWz c1480900oWz2 = this.LIZ;
                C1480860oWv.LJIIJJI(c1480900oWz2.LIZ, c1480900oWz2.LIZJ, 40003, C1480860oWv.LIZ, null);
            }
            C1480900oWz c1480900oWz3 = this.LIZ;
            String absolutePath2 = file.getAbsolutePath();
            C1480900oWz c1480900oWz4 = this.LIZ;
            c1480900oWz3.LJIILLIIL(absolutePath2, (String) ((HashMap) c1480900oWz4.LJIIL).remove(c1480900oWz4.LJFF), null, c0qaj);
            ALogger.i("ImagePicker", "startCustomThemeCropFragment:onPicked");
        }
    }
}
