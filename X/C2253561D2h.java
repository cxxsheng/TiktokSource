package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.story2.LongPressPanelRecommendItemTextConfig;
import com.ss.android.ugc.aweme.story2.SharePanelRecommendItemTextConfig;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253561D2h implements IRenameManager {
    public static final C2253561D2h LIZ = new C2253561D2h();

    @Override // com.ss.android.ugc.aweme.feed.recommend.IRenameManager
    public final String LIZIZ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116eb5);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.IRenameManager
    public final String LIZJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112dd6);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.IRenameManager
    public final String LIZ(IRenameManager.RecommendEntranceScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C1090420eNB.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Lazy lazy = SharePanelRecommendItemTextConfig.LIZ;
                String str = (String) SharePanelRecommendItemTextConfig.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(str, "<get-innerValue>(...)");
                if (str.length() == 0) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112e71);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                return str;
            }
            throw new NoWhenBranchMatchedException();
        }
        Lazy lazy2 = LongPressPanelRecommendItemTextConfig.LIZ;
        String str2 = (String) LongPressPanelRecommendItemTextConfig.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str2, "<get-innerValue>(...)");
        if (str2.length() != 0) {
            return str2;
        }
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f112e71);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        return strLJFF2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253561D2h.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }
}
