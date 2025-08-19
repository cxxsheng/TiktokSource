package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;

/* renamed from: X.0kos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338230kos extends AbstractC1338280kox {
    public static final /* synthetic */ int h = 0;
    public AbsFlashMobDetailBottomSheet c;
    public InteractStickerStruct d;
    public Aweme e;
    public String f;
    public String g;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return "openFlashMobPanel";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final java.lang.String r15, com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig r16, boolean r17) {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder r3 = new com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder
            r3.<init>()
            r12 = r15
            r3.shootWay(r12)
            java.lang.String r11 = X.C500380Jd3.LIZ()
            kotlin.jvm.internal.Ref$ObjectRef r13 = new kotlin.jvm.internal.Ref$ObjectRef
            r13.<init>()
            r2 = 1
            r9 = r14
            if (r17 != 0) goto La8
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.e
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getMusic()
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getMid()
            if (r0 == 0) goto L29
            r3.musicId(r0)
        L29:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.e
            r7 = 0
            if (r0 == 0) goto L93
            java.lang.String r4 = r0.getStickerIDs()
            if (r4 == 0) goto L93
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = ","
            r1.<init>(r0)
            java.util.List r4 = r1.split(r4, r7)
            if (r4 == 0) goto L93
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L8e
            int r0 = r4.size()
            java.util.ListIterator r1 = r4.listIterator(r0)
        L54:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r1.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 == 0) goto L54
            int r0 = r1.nextIndex()
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r4, r0)
        L70:
            if (r1 == 0) goto L93
            java.lang.String[] r0 = new java.lang.String[r7]
            java.lang.Object[] r6 = r1.toArray(r0)
            java.lang.String[] r6 = (java.lang.String[]) r6
            if (r6 == 0) goto L93
            int r5 = r6.length
            r4 = 0
        L7e:
            if (r4 >= r5) goto L93
            r1 = r6[r4]
            boolean r0 = r8.contains(r1)
            if (r0 != 0) goto L8b
            r8.add(r1)
        L8b:
            int r4 = r4 + 1
            goto L7e
        L8e:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L70
        L93:
            boolean r0 = r8.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto La1
            java.lang.Object r0 = r8.get(r7)
            r13.element = r0
        La1:
            T r0 = r13.element
            java.lang.String r0 = (java.lang.String) r0
            r3.sticker(r0)
        La8:
            r0 = r16
            r3.stickerVideoConfig(r0)
            r3.creationId(r11)
            java.lang.String r0 = r9.f
            r3.enterFrom(r0)
            java.lang.String r0 = r9.f
            r3.shootEnterFrom(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.e
            r1 = 0
            if (r0 == 0) goto Lf7
            java.lang.String r0 = r0.getGroupId()
        Lc3:
            r3.groupId(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.e
            if (r0 == 0) goto Ld6
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto Ld6
            X.C1289670jYY.LJ(r0)
            r3.fromGroupId(r0)
        Ld6:
            com.ss.android.ugc.aweme.utils.flashmob.FlashMobViewKeva r0 = com.ss.android.ugc.aweme.utils.flashmob.FlashMobViewKeva.INSTANCE
            r0.clearReCreateStruct(r11)
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig r10 = r3.build()
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r1, r2, r1)
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            java.lang.String r0 = "getTopActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0kot r8 = new X.0kot
            r8.<init>()
            r2.asyncService(r1, r12, r8)
            return
        Lf7:
            r0 = r1
            goto Lc3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1338230kos.LIZ(java.lang.String, com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0279 A[PHI: r15
      0x0279: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v6 java.lang.String) binds: [B:93:0x0275, B:59:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027e A[PHI: r4 r15
      0x027e: PHI (r4v3 int) = (r4v2 int), (r4v16 int) binds: [B:96:0x027a, B:62:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x027e: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v5 java.lang.String) binds: [B:96:0x027a, B:62:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r46, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r47, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r48) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1338230kos.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
