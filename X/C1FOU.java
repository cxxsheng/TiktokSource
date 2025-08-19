package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.specact.interactVideo.InteractVideoService;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FOU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FOU {
    public boolean LIZ;
    public Aweme LIZIZ;
    public boolean LIZJ;
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public float LJI;
    public C1FOJ LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;

    public final String LIZ() {
        String strLIZJ;
        String strLIZJ2;
        C1140990fgk c1140990fgkLIZ = InteractVideoService.LIZLLL().LIZ(this.LIZLLL);
        if (c1140990fgkLIZ != null) {
            strLIZJ = c1140990fgkLIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ)) {
            if (c1140990fgkLIZ == null || (strLIZJ2 = c1140990fgkLIZ.LIZJ()) == null) {
                return "";
            }
            return strLIZJ2;
        }
        return this.LJ;
    }

    public final boolean LIZIZ() {
        Long lLJI;
        C1140990fgk c1140990fgkLIZ = InteractVideoService.LIZLLL().LIZ(this.LIZLLL);
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        Long lLIZIZ = null;
        if (c1140990fgkLIZ != null) {
            lLJI = c1140990fgkLIZ.LJI();
            lLIZIZ = c1140990fgkLIZ.LIZIZ();
        } else {
            lLJI = null;
        }
        return iSpecActUtilLIZIZ.LIZ(lLJI, lLIZIZ, "互动视频");
    }

    public final boolean LIZJ(String awemeId, String str) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (!this.LJIIIIZZ && str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity_");
            sb.append(str);
            Intrinsics.checkNotNullExpressionValue(C807920Vfv.LIZ.LIZ(StringBuilderCache.release(sb), ""), "get(...)");
            if (!(!StringsKt__StringsKt.isBlank(r1))) {
                C1FOT.f.getClass();
                String[] stringArray = C1FOT.g.getStringArray("keva_key_showed_big_red_packet_aweme_id", new String[0]);
                Intrinsics.checkNotNull(stringArray);
                boolean zContains = ArraysKt___ArraysKt.contains(stringArray, awemeId);
                this.LJIIIIZZ = zContains;
                return zContains;
            }
        }
        return true;
    }
}
