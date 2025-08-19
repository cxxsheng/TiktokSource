package X;

import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* renamed from: X.13Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20048013Pn implements C13O8 {
    public static final C20048013Pn LIZ = new C20048013Pn();
    public static final boolean LIZIZ = PlayerSettingCenter.getEnableProcessUrlCache().booleanValue();
    public static final LimitSizeLinkedHashMap<String, String> LIZJ = new LimitSizeLinkedHashMap<>(100);

    public final String LIZ(String str) {
        String strLJ = C20050113Qi.LIZ(str).LJ();
        if (strLJ != null && LIZIZ) {
            synchronized (this) {
                if (str != null) {
                    LIZJ.put(str, strLJ);
                }
            }
        }
        return strLJ;
    }
}
