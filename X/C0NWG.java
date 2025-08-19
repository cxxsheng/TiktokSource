package X;

/* renamed from: X.0NWG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NWG {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    @com.bytedance.dataplatform.config.SettingPanel("橱窗支持的动态native组件")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ() {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "getwinsup4dyntyp4"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "ecom_window_supported_dynamic_types"
            if (r0 == 0) goto L39
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L2a
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.util.List> r1 = java.util.List.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L92
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto L92
        L2a:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.util.List> r1 = java.util.List.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto Lb0
            goto La5
        L39:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L64
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L64
            r0 = 0
        L58:
            if (r0 != 0) goto L78
            X.01lH r0 = new X.01lH
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            goto L66
        L64:
            r0 = 1
            goto L58
        L66:
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L6f
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L6f
            if (r0 == 0) goto L78
            goto L79
        L6f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L78:
            r0 = 0
        L79:
            if (r0 != 0) goto Lb0
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto L97
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.util.List> r1 = java.util.List.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L92
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
        L92:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La9
            goto Lb1
        L97:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La9
            java.lang.Class<java.util.List> r1 = java.util.List.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto Lb0
        La5:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La9
            goto Lb0
        La9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            goto Lb1
        Lb0:
            r5 = r0
        Lb1:
            java.util.List r5 = (java.util.List) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NWG.LIZ():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074 A[Catch: all -> 0x00a2, TRY_ENTER, TryCatch #0 {all -> 0x00a2, blocks: (B:4:0x0014, B:6:0x001a, B:8:0x0028, B:27:0x008b, B:9:0x002c, B:30:0x009e, B:22:0x0074, B:24:0x007a, B:26:0x0088, B:28:0x0090), top: B:36:0x0012 }] */
    @com.bytedance.dataplatform.config.SettingPanel("橱窗首屏加载卡片数量")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ() {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            r0 = 10
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1tab2fir1req1pag2siz"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_tab_first_request_page_size"
            if (r0 == 0) goto L3b
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L2c
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La2
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La2
            goto L8b
        L2c:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La2
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto La9
            goto L9e
        L3b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L74
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L74
            X.0NWH r0 = new X.0NWH
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L6b
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L6b
            if (r0 == 0) goto L74
            goto La9
        L6b:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L74:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L90
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La2
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La2
        L8b:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> La2
            goto Laa
        L90:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> La2
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto La9
        L9e:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> La2
            goto La9
        La2:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            goto Laa
        La9:
            r5 = r0
        Laa:
            java.lang.Number r5 = (java.lang.Number) r5
            int r0 = r5.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NWG.LIZIZ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[Catch: all -> 0x009e, TRY_ENTER, TryCatch #1 {all -> 0x009e, blocks: (B:4:0x0010, B:6:0x0016, B:8:0x0024, B:27:0x0087, B:9:0x0028, B:30:0x009a, B:22:0x0070, B:24:0x0076, B:26:0x0084, B:28:0x008c), top: B:38:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() {
        /*
            com.google.gson.Gson r0 = X.C599300NVt.LIZ
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r0 = X.C599300NVt.LIZIZ
            java.lang.String r4 = "1"
            java.lang.String r3 = "get1vancon29all4tab2"
            java.lang.String r2 = "c.b.a.wi.sho1.ut.win"
            java.lang.String r6 = "window_vane_control_all_tab"
            if (r0 == 0) goto L37
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L28
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> L9e
            if (r0 != 0) goto L87
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L9e
            goto L87
        L28:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> L9e
            if (r0 != 0) goto La5
            goto L9a
        L37:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "debug.shopping.mock."
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r7 = com.bytedance.watson.assist.utils.SystemProperties.get(r1, r0)
            if (r7 == 0) goto L70
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L70
            X.0NWI r0 = new X.0NWI
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            com.google.gson.Gson r0 = X.C599300NVt.LIZ     // Catch: java.lang.Exception -> L67
            java.lang.Object r0 = r0.fromJson(r7, r1)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L70
            goto La5
        L67:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
        L70:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L8c
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> L9e
            if (r0 != 0) goto L87
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L9e
        L87:
            java.lang.Object r5 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r6, r0, r5)     // Catch: java.lang.Throwable -> L9e
            goto La6
        L8c:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L9e
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r6, r1, r5, r0)     // Catch: java.lang.Throwable -> L9e
            if (r0 != 0) goto La5
        L9a:
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L9e
            goto La5
        L9e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            goto La6
        La5:
            r5 = r0
        La6:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NWG.LIZJ():boolean");
    }
}
