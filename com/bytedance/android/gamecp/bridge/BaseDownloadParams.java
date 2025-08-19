package com.bytedance.android.gamecp.bridge;

import X.C11PS;
import X.C11UK;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BaseDownloadParams implements C11PS {
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJII;
    public int LJIIIZ;
    public C11UK LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public String LJIJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public JSONObject LJI = new JSONObject();
    public boolean LJIIIIZZ = true;
    public boolean LJIIJ = true;
    public boolean LJIIZILJ = true;
    public final LinkedList<String> LJIJ = new LinkedList<>();

    @Override // X.C11PS
    public String getDownloadAppIcon() {
        return null;
    }

    public String getDownloadBizId() {
        return null;
    }

    @Override // X.C11PS
    public boolean isStarMapLink() {
        return false;
    }

    @Override // X.C11PS
    public C11UK getAdDeepLink() {
        return this.LJIIJJI;
    }

    @Override // X.C11PS
    public String getAppQuickAppUrl() {
        return this.LJII;
    }

    public String getAppSource() {
        return this.LJIIL;
    }

    @Override // X.C11PS
    public boolean getAutoInstall() {
        return this.LJIIZILJ;
    }

    @Override // X.C11PS
    public LinkedList<String> getClickTrackUrlList() {
        return this.LJIJ;
    }

    @Override // X.C11PS
    public String getDownloadAppName() {
        return this.LJ;
    }

    @Override // X.C11PS
    public String getDownloadAppPackageName() {
        return this.LIZLLL;
    }

    @Override // X.C11PS
    public String getDownloadToast() {
        return this.LJIJI;
    }

    @Override // X.C11PS
    public String getDownloadUrl() {
        return this.LJFF;
    }

    public String getEventRefer() {
        return this.LJIILJJIL;
    }

    public String getEventTag() {
        return this.LJIILIIL;
    }

    @Override // X.C11PS
    public JSONObject getExtra() {
        return this.LJI;
    }

    @Override // X.C11PS
    public String getGroupId() {
        return this.LIZIZ;
    }

    @Override // X.C11PS
    public int getLinkMode() {
        return this.LJIIIZ;
    }

    @Override // X.C11PS
    public String getLogExtra() {
        return this.LIZJ;
    }

    @Override // X.C11PS
    public String getSourceAvatar() {
        return this.LJIILL;
    }

    @Override // X.C11PS
    public boolean isAd() {
        return this.LJIIJ;
    }

    @Override // X.C11PS
    public boolean isEnableShowComplianceDialog() {
        return this.LJIIIIZZ;
    }

    public boolean isV3() {
        return this.LJIILLIIL;
    }

    @Override // X.C11PS
    public int getModelType() {
        if (Intrinsics.areEqual("game_room", getAppSource())) {
            return 2;
        }
        return 0;
    }

    @Override // X.C11PS
    public String getDownloadAppVersion() {
        if (getModelType() == 2) {
            return getVersionFromUrl(getDownloadUrl());
        }
        return null;
    }

    @Override // X.C11PS
    public String getCid() {
        Long longOrNull;
        Long longOrNull2;
        if (!isAd()) {
            String downloadBizId = getDownloadBizId();
            long jLongValue = 0;
            if (downloadBizId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(downloadBizId)) != null && longOrNull.longValue() > 0) {
                String downloadBizId2 = getDownloadBizId();
                if (downloadBizId2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(downloadBizId2)) != null) {
                    jLongValue = longOrNull2.longValue();
                }
                return String.valueOf(jLongValue);
            }
        }
        return this.LIZ;
    }

    public final String getVersionFromUrl(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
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
    public final void extractFields(JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        Object obj;
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optString("id", "");
        this.LJIIL = jSONObject.optString("source", "");
        Intrinsics.checkNotNullExpressionValue(jSONObject.optString("card_type", ""), "optString(...)");
        this.LIZLLL = jSONObject.optString("pkg_name", "");
        this.LJ = jSONObject.optString("name", "");
        String strOptString = jSONObject.optString("download_url");
        if (strOptString == null) {
            strOptString = "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(strOptString, "gametaskkey://", false, 2, null)) {
            strOptString = strOptString.substring(14);
            Intrinsics.checkNotNullExpressionValue(strOptString, "substring(...)");
        }
        this.LJFF = strOptString;
        if (jSONObject.optInt("is_ad", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIJ = z;
        this.LIZJ = jSONObject.optString("log_extra", "");
        this.LJIILIIL = jSONObject.optString("event_tag", "game_room_app_ad");
        this.LJIILJJIL = jSONObject.optString("event_refer", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = getExtra();
        }
        this.LJI = jSONObjectOptJSONObject;
        String strOptString2 = jSONObject.optString("group_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.LIZIZ = strOptString2;
        this.LJII = jSONObject.optString("quick_app_url", "");
        String strOptString3 = jSONObject.optString("open_url", "");
        String strOptString4 = jSONObject.optString("web_url", "");
        jSONObject.optString("web_title", "");
        this.LJIIJJI = new C11UK(strOptString3, strOptString4);
        jSONObject.optInt("download_mode", 0);
        this.LJIILL = jSONObject.optString("source_avatar", "");
        this.LJIIIZ = jSONObject.optInt("auto_open", 0);
        jSONObject.optInt("is_landing_page_ad", 0);
        jSONObject.optInt("disable_download_dialog", 1);
        jSONObject.optInt("download_scene", -1);
        this.LJIIIIZZ = !jSONObject.optBoolean("disable_show_compliance_dialog", false);
        jSONObject.optString("compliance_data", "");
        if (jSONObject.optInt("is_v3", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILLIIL = z2;
        this.LJIIZILJ = jSONObject.optBoolean("auto_install", true);
        this.LJIJI = jSONObject.optString("toast");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    obj = jSONArrayOptJSONArray.get(i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.br.bas26", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    obj = null;
                }
                if (obj instanceof String) {
                    getClickTrackUrlList().add(obj);
                }
            }
        }
    }
}
