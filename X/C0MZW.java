package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;

/* renamed from: X.0MZW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZW {
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.String, java.lang.Integer> LIZJ(com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3) {
        /*
            com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo r3 = X.C0MZZ.LIZJ(r3)
            if (r3 == 0) goto L3b
            boolean r1 = r3.isSocialEffect()
            r0 = 1
            if (r1 != r0) goto L3b
        Ld:
            java.lang.String r2 = ""
            if (r0 == 0) goto L3d
            boolean r0 = r3.canDuetTogether()
            if (r0 == 0) goto L2e
            X.1DDX r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting.LIZ()
            java.lang.String r0 = r0.LJJ()
            if (r0 != 0) goto L39
        L21:
            kotlin.Pair r1 = new kotlin.Pair
            r0 = 2131247104(0x7f084000, float:1.8110731E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r2, r0)
            return r1
        L2e:
            X.1DDX r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting.LIZ()
            java.lang.String r0 = r0.LJIL()
            if (r0 != 0) goto L39
            goto L21
        L39:
            r2 = r0
            goto L21
        L3b:
            r0 = 0
            goto Ld
        L3d:
            kotlin.Pair r1 = new kotlin.Pair
            r0 = 2131839632(0x7f114a90, float:1.931252E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            if (r0 == 0) goto L49
            r2 = r0
        L49:
            r0 = 2131246197(0x7f083c75, float:1.8108892E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MZW.LIZJ(com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):kotlin.Pair");
    }

    public static final String LIZ(BaseContent baseContent, boolean z) {
        EffectInfo effectInfoLIZJ = C0MZZ.LIZJ(baseContent);
        if (effectInfoLIZJ != null && effectInfoLIZJ.isSocialEffect()) {
            if (effectInfoLIZJ.canDuetTogether()) {
                if (z) {
                    return "click_prop_video_co_shoot_region";
                }
                return "click_prop_video_co_shoot_btn";
            }
            return "click_prop_video_play_btn";
        }
        return "click_prop_video_shoot_btn";
    }

    public static final String LIZIZ(BaseContent baseContent, boolean z) {
        EffectInfo effectInfoLIZJ = C0MZZ.LIZJ(baseContent);
        if (effectInfoLIZJ != null && effectInfoLIZJ.isSocialEffect()) {
            if (effectInfoLIZJ.canDuetTogether()) {
                if (z) {
                    return "click_prop_detail_co_shoot_region";
                }
                return "click_prop_detail_co_shoot_btn";
            }
            return "click_prop_detail_play_btn";
        }
        return "click_prop_detail_shoot_btn";
    }
}
