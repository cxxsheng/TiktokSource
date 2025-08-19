package com.bytedance.android.anniex.model;

import X.C1527410pk0;
import X.C1528760pmB;
import X.C1534300pv7;
import X.C595810NIi;
import android.net.Uri;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestExternalJSProvider;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestLynxGenericResourceProvider;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestTemplateResourceProvider;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.LynxEngineBuilder;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.loader.LynxFontFaceLoader;
import com.lynx.tasm.provider.LynxResourceProvider;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxViewBuilderParams {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final ThreadStrategyForRendering LIZIZ;
    public final LynxGroup LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Function1<LynxViewBuilder, Unit> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final List<Behavior> LJIIL;
    public final List<C1534300pv7> LJIILIIL;
    public final Map<String, LynxResourceProvider<?, ?>> LJIILJJIL;
    public final LynxFontFaceLoader.Loader LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final String LJIJJ;
    public final boolean LJIJJLI;
    public final float LJIL;
    public HashMap<String, String> LJJ;
    public Uri LJJI;
    public final String lynxGroupName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxViewBuilderParams)) {
            return false;
        }
        LynxViewBuilderParams lynxViewBuilderParams = (LynxViewBuilderParams) obj;
        return this.LIZ == lynxViewBuilderParams.LIZ && this.LIZIZ == lynxViewBuilderParams.LIZIZ && Intrinsics.areEqual(this.LIZJ, lynxViewBuilderParams.LIZJ) && Intrinsics.areEqual(this.lynxGroupName, lynxViewBuilderParams.lynxGroupName) && this.LIZLLL == lynxViewBuilderParams.LIZLLL && this.LJ == lynxViewBuilderParams.LJ && Float.compare(this.LJFF, lynxViewBuilderParams.LJFF) == 0 && this.LJI == lynxViewBuilderParams.LJI && this.LJII == lynxViewBuilderParams.LJII && Intrinsics.areEqual(this.LJIIIIZZ, lynxViewBuilderParams.LJIIIIZZ) && this.LJIIIZ == lynxViewBuilderParams.LJIIIZ && this.LJIIJ == lynxViewBuilderParams.LJIIJ && this.LJIIJJI == lynxViewBuilderParams.LJIIJJI && Intrinsics.areEqual(this.LJIIL, lynxViewBuilderParams.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, lynxViewBuilderParams.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, lynxViewBuilderParams.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, lynxViewBuilderParams.LJIILL) && this.LJIILLIIL == lynxViewBuilderParams.LJIILLIIL && this.LJIIZILJ == lynxViewBuilderParams.LJIIZILJ && this.LJIJ == lynxViewBuilderParams.LJIJ && this.LJIJI == lynxViewBuilderParams.LJIJI && Intrinsics.areEqual(this.LJIJJ, lynxViewBuilderParams.LJIJJ) && this.LJIJJLI == lynxViewBuilderParams.LJIJJLI && Float.compare(this.LJIL, lynxViewBuilderParams.LJIL) == 0;
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        LynxGroup lynxGroup = this.LIZJ;
        int iHashCode2 = (iHashCode + (lynxGroup == null ? 0 : lynxGroup.hashCode())) * 31;
        String str = this.lynxGroupName;
        int iHashCode3 = (((((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Function1<LynxViewBuilder, Unit> function1 = this.LJIIIIZZ;
        int iHashCode4 = (((((((((((((iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31;
        LynxFontFaceLoader.Loader loader = this.LJIILL;
        int iHashCode5 = (((((((((iHashCode4 + (loader == null ? 0 : loader.hashCode())) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        String str2 = this.LJIJJ;
        return ((((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIL);
    }

    public final String toString() {
        return "LynxViewBuilderParams(enableLayoutSafepoint=" + this.LIZ + ", threadStrategy=" + this.LIZIZ + ", lynxGroup=" + this.LIZJ + ", lynxGroupName=" + this.lynxGroupName + ", presetHeightMeasureSpec=" + this.LIZLLL + ", presetWidthMeasureSpec=" + this.LJ + ", fontScale=" + this.LJFF + ", enableCreateViewAsync=" + this.LJI + ", enableSyncFlush=" + this.LJII + ", customInit=" + this.LJIIIIZZ + ", enableAutoExpose=" + this.LJIIIZ + ", screenWidth=" + this.LJIIJ + ", screenHeight=" + this.LJIIJJI + ", behaviors=" + this.LJIIL + ", modules=" + this.LJIILIIL + ", resourceProviders=" + this.LJIILJJIL + ", fontLoader=" + this.LJIILL + ", enablePendingJsTask=" + this.LJIILLIIL + ", enableJSRuntime=" + this.LJIIZILJ + ", enableAirStrictMode=" + this.LJIJ + ", enableUserCodeCache=" + this.LJIJI + ", codeCacheSourceUrl=" + this.LJIJJ + ", enableVSyncAlignedMessageLoop=" + this.LJIJJLI + ", viewZoom=" + this.LJIL + ')';
    }

    public final String getLynxGroupName() {
        return this.lynxGroupName;
    }

    public LynxViewBuilderParams() {
        this(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f);
    }

    public final LynxEngineBuilder LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        TraceEvent.beginSection("LynxViewBuilderParams:toLynxEngineBuilder");
        try {
            TraceEvent.beginSection("LynxViewBuilder:<init>");
            try {
                LynxEngineBuilder lynxEngineBuilder = new LynxEngineBuilder();
                TraceEvent.endSection("LynxViewBuilder:<init>");
                lynxEngineBuilder.setEnableVSyncAlignedMessageLoop(this.LJIJJLI);
                lynxEngineBuilder.setEnableLayoutSafepoint(this.LIZ);
                lynxEngineBuilder.setThreadStrategyForRendering(this.LIZIZ);
                lynxEngineBuilder.setLynxGroup(this.LIZJ);
                lynxEngineBuilder.setPresetMeasuredSpec(this.LJ, this.LIZLLL);
                lynxEngineBuilder.setFontScale(this.LJFF);
                lynxEngineBuilder.setEnableCreateViewAsync(this.LJI);
                lynxEngineBuilder.setEnableSyncFlush(this.LJII);
                lynxEngineBuilder.enableAutoExpose(this.LJIIIZ);
                lynxEngineBuilder.setScreenSize(this.LJIIJ, this.LJIIJJI);
                TraceEvent.beginSection("LynxViewBuilder:addBehaviors");
                try {
                    lynxEngineBuilder.addBehaviors(this.LJIIL);
                    TraceEvent.endSection("LynxViewBuilder:addBehaviors");
                    TraceEvent.beginSection("LynxViewBuilder:registerModule");
                    try {
                        for (C1534300pv7 c1534300pv7 : this.LJIILIIL) {
                            lynxEngineBuilder.registerModule(c1534300pv7.LIZIZ(), c1534300pv7.LIZ(), c1534300pv7.LIZJ());
                        }
                        TraceEvent.endSection("LynxViewBuilder:registerModule");
                        for (Map.Entry entry : MapsKt___MapsKt.asSequence(this.LJIILJJIL)) {
                            lynxEngineBuilder.setResourceProvider((String) entry.getKey(), (LynxResourceProvider) entry.getValue());
                        }
                        lynxEngineBuilder.setFontLoader(this.LJIILL);
                        lynxEngineBuilder.setEnablePendingJsTask(this.LJIILLIIL);
                        lynxEngineBuilder.setEnableJSRuntime(this.LJIIZILJ);
                        lynxEngineBuilder.setEnableAirStrictMode(this.LJIJ);
                        lynxEngineBuilder.setEnableUserCodeCache(this.LJIJI);
                        lynxEngineBuilder.setCodeCacheSourceUrl(this.LJIJJ);
                        lynxEngineBuilder.setDynamicComponentFetcher(new C1527410pk0("ttnet", sessionId));
                        lynxEngineBuilder.setGenericResourceFetcher(new ForestLynxGenericResourceProvider("ttnet", sessionId));
                        lynxEngineBuilder.setMediaResourceFetcher(new C1528760pmB(sessionId));
                        lynxEngineBuilder.setTemplateResourceFetcher(new ForestTemplateResourceProvider("ttnet", sessionId, null));
                        Uri uri = this.LJJI;
                        if (uri != null && uri.getBooleanQueryParameter("enable_lynx_generic_fetcher", false)) {
                            lynxEngineBuilder.setEnableGenericResourceFetcher(LynxBooleanOption.TRUE);
                        }
                        lynxEngineBuilder.setResourceProvider("EXTERNAL_JS_SOURCE", new ForestExternalJSProvider("ttnet", sessionId));
                        Function1<LynxViewBuilder, Unit> function1 = this.LJIIIIZZ;
                        if (function1 != null) {
                            function1.invoke(lynxEngineBuilder);
                        }
                        lynxEngineBuilder.setThreadStrategyForRendering(ThreadStrategyForRendering.MOST_ON_TASM);
                        lynxEngineBuilder.setEnablePendingJsTask(true);
                        return lynxEngineBuilder;
                    } catch (Throwable th) {
                        TraceEvent.endSection("LynxViewBuilder:registerModule");
                        throw th;
                    }
                } catch (Throwable th2) {
                    TraceEvent.endSection("LynxViewBuilder:addBehaviors");
                    throw th2;
                }
            } catch (Throwable th3) {
                TraceEvent.endSection("LynxViewBuilder:<init>");
                throw th3;
            }
        } finally {
            TraceEvent.endSection("LynxViewBuilderParams:toLynxEngineBuilder");
        }
    }

    public final LynxViewBuilder LIZIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        TraceEvent.beginSection("LynxViewBuilderParams:toLynxViewBuilder");
        try {
            TraceEvent.beginSection("LynxViewBuilder:<init>");
            try {
                LynxViewBuilder lynxViewBuilder = new LynxViewBuilder();
                TraceEvent.endSection("LynxViewBuilder:<init>");
                lynxViewBuilder.setEnableVSyncAlignedMessageLoop(this.LJIJJLI);
                lynxViewBuilder.setEnableLayoutSafepoint(this.LIZ);
                lynxViewBuilder.setThreadStrategyForRendering(this.LIZIZ);
                lynxViewBuilder.setLynxGroup(this.LIZJ);
                lynxViewBuilder.setPresetMeasuredSpec(this.LJ, this.LIZLLL);
                lynxViewBuilder.setFontScale(this.LJFF);
                lynxViewBuilder.setEnableCreateViewAsync(this.LJI);
                lynxViewBuilder.setEnableSyncFlush(this.LJII);
                lynxViewBuilder.enableAutoExpose(this.LJIIIZ);
                lynxViewBuilder.setScreenSize(this.LJIIJ, this.LJIIJJI);
                lynxViewBuilder.setLynxViewConfig(this.LJJ);
                TraceEvent.beginSection("LynxViewBuilder:addBehaviors");
                try {
                    lynxViewBuilder.addBehaviors(this.LJIIL);
                    TraceEvent.endSection("LynxViewBuilder:addBehaviors");
                    TraceEvent.beginSection("LynxViewBuilder:registerModule");
                    try {
                        for (C1534300pv7 c1534300pv7 : this.LJIILIIL) {
                            lynxViewBuilder.registerModule(c1534300pv7.LIZIZ(), c1534300pv7.LIZ(), c1534300pv7.LIZJ());
                        }
                        TraceEvent.endSection("LynxViewBuilder:registerModule");
                        for (Map.Entry entry : MapsKt___MapsKt.asSequence(this.LJIILJJIL)) {
                            lynxViewBuilder.setResourceProvider((String) entry.getKey(), (LynxResourceProvider) entry.getValue());
                        }
                        lynxViewBuilder.setFontLoader(this.LJIILL);
                        lynxViewBuilder.setEnablePendingJsTask(this.LJIILLIIL);
                        lynxViewBuilder.setEnableJSRuntime(this.LJIIZILJ);
                        lynxViewBuilder.setEnableAirStrictMode(this.LJIJ);
                        lynxViewBuilder.setEnableUserCodeCache(this.LJIJI);
                        lynxViewBuilder.setCodeCacheSourceUrl(this.LJIJJ);
                        lynxViewBuilder.setDynamicComponentFetcher(new C1527410pk0("ttnet", sessionId));
                        lynxViewBuilder.setGenericResourceFetcher(new ForestLynxGenericResourceProvider("ttnet", sessionId));
                        lynxViewBuilder.setMediaResourceFetcher(new C1528760pmB(sessionId));
                        lynxViewBuilder.setTemplateResourceFetcher(new ForestTemplateResourceProvider("ttnet", sessionId, null));
                        Uri uri = this.LJJI;
                        if (uri != null && uri.getBooleanQueryParameter("enable_lynx_generic_fetcher", false)) {
                            lynxViewBuilder.setEnableGenericResourceFetcher(LynxBooleanOption.TRUE);
                        }
                        lynxViewBuilder.setResourceProvider("EXTERNAL_JS_SOURCE", new ForestExternalJSProvider("ttnet", sessionId));
                        Function1<LynxViewBuilder, Unit> function1 = this.LJIIIIZZ;
                        if (function1 != null) {
                            function1.invoke(lynxViewBuilder);
                        }
                        return lynxViewBuilder;
                    } catch (Throwable th) {
                        TraceEvent.endSection("LynxViewBuilder:registerModule");
                        throw th;
                    }
                } catch (Throwable th2) {
                    TraceEvent.endSection("LynxViewBuilder:addBehaviors");
                    throw th2;
                }
            } catch (Throwable th3) {
                TraceEvent.endSection("LynxViewBuilder:<init>");
                throw th3;
            }
        } finally {
            TraceEvent.endSection("LynxViewBuilderParams:toLynxViewBuilder");
        }
    }

    public static final class Companion {
        /* JADX WARN: Code restructure failed: missing block: B:53:0x019e, code lost:
        
            if (r2 != null) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x01ac, code lost:
        
            if (r2 != null) goto L57;
         */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01b8  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01ca A[PHI: r5
          0x01ca: PHI (r5v5 com.lynx.tasm.ThreadStrategyForRendering) = 
          (r5v4 com.lynx.tasm.ThreadStrategyForRendering)
          (r5v3 com.lynx.tasm.ThreadStrategyForRendering)
          (r5v2 com.lynx.tasm.ThreadStrategyForRendering)
         binds: [B:72:0x01e8, B:67:0x01d9, B:62:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.bytedance.android.anniex.model.LynxViewBuilderParams parseUri(android.net.Uri r32) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 552
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.model.LynxViewBuilderParams.Companion.parseUri(android.net.Uri):com.bytedance.android.anniex.model.LynxViewBuilderParams");
        }

        public final LynxGroup getLynxGroup(String groupName, boolean z, boolean z2, String[] strArr, boolean z3) {
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            if (IConditionCallKt.enableAnnieXCardFixedLynxGroup()) {
                return C595810NIi.LIZIZ(groupName, z, z2, strArr, z3, false);
            }
            if (Intrinsics.areEqual(groupName, GeckoXAdapter.INVALID_BUCKET_ID)) {
                LynxGroup lynxGroupCreate = LynxGroup.Create(groupName, groupName, strArr, false, z2, z3);
                Intrinsics.checkNotNullExpressionValue(lynxGroupCreate, "Create(groupName, groupN…eCanvas, enableDynamicV8)");
                return lynxGroupCreate;
            }
            if (z) {
                return C595810NIi.LIZJ(groupName, z2, z3, strArr);
            }
            LynxGroup lynxGroupCreate2 = LynxGroup.Create(groupName, strArr, false, z2, z3);
            Intrinsics.checkNotNullExpressionValue(lynxGroupCreate2, "{\n                LynxGr…eDynamicV8)\n            }");
            return lynxGroupCreate2;
        }

        public final LynxGroup getLynxGroup(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4, boolean z5) {
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            if (z5) {
                return C595810NIi.LIZLLL(groupName, z2, z3, strArr, z4, true);
            }
            if (IConditionCallKt.enableAnnieXCardFixedLynxGroup()) {
                return C595810NIi.LIZIZ(groupName, z, z2, strArr, z3, z4);
            }
            if (Intrinsics.areEqual(groupName, GeckoXAdapter.INVALID_BUCKET_ID)) {
                LynxGroup lynxGroupCreate = LynxGroup.Create(groupName, groupName, strArr, false, z2, z3, z4);
                Intrinsics.checkNotNullExpressionValue(lynxGroupCreate, "Create(\n                …ization\n                )");
                return lynxGroupCreate;
            }
            if (z) {
                return C595810NIi.LIZLLL(groupName, z2, z3, strArr, z4, false);
            }
            LynxGroup lynxGroupCreate2 = LynxGroup.Create(groupName, strArr, false, z2, z3, z4);
            Intrinsics.checkNotNullExpressionValue(lynxGroupCreate2, "{\n                LynxGr…          )\n            }");
            return lynxGroupCreate2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LynxViewBuilderParams(boolean z, ThreadStrategyForRendering threadStrategy, LynxGroup lynxGroup, String str, int i, int i2, float f, boolean z2, boolean z3, Function1<? super LynxViewBuilder, Unit> function1, boolean z4, int i3, int i4, List<? extends Behavior> behaviors, List<? extends C1534300pv7> modules, Map<String, ? extends LynxResourceProvider<?, ?>> resourceProviders, LynxFontFaceLoader.Loader loader, boolean z5, boolean z6, boolean z7, boolean z8, String str2, boolean z9, float f2) {
        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(resourceProviders, "resourceProviders");
        this.LIZ = z;
        this.LIZIZ = threadStrategy;
        this.LIZJ = lynxGroup;
        this.lynxGroupName = str;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = f;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = function1;
        this.LJIIIZ = z4;
        this.LJIIJ = i3;
        this.LJIIJJI = i4;
        this.LJIIL = behaviors;
        this.LJIILIIL = modules;
        this.LJIILJJIL = resourceProviders;
        this.LJIILL = loader;
        this.LJIILLIIL = z5;
        this.LJIIZILJ = z6;
        this.LJIJ = z7;
        this.LJIJI = z8;
        this.LJIJJ = str2;
        this.LJIJJLI = z9;
        this.LJIL = f2;
    }

    public static LynxViewBuilderParams copy$default(LynxViewBuilderParams lynxViewBuilderParams, boolean z, ThreadStrategyForRendering threadStrategyForRendering, LynxGroup lynxGroup, String str, int i, int i2, float f, boolean z2, boolean z3, Function1 function1, boolean z4, int i3, int i4, List list, List list2, Map map, LynxFontFaceLoader.Loader loader, boolean z5, boolean z6, boolean z7, boolean z8, String str2, boolean z9, float f2, int i5, Object obj) {
        float f3 = f2;
        boolean z10 = z8;
        boolean z11 = z9;
        boolean z12 = z5;
        LynxFontFaceLoader.Loader loader2 = loader;
        String str3 = str2;
        Map resourceProviders = map;
        List modules = list2;
        List behaviors = list;
        Function1 function12 = function1;
        boolean z13 = z3;
        boolean z14 = z7;
        boolean z15 = z2;
        float f4 = f;
        int i6 = i;
        int i7 = i4;
        int i8 = i2;
        ThreadStrategyForRendering threadStrategy = threadStrategyForRendering;
        boolean z16 = z;
        boolean z17 = z4;
        boolean z18 = z6;
        LynxGroup lynxGroup2 = lynxGroup;
        int i9 = i3;
        String str4 = str;
        if ((i5 & 1) != 0) {
            z16 = lynxViewBuilderParams.LIZ;
        }
        if ((i5 & 2) != 0) {
            threadStrategy = lynxViewBuilderParams.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            lynxGroup2 = lynxViewBuilderParams.LIZJ;
        }
        if ((i5 & 8) != 0) {
            str4 = lynxViewBuilderParams.lynxGroupName;
        }
        if ((i5 & 16) != 0) {
            i6 = lynxViewBuilderParams.LIZLLL;
        }
        if ((i5 & 32) != 0) {
            i8 = lynxViewBuilderParams.LJ;
        }
        if ((i5 & 64) != 0) {
            f4 = lynxViewBuilderParams.LJFF;
        }
        if ((i5 & 128) != 0) {
            z15 = lynxViewBuilderParams.LJI;
        }
        if ((i5 & 256) != 0) {
            z13 = lynxViewBuilderParams.LJII;
        }
        if ((i5 & 512) != 0) {
            function12 = lynxViewBuilderParams.LJIIIIZZ;
        }
        if ((i5 & 1024) != 0) {
            z17 = lynxViewBuilderParams.LJIIIZ;
        }
        if ((i5 & 2048) != 0) {
            i9 = lynxViewBuilderParams.LJIIJ;
        }
        if ((i5 & 4096) != 0) {
            i7 = lynxViewBuilderParams.LJIIJJI;
        }
        if ((i5 & 8192) != 0) {
            behaviors = lynxViewBuilderParams.LJIIL;
        }
        if ((i5 & 16384) != 0) {
            modules = lynxViewBuilderParams.LJIILIIL;
        }
        if ((32768 & i5) != 0) {
            resourceProviders = lynxViewBuilderParams.LJIILJJIL;
        }
        if ((65536 & i5) != 0) {
            loader2 = lynxViewBuilderParams.LJIILL;
        }
        if ((131072 & i5) != 0) {
            z12 = lynxViewBuilderParams.LJIILLIIL;
        }
        if ((262144 & i5) != 0) {
            z18 = lynxViewBuilderParams.LJIIZILJ;
        }
        if ((524288 & i5) != 0) {
            z14 = lynxViewBuilderParams.LJIJ;
        }
        if ((1048576 & i5) != 0) {
            z10 = lynxViewBuilderParams.LJIJI;
        }
        if ((2097152 & i5) != 0) {
            str3 = lynxViewBuilderParams.LJIJJ;
        }
        if ((4194304 & i5) != 0) {
            z11 = lynxViewBuilderParams.LJIJJLI;
        }
        if ((i5 & 8388608) != 0) {
            f3 = lynxViewBuilderParams.LJIL;
        }
        lynxViewBuilderParams.getClass();
        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(resourceProviders, "resourceProviders");
        boolean z19 = z11;
        float f5 = f3;
        return new LynxViewBuilderParams(z16, threadStrategy, lynxGroup2, str4, i6, i8, f4, z15, z13, function12, z17, i9, i7, behaviors, modules, resourceProviders, loader2, z12, z18, z14, z10, str3, z19, f5);
    }
}
