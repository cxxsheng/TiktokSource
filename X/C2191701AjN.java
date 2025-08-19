package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* renamed from: X.1AjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191701AjN {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public Long LJI;
    public Long LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public Long LJIIJ;
    public String LJIIJJI = "0";

    public final HashMap<String, String> LIZ() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        String str2 = this.LIZ;
        if (str2 != null) {
            map.put("item_id", str2);
        }
        String str3 = this.LIZIZ;
        if (str3 != null) {
            map.put("playlist_id", str3);
        }
        String str4 = this.LIZJ;
        if (str4 != null) {
            map.put("author_id", str4);
        }
        String str5 = this.LIZLLL;
        if (str5 != null) {
            map.put("playlist_author_id", str5);
        }
        String str6 = this.LJ;
        if (str6 != null) {
            map.put("previous_page", str6);
        }
        if (this.LJFF) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_shoot_show", str);
        Long l = this.LJI;
        if (l != null) {
            map.put("song_cnt", String.valueOf(l.longValue()));
        }
        Long l2 = this.LJII;
        if (l2 != null) {
            map.put("gray_song_cnt", String.valueOf(l2.longValue()));
        }
        return map;
    }
}
