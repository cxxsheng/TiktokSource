package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.parser.ParserType;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21485518vy {
    public final C21486718wA LIZ;
    public final C21485818w1 LIZIZ;
    public final C21485918w2 LIZJ;
    public ParserType LIZLLL;

    public final void LIZ(AbstractC21485718w0<?> subParser) {
        C21485918w2 c21485918w2;
        Intrinsics.checkNotNullParameter(subParser, "subParser");
        try {
            ParserType parserType = this.LIZLLL;
            if (parserType == null) {
                Intrinsics.throwUninitializedPropertyAccessException("type");
                parserType = null;
            }
            int i = C21485618vz.LIZ[parserType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && (c21485918w2 = this.LIZJ) != null) {
                        subParser.LIZIZ(c21485918w2);
                        return;
                    }
                    return;
                }
                C21485818w1 c21485818w1 = this.LIZIZ;
                if (c21485818w1 != null) {
                    subParser.LIZ(c21485818w1);
                    return;
                }
                return;
            }
            C21486718wA c21486718wA = this.LIZ;
            if (c21486718wA != null) {
                subParser.LIZJ(c21486718wA);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.exc.mo.par.AdParser", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            RewardLogUtils.error("AdParser parser error.", th);
        }
    }

    public C21485518vy(C21472618tt params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            C21485818w1 c21485818w1 = null;
            C21485918w2 c21485918w2 = null;
            if (params.LIZ.has("ad_data")) {
                ParserType parserType = ParserType.ONE_STOP;
                Intrinsics.checkNotNullParameter(parserType, "<set-?>");
                this.LIZLLL = parserType;
                C21485918w2 c21485918w22 = (C21485918w2) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), params.LIZIZ, C21485918w2.class);
                if (c21485918w22 != null) {
                    c21485918w22.LIZLLL = params.LIZ;
                    c21485918w2 = c21485918w22;
                }
                this.LIZJ = c21485918w2;
                return;
            }
            if (params.LIZ.has("dynamic_ad")) {
                ParserType parserType2 = ParserType.DYNAMIC;
                Intrinsics.checkNotNullParameter(parserType2, "<set-?>");
                this.LIZLLL = parserType2;
                C21485818w1 c21485818w12 = (C21485818w1) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), params.LIZIZ, C21485818w1.class);
                if (c21485818w12 != null) {
                    c21485818w12.LIZIZ = JSONObjectProtectorUtils.getJSONObject(params.LIZ, "dynamic_ad");
                    c21485818w1 = c21485818w12;
                }
                this.LIZIZ = c21485818w1;
                return;
            }
            ParserType parserType3 = ParserType.RAW;
            Intrinsics.checkNotNullParameter(parserType3, "<set-?>");
            this.LIZLLL = parserType3;
            this.LIZ = (C21486718wA) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), params.LIZIZ, C21486718wA.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.exc.mo.par.AdParser", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            RewardLogUtils.error("AdParser init error.", th);
        }
    }
}
