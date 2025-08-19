package X;

/* renamed from: X.0RC2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RC2 {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[PHI: r2
      0x0088: PHI (r2v2 java.lang.String) = 
      (r2v1 java.lang.String)
      (r2v4 java.lang.String)
      (r2v6 java.lang.String)
      (r2v7 java.lang.String)
      (r2v8 java.lang.String)
     binds: [B:8:0x003b, B:30:0x0086, B:24:0x0069, B:18:0x0055, B:12:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.content.Intent r7, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r8, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r9, java.util.List r10) {
        /*
            java.lang.String r0 = "shortVideoContext"
            r5 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "infiniComposer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "resources"
            r4 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r3 = X.C701330RWe.LJI(r5)
            r6 = r7
            if (r3 != 0) goto L24
            if (r6 == 0) goto Lac
            java.lang.String r0 = "extra_ai_creation_model"
            android.os.Parcelable r3 = r6.getParcelableExtra(r0)
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r3 = (com.ss.android.ugc.aweme.shortvideo.model.AICreationModel) r3
            if (r3 == 0) goto Lac
        L24:
            java.util.List r0 = r8.getPacks()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.services.composer.editor.PackComposer r0 = (com.ss.android.ugc.aweme.services.composer.editor.PackComposer) r0
            kotlin.jvm.internal.ALambdaS94S0400000_16 r2 = new kotlin.jvm.internal.ALambdaS94S0400000_16
            r7 = 1
            r2.<init>(r3, r4, r5, r6, r7)
            r0.aiCreationComposer(r2)
            java.lang.String r2 = r3.getPresetMusic()
            if (r2 != 0) goto L88
            com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r0 = r5.L1
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.getMusicId()
            if (r2 != 0) goto L88
        L47:
            com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r0 = r5.L1
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.shortvideo.model.MusicModel r0 = r0.getMusicModel()
            if (r0 == 0) goto L57
            java.lang.String r2 = r0.getMusicId()
            if (r2 != 0) goto L88
        L57:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.getEffect()
            if (r0 == 0) goto L6b
            java.util.List r0 = r0.getMusic()
            if (r0 == 0) goto L6b
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L88
        L6b:
            com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader r1 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LIZ
            java.lang.String r0 = r3.getEffectList()
            r1.getClass()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LJ(r0)
            if (r0 == 0) goto Lb3
            java.util.List r0 = r0.getMusic()
            if (r0 == 0) goto Lb3
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lb3
        L88:
            kotlin.jvm.internal.ALambdaS67S1000000_16 r1 = new kotlin.jvm.internal.ALambdaS67S1000000_16
            r0 = 1
            r1.<init>(r2, r0)
            r8.audio(r1)
        L91:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.getEffect()
            if (r0 == 0) goto Lac
            if (r6 == 0) goto Lac
            java.lang.Boolean r1 = X.C0RXB.LIZJ(r5, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lad
            java.lang.String r1 = "1"
        La7:
            java.lang.String r0 = "is_default_prop"
            r6.putExtra(r0, r1)
        Lac:
            return
        Lad:
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto La7
        Lb3:
            r0 = 35
            kotlin.jvm.internal.AFLambdaS371S0000000_16 r0 = kotlin.jvm.internal.AFLambdaS371S0000000_16.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS371S0000000_16 r0 = (kotlin.jvm.internal.AFLambdaS371S0000000_16) r0
            r8.audio(r0)
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RC2.LIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, java.util.List):void");
    }
}
