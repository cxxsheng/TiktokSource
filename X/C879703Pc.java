package X;

import com.coremedia.iso.boxes.FreeSpaceBox;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C879703Pc extends AbstractC886003Rn<Object> {
    public final C03QH b;
    public final String c;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.c;
    }

    public C879703Pc(C03QH selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.b = selector;
        this.c = FreeSpaceBox.TYPE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, long r6, java.lang.String r8) {
        /*
            r4 = this;
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            r3 = 0
            if (r0 == 0) goto L23
            int r1 = r0.getDuration()
        L15:
            int r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceSkipConfig.LIZ()
            if (r1 >= r0) goto L25
            X.03Rt<Value> r1 = r4.a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZ(r0)
            return
        L23:
            r1 = 0
            goto L15
        L25:
            int r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceSkipConfig.LIZ()
            long r0 = (long) r0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto L36
            X.03Rt<Value> r1 = r4.a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZ(r0)
            return
        L36:
            X.03Rp r2 = X.C886203Rp.LIZ
            X.03QH r1 = r4.b
            java.lang.String r0 = "sceneSelector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.List r0 = X.C886203Rp.LIZJ(r1, r3, r2)
            if (r0 == 0) goto L79
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.03Ro r2 = (X.InterfaceC886103Ro) r2
            if (r2 == 0) goto L61
            java.util.Map r1 = r2.getFeatures()
            if (r1 == 0) goto L61
            java.lang.String r0 = "user_act"
            java.lang.Object r0 = r1.get(r0)
            X.03Rm r0 = (X.C885903Rm) r0
            if (r0 == 0) goto L61
            Value r1 = r0.LIZIZ
            if (r1 != 0) goto L65
        L61:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
        L65:
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L7b
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            if (r0 <= 0) goto L7b
            X.03Rt<Value> r1 = r4.a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZ(r0)
            return
        L79:
            r2 = 0
            goto L61
        L7b:
            if (r2 == 0) goto L91
            java.util.Map r1 = r2.getFeatures()
            if (r1 == 0) goto L91
            java.lang.String r0 = "favourite_video"
            java.lang.Object r0 = r1.get(r0)
            X.03Rm r0 = (X.C885903Rm) r0
            if (r0 == 0) goto L91
            Value r0 = r0.LIZIZ
            if (r0 != 0) goto L93
        L91:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L93:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto La3
            X.03Rt<Value> r1 = r4.a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZ(r0)
            return
        La3:
            X.03Rt<Value> r0 = r4.a
            r0.LIZ(r1)
            java.lang.String r1 = r5.getAid()
            if (r1 != 0) goto Laf
            return
        Laf:
            X.03PX r0 = X.C03PX.LIZ
            java.lang.String r0 = "skip"
            X.C03PX.LJFF(r0, r8, r1)
            X.C879603Pb.LIZ(r0, r8, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879703Pc.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, long, java.lang.String):void");
    }
}
