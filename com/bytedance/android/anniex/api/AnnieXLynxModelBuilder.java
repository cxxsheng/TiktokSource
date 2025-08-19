package com.bytedance.android.anniex.api;

import X.C1430140nD7;
import X.C1527630pkM;
import X.C1527680pkR;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.AnnieXLynxModelKt;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.utils.UrlExtKt;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLynxModelBuilder {
    public static final C1527680pkR LJFF = new C1527680pkR();
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final LynxViewBuilderParams LIZJ;
    public final boolean LIZLLL;
    public Map<String, Object> LJ;

    public final boolean copyModelBugfix() {
        return IConditionCallKt.enableCopyDataBugfix();
    }

    public final void initAnnieX() {
        Context contextLIZ = AnnieXRuntime.LIZ().LIZ();
        if (contextLIZ != null) {
            AnnieX.INSTANCE.ensureLynxInitialized(contextLIZ);
        }
    }

    public AnnieXLynxModelBuilder() {
        this("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
    }

    public final String preBuild(Uri uri) {
        TraceEvent.beginSection("AnnieXLynxModelBuilder:preBuild");
        try {
            LJFF.getClass();
            String sessionId = C1527680pkR.LIZ();
            MonitorManager monitorManager = MonitorManager.LIZ;
            String bid = this.LIZ;
            monitorManager.getClass();
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            MonitorManager.LJIJI(bid, sessionId, "AnnieXCard");
            MonitorManager.LJJLI(uri, sessionId);
            return sessionId;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:preBuild");
        }
    }

    public final LynxViewBuilderParams updateLynxViewBuilderParams(Uri uri) {
        TraceEvent.beginSection("AnnieXLynxModelBuilder:updateLynxViewBuilderParams");
        try {
            LynxViewBuilderParams lynxViewBuilderParamsCopy$default = this.LIZJ;
            if (lynxViewBuilderParamsCopy$default.LJIJI) {
                lynxViewBuilderParamsCopy$default = LynxViewBuilderParams.copy$default(lynxViewBuilderParamsCopy$default, false, null, null, null, 0, 0, 0.0f, false, false, null, false, 0, 0, null, null, null, null, false, false, false, false, UrlExtKt.LIZ(uri), false, 0.0f, 14680063, null);
                if (IConditionCallKt.enableLynxViewBuilderParamsFix()) {
                    LynxViewBuilderParams lynxViewBuilderParams = this.LIZJ;
                    lynxViewBuilderParamsCopy$default.LJJ = lynxViewBuilderParams.LJJ;
                    lynxViewBuilderParamsCopy$default.LJJI = lynxViewBuilderParams.LJJI;
                }
            }
            return lynxViewBuilderParamsCopy$default;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:updateLynxViewBuilderParams");
        }
    }

    public final AnnieXLynxModel copy(AnnieXLynxModel model, TemplateData templateData, TemplateData templateData2) {
        AnnieXLynxModel annieXLynxModelCopy$default;
        TemplateData globalProps;
        Intrinsics.checkNotNullParameter(model, "model");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:copy");
        try {
            String strPreBuild = preBuild(model.getOriginalUri());
            if (copyModelBugfix()) {
                if (templateData2 != null) {
                    globalProps = templateData2;
                } else {
                    globalProps = model.getGlobalProps();
                    if (globalProps != null) {
                    }
                }
                globalProps.put("containerID", strPreBuild);
            }
            if (templateData != null) {
                if (templateData2 != null) {
                    templateData2.flush();
                    annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(model, null, null, null, templateData2, null, null, strPreBuild, templateData, null, false, false, null, null, false, null, 32567, null);
                    annieXLynxModelCopy$default.LJIIZILJ = model.LJIIZILJ;
                } else {
                    annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(model, null, null, null, null, null, null, strPreBuild, templateData, null, false, false, null, null, false, null, 32575, null);
                    annieXLynxModelCopy$default.LJIIZILJ = model.LJIIZILJ;
                }
            } else if (templateData2 != null) {
                templateData2.flush();
                annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(model, null, null, null, templateData2, null, null, strPreBuild, null, null, false, false, null, null, false, null, 32695, null);
                annieXLynxModelCopy$default.LJIIZILJ = model.LJIIZILJ;
            } else {
                annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(model, null, null, null, null, null, null, strPreBuild, null, null, false, false, null, null, false, null, 32703, null);
                annieXLynxModelCopy$default.LJIIZILJ = model.LJIIZILJ;
            }
            MonitorManager.LIZ.getClass();
            MonitorManager.LJIJJ(strPreBuild);
            return annieXLynxModelCopy$default;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:copy");
        }
    }

    public final TemplateData mergeGlobalProps(Uri uri, String str, Map<String, ? extends Object> map) {
        Map<String, Object> mapLIZIZ;
        TraceEvent.beginSection("AnnieXLynxModelBuilder:mergeGlobalProps");
        try {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mergeGlobalProps:");
            sb.append(str);
            hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
            if (this.LJ == null) {
                GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
                KitType kitType = KitType.LYNX;
                String str2 = this.LIZ;
                globalPropsHelper.getClass();
                Map<String, Object> mapLIZ = GlobalPropsHelper.LIZ(str2, kitType);
                mapLIZ.put("useXBridge3", Boolean.TRUE);
                mapLIZ.put("usePiperData", Boolean.FALSE);
                if (!IConditionCallKt.enableCardBuilderPropsFix()) {
                    for (Map.Entry<String, Object> entry : this.LIZIZ.entrySet()) {
                        mapLIZ.put(entry.getKey(), entry.getValue());
                    }
                }
                if (mapLIZ.get("osVersion") == null || String.valueOf(mapLIZ.get("osVersion")).length() == 0) {
                    BulletDeviceUtils.INSTANCE.getClass();
                    String RELEASE = Build.VERSION.RELEASE;
                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get osVersion by cache == null, osVersion is");
                    sb2.append(RELEASE);
                    String strRelease = StringBuilderCache.release(sb2);
                    HybridLogger.INSTANCE.i("AnnieX", strRelease, null, null);
                    mapLIZ.put("osVersion", RELEASE);
                    C1430140nD7.LIZ(strRelease);
                }
                this.LJ = mapLIZ;
            }
            TemplateData templateDataEmpty = TemplateData.empty();
            Map<String, Object> map2 = this.LJ;
            if (map2 != null) {
                Intrinsics.checkNotNull(map2);
                templateDataEmpty.updateData(map2);
                if (IConditionCallKt.enableCardBuilderPropsFix()) {
                    templateDataEmpty.updateData(this.LIZIZ);
                }
                GlobalPropsHelper globalPropsHelper2 = GlobalPropsHelper.INSTANCE;
                KitType kitType2 = KitType.LYNX;
                String str3 = this.LIZ;
                boolean z = this.LIZLLL;
                globalPropsHelper2.getClass();
                templateDataEmpty.updateData(GlobalPropsHelper.LJIILIIL(kitType2, uri, str3, str, z));
                templateDataEmpty.put("containerID", str);
                AnnieX annieX = AnnieX.INSTANCE;
                String str4 = this.LIZ;
                annieX.getClass();
                IAnnieXBizPropsProvider iAnnieXBizPropsProvider = (IAnnieXBizPropsProvider) AnnieX.LJI(IAnnieXBizPropsProvider.class, str4);
                if (iAnnieXBizPropsProvider != null && (mapLIZIZ = iAnnieXBizPropsProvider.LIZIZ(kitType2, this.LIZ, uri)) != null) {
                    templateDataEmpty.updateData(mapLIZIZ);
                }
                if (map != null) {
                    templateDataEmpty.updateData(map);
                }
            }
            TraceEvent.beginSection("TemplateData:flush");
            try {
                templateDataEmpty.flush();
                return templateDataEmpty;
            } finally {
                TraceEvent.endSection("TemplateData:flush");
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:mergeGlobalProps");
        }
    }

    public AnnieXLynxModelBuilder(String bid, Map<String, ? extends Object> globalProps, LynxViewBuilderParams lynxViewBuilderParams, boolean z) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(lynxViewBuilderParams, "lynxViewBuilderParams");
        this.LIZ = bid;
        this.LIZIZ = globalProps;
        this.LIZJ = lynxViewBuilderParams;
        this.LIZLLL = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnnieXLynxModel buildInCompactMode(byte[] template, Uri uri, TemplateData templateData, String enterFrom) {
        TemplateData templateDataEmpty;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:buildInCompactMode");
        try {
            initAnnieX();
            String strPreBuild = preBuild(uri);
            LynxViewBuilderParams lynxViewBuilderParamsUpdateLynxViewBuilderParams = updateLynxViewBuilderParams(uri);
            Map<String, Object> map = this.LIZIZ;
            if (map != null && !map.isEmpty()) {
                templateDataEmpty = TemplateData.empty();
                templateDataEmpty.updateData(this.LIZIZ);
            } else {
                templateDataEmpty = null;
            }
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            AnnieXLynxModel annieXLynxModel = new AnnieXLynxModel(string, uri, (String) null, templateDataEmpty, (Object) (0 == true ? 1 : 0), lynxViewBuilderParamsUpdateLynxViewBuilderParams, strPreBuild, templateData, AnnieXLynxModelKt.toComparableByteArray(template), false, true, (AnnieXLynxModel.SSRHydrateConfig) (0 == true ? 1 : 0), enterFrom, (AnnieXLynxModel.CompactConfig) (0 == true ? 1 : 0), 27156);
            MonitorManager.LIZ.getClass();
            MonitorManager.LJIJJ(strPreBuild);
            return annieXLynxModel;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:buildInCompactMode");
        }
    }

    public final AnnieXLynxModel build(Uri uri, boolean z, TemplateData templateData, Map<String, ? extends Object> map, String enterFrom) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:build");
        try {
            return build(uri, z, templateData, map, false, enterFrom);
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:build");
        }
    }

    public final AnnieXLynxModel build(Uri uri, boolean z, TemplateData templateData, Map<String, ? extends Object> map, boolean z2, String enterFrom) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:build");
        try {
            return build(uri, z, templateData, map, z2, enterFrom, true);
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:build");
        }
    }

    public final AnnieXLynxModel build(Uri uri, boolean z, TemplateData templateData, Map<String, ? extends Object> map, boolean z2, String enterFrom, boolean z3) {
        AnnieXLynxModel annieXLynxModelBuild$anniex_release;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:buildInCompactMode");
        try {
            if (Intrinsics.areEqual(this.LIZ, "Loki")) {
                initAnnieX();
                String str = this.LIZ;
                LynxViewBuilderParams lynxViewBuilderParams = this.LIZJ;
                LJFF.getClass();
                annieXLynxModelBuild$anniex_release = C1527630pkM.LIZ(uri, str, lynxViewBuilderParams, C1527680pkR.LIZ());
            } else {
                annieXLynxModelBuild$anniex_release = build$anniex_release(uri, preBuild(uri), z, templateData, map, z2, enterFrom, z3);
            }
            return annieXLynxModelBuild$anniex_release;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:buildInCompactMode");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnnieXLynxModel build(byte[] template, Uri uri, TemplateData templateData, Map<String, ? extends Object> map, boolean z, AnnieXLynxModel.SSRHydrateConfig sSRHydrateConfig, String enterFrom) {
        LynxViewBuilderParams lynxViewBuilderParamsUpdateLynxViewBuilderParams;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:build");
        try {
            initAnnieX();
            String strPreBuild = preBuild(uri);
            if (!z) {
                lynxViewBuilderParamsUpdateLynxViewBuilderParams = updateLynxViewBuilderParams(uri);
            } else {
                lynxViewBuilderParamsUpdateLynxViewBuilderParams = this.LIZJ;
            }
            TemplateData templateDataMergeGlobalProps = mergeGlobalProps(uri, strPreBuild, map);
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            AnnieXLynxModel annieXLynxModel = new AnnieXLynxModel(string, uri, (String) null, templateDataMergeGlobalProps, (Object) (0 == true ? 1 : 0), lynxViewBuilderParamsUpdateLynxViewBuilderParams, strPreBuild, templateData, AnnieXLynxModelKt.toComparableByteArray(template), z, false, sSRHydrateConfig, enterFrom, (AnnieXLynxModel.CompactConfig) (0 == true ? 1 : 0), 25620);
            MonitorManager.LIZ.getClass();
            MonitorManager.LJIJJ(strPreBuild);
            return annieXLynxModel;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:build");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8 A[Catch: all -> 0x01cb, TryCatch #2 {all -> 0x01cb, blocks: (B:20:0x005f, B:53:0x012b, B:55:0x0131, B:58:0x017c, B:63:0x01a8, B:65:0x01b5, B:67:0x01bb, B:26:0x0081, B:44:0x00e1, B:48:0x00ed, B:52:0x0118), top: B:107:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d5 A[Catch: all -> 0x0251, TRY_ENTER, TryCatch #0 {all -> 0x0251, blocks: (B:3:0x001c, B:7:0x002c, B:14:0x003b, B:17:0x0044, B:23:0x0075, B:57:0x0178, B:68:0x01bd, B:69:0x01c3, B:75:0x01d5, B:77:0x01d9, B:79:0x01df, B:81:0x01ea, B:83:0x01f0, B:93:0x0210, B:97:0x021f, B:85:0x01f6, B:87:0x01fc, B:88:0x0204, B:28:0x0091, B:30:0x0097, B:35:0x00c8, B:38:0x00cf, B:42:0x00d9, B:43:0x00de, B:34:0x00b8, B:46:0x00e7, B:50:0x00f2, B:32:0x009d), top: B:103:0x001c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0204 A[Catch: all -> 0x0251, TryCatch #0 {all -> 0x0251, blocks: (B:3:0x001c, B:7:0x002c, B:14:0x003b, B:17:0x0044, B:23:0x0075, B:57:0x0178, B:68:0x01bd, B:69:0x01c3, B:75:0x01d5, B:77:0x01d9, B:79:0x01df, B:81:0x01ea, B:83:0x01f0, B:93:0x0210, B:97:0x021f, B:85:0x01f6, B:87:0x01fc, B:88:0x0204, B:28:0x0091, B:30:0x0097, B:35:0x00c8, B:38:0x00cf, B:42:0x00d9, B:43:0x00de, B:34:0x00b8, B:46:0x00e7, B:50:0x00f2, B:32:0x009d), top: B:103:0x001c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anniex.model.AnnieXLynxModel build$anniex_release(android.net.Uri r41, java.lang.String r42, boolean r43, com.lynx.tasm.TemplateData r44, java.util.Map<java.lang.String, ? extends java.lang.Object> r45, boolean r46, java.lang.String r47, boolean r48) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.api.AnnieXLynxModelBuilder.build$anniex_release(android.net.Uri, java.lang.String, boolean, com.lynx.tasm.TemplateData, java.util.Map, boolean, java.lang.String, boolean):com.bytedance.android.anniex.model.AnnieXLynxModel");
    }
}
