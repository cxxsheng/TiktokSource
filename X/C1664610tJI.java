package X;

import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tJI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664610tJI implements InterfaceC1661810tEm {
    public final AbstractC1660500tCf LIZ;
    public final SparseArray<C1664620tJJ> LIZIZ;
    public SlidesPhotosModel LIZJ;

    @Override // X.InterfaceC1661810tEm
    public final void LIZIZ(int i) {
        LJFF(i);
    }

    @Override // X.InterfaceC1661810tEm
    public final C1664620tJJ LIZ(int i) {
        return this.LIZIZ.get(i);
    }

    public C1664610tJI(AbstractC1660500tCf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = new SparseArray<>();
    }

    public final C1664620tJJ LJ(int i) {
        C1664620tJJ c1664620tJJ = this.LIZIZ.get(i);
        if (c1664620tJJ == null) {
            C1664620tJJ c1664620tJJ2 = new C1664620tJJ();
            this.LIZIZ.put(i, c1664620tJJ2);
            return c1664620tJJ2;
        }
        return c1664620tJJ;
    }

    public final void LJI(HorizonImageLoadParams slidesImageLoadParams) {
        Intrinsics.checkNotNullParameter(slidesImageLoadParams, "slidesImageLoadParams");
        C1664620tJJ c1664620tJJLJ = LJ(slidesImageLoadParams.LJ);
        c1664620tJJLJ.LIZJ = System.currentTimeMillis();
        c1664620tJJLJ.LJIIIIZZ = slidesImageLoadParams;
        c1664620tJJLJ.LJI = slidesImageLoadParams.LIZJ;
        c1664620tJJLJ.LJIIJ = slidesImageLoadParams.getDuration();
    }

    public final int LIZLLL(C1664620tJJ c1664620tJJ) {
        long jCoerceAtMost;
        C1664360tIt c1664360tIt = c1664620tJJ.LJIIL;
        if (c1664360tIt == null || c1664360tIt.LIZJ != 1) {
            return 0;
        }
        long jCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(c1664620tJJ.LJIIJJI, c1664620tJJ.LIZ), c1664620tJJ.LIZIZ);
        int i = c1664620tJJ.LJI;
        if (i != 1 && i != 0) {
            jCoerceAtMost = c1664620tJJ.LIZIZ;
        } else {
            jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(c1664620tJJ.LIZJ, c1664620tJJ.LIZ), c1664620tJJ.LIZIZ);
        }
        return RangesKt___RangesKt.coerceAtLeast((int) (jCoerceAtMost - jCoerceAtMost2), 0);
    }

    public final void LJFF(int i) {
        long jCoerceAtLeast;
        String aid;
        C1664620tJJ c1664620tJJLJ = LJ(i);
        if (c1664620tJJLJ.LIZ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1664620tJJLJ.LIZIZ = jCurrentTimeMillis;
        long jCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - c1664620tJJLJ.LIZ, 0L);
        if (c1664620tJJLJ.LJI != 1) {
            jCoerceAtLeast = -1;
        } else {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c1664620tJJLJ.LIZJ - c1664620tJJLJ.LIZ, 0L);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("show_duration", jCoerceAtLeast2);
            jSONObject.put("load_duration", jCoerceAtLeast);
            jSONObject.put("internet_speed", C1349370l6q.LIZJ());
            jSONObject.put("is_auto", c1664620tJJLJ.LJII);
            jSONObject.put("is_first_load", c1664620tJJLJ.LJ);
            jSONObject.put("status", c1664620tJJLJ.LJI);
            Aweme aweme = this.LIZ.LIZLLL;
            HashMap<String, String> searchParams = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("group_id", aid);
            jSONObject.put("begin_internet_speed", c1664620tJJLJ.LJIIIZ);
            String str = this.LIZ.LIZ;
            if (str == null) {
                str = "";
            }
            jSONObject.put("enter_from", str);
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZ.LIZJ.getEnterFrom());
            jSONObject.put("index", c1664620tJJLJ.LJFF);
            jSONObject.put("image_load_duration", c1664620tJJLJ.LJIIJ);
            LIZJ(jSONObject, c1664620tJJLJ);
            HorizonImageLoadParams horizonImageLoadParams = c1664620tJJLJ.LJIIIIZZ;
            if (horizonImageLoadParams != null) {
                horizonImageLoadParams.LIZIZ(jSONObject);
            }
            SlidesPhotosModel slidesPhotosModel = this.LIZJ;
            if (slidesPhotosModel != null) {
                searchParams = slidesPhotosModel.getSearchParams();
            }
            jSONObject.put("search_params", FormatExtensionKtKt.LJFF(searchParams));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.mob.pho50", "rimsend", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_image_show_end", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.PhotoShowInfoManager", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.PhotoShowInfoManager", "reportImageShowEnd", "(Lcom/bytedance/ies/ugc/aweme/photos/bean/PhotoShowInfo;)V", "0");
        c1664620tJJLJ.LIZ = 0L;
        c1664620tJJLJ.LIZIZ = 0L;
        c1664620tJJLJ.LJFF = 0;
        c1664620tJJLJ.LJ = 0;
    }

    public final void LIZJ(JSONObject jSONObject, C1664620tJJ c1664620tJJ) throws JSONException {
        long jLongValue;
        C1664360tIt c1664360tIt = c1664620tJJ.LJIIL;
        if (c1664360tIt == null) {
            return;
        }
        try {
            jSONObject.put("blurhash_load_status", c1664360tIt.LIZJ);
            C1022980ccP.LIZ("blurhash_error_msg", c1664360tIt.LIZLLL, jSONObject);
            C1022980ccP.LIZ("blurhash_error_base64", c1664360tIt.LJ, jSONObject);
            jSONObject.put("blurhash_load_duration", c1664360tIt.LIZIZ);
            Long l = c1664360tIt.LJFF;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            jSONObject.put("blurhash_type", jLongValue);
            jSONObject.put("blurhash_show_duration", LIZLLL(c1664620tJJ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.mob.pho50", "addBlurHashParams", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
