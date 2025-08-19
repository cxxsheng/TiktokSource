package X;

import Y.AContinuationS302S0200000_16;
import bolts.Task;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabRootComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabUIComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685860QoX {
    public static final void LIZ(ShortVideoContext shortVideoContext, boolean z, LiveBottomTabMob liveMob, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(liveMob, "liveMob");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!z) {
            C690140QvR.LIZIZ(liveMob, new ALambdaS192S1100000_16(liveMob, "shoot_way", 6));
            return;
        }
        if (!C2317371Fga.LJIIZILJ.LJIIIZ() && !C2317371Fga.LJIIZILJ.supportLive() && !shortVideoContext.n4) {
            C690140QvR.LIZIZ(liveMob, new ALambdaS192S1100000_16(liveMob, "settings", 6));
            if (!C2317371Fga.LJIIZILJ.disableLivePodcastApi()) {
                C2317371Fga.LJIIZILJ.LIZIZ();
                C2317371Fga.LJIIZILJ.LJIILIIL().continueWith(new AContinuationS302S0200000_16(liveMob, block, 0), Task.UI_THREAD_EXECUTOR);
                return;
            }
            return;
        }
        block.invoke();
        liveMob.LIZ();
    }

    public static final void LIZIZ(AttachOption attachOption, AlsComponentBuilder alsComponentBuilder, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "<this>");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if ((shortVideoContext.LJLLLL() && !C685960Qoh.LIZ(shortVideoContext)) || shortVideoContext.n4) {
            return;
        }
        AbstractC1386510m4k abstractC1386510m4k = alsComponentBuilder.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "new_bottom_tab", abstractC1386510m4k.LJ().LIZIZ);
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC685800QoR.class, NewBottomTabRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 227));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC687580QrJ.class, NewBottomTabComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 202));
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC687590QrK.class, NewQuickShootTopTabUIComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 203));
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x07ae  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.bytedance.als.AttachOption r28, com.bytedance.als.dsl.AlsComponentBuilder r29, X.C689640Qud r30, final com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r31) {
        /*
            Method dump skipped, instructions count: 1992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C685860QoX.LIZJ(com.bytedance.als.AttachOption, com.bytedance.als.dsl.AlsComponentBuilder, X.0Qud, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[PHI: r9
      0x003c: PHI (r9v1 boolean) = (r9v3 boolean), (r9v4 boolean) binds: [B:18:0x003a, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(java.util.HashMap r26, java.lang.String r27, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r28, com.ss.android.ugc.aweme.shootmode.CameraShootMode r29, final com.bytedance.als.feature.FeatureDSLComponentBuilder r30, com.bytedance.als.AttachOption r31, X.C689640Qud r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C685860QoX.LIZLLL(java.util.HashMap, java.lang.String, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, com.ss.android.ugc.aweme.shootmode.CameraShootMode, com.bytedance.als.feature.FeatureDSLComponentBuilder, com.bytedance.als.AttachOption, X.0Qud, boolean):void");
    }
}
