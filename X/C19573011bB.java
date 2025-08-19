package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.ugc.aweme.feed.model.appinfo.NativeSiteConfigH5;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11bB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19573011bB implements InterfaceC19571411av {
    public long LIZIZ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public int LJIILLIIL;
    public DeepLink LJIIZILJ;
    public String LJIJ;
    public boolean LJIJI;
    public boolean LJJ;
    public boolean LJJIFFI;
    public Bundle LJJII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJIL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public NativeSiteConfigH5 LJJJJJ;
    public int LJJJJJL;
    public String LIZ = "";
    public String LIZJ = "";
    public JSONObject LJIIIZ = new JSONObject();
    public boolean LJIIL = true;
    public boolean LJIILL = true;
    public String LJIJJ = "";
    public String LJIJJLI = "";
    public String LJIL = "";
    public boolean LJJI = true;
    public boolean LJJIII = true;
    public int LJJIJIIJI = -1;
    public boolean LJJIJIL = true;
    public final LinkedList<String> LJJIJL = new LinkedList<>();

    @Override // X.InterfaceC19571411av
    public final Bundle LIZ() {
        return this.LJJII;
    }

    @Override // X.InterfaceC19571411av
    public final String LIZIZ() {
        return this.LJJJI;
    }

    @Override // X.InterfaceC19571411av
    public final String LIZJ() {
        return this.LJJIZ;
    }

    @Override // X.InterfaceC19571411av
    public final boolean LIZLLL() {
        return this.LJJIL;
    }

    @Override // X.InterfaceC19571411av
    public final String getAdType() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC19571411av
    public final String getAppQuickAppUrl() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC19571411av
    public final boolean getAutoInstall() {
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC19571411av
    public final String getBaseUrl() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC19571411av
    public final LinkedList<String> getClickTrackUrlList() {
        return this.LJJIJL;
    }

    @Override // X.InterfaceC19571411av
    public final String getDownloadAppIcon() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC19571411av
    public final String getDownloadAppName() {
        return this.LJFF;
    }

    @Override // X.InterfaceC19571411av
    public final String getDownloadAppPackageName() {
        return this.LJ;
    }

    @Override // X.InterfaceC19571411av
    public final String getDownloadToast() {
        return this.LJJJJIZL;
    }

    @Override // X.InterfaceC19571411av
    public final String getDownloadUrl() {
        return this.LJI;
    }

    @Override // X.InterfaceC19571411av
    public final JSONObject getExtra() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC19571411av
    public final String getGroupId() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC19571411av
    public final int getLinkMode() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC19571411av
    public final String getLogExtra() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC19571411av
    public final String getSourceAvatar() {
        return this.LJJIIZI;
    }

    @Override // X.InterfaceC19571411av
    public final boolean isAd() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC19571411av
    public final boolean isEnableShowComplianceDialog() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC19571411av
    public final boolean isStarMapLink() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC19571411av
    public final int getDownloadMode() {
        int i = this.LJIILLIIL;
        if (i == 1) {
            return 0;
        }
        return i;
    }

    @Override // X.InterfaceC19571411av
    public final int getModelType() {
        if (Intrinsics.areEqual("game_room", this.LJJIIJ)) {
            return 2;
        }
        return 0;
    }

    public final String LJI() {
        if (this.LJIIIIZZ) {
            return "comment_first_ad";
        }
        if (this.LJIIJJI) {
            return "live_ad";
        }
        switch (this.LJII) {
            case 1:
                return "feed_download_ad";
            case 2:
                return "detail_download_ad";
            case 3:
                return "comment_download_ad";
            case 4:
                return "wap";
            case 5:
            case 7:
                return "landing_ad";
            case 6:
            default:
                return "draw_ad";
            case 8:
                return "live_ad";
        }
    }

    @Override // X.InterfaceC19571411av
    public final DeepLink getAdDeepLink() {
        String openUrl;
        DeepLink deepLink;
        C1554250qRI c1554250qRILJ = C21400218iD.LJFF().LJ();
        DeepLink deepLink2 = this.LJIIZILJ;
        if (deepLink2 != null) {
            openUrl = deepLink2.getOpenUrl();
        } else {
            openUrl = null;
        }
        String strLIZ = c1554250qRILJ.LIZ(openUrl, null);
        if (strLIZ != null && strLIZ.length() > 0 && (deepLink = this.LJIIZILJ) != null) {
            deepLink.setOpenUrl(strLIZ);
        }
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC19571411av
    public final String getCid() {
        Long longOrNull;
        Long longOrNull2;
        if (!this.LJIILL) {
            String str = this.LJJJI;
            long jLongValue = 0;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0) {
                String str2 = this.LJJJI;
                if (str2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    jLongValue = longOrNull2.longValue();
                }
                return String.valueOf(jLongValue);
            }
        }
        return this.LIZ;
    }

    public final long LJFF() {
        String str;
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        String cid;
        Long longOrNull4;
        if ((!this.LJIILL || (cid = getCid()) == null || (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(cid)) == null || longOrNull4.longValue() == 0) && (str = this.LJJJI) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0) {
            String str2 = this.LJJJI;
            if (str2 == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) == null) {
                return 0L;
            }
            return longOrNull2.longValue();
        }
        long j = this.LIZIZ;
        if (j > 0) {
            return j;
        }
        String cid2 = getCid();
        if (cid2 == null || (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(cid2)) == null) {
            return 0L;
        }
        return longOrNull3.longValue();
    }

    @Override // X.InterfaceC19571411av
    public final String getDownloadAppVersion() {
        String str;
        if (getModelType() != 2 || (str = this.LJI) == null || str.length() == 0) {
            return null;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '-', 0, false, 6, (Object) null);
        int iLastIndexOf$default3 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".apk", 0, false, 6, (Object) null);
        int length = str.length();
        if (iLastIndexOf$default2 <= 0 || iLastIndexOf$default >= iLastIndexOf$default2 || iLastIndexOf$default2 >= iLastIndexOf$default3 || iLastIndexOf$default3 >= length) {
            return null;
        }
        String strSubstring = str.substring(iLastIndexOf$default2 + 1, iLastIndexOf$default3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optString("id", "");
        this.LJJIIJ = jSONObject.optString("source", "");
        String strOptString = jSONObject.optString("card_type", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.LJIJJ = strOptString;
        this.LJ = jSONObject.optString("pkg_name", "");
        this.LJFF = jSONObject.optString("name", "");
        this.LJI = jSONObject.optString("download_url", "");
        if (jSONObject.optInt("is_ad", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILL = z;
        this.LIZLLL = jSONObject.optString("log_extra", "");
        this.LJJIIJZLJL = jSONObject.optString("event_tag", "game_room_app_ad");
        this.LJJIIZ = jSONObject.optString("event_refer", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = this.LJIIIZ;
        }
        this.LJIIIZ = jSONObjectOptJSONObject;
        String strOptString2 = jSONObject.optString("group_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.LIZJ = strOptString2;
        this.LJIIJ = jSONObject.optString("quick_app_url", "");
        this.LJIIZILJ = new DeepLink(jSONObject.optString("open_url", ""), jSONObject.optString("web_url", ""), jSONObject.optString("web_title", ""));
        this.LJIILLIIL = jSONObject.optInt("download_mode", 0);
        this.LJJIIZI = jSONObject.optString("source_avatar", "");
        this.LJIILJJIL = jSONObject.optInt("auto_open", 0);
        if (jSONObject.optInt("is_landing_page_ad", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJJIJ = z2;
        if (jSONObject.optInt("disable_download_dialog", 1) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJJI = z3;
        this.LJJIJIIJI = jSONObject.optInt("download_scene", -1);
        this.LJIIL = !jSONObject.optBoolean("disable_show_compliance_dialog", false);
        this.LJJIZ = jSONObject.optString("compliance_data", "");
        if (jSONObject.optInt("is_v3", 0) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJJIJIIJIL = z4;
        this.LJJIJIL = jSONObject.optBoolean("auto_install", true);
        this.LJJJJIZL = jSONObject.optString("toast");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    obj = jSONArrayOptJSONArray.get(i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.par2.bas26", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    obj = null;
                }
                if (obj instanceof String) {
                    this.LJJIJL.add(obj);
                }
            }
        }
    }
}
