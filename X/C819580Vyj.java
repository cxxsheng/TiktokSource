package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Vyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819580Vyj {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public int LJIIIZ = -1;

    public final Map<String, String> LIZ() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            map.put("birthday", this.LIZIZ);
        }
        int i = this.LIZJ;
        if (i != 0) {
            map.put("birthday_hide_level", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.LIZ)) {
            map.put("nickname", this.LIZ);
        }
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            map.put("gender", this.LIZLLL);
        }
        String str = this.LJ;
        if (str != null) {
            map.put("signature", str);
        }
        if (!TextUtils.isEmpty(this.LJFF)) {
            map.put("unique_id", this.LJFF);
        }
        if (!TextUtils.isEmpty(this.LJI)) {
            map.put("avatar_uri", this.LJI);
            if (!TextUtils.isEmpty(this.LJII)) {
                map.put("avatar_origin_uri", this.LJII);
            }
        }
        if (!TextUtils.isEmpty(null)) {
            map.put("school_name", null);
        }
        if (!TextUtils.isEmpty(null)) {
            map.put("college_name", null);
        }
        if (!TextUtils.isEmpty(null)) {
            map.put("enroll_year", null);
        }
        if (!TextUtils.isEmpty(null)) {
            map.put("poi_id", null);
        }
        if (!TextUtils.isEmpty(null)) {
            map.put("iso_country_code", null);
        }
        int i2 = this.LJIIIZ;
        if (i2 != -1) {
            map.put("age_level", String.valueOf(i2));
        }
        map.put("school_type", String.valueOf(0));
        map.put("show_gender_strategy", String.valueOf(this.LJIIIIZZ));
        map.put("is_binded_weibo", String.valueOf(0));
        return map;
    }

    public final void LIZIZ(AvatarUri avatarUri) {
        String uri;
        String secureFrameUri = null;
        if (avatarUri == null) {
            uri = null;
        } else {
            uri = avatarUri.getUri();
        }
        this.LJI = uri;
        if (avatarUri != null) {
            secureFrameUri = avatarUri.getSecureFrameUri();
        }
        this.LJII = secureFrameUri;
    }
}
