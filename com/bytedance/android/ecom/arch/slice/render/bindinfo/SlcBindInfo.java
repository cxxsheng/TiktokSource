package com.bytedance.android.ecom.arch.slice.render.bindinfo;

import X.C02B1;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class SlcBindInfo {
    public static final /* synthetic */ int LJIIL = 0;
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final SlcBindForConfig LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, String> LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Map<String, String> LJIIJJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public SlcBindInfo() {
        Map map = null;
        this(map, map, 4095);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcBindInfo) {
            return CheckNpe.checkEqual(((SlcBindInfo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcBindInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    static {
        new Object() { // from class: X.0CQH
        };
    }

    public final boolean LIZ(SlcTemplateContext slcTemplateContext, Map<String, ? extends Object> map) {
        boolean z;
        String str = this.LJIIJ;
        if (str != null && str.length() != 0) {
            if (!C02B1.LIZJ(slcTemplateContext.getRenderContext().getExprContext().evaluate(this.LJIIJ, map, slcTemplateContext.exprFailCallback))) {
                return false;
            }
        }
        String str2 = this.LJIIIIZZ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Object objEvaluate = slcTemplateContext.getRenderContext().getExprContext().evaluate(this.LJIIIIZZ, map, slcTemplateContext.exprFailCallback);
            if (objEvaluate != null && "none".equals(objEvaluate)) {
                return false;
            }
        } else {
            String str3 = this.LJIIIZ;
            if (str3 != null && "none".equals(str3)) {
                return false;
            }
        }
        return true;
    }

    public /* synthetic */ SlcBindInfo(Map map, Map map2, int i) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2, null, null, null, null, null, null, null, null, null, null);
    }

    public SlcBindInfo(Map<String, String> map, Map<String, String> map2, Map<String, String> map3, SlcBindForConfig slcBindForConfig, String str, String str2, Map<String, String> map4, Map<String, String> map5, String str3, String str4, String str5, Map<String, String> map6) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map3;
        this.LIZLLL = slcBindForConfig;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = map4;
        this.LJII = map5;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = map6;
    }
}
