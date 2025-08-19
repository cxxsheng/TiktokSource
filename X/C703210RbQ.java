package X;

import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703210RbQ implements C0RRQ {
    public final InterfaceC700130RRo LIZ;
    public final IStickerMob LIZIZ;
    public final Map<String, HashSet<String>> LIZJ;
    public final ExecutorService LIZLLL;

    @Override // X.C0RRQ
    public final void LIZ(int i) {
        if ((i != 0 || !Intrinsics.areEqual(this.LIZ.getConfigure().LIZ, "xssticker")) && this.LIZ.getShowStartTime() != -1) {
            this.LIZIZ.LIZIZ(i, System.currentTimeMillis() - this.LIZ.getShowStartTime());
            this.LIZ.setShowStartTime(-1L);
            this.LIZIZ.LIZLLL().LIZ("shown_sticker");
        }
    }

    public C703210RbQ(InterfaceC700130RRo stickerDataManager, IStickerMob stickerMobHelper) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        this.LIZ = stickerDataManager;
        this.LIZIZ = stickerMobHelper;
        this.LIZJ = new LinkedHashMap();
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "default_sticker_view_mob";
        this.LIZLLL = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    @Override // X.C0RRQ
    public final void LJI(List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
        Intrinsics.checkNotNullParameter(propList, "propList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        this.LIZIZ.LJIIIIZZ("main_panel", propList, tabNameList, imprPositionList);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    @Override // X.C0RRQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final int r12, final android.os.Bundle r13, final java.lang.String r14, kotlin.jvm.functions.Function1 r15) {
        /*
            r11 = this;
            java.lang.String r0 = "effectProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r5 = r11
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r0 = r5.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r7 = r14
            java.lang.Object r2 = r0.get(r7)
            java.util.HashSet r2 = (java.util.HashSet) r2
            if (r2 != 0) goto L1d
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r0 = r5.LIZJ
            r0.put(r7, r2)
        L1d:
            r8 = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object r6 = r15.invoke(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r6
            X.0RRo r0 = r5.LIZ
            java.util.Map r0 = r0.getSubTitleIndexList()
            java.lang.Object r1 = r0.get(r7)
            java.util.List r1 = (java.util.List) r1
            r4 = 0
            if (r1 == 0) goto L8d
            int r0 = r1.size()
            java.util.ListIterator r3 = r1.listIterator(r0)
        L3f:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L8b
            java.lang.Object r1 = r3.previous()
            r0 = r1
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r8 <= r0) goto L3f
        L52:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L8d
            int r9 = r1.intValue()
        L5a:
            if (r6 == 0) goto L60
            java.lang.String r4 = r6.getEffectId()
        L60:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L8a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.String r0 = r6.getEffectId()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L8a
            com.ss.android.ugc.aweme.sticker.view.internal.mob.DefaultStickerViewMob$mobPositionedShow$mobPropShow$1 r4 = new com.ss.android.ugc.aweme.sticker.view.internal.mob.DefaultStickerViewMob$mobPositionedShow$mobPropShow$1
            r10 = r13
            r4.<init>()
            java.util.concurrent.ExecutorService r1 = r5.LIZLLL
            X.0JbS r0 = new X.0JbS
            r0.<init>()
            r1.submit(r0)
            java.lang.String r0 = r6.getEffectId()
            r2.add(r0)
        L8a:
            return
        L8b:
            r1 = r4
            goto L52
        L8d:
            r9 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703210RbQ.LJII(int, android.os.Bundle, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
