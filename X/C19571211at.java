package X;

import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19571211at {
    public static final C19571211at LIZ = new C19571211at();
    public static boolean LIZIZ;
    public static PkgInfos LIZJ;

    public static AdDownloadEventConfig LIZLLL(AdDownloadEventConfig.Builder builder) {
        PkgInfos pkgInfos = LIZJ;
        if (pkgInfos != null) {
            builder.hasShowPkgInfo(LIZIZ);
            builder.setAppPkgInfo(FastJSONObject.anyToJSONObject(GsonProvider.CC.get().getGson(), pkgInfos));
            AdDownloadEventConfig adDownloadEventConfigBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(adDownloadEventConfigBuild, "build(...)");
            return adDownloadEventConfigBuild;
        }
        AdDownloadEventConfig adDownloadEventConfigBuild2 = builder.build();
        Intrinsics.checkNotNullExpressionValue(adDownloadEventConfigBuild2, "build(...)");
        return adDownloadEventConfigBuild2;
    }

    public final AdDownloadEventConfig LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        return LIZIZ(this, str, true, true, false, null, null, jSONObject, jSONObject2, 48);
    }

    public static AdDownloadEventConfig LIZ(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(str);
        builder.setClickItemTag(str);
        builder.setClickStartTag(str);
        builder.setClickPauseTag(str);
        builder.setClickContinueTag(str);
        builder.setClickInstallTag(str);
        builder.setClickOpenTag(str);
        builder.setIsEnableV3Event(false);
        builder.setRefer(str2);
        builder.setAdExtraDataObject(jSONObject);
        builder.setExtraEventObject(new C19568111aO(awemeRawAd, str2, jSONObject));
        builder.setQuickAppEventTag(str);
        Intrinsics.checkNotNull(builder);
        return LIZLLL(builder);
    }

    public static AdDownloadEventConfig LIZIZ(C19571211at c19571211at, String str, boolean z, boolean z2, boolean z3, C19568111aO c19568111aO, String str2, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        String str3;
        String str4;
        String str5;
        String str6;
        if ((i & 16) != 0) {
            c19568111aO = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            jSONObject = null;
        }
        if ((i & 128) != 0) {
            jSONObject2 = null;
        }
        c19571211at.getClass();
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(str);
        builder.setClickItemTag(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click_start");
        String str7 = "_detail";
        if (z2) {
            str3 = "_detail";
        } else {
            str3 = "";
        }
        sb.append(str3);
        builder.setClickStartLabel(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("click_pause");
        if (z2) {
            str4 = "_detail";
        } else {
            str4 = "";
        }
        sb2.append(str4);
        builder.setClickPauseLabel(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("click_continue");
        if (z2) {
            str5 = "_detail";
        } else {
            str5 = "";
        }
        sb3.append(str5);
        builder.setClickContinueLabel(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("click_install");
        if (z2) {
            str6 = "_detail";
        } else {
            str6 = "";
        }
        sb4.append(str6);
        builder.setClickInstallLabel(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("storage_deny");
        if (!z2) {
            str7 = "";
        }
        sb5.append(str7);
        builder.setStorageDenyLabel(StringBuilderCache.release(sb5));
        builder.setDownloadScene(1);
        builder.setIsEnableClickEvent(z3);
        builder.setExtraEventObject(c19568111aO);
        builder.setIsEnableV3Event(z);
        builder.setParamsJson(jSONObject2);
        builder.setExtraJson(jSONObject);
        builder.setRefer(str2);
        Intrinsics.checkNotNull(builder);
        return LIZLLL(builder);
    }
}
