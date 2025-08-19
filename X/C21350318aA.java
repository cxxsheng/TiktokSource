package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21350318aA {
    public static final /* synthetic */ int LIZLLL = 0;
    public final AwemeSplashMask LIZ;
    public final Aweme LIZIZ;
    public boolean LIZJ;

    public final void LIZIZ() {
        Aweme aweme = this.LIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "top_button_show", null);
        c19818112ZcLJ.LIZLLL(C18UY.LIZLLL(aweme), "refer");
        c19818112ZcLJ.LIZJ(C18UY.LIZIZ(aweme), "click_area");
        c19818112ZcLJ.LIZJ(0, "result");
        c19818112ZcLJ.LJIIIZ();
    }

    public C21350318aA(AwemeSplashMask maskView, Aweme aweme) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = maskView;
        this.LIZIZ = aweme;
    }

    public final void LIZ(float f, float f2, HashMap<String, Object> map, HashMap<String, Object> map2) {
        HashMap map3 = new HashMap();
        map3.put("click_x", Integer.valueOf((int) f));
        map3.put("click_y", Integer.valueOf((int) f2));
        if (map2 != null && !map2.isEmpty()) {
            map3.putAll(map2);
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(this.LIZIZ), "otherclick", null);
        c19818112ZcLJ.LIZLLL("splash", "refer");
        c19818112ZcLJ.LJ(map);
        c19818112ZcLJ.LIZ(map3);
        c19818112ZcLJ.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0234  */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(float r19, float r20, java.lang.String r21, java.util.Map<java.lang.String, java.lang.String> r22, java.util.Map<java.lang.String, ? extends java.lang.Object> r23) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21350318aA.LIZJ(float, float, java.lang.String, java.util.Map, java.util.Map):void");
    }
}
