package X;

import android.text.TextUtils;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074360dxH extends C1074340dxF implements InterfaceC889230Ynm {
    public Function0<String> g;

    @Override // X.C1074340dxF, X.InterfaceC872790Y5q
    public final String LLILLL() {
        Function0<String> function0 = this.g;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService r0 = com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService.LIZ()
            X.0YqB r1 = r0.LJIIJJI()
            if (r1 == 0) goto L13
            if (r3 == 0) goto L2a
            java.lang.String r0 = r3.getAid()
        L10:
            r1.LJFF(r0)
        L13:
            T extends X.0G80 r0 = r2.mModel
            if (r0 == 0) goto L27
            if (r3 == 0) goto L28
            boolean r0 = r3.isAwemeFromXiGua()
            r1 = 1
            if (r0 != r1) goto L28
        L20:
            T extends X.0G80 r0 = r2.mModel
            X.0dxI r0 = (X.AbstractC1074370dxI) r0
            r0.LJIILIIL(r1)
        L27:
            return
        L28:
            r1 = 0
            goto L20
        L2a:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1074360dxH.LJJJJZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C1074340dxF
    public final void LJJJJLI(Pair<String, Integer> pair) {
        String str;
        String creativeIdStr;
        if (TextUtils.equals(this.b, "general_search") && C1975207hj.LIZ(this.e)) {
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LJ(this.e);
            c19810812WhLIZ.LIZ = "result_ad";
            Integer num = pair.second;
            if (num != null && num.intValue() == 0) {
                str = "like_cancel";
            } else {
                str = "like";
            }
            c19810812WhLIZ.LIZIZ = str;
            C0YG3 c0yg3LLLLLZL = C1IUN.LIZJ.LLLLLZL();
            if (c0yg3LLLLLZL != null) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.e);
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                Map<String, Object> adExtraData = c0yg3LLLLLZL.getAdExtraData(creativeIdStr);
                if (adExtraData != null) {
                    c19810812WhLIZ.LIZ(adExtraData);
                }
            }
            c19810812WhLIZ.LJIIJ(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1074360dxH(String eventType, int i) {
        super(eventType, i);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[PHI: r7
      0x0067: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:21:0x0046, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC889230Ynm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r19, com.ss.android.ugc.aweme.feed.model.Aweme r20, int r21) {
        /*
            r18 = this;
            java.lang.String r0 = "enterMethod"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3 = r18
            K extends X.08jI r0 = r3.mView
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.flowfeed.ui.h r0 = (com.ss.android.ugc.aweme.flowfeed.ui.h) r0
            boolean r0 = r0.isViewValid()
            if (r0 == 0) goto L66
            r5 = r20
            r3.e = r5
            T extends X.0G80 r0 = r3.mModel
            r12 = 0
            r4 = 1
            if (r0 == 0) goto L2f
            if (r5 == 0) goto L6b
            boolean r0 = r5.isAwemeFromXiGua()
            if (r0 != r4) goto L6b
            r1 = 1
        L28:
            T extends X.0G80 r0 = r3.mModel
            X.0dxI r0 = (X.AbstractC1074370dxI) r0
            r0.LJIILIIL(r1)
        L2f:
            com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment$DiggNotCheckLoginScene r0 = com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed
            com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment.LIZLLL(r0)
            T extends X.0G80 r0 = r3.mModel
            if (r0 == 0) goto L69
            boolean r0 = r0 instanceof X.C1074380dxJ
            if (r0 == 0) goto L69
            r0 = 1
        L3d:
            r7 = 0
            r9 = r21
            if (r0 == 0) goto L6d
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams r6 = new com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams
            if (r5 == 0) goto L67
            java.lang.String r7 = r5.getAid()
            boolean r0 = r5.isAwemeFromXiGua()
            if (r0 != r4) goto L67
            r8 = 1
        L53:
            java.lang.String r10 = r3.b
            r11 = 0
            r17 = 65520(0xfff0, float:9.1813E-41)
            r13 = r12
            r14 = r11
            r15 = r12
            r16 = r11
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1[r12] = r6
            r3.sendRequest(r1)
        L66:
            return
        L67:
            r8 = 0
            goto L53
        L69:
            r0 = 0
            goto L3d
        L6b:
            r1 = 0
            goto L28
        L6d:
            r0 = 3
            java.lang.Object[] r2 = new java.lang.Object[r0]
            if (r5 == 0) goto L76
            java.lang.String r7 = r5.getAid()
        L76:
            r2[r12] = r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r2[r4] = r0
            r1 = 2
            java.lang.String r0 = r3.b
            r2[r1] = r0
            r3.sendRequest(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1074360dxH.LJIIIIZZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }

    @Override // X.C1074340dxF, X.InterfaceC872790Y5q
    public final void LLLLIL(String str, int i, long j, Aweme aweme) {
        LJJJJZ(aweme);
        super.LLLLIL(str, i, j, aweme);
    }

    @Override // X.C1074340dxF, X.InterfaceC872790Y5q
    public final void P(Aweme aweme, int i, String str, long j, Map<String, String> map) {
        LJJJJZ(aweme);
        super.P(aweme, i, str, j, map);
    }
}
