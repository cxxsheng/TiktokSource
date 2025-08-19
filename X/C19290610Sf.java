package X;

import O.O;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.util.TabStayDurationMobHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.10Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19290610Sf {
    public final boolean LIZ;
    public final Map<String, ProfileSchemaKey> LIZIZ = new LinkedHashMap();
    public String LIZJ;
    public C19280010Od LIZLLL;
    public final HashMap<ProfileSchemaKey, String> LJ;
    public final HashMap<ProfileSchemaKey, Integer> LJFF;
    public final HashMap<String, String> LJI;
    public final HashMap<String, String> LJII;
    public User LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public Aweme LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public long LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public String LJIJI;
    public final C930920aDv LJIJJ;
    public final TabStayDurationMobHelper LJIJJLI;
    public String LJIL;

    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.toMutableMap(this.LJII);
    }

    public final Map<String, String> LJ() {
        return MapsKt__MapsKt.toMap(this.LJI);
    }

    public final void LJFF() {
        Aweme aweme;
        String str = this.LJ.get(ProfileSchemaKey.ENTER_AWEME_ID);
        if (StringUtilKt.isNotNullOrEmpty(str) && ((aweme = this.LJIIL) == null || !C1020003s3.LIZ(aweme.getAid(), str))) {
            LJII(AwemeService.LJIJI().getAwemeById(str));
        }
        HashMap<ProfileSchemaKey, String> map = this.LJ;
        ProfileSchemaKey profileSchemaKey = ProfileSchemaKey.ENTER_FROM;
        String str2 = "";
        if (map.containsKey(profileSchemaKey)) {
            String str3 = this.LJ.get(profileSchemaKey);
            if (str3 == null) {
                str3 = "";
            }
            this.LJIIIZ = str3;
        }
        HashMap<ProfileSchemaKey, String> map2 = this.LJ;
        ProfileSchemaKey profileSchemaKey2 = ProfileSchemaKey.PREVIOUS_PAGE;
        if (map2.containsKey(profileSchemaKey2)) {
            String str4 = this.LJ.get(profileSchemaKey2);
            if (str4 == null) {
                str4 = "";
            }
            this.LJIIJJI = str4;
        }
        HashMap<ProfileSchemaKey, String> map3 = this.LJ;
        ProfileSchemaKey profileSchemaKey3 = ProfileSchemaKey.TARGET_LANDING_TAB;
        if (map3.containsKey(profileSchemaKey3)) {
            String str5 = this.LJ.get(profileSchemaKey3);
            if (str5 == null) {
                str5 = "";
            }
            this.LJIILLIIL = str5;
        }
        HashMap<ProfileSchemaKey, String> map4 = this.LJ;
        ProfileSchemaKey profileSchemaKey4 = ProfileSchemaKey.ENTER_METHOD;
        if (map4.containsKey(profileSchemaKey4)) {
            String str6 = this.LJ.get(profileSchemaKey4);
            if (str6 != null) {
                str2 = str6;
            }
            this.LJIIJ = str2;
        }
    }

    public final int LIZJ(ProfileSchemaKey key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.LJFF.containsKey(key) || (num = this.LJFF.get(key)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final String LIZLLL(ProfileSchemaKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJ.containsKey(key)) {
            return this.LJ.get(key);
        }
        return null;
    }

    public final void LJII(Aweme aweme) {
        String str = "";
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid != null) {
                str = aid;
            }
            this.LJIILIIL = str;
            this.LJIILJJIL = String.valueOf(aweme.getAwemeType());
        } else {
            this.LJIILIIL = "";
            this.LJIILJJIL = "";
        }
        this.LJIIL = aweme;
    }

    public final void LIZ(ProfileSchemaKey key) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJFF.containsKey(key)) {
            HashMap<ProfileSchemaKey, Integer> map = this.LJFF;
            Integer num = map.get(key);
            if (num != null) {
                iIntValue = num.intValue() + 1;
            } else {
                iIntValue = 0;
            }
            map.put(key, Integer.valueOf(iIntValue));
            return;
        }
        this.LJFF.put(key, 1);
    }

    public C19290610Sf(boolean z) {
        this.LIZ = z;
        for (ProfileSchemaKey profileSchemaKey : ProfileSchemaKey.values()) {
            this.LIZIZ.put(profileSchemaKey.getKeyStr(), profileSchemaKey);
        }
        this.LIZJ = "";
        this.LIZLLL = new C19280010Od();
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
        this.LJI = new HashMap<>();
        this.LJII = new HashMap<>();
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILL = -1L;
        this.LJIILLIIL = "";
        this.LJIIZILJ = -1;
        this.LJIJ = -1;
        this.LJIJI = "";
        this.LJIJJ = new C930920aDv();
        this.LJIJJLI = new TabStayDurationMobHelper(this.LIZ);
    }

    public final void LJI(Bundle bundle) {
        Aweme awemeById;
        if (bundle != null) {
            String string = bundle.getString("BUNDLE_TAG_SCHEMA", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LJIIIIZZ(string);
            String string2 = bundle.getString("BUNDLE_TAG_PREVIOUS_PAGE", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.LJIIJJI = string2;
            String string3 = bundle.getString("BUNDLE_TAG_ENTER_FROM", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.LJIIIZ = string3;
            String string4 = bundle.getString("BUNDLE_TAG_ENTER_METHOD", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.LJIIJ = string4;
            String string5 = bundle.getString("BUNDLE_TAG_LANDING_TAB", "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            this.LJIILLIIL = string5;
            this.LJIJJ.LIZ = bundle.getString("extra_live_tag_name");
            this.LJIJJ.LIZIZ = bundle.getString("extra_live_tag_id");
            this.LJIJJ.LIZJ = bundle.getString("extra_live_shoot_way");
            this.LJIJJ.LIZLLL = bundle.getString("extra_live_highlight_id");
            String string6 = bundle.getString("BUNDLE_TAG_LANDING_AWEME_ID", "");
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                awemeById = iAwemeServiceLJIJI.getAwemeById(string6);
            } else {
                awemeById = null;
            }
            LJII(awemeById);
        }
    }

    public final void LJIIIIZZ(String value) {
        String queryParameter;
        Boolean boolValueOf;
        ProfileSchemaKey profileSchemaKey;
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ = value;
        try {
            PandaLog.LIZLLL("PandaFragmentData", O.C("schema=", value));
            if (value.length() > 0) {
                Uri uri = Uri.parse(value);
                this.LJ.clear();
                this.LJII.clear();
                this.LJI.clear();
                this.LJFF.clear();
                Set setKeySet = ((LinkedHashMap) this.LIZIZ).keySet();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str : queryParameterNames) {
                    Intrinsics.checkNotNull(str);
                    String str2 = "";
                    if (StringsKt__StringsJVMKt.startsWith(str, "tpsa_", true)) {
                        String queryParameter2 = uri.getQueryParameter(str);
                        if (queryParameter2 == null) {
                            queryParameter2 = "";
                        }
                        if (str == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(str, "tpsa_", true));
                        }
                        if (C098S.LIZIZ(boolValueOf)) {
                            HashMap<String, String> map = this.LJI;
                            if (str == null) {
                                str = "";
                            }
                            map.put(str, queryParameter2);
                        }
                    } else if (StringsKt__StringsJVMKt.startsWith(str, "mxb_", true)) {
                        HashMap<String, String> map2 = this.LJII;
                        String strSubstring = str.substring(4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String queryParameter3 = uri.getQueryParameter(str);
                        if (queryParameter3 != null) {
                            str2 = queryParameter3;
                        }
                        map2.put(strSubstring, str2);
                    } else if (setKeySet.contains(str) && (profileSchemaKey = (ProfileSchemaKey) ((LinkedHashMap) this.LIZIZ).get(str)) != null) {
                        HashMap<ProfileSchemaKey, String> map3 = this.LJ;
                        String queryParameter4 = uri.getQueryParameter(str);
                        if (queryParameter4 != null) {
                            str2 = queryParameter4;
                        }
                        map3.put(profileSchemaKey, str2);
                    }
                }
                Intrinsics.checkNotNull(uri);
                HashMap<String, String> map4 = this.LJII;
                String queryParameter5 = uri.getQueryParameter("mb_merge");
                if (queryParameter5 != null) {
                    map4.put("mb_merge", queryParameter5);
                }
                String queryParameter6 = uri.getQueryParameter("mb_wl");
                if (queryParameter6 != null) {
                    map4.put("mb_wl", queryParameter6);
                }
                String queryParameter7 = uri.getQueryParameter("mb_bl");
                if (queryParameter7 != null) {
                    map4.put("mb_bl", queryParameter7);
                }
                if (C216000lf.LIZ && (queryParameter = uri.getQueryParameter("mb_auto")) != null) {
                    map4.put("mb_auto", queryParameter);
                }
                LJFF();
                return;
            }
            this.LJI.clear();
            this.LJ.clear();
            this.LJII.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.dat.pan52", "sesc", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
        }
    }
}
