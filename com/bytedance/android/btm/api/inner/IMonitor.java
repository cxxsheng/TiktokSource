package com.bytedance.android.btm.api.inner;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public interface IMonitor {
    void check(boolean z, Function0<? extends Object> function0);

    void checkPageBtm(String str, String str2, int i);

    void monitor(int i, String str, Object obj, Throwable th, boolean z);

    void monitor(int i, String str, Object obj, Throwable th, boolean z, Function1<? super JSONObject, Unit> function1);

    void monitor(int i, String str, String str2, Object obj, Throwable th, boolean z, Function1<? super JSONObject, Unit> function1);

    public static final class DefaultImpls {
        public static /* synthetic */ void monitor$default(IMonitor iMonitor, int i, String str, Object obj, Throwable th, boolean z, int i2, Object obj2) {
            boolean z2 = z;
            Object obj3 = obj;
            String str2 = str;
            if (obj2 == null) {
                if ((i2 & 2) != 0) {
                    str2 = "";
                }
                Throwable th2 = null;
                if ((i2 & 4) != 0) {
                    obj3 = null;
                }
                if ((i2 & 8) == 0) {
                    th2 = th;
                }
                if ((i2 & 16) != 0) {
                    z2 = false;
                }
                iMonitor.monitor(i, str2, obj3, th2, z2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitor");
        }

        public static /* synthetic */ void monitor$default(IMonitor iMonitor, int i, String str, Object obj, Throwable th, boolean z, Function1 function1, int i2, Object obj2) {
            AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = function1;
            boolean z2 = z;
            Object obj3 = obj;
            String str2 = str;
            if (obj2 == null) {
                if ((i2 & 2) != 0) {
                    str2 = "";
                }
                Throwable th2 = null;
                if ((i2 & 4) != 0) {
                    obj3 = null;
                }
                if ((i2 & 8) == 0) {
                    th2 = th;
                }
                if ((i2 & 16) != 0) {
                    z2 = false;
                }
                if ((i2 & 32) != 0) {
                    aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(2);
                }
                iMonitor.monitor(i, str2, obj3, th2, z2, aFLambdaS381S0000000_23);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitor");
        }

        public static /* synthetic */ void monitor$default(IMonitor iMonitor, int i, String str, String str2, Object obj, Throwable th, boolean z, Function1 function1, int i2, Object obj2) {
            String str3 = str2;
            AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = function1;
            Object obj3 = obj;
            boolean z2 = z;
            if (obj2 == null) {
                if ((i2 & 4) != 0) {
                    str3 = "";
                }
                Throwable th2 = null;
                if ((i2 & 8) != 0) {
                    obj3 = null;
                }
                if ((i2 & 16) == 0) {
                    th2 = th;
                }
                if ((i2 & 32) != 0) {
                    z2 = false;
                }
                if ((i2 & 64) != 0) {
                    aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(3);
                }
                iMonitor.monitor(i, str, str3, obj3, th2, z2, aFLambdaS381S0000000_23);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitor");
        }
    }
}
