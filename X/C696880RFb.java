package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.SplitShootDefaultTab;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.services.composer.camera.CameraTabConverter;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.UIAdjust;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.DuetSwitchMainContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.ChangeTabMobKt;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.FeatureConfigTabLandingHandlerOrder;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.FunctionLandingHandler;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.RememberLastPublishTabConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsEffectLandingTabConfig;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696880RFb {
    public static final C696880RFb LIZ = new C696880RFb();

    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9 A[PHI: r0
      0x00a9: PHI (r0v19 java.lang.String) = (r0v18 java.lang.String), (r0v24 java.lang.String) binds: [B:35:0x00a7, B:30:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Intent r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "restore"
            r4 = 0
            int r1 = r6.getIntExtra(r0, r4)
            r0 = 1
            r3 = -1
            java.lang.String r2 = "shoot_mode"
            if (r1 == r0) goto Lb3
            r0 = 2
            if (r1 == r0) goto Lb3
        L15:
            java.lang.String r0 = "record_default_tab"
            int r0 = r6.getIntExtra(r0, r3)
            com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil r1 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LJIILL(r0)
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r5 = com.ss.android.ugc.aweme.shootmode.CameraShootModeKt.findCameraShootModeByTag(r0)
            if (r5 == 0) goto L69
            if (r7 == 0) goto L69
            java.lang.String r0 = r5.getLabel()
            boolean r0 = X.C083P.LIZJ(r0, r7)
            if (r0 == 0) goto L69
        L3c:
            X.0kqJ r4 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pre open camera, landing = "
            r1.append(r0)
            java.lang.String r0 = r5.getLabel()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILJJIL(r4, r2, r0)
            com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil r1 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LIZJ
            java.lang.String r0 = r5.getUiTag()
            r1.getClass()
            java.lang.Integer r0 = com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil.LJIILLIIL(r0)
            if (r0 == 0) goto L68
            int r3 = r0.intValue()
        L68:
            return r3
        L69:
            java.lang.String r1 = "creation"
            boolean r0 = r6.hasExtra(r1)
            if (r0 == 0) goto L97
            java.io.Serializable r1 = r6.getSerializableExtra(r1)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.Creation
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r1
            if (r1 == 0) goto L97
            com.ss.ugc.aweme.creation.camera.CameraComposer r0 = r1.getCamera()
            if (r0 == 0) goto L97
            com.ss.ugc.aweme.creation.camera.Mode r0 = r0.getMode()
            if (r0 == 0) goto L97
            java.lang.String r1 = r0.getCurrentMode()
            if (r1 == 0) goto L97
            com.ss.android.ugc.aweme.services.composer.camera.CameraTabConverter r0 = com.ss.android.ugc.aweme.services.composer.camera.CameraTabConverter.INSTANCE
            java.lang.String r0 = r0.getTabTag(r1)
            if (r0 != 0) goto La9
        L97:
            if (r7 == 0) goto Lb0
            java.lang.String r0 = X.C083P.LIZ(r7)
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r0 = com.ss.android.ugc.aweme.shootmode.CameraShootModeKt.findCameraShootModeByLabel(r0)
            if (r0 == 0) goto Lb0
            java.lang.String r0 = r0.getUiTag()
            if (r0 == 0) goto Lb0
        La9:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r5 = com.ss.android.ugc.aweme.shootmode.CameraShootModeKt.findCameraShootModeByTag(r0)
            if (r5 == 0) goto Lb0
            goto L3c
        Lb0:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r5 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_QUICK
            goto L3c
        Lb3:
            int r1 = r6.getIntExtra(r2, r4)
            r0 = 10
            if (r1 == r0) goto Lcb
            r0 = 11
            if (r1 == r0) goto Lc7
            r0 = 14
            if (r1 != r0) goto L15
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r5 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND
            goto L3c
        Lc7:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r5 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND
            goto L3c
        Lcb:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r5 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C696880RFb.LIZ(android.content.Intent, java.lang.String):int");
    }

    public static void LIZIZ(Context context, final ShortVideoContext shortVideoContext) {
        String name;
        CameraShootMode cameraShootMode;
        Intrinsics.checkNotNullParameter(context, "context");
        if (shortVideoContext == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFY
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                FeatureConfig featureConfig;
                PageCamera pageCamera;
                FeatureCamera feature;
                UIAdjust uiAdjust;
                Creation creation = this.LIZ.U6;
                if ((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (uiAdjust = feature.getUiAdjust()) == null || !Intrinsics.areEqual(uiAdjust.getLandingQuickShootMode(), Boolean.TRUE)) && !C2268221DjV.LIZ().LJLIIIL().LJFF(this.LIZ)) {
                    if (this.LIZ.LJLLLL()) {
                        ShortVideoContext shortVideoContext2 = this.LIZ;
                        DuetSwitchMainContext duetSwitchMainContext = shortVideoContext2.p4;
                        if (duetSwitchMainContext != null && duetSwitchMainContext.a && duetSwitchMainContext.c) {
                            shortVideoContext2.p4 = new DuetSwitchMainContext(duetSwitchMainContext.a, this.LIZ.b.s, duetSwitchMainContext.c);
                            this.LIZ.b.s = new DuetContext(0);
                            return new C697000RFn(CameraShootMode.SHOOT_MODE_QUICK, false);
                        }
                        return new C697000RFn(CameraShootMode.SHOOT_MODE_COMBINE, false);
                    }
                    return C697020RFp.LIZLLL;
                }
                return new C697000RFn(CameraShootMode.SHOOT_MODE_QUICK, false);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFg
            public final ShortVideoContext LIZ;

            /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
            @Override // X.AbstractC697010RFo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC696990RFm LIZ() {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r3 = r4.LIZ
                    boolean r0 = r3.u1
                    if (r0 == 0) goto L3b
                    int r1 = r3.x2
                    r0 = 10
                    if (r1 == r0) goto L38
                    r0 = 11
                    if (r1 == r0) goto L35
                    r0 = 14
                    if (r1 == r0) goto L32
                    r2 = 0
                    r0 = 15
                    if (r1 == r0) goto L1f
                L19:
                    boolean r0 = X.C701330RWe.LJJLI(r3)
                    if (r0 == 0) goto L21
                L1f:
                    com.ss.android.ugc.aweme.shootmode.CameraShootMode r2 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_QUICK
                L21:
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.LIZ
                    boolean r0 = r0.W4
                    if (r0 == 0) goto L29
                    com.ss.android.ugc.aweme.shootmode.CameraShootMode r2 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_PHOTO
                L29:
                    if (r2 == 0) goto L3b
                    X.0RFn r1 = new X.0RFn
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
                L32:
                    com.ss.android.ugc.aweme.shootmode.CameraShootMode r2 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND
                    goto L19
                L35:
                    com.ss.android.ugc.aweme.shootmode.CameraShootMode r2 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND
                    goto L19
                L38:
                    com.ss.android.ugc.aweme.shootmode.CameraShootMode r2 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND
                    goto L19
                L3b:
                    X.0RFp r0 = X.C697020RFp.LIZLLL
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C696930RFg.LIZ():X.0RFm");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFZ
            public final ShortVideoContext LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, X.0RFn] */
            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                int i = this.LIZ.P5;
                if (i != -1) {
                    FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
                    Integer numValueOf = Integer.valueOf(i);
                    familiarRecordPageUtil.getClass();
                    String strLJIILL = FamiliarRecordPageUtil.LJIILL(numValueOf);
                    if (strLJIILL != null) {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = new C697000RFn(CameraShootModeKt.findCameraShootModeByTagNonNull(strLJIILL), false);
                        }
                        return (AbstractC696990RFm) callScope.getCallResult().value;
                    }
                }
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFf
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                CameraComposer camera;
                Mode mode;
                String currentMode;
                String tabTag;
                Creation creation = this.LIZ.U6;
                if (creation != null && (camera = creation.getCamera()) != null && (mode = camera.getMode()) != null && (currentMode = mode.getCurrentMode()) != null && (tabTag = CameraTabConverter.INSTANCE.getTabTag(currentMode)) != null && tabTag.length() != 0) {
                    return new C697000RFn(CameraShootModeKt.findCameraShootModeByTagNonNull(tabTag), true);
                }
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFh
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                int i;
                int i2;
                if (C683750Ql8.LIZIZ(this.LIZ) && (i2 = this.LIZ.P5) != 18 && i2 != 19) {
                    return new C697000RFn(CameraShootMode.SHOOT_MODE_TEXT, false);
                }
                if (C683750Ql8.LIZ(this.LIZ) && (i = this.LIZ.P5) != 18 && i != 19) {
                    return new C697000RFn(CameraShootMode.SHOOT_MODE_PHOTO, false);
                }
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new FunctionLandingHandler(shortVideoContext));
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFa
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                String str = this.LIZ.C1;
                if (StringExtKt.isNotNullOrEmpty(str) && ArraysKt___ArraysKt.contains(((ToolsEffectLandingTabConfig.EffectLandingTabConfig) ToolsEffectLandingTabConfig.LIZIZ.getValue()).getPhoto(), str)) {
                    return new C697000RFn(CameraShootMode.SHOOT_MODE_PHOTO, false);
                }
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFd
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                CameraShootMode cameraShootMode2;
                String shootWay = this.LIZ.getEditReportModel().getShootWay();
                if (C696970RFk.LIZ(shootWay)) {
                    if ((RememberLastPublishTabConfig.LIZ().LIZ() && RememberLastPublishTabConfig.LIZ().LIZJ()) || !Intrinsics.areEqual("direct_shoot", shootWay) || !StringExtKt.isNotNullOrEmpty(this.LIZ.d5)) {
                        String string = C697030RFq.LIZ.getString("last_publish_tab", "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        CameraShootMode cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(string);
                        if (cameraShootModeFindCameraShootModeByLabel != null && C696970RFk.LIZIZ(string)) {
                            if (C687490QrA.LIZ(cameraShootModeFindCameraShootModeByLabel)) {
                                CameraShootMode[] cameraShootModeArrValues = CameraShootMode.values();
                                int length = cameraShootModeArrValues.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        cameraShootMode2 = cameraShootModeArrValues[i];
                                        if (Intrinsics.areEqual(cameraShootMode2.getLabel(), SplitShootDefaultTab.LIZ())) {
                                            break;
                                        }
                                        i++;
                                    } else {
                                        cameraShootMode2 = CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND;
                                        break;
                                    }
                                }
                                return new C697000RFn(cameraShootMode2, false);
                            }
                            return new C697000RFn(cameraShootModeFindCameraShootModeByLabel, false);
                        }
                    } else {
                        return C697020RFp.LIZLLL;
                    }
                }
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        if (((Boolean) FeatureConfigTabLandingHandlerOrder.LIZ.getValue()).booleanValue()) {
            arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFe
                public final ShortVideoContext LIZ;

                @Override // X.AbstractC697010RFo
                public final AbstractC696990RFm LIZ() {
                    CameraShootMode cameraShootModeFindCameraShootModeByLabel;
                    FeatureCameraTab featureCameraTabLJIIJ = C701330RWe.LJIIJ(this.LIZ);
                    if (featureCameraTabLJIIJ != null) {
                        String strFindSubLandingModeId = featureCameraTabLJIIJ.findSubLandingModeId();
                        if (strFindSubLandingModeId != null && (cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(strFindSubLandingModeId)) != null) {
                            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("use tab config landing = ");
                            sb.append(cameraShootModeFindCameraShootModeByLabel);
                            C1G59.LJIILJJIL(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
                            return new C697000RFn(cameraShootModeFindCameraShootModeByLabel, true);
                        }
                        return C697020RFp.LIZLLL;
                    }
                    return C697020RFp.LIZLLL;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(shortVideoContext);
                    Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                    this.LIZ = shortVideoContext;
                }
            });
        }
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFc
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                FeatureCameraTab featureCameraTabLJIIJ;
                CameraShootMode cameraShootModeFindCameraShootModeByLabel;
                String shootWay = this.LIZ.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                CameraShootMode cameraShootModeFindCameraShootModeByLabel2 = CameraShootModeKt.findCameraShootModeByLabel(C083P.LIZ(shootWay));
                if (cameraShootModeFindCameraShootModeByLabel2 != null) {
                    return new C697000RFn(cameraShootModeFindCameraShootModeByLabel2, false);
                }
                if (!((Boolean) FeatureConfigTabLandingHandlerOrder.LIZ.getValue()).booleanValue() && (featureCameraTabLJIIJ = C701330RWe.LJIIJ(this.LIZ)) != null) {
                    String strFindSubLandingModeId = featureCameraTabLJIIJ.findSubLandingModeId();
                    if (strFindSubLandingModeId != null && (cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(strFindSubLandingModeId)) != null) {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("use tab config landing = ");
                        sb.append(cameraShootModeFindCameraShootModeByLabel);
                        C1G59.LJIILJJIL(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
                        return new C697000RFn(cameraShootModeFindCameraShootModeByLabel, true);
                    }
                    return C697020RFp.LIZLLL;
                }
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new AbstractC697010RFo(shortVideoContext) { // from class: X.0RFj
            public final ShortVideoContext LIZ;

            @Override // X.AbstractC697010RFo
            public final AbstractC696990RFm LIZ() {
                ShortVideoContext shortVideoContext2 = this.LIZ;
                Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
                C701330RWe.LJJIIZI(shortVideoContext2);
                return C697020RFp.LIZLLL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shortVideoContext);
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
            }
        });
        arrayList.add(new C0RFX(context, shortVideoContext));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC697010RFo abstractC697010RFo = (AbstractC697010RFo) it.next();
            AbstractC696990RFm abstractC696990RFmLIZ = abstractC697010RFo.LIZ();
            if (abstractC696990RFmLIZ.LIZ && (cameraShootMode = abstractC696990RFmLIZ.LIZIZ) != null) {
                if (!abstractC696990RFmLIZ.LIZJ) {
                    String label = cameraShootMode.getLabel();
                    String shootWay = shortVideoContext.getEditReportModel().getShootWay();
                    if (shootWay == null) {
                        shootWay = "";
                    }
                    if (C083P.LIZJ(label, shootWay)) {
                    }
                }
                shortVideoContext.C2 = abstractC696990RFmLIZ.LIZIZ;
                name = abstractC697010RFo.getClass().getName();
                if (name == null || StringsKt__StringsKt.isBlank(name)) {
                    shortVideoContext.C2 = CameraShootMode.SHOOT_MODE_QUICK;
                }
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("landing = ");
                sb.append(shortVideoContext.C2.getLabel());
                sb.append(", handler=");
                sb.append(name);
                C1G59.LJIILJJIL(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
                ChangeTabMobKt.LIZIZ(shortVideoContext.C2.getUiTag(), false, shortVideoContext);
            }
        }
        name = null;
        shortVideoContext.C2 = CameraShootMode.SHOOT_MODE_QUICK;
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("landing = ");
        sb2.append(shortVideoContext.C2.getLabel());
        sb2.append(", handler=");
        sb2.append(name);
        C1G59.LJIILJJIL(c1339120kqJ2, "shoot_mode", StringBuilderCache.release(sb2));
        ChangeTabMobKt.LIZIZ(shortVideoContext.C2.getUiTag(), false, shortVideoContext);
    }
}
