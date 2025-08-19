package com.bytedance.android.btm.api.inner;

import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class ALogger {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final ALogger INSTANCE;
    public static final LazySet aLogWriter$delegate;
    public static String initTag;

    public final IALogWriter getALogWriter() {
        return (IALogWriter) aLogWriter$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void setALogWriter(IALogWriter iALogWriter) {
        aLogWriter$delegate.setValue(this, $$delegatedProperties[0], iALogWriter);
    }

    public final String getInitTag() {
        return initTag;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ALogger.class), "aLogWriter", "getALogWriter()Lcom/bytedance/android/btm/api/inner/IALogWriter;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        INSTANCE = new ALogger();
        initTag = "";
        aLogWriter$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(96));
    }

    public final void setInitTag(String str) {
        initTag = str;
    }

    public final void btmApiAsync(String str, Function0<? extends Object> function0) {
        IALogWriter aLogWriter = getALogWriter();
        if (aLogWriter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BTMSDK_BTM_api_");
            sb.append(str);
            aLogWriter.logAsync(StringBuilderCache.release(sb), false, function0);
        }
    }

    public final void btmMonitorAsync(String str, Function0<? extends Object> function0) {
        IALogWriter aLogWriter = getALogWriter();
        if (aLogWriter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BTMSDK_BTM_monitor_");
            sb.append(str);
            aLogWriter.logAsync(StringBuilderCache.release(sb), false, function0);
        }
    }

    public final void btmPageAsync(String str, Function0<? extends Object> function0) {
        IALogWriter aLogWriter = getALogWriter();
        if (aLogWriter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BTMSDK_BTM_page_");
            sb.append(str);
            aLogWriter.logAsync(StringBuilderCache.release(sb), false, function0);
        }
    }

    public final void btmUtilsAsync(String str, Function0<? extends Object> function0) {
        IALogWriter aLogWriter = getALogWriter();
        if (aLogWriter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BTMSDK_BTM_utils_");
            sb.append(str);
            aLogWriter.logAsync(StringBuilderCache.release(sb), false, function0);
        }
    }

    public final void bcm(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMSDK_BCM_");
        sb.append(str);
        log(StringBuilderCache.release(sb), z, function0, null);
    }

    public final void bcmInit(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init_");
        sb.append(str);
        bcm(StringBuilderCache.release(sb), z, function0);
    }

    public final void bst(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMSDK_BST_");
        sb.append(str);
        log(StringBuilderCache.release(sb), z, function0, null);
    }

    public final void btm(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMSDK_BTM_");
        sb.append(str);
        log(StringBuilderCache.release(sb), z, function0, null);
    }

    public final void btmApi(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmEvent(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmInit(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmLayer1(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layer1_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmLayer2(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layer2_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmLayer3(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layer3_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmPage(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmPageShow(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageshow_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmUnknown(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void btmUtils(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("utils_");
        sb.append(str);
        btm(StringBuilderCache.release(sb), z, function0);
    }

    public final void devtool(String str, boolean z, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMSDK_DevTool_");
        sb.append(str);
        log(StringBuilderCache.release(sb), z, function0, null);
    }

    public final void bcmMonitor(String str, boolean z, Integer num, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMSDK_BCM_monitor_");
        sb.append(str);
        log(StringBuilderCache.release(sb), z, function0, num);
    }

    public final void btmMonitor(String str, boolean z, Integer num, Function0<? extends Object> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMSDK_BTM_monitor_");
        sb.append(str);
        log(StringBuilderCache.release(sb), z, function0, num);
    }

    private final void log(String str, boolean z, Function0<? extends Object> function0, Integer num) {
        if (initTag.length() > 0) {
            IALogWriter aLogWriter = getALogWriter();
            if (aLogWriter != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(initTag);
                aLogWriter.log(StringBuilderCache.release(sb), z, function0, num);
                return;
            }
            return;
        }
        IALogWriter aLogWriter2 = getALogWriter();
        if (aLogWriter2 == null) {
            return;
        }
        aLogWriter2.log(str, z, function0, num);
    }
}
