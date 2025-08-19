package com.bytedance.android.ecom.arch.expr.parser;

import X.C1896140zKj;
import X.C1GIR;
import X.C2334091GIa;
import X.C2334121GId;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ecom.arch.expr.error.SlcExprException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;

/* loaded from: classes47.dex */
public final class SlcExprParser {
    public static int LIZJ(int i) {
        switch (i) {
            case 3:
            case 4:
                return 120;
            case 5:
            case 6:
            case 7:
                return 130;
            case 8:
                return 140;
            case 9:
            case 10:
            case 11:
            case 12:
                return 100;
            case 13:
            case 14:
                return 90;
            case 15:
            case 18:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            default:
                return 0;
            case 16:
                return 50;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return 40;
            case 19:
                return 80;
            case 20:
                return 60;
            case 21:
                return 70;
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case 26:
                return 180;
            case 24:
                return BuildConfig.VERSION_CODE;
        }
    }

    public static void LIZ(C2334091GIa c2334091GIa) {
        int iLIZJ = c2334091GIa.LIZJ((byte) 97);
        c2334091GIa.LIZJ.LIZ((byte) 99);
        LIZLLL(c2334091GIa, 50);
        c2334091GIa.LJFF(iLIZJ);
    }

    public static C1GIR LIZIZ(String str, C1896140zKj c1896140zKj) {
        C2334091GIa c2334091GIa = new C2334091GIa(new C2334121GId(str), c1896140zKj);
        c2334091GIa.LIZ();
        LIZLLL(c2334091GIa, 0);
        if (c2334091GIa.LIZIZ.LIZ == 32) {
            return new C1GIR(c2334091GIa.LIZJ, c2334091GIa.LIZLLL);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid token: ");
        sb.append(c2334091GIa.LIZIZ);
        throw new SlcExprException("parser_needless_token", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C2334091GIa r15, int r16) {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.expr.parser.SlcExprParser.LIZLLL(X.1GIa, int):void");
    }
}
