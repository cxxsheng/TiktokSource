package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.SearchNativeReaderAB;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageLoadStatus;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Bl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218281Bl9 {
    public static String LJJIJIIJIL;
    public BulletContext LIZ;
    public C2218351BlG LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public JSONObject LJIIIZ;
    public Integer LJIIJ;
    public String LJIIJJI;
    public volatile boolean LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public final boolean LJIIZILJ;
    public boolean LJIJ;
    public NovelTranscodeResult LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public PageLoadStatus LJJII;
    public long LJJIII;
    public volatile boolean LJJIIJ;
    public volatile boolean LJJIIJZLJL;
    public volatile boolean LJJIIZ;
    public volatile boolean LJJIIZI;
    public long LJJIJ;
    public volatile Function1<? super String, Unit> LJJIJIIJI;

    public final void LJFF() {
        int i = this.LJIILIIL;
        int i2 = 2;
        if (i == 2) {
            return;
        }
        if (i != 1) {
            i2 = 0;
        }
        this.LJIILIIL = i2;
    }

    public final String LIZLLL() {
        ISchemaData schemaData;
        Map<String, String> queryItems;
        BulletContext bulletContext = this.LIZ;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (queryItems = schemaData.getQueryItems()) != null) {
            return queryItems.get("url");
        }
        return null;
    }

    public final String LIZ() {
        ISchemaData schemaData;
        String value;
        BulletContext bulletContext = this.LIZ;
        String strOptString = null;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new StringParam(schemaData, "track_duration_custom_params", "").getValue()) != null) {
            try {
                strOptString = new JSONObject(value).optString("ala_src");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeParams", "gala2sr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    public final String LIZIZ() {
        String strOptString;
        JSONObject jSONObject = this.LJIIIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("search_group_id");
        } else {
            strOptString = null;
        }
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(strOptString)) {
            return strOptString;
        }
        JSONObject jSONObject2 = this.LJIIIZ;
        if (jSONObject2 == null) {
            return null;
        }
        return jSONObject2.optString("group_id");
    }

    public final String LIZJ() {
        ISchemaData schemaData;
        String value;
        BulletContext bulletContext = this.LIZ;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new StringParam(schemaData, "track_duration_custom_params", "").getValue()) != null) {
            try {
                return new JSONObject(value).optString("search_keyword");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeParams", "gseakey2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final String LJ() {
        ISchemaData schemaData;
        String value;
        BulletContext bulletContext = this.LIZ;
        String strOptString = null;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new StringParam(schemaData, "track_duration_custom_params", "").getValue()) != null) {
            try {
                strOptString = new JSONObject(value).optString("token_type");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeParams", "gtokty", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    public final void LJI(String str) {
        if (str == null) {
            this.LJ = null;
            this.LIZLLL = null;
            LJJIJIIJIL = null;
            return;
        }
        this.LJ = str;
        LJJIJIIJIL = str;
        try {
            String strValueOf = String.valueOf(Uri.parse(str).getHost());
            this.LIZLLL = strValueOf;
            if (this.LIZJ != null) {
                return;
            }
            this.LIZJ = strValueOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeParams", "setCurrentWebUrl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C2218281Bl9(BulletContext bulletContext, C2218351BlG typeHolder) {
        Intrinsics.checkNotNullParameter(typeHolder, "typeHolder");
        this.LIZ = bulletContext;
        this.LIZIZ = typeHolder;
        this.LJIILIIL = -1;
        this.LJIIZILJ = SearchNativeReaderAB.LIZ();
        this.LJIJJLI = true;
        this.LJJII = PageLoadStatus.DEFAULT;
        this.LJJIII = -1L;
    }
}
