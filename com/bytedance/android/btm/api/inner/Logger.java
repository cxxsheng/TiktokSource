package com.bytedance.android.btm.api.inner;

import com.bytedance.android.btm.api.util.LazySet;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@Deprecated(message = "use ALogger")
/* loaded from: classes47.dex */
public final class Logger {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Logger INSTANCE;
    public static final LazySet logWriter$delegate;

    public final ILogWriter getLogWriter() {
        return (ILogWriter) logWriter$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void setLogWriter(ILogWriter iLogWriter) {
        logWriter$delegate.setValue(this, $$delegatedProperties[0], iLogWriter);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Logger.class), "logWriter", "getLogWriter()Lcom/bytedance/android/btm/api/inner/ILogWriter;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        INSTANCE = new Logger();
        logWriter$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(97));
    }

    public final void d(Function0<? extends Object> function0) {
        d("btm_debug", function0);
    }

    public final void e(Function0<? extends Object> function0) {
        e("btm_error", function0);
    }

    public final void i(Function0<? extends Object> function0) {
        i("btm_info", function0);
    }

    public final void v(Function0<? extends Object> function0) {
        v("btm_verbose", function0);
    }

    public final void w(Function0<? extends Object> function0) {
        w("btm_warning", function0);
    }

    public final void api(String str, Function0<? extends Object> function0) {
        ILogWriter logWriter = getLogWriter();
        if (logWriter != null) {
            logWriter.api(str, function0);
        }
    }

    public final void d(String str, Function0<? extends Object> function0) {
        ILogWriter logWriter = getLogWriter();
        if (logWriter != null) {
            logWriter.d(str, function0);
        }
    }

    public final void e(String str, Function0<? extends Object> function0) {
        ILogWriter logWriter = getLogWriter();
        if (logWriter != null) {
            logWriter.e(str, function0);
        }
    }

    public final void i(String str, Function0<? extends Object> function0) {
        ILogWriter logWriter = getLogWriter();
        if (logWriter != null) {
            logWriter.i(str, function0);
        }
    }

    public final void v(String str, Function0<? extends Object> function0) {
        ILogWriter logWriter = getLogWriter();
        if (logWriter != null) {
            logWriter.v(str, function0);
        }
    }

    public final void w(String str, Function0<? extends Object> function0) {
        ILogWriter logWriter = getLogWriter();
        if (logWriter != null) {
            logWriter.w(str, function0);
        }
    }
}
