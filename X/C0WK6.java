package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WK6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WK6 extends AbstractC825440WJn {
    public final String LJIILJJIL;
    public final AbstractC825440WJn LJIILL;
    public final int LJIILLIIL;

    @Override // X.AbstractC825440WJn
    public final int LIZLLL() {
        return this.LJIILLIIL;
    }

    @Override // X.AbstractC825440WJn
    public final void LJIIIZ() {
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn != null) {
            abstractC825440WJn.LJIIIZ();
        }
    }

    @Override // X.AbstractC825440WJn
    public final boolean LIZIZ() {
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn != null) {
            return abstractC825440WJn.LIZIZ();
        }
        return true;
    }

    @Override // X.AbstractC825440WJn
    public final boolean LJ() {
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn != null) {
            return abstractC825440WJn.LJ();
        }
        return false;
    }

    @Override // X.AbstractC825440WJn
    public final String LJFF() {
        String strLJFF;
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn == null || (strLJFF = abstractC825440WJn.LJFF()) == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // X.AbstractC825440WJn
    public final int LJI() {
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn != null) {
            return abstractC825440WJn.LJI();
        }
        return 0;
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        String strLJIIIIZZ;
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn == null || (strLJIIIIZZ = abstractC825440WJn.LJIIIIZZ()) == null) {
            return "";
        }
        return strLJIIIIZZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0WK6(String riskInfo) {
        this(null, riskInfo);
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
    }

    @Override // X.AbstractC825440WJn
    public final void LIZ(StringBuilder queryBuilder) {
        Intrinsics.checkNotNullParameter(queryBuilder, "queryBuilder");
        AbstractC825440WJn abstractC825440WJn = this.LJIILL;
        if (abstractC825440WJn != null) {
            abstractC825440WJn.LIZ(queryBuilder);
        }
        C0WJV.LIZJ(queryBuilder, "verify_data", this.LJIILJJIL);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02bc A[Catch: Exception -> 0x0344, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c7 A[Catch: Exception -> 0x0344, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d2 A[Catch: Exception -> 0x034a, TryCatch #2 {Exception -> 0x034a, blocks: (B:13:0x0097, B:19:0x00ab, B:21:0x00b3, B:30:0x00e2, B:33:0x00f4, B:35:0x0100, B:36:0x010e, B:40:0x0131, B:42:0x0139, B:43:0x014f, B:45:0x0157, B:46:0x0163, B:48:0x016b, B:49:0x0177, B:51:0x017f, B:52:0x018b, B:54:0x0193, B:57:0x01a2, B:22:0x00bf, B:24:0x00c7, B:25:0x00d2, B:12:0x008e, B:10:0x007f), top: B:153:0x007f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0269 A[Catch: Exception -> 0x0344, TRY_ENTER, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0288 A[Catch: Exception -> 0x0344, TRY_ENTER, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0291 A[Catch: Exception -> 0x0344, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a2 A[Catch: Exception -> 0x0344, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02af A[Catch: Exception -> 0x0344, TryCatch #5 {Exception -> 0x0344, blocks: (B:86:0x0282, B:89:0x0288, B:90:0x028d, B:92:0x0291, B:93:0x029e, B:95:0x02a2, B:96:0x02ab, B:98:0x02af, B:99:0x02b8, B:101:0x02bc, B:102:0x02c0, B:104:0x02c7, B:114:0x02e0, B:116:0x02e8, B:118:0x02ee, B:120:0x02f4, B:122:0x02fc, B:124:0x0302, B:126:0x0308, B:128:0x0310, B:130:0x0316, B:132:0x031c, B:134:0x0324, B:136:0x032a, B:138:0x0330, B:140:0x0338, B:142:0x033e, B:68:0x0215, B:84:0x0269, B:71:0x021e, B:73:0x0226, B:80:0x0253, B:79:0x024b, B:85:0x027a, B:77:0x0243), top: B:160:0x009e, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0WK6(final java.lang.String r29, java.lang.String r30) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WK6.<init>(java.lang.String, java.lang.String):void");
    }
}
