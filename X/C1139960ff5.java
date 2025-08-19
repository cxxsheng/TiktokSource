package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.legacy.LottieFileManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.InputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ff5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139960ff5 {
    public String LIZ = "";
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public String LIZJ = "";
    public final Keva LIZLLL;
    public final String LJ;
    public LottieFileManager LJFF;
    public boolean LJI;

    public C1139960ff5() {
        Keva repo = Keva.getRepo("pendant_lottie_keva");
        this.LIZLLL = repo;
        this.LJ = repo.getString("previous_activity_id", "");
    }

    public final void LIZ() {
        String previousActivityId = this.LJ;
        Intrinsics.checkNotNullExpressionValue(previousActivityId, "previousActivityId");
        LottieFileManager.LJIIL(new LottieFileManager("newpendant", previousActivityId, this.LIZIZ, this.LIZJ).LIZJ());
    }

    public final InputStream LJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.LJI) {
            CrashlyticsWrapper.catchException(new RuntimeException("HAS NOT inited"));
        }
        LottieFileManager lottieFileManager = this.LJFF;
        if (lottieFileManager != null) {
            return lottieFileManager.LJFF(type);
        }
        return null;
    }

    public final C1743760vMx LIZLLL(String fileName) {
        String strLJII;
        String strLJII2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (!this.LJI) {
            CrashlyticsWrapper.catchException(new RuntimeException("HAS NOT inited"));
        }
        LottieFileManager lottieFileManager = this.LJFF;
        if (lottieFileManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileName);
            sb.append(".mp4");
            strLJII = lottieFileManager.LJII(StringBuilderCache.release(sb));
        } else {
            strLJII = null;
        }
        LottieFileManager lottieFileManager2 = this.LJFF;
        if (lottieFileManager2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(fileName);
            sb2.append(".json");
            strLJII2 = lottieFileManager2.LJII(StringBuilderCache.release(sb2));
        } else {
            strLJII2 = null;
        }
        LottieFileManager lottieFileManager3 = this.LJFF;
        if (lottieFileManager3 != null) {
            boolValueOf = Boolean.valueOf(lottieFileManager3.LJIIJ(0, fileName));
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            return null;
        }
        LottieFileManager lottieFileManager4 = this.LJFF;
        if (lottieFileManager4 != null) {
            boolValueOf2 = Boolean.valueOf(lottieFileManager4.LJIIJ(1, fileName));
        } else {
            boolValueOf2 = null;
        }
        if (!C098S.LIZIZ(boolValueOf2)) {
            return null;
        }
        return new C1743760vMx(strLJII, strLJII2);
    }

    public final void LIZJ(Context context, C2310461FPd callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJI) {
            CrashlyticsWrapper.catchException(new RuntimeException("HAS NOT inited"));
            Reason reason = C1108560eqR.LIZ;
            C1108560eqR.LIZ(Reason.PLAYABLE_RESOURCE_INIT_EXCEPTION);
        }
        LottieFileManager lottieFileManager = this.LJFF;
        if (lottieFileManager != null) {
            if (lottieFileManager.LIZIZ()) {
                CampaignLogger.INSTANCE.d("newpendant", "Playable resources needed Already exists");
                callback.onSuccess();
                unit = Unit.INSTANCE;
            } else {
                Reason reason2 = C1108560eqR.LIZ;
                C1108560eqR.LIZ(Reason.PLAYABLE_RESOURCE_DOWNLOADING);
                LottieFileManager lottieFileManager2 = this.LJFF;
                if (lottieFileManager2 != null) {
                    lottieFileManager2.LJIIJJI(context, callback);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit != null) {
                return;
            }
        }
        Reason reason3 = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.PLAYABLE_FILE_MANAGER_NULL);
    }

    public final void LIZIZ(String activityId, String md5, List zipurl) {
        String str;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(zipurl, "zipurl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (TextUtils.isEmpty(activityId)) {
            str = "default_activity";
        } else {
            str = activityId;
        }
        this.LIZ = str;
        this.LIZIZ = zipurl;
        this.LIZJ = md5;
        this.LJI = true;
        this.LIZLLL.storeString("previous_activity_id", str);
        this.LJFF = new LottieFileManager("newpendant", this.LIZ, zipurl, md5);
        if (!TextUtils.isEmpty(this.LJ) && !TextUtils.equals(activityId, this.LJ)) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("资源清除：acId发生变化, called with: activityId = [");
            sb.append(activityId);
            sb.append("], previousActivityId:[");
            sb.append(this.LJ);
            sb.append("]zipurl = [");
            sb.append(zipurl);
            sb.append("], md5 = [");
            sb.append(md5);
            sb.append(']');
            campaignLogger.d("newpendant", StringBuilderCache.release(sb));
            LIZ();
        }
    }
}
