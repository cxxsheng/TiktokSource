package X;

import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.HashMap;

/* renamed from: X.13Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20060213Uf implements InterfaceC20060313Ug {
    public final HashMap<IVideoPreloadManager.Type, IPreloader> LIZ = new HashMap<>();

    public final synchronized IPreloader LIZ(IVideoPreloadManager.Type type) {
        IVideoPreloadManager.Type type2;
        if (type != null) {
            type2 = type;
        } else {
            type2 = IVideoPreloadManager.Type.MediaLoader;
        }
        if (this.LIZ.containsKey(type)) {
            return this.LIZ.get(type);
        }
        IPreloader iPreloader = (IPreloader) ServiceManager.getCompatService(type2.type);
        if (!PlayerSettingCenter.getInitAppInfoDelay() && iPreloader != null) {
            iPreloader.LJJLIIIIJ();
        }
        this.LIZ.put(type2, iPreloader);
        return iPreloader;
    }
}
