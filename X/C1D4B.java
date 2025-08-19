package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4B, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4B extends C1D4F<C1D4T> {
    @Override // X.C1D4F
    public final void LIZIZ(C1D4W c1d4w) {
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1("homepage_familiar");
        }
        this.LIZIZ.LJIIJJI(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D4B(C2254101D4j mobHelper, FTDHandlerManager processor) {
        super(mobHelper, processor);
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(processor, "processor");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
    
        if (r4 == null) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // X.C1D4F
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final X.C1D4T r17, final kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.familiar.notice.FTDShowResult, kotlin.Unit> r18) {
        /*
            r16 = this;
            java.lang.String r0 = "data"
            r14 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "handlerCallback"
            r13 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = X.C1D4H.LIZJ()
            r1 = 0
            r11 = r16
            if (r0 == 0) goto L33
            X.1D4a r0 = r14.LIZJ
            boolean r0 = r0.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L33
            java.lang.String r0 = "当前在朋友页,无需展示"
            X.C1D4H.LIZLLL(r11, r0)
            r11.LIZIZ(r1)
            com.ss.android.ugc.aweme.familiar.notice.FTDShowResult r0 = com.ss.android.ugc.aweme.familiar.notice.FTDShowResult.BUBBLE_FAIL
            r13.invoke(r0)
            return
        L33:
            X.1D4I r4 = r14.LIZIZ
            java.lang.String r5 = "homepage_familiar"
            int r6 = r4.LIZIZ
            com.ss.android.ugc.aweme.share.command.UrlStruct r7 = r4.LIZJ
            java.lang.String r8 = r4.LIZLLL
            java.lang.Integer r9 = r4.LJ
            java.lang.String r10 = r4.LIZ
            java.lang.String r3 = X.C1D4H.LIZ(r14)
            boolean r2 = r4.LJFF
            boolean r0 = r4 instanceof X.C1D4V
            java.lang.String r1 = "<set-?>"
            if (r0 == 0) goto L7d
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r8)
            if (r0 != 0) goto L70
            if (r7 != 0) goto L70
            if (r9 != 0) goto L70
            X.0cb7 r4 = new X.0cb7
            r4.<init>(r5, r10, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r4.LIZIZ = r3
            r4.LIZLLL = r2
            if (r4 != 0) goto L97
        L65:
            java.lang.String r0 = "bubble is null"
            X.C1D4H.LIZLLL(r11, r0)
            com.ss.android.ugc.aweme.familiar.notice.FTDShowResult r0 = com.ss.android.ugc.aweme.familiar.notice.FTDShowResult.BUBBLE_FAIL
            r13.invoke(r0)
            return
        L70:
            X.0cbA r4 = new X.0cbA
            r4.<init>(r5, r6, r7, r8, r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r4.LIZIZ = r3
            r4.LIZLLL = r2
            goto L97
        L7d:
            boolean r0 = r4 instanceof X.C1D4U
            if (r0 == 0) goto Lba
            X.10NT r4 = new X.10NT
            r4 = r4
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.String r0 = X.C1D4H.LIZ(r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r4.LIZIZ = r0
            r4.LIZLLL = r2
        L97:
            X.1D4I r0 = r14.LIZIZ
            java.lang.String r15 = X.C1D4H.LIZ(r14)
            X.1D4X r10 = r0.LJI
            android.os.Bundle r1 = r14.LIZ
            java.lang.String r0 = "familiar_ui_count"
            java.lang.String r12 = r1.getString(r0)
            if (r12 != 0) goto Lab
            java.lang.String r12 = ""
        Lab:
            X.1D5G r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
            if (r0 == 0) goto Lb9
            X.1D49 r9 = new X.1D49
            r9.<init>()
            r0.Cb0(r4, r9)
        Lb9:
            return
        Lba:
            java.lang.String r0 = "data.showInfo is not BaseFTBubble"
            X.C1D4H.LIZLLL(r11, r0)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1D4B.LIZJ(X.1D4T, kotlin.jvm.functions.Function1):void");
    }
}
