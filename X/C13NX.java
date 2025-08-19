package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13NX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NX implements VideoUrlHook {
    public static final C13NX a = new C13NX();

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "PersonalVideoMaxResolutionHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        Boolean boolIsPersonalVideoMaxResolutionOpt = PlayerSettingCenter.isPersonalVideoMaxResolutionOpt();
        Intrinsics.checkNotNullExpressionValue(boolIsPersonalVideoMaxResolutionOpt, "<get-isPersonalVideoMaxResolutionOpt>(...)");
        return boolIsPersonalVideoMaxResolutionOpt.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.playerkit.videoview.urlselector.Output process(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook.Chain r12) {
        /*
            r11 = this;
            r7 = 0
            if (r12 == 0) goto L3d
            com.ss.android.ugc.playerkit.videoview.urlselector.Input r8 = r12.input()
            if (r8 == 0) goto L3e
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r6 = r8.getUrlModel()
        Ld:
            X.13NX r5 = X.C13NX.a
            if (r6 == 0) goto L99
            java.util.List r0 = r6.getBitRate()
            if (r0 == 0) goto L90
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r0)
            if (r0 == 0) goto L90
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r0
            int r0 = r0.getVideoWidth()
            if (r0 <= 0) goto L26
            r3.add(r1)
            goto L26
        L3d:
            r8 = r7
        L3e:
            r6 = r7
            goto Ld
        L40:
            java.util.Iterator r10 = r3.iterator()
            boolean r0 = r10.hasNext()
            if (r0 != 0) goto L5a
            r9 = r7
        L4b:
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r9 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r9
            if (r9 == 0) goto L90
            java.util.List r0 = r9.urlList()
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = X.C20042413Nj.LIZ(r5, r0, r6, r9, r8)
            if (r0 == 0) goto L90
            return r0
        L5a:
            java.lang.Object r9 = r10.next()
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L4b
            r0 = r9
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r0
            int r4 = r0.getVideoWidth()
            r3 = 1000000(0xf4240, float:1.401298E-39)
            int r4 = r4 * r3
            int r0 = r0.getBitRate()
            int r4 = r4 - r0
        L74:
            java.lang.Object r2 = r10.next()
            r0 = r2
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r0
            int r1 = r0.getVideoWidth()
            int r1 = r1 * r3
            int r0 = r0.getBitRate()
            int r1 = r1 - r0
            if (r4 >= r1) goto L89
            r9 = r2
            r4 = r1
        L89:
            boolean r0 = r10.hasNext()
            if (r0 != 0) goto L74
            goto L4b
        L90:
            java.util.List r0 = r6.getUrlList()
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r7 = X.C20042413Nj.LIZ(r5, r0, r6, r7, r8)
            return r7
        L99:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13NX.process(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook$Chain):com.ss.android.ugc.playerkit.videoview.urlselector.Output");
    }
}
