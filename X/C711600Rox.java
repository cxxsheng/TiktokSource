package X;

/* renamed from: X.0Rox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711600Rox {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZ(com.ss.ugc.android.editor.core.NLEEditorContext r7) {
        /*
            if (r7 != 0) goto L8
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            return r0
        L8:
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = X.C722920SHf.LJIIJ(r7)
            kotlin.Pair r1 = X.C712140Rpp.LJ(r0)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.bytedance.ies.nle.editor_jni.NLETrack r6 = r7.getSelectedTrack()
            if (r6 == 0) goto Ld7
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = X.C722920SHf.LJIILJJIL(r6)
        L33:
            if (r0 != 0) goto Lcd
            r1 = -1
        L36:
            r5 = 1
            if (r1 == r5) goto Lc9
            r0 = 2
            if (r1 == r0) goto Lc5
            r0 = 3
            if (r1 == r0) goto La2
            r0 = 4
            if (r1 == r0) goto Lc2
        L42:
            java.lang.String r1 = "none"
        L44:
            java.lang.String r0 = "track_type"
            r2.put(r0, r1)
            int r0 = r4 + r3
            if (r0 <= r5) goto L9f
            java.lang.String r1 = "1"
        L4f:
            java.lang.String r0 = "is_multi_content"
            r2.put(r0, r1)
            r0 = 0
            java.lang.String r1 = X.C677710QbO.LIZ(r4, r3, r0)
            java.lang.String r0 = "mix_type"
            r2.put(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "clip_edit_page"
            r2.put(r1, r0)
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r5 = r7.getSelectedTrackSlot()
            if (r5 == 0) goto L9e
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = X.C722920SHf.LJIIJ(r7)
            java.lang.String r1 = X.C712140Rpp.LIZLLL(r0, r5)
            java.lang.String r0 = "material_type"
            r2.put(r0, r1)
            long r3 = r5.getDuration()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r0
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "material_duration"
            r2.put(r0, r1)
            java.lang.String r1 = "slot_extra_music_id"
            boolean r0 = r5.hasExtra(r1)
            if (r0 == 0) goto L9e
            java.lang.String r1 = r5.getExtra(r1)
            java.lang.String r0 = "getExtra(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "music_id"
            r2.put(r0, r1)
        L9e:
            return r2
        L9f:
            java.lang.String r1 = "0"
            goto L4f
        La2:
            com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType r0 = com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt.LIZJ(r6)
            if (r0 == 0) goto L42
            int[] r1 = X.C713040RrH.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case -1: goto L42;
                case 0: goto Lb3;
                case 1: goto L42;
                case 2: goto Lb9;
                case 3: goto Lbc;
                case 4: goto Lbf;
                case 5: goto Lc2;
                case 6: goto Lbf;
                default: goto Lb3;
            }
        Lb3:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Lb9:
            java.lang.String r1 = "prop"
            goto L44
        Lbc:
            java.lang.String r1 = "text"
            goto L44
        Lbf:
            java.lang.String r1 = "subtitle"
            goto L44
        Lc2:
            java.lang.String r1 = "effect"
            goto L44
        Lc5:
            java.lang.String r1 = "audio"
            goto L44
        Lc9:
            java.lang.String r1 = "video"
            goto L44
        Lcd:
            int[] r1 = X.C713040RrH.LIZIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            goto L36
        Ld7:
            r0 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C711600Rox.LIZ(com.ss.ugc.android.editor.core.NLEEditorContext):java.util.Map");
    }
}
