package com.bytedance.android.btm.api.bst;

import android.app.Activity;
import com.bytedance.android.btm.api.model.EventModelV1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface IBstInnerService {
    void forceUploadAlog();

    void hookApplog(EventModelV1 eventModelV1);

    void init();

    void monitor(int i, String str, String str2, Throwable th, boolean z, boolean z2, Function1<? super JSONObject, Unit> function1);

    Activity pickTopActivity();

    public static final class DefaultImpls {
        public static /* synthetic */ void monitor$default(IBstInnerService iBstInnerService, int i, String str, String str2, Throwable th, boolean z, boolean z2, Function1 function1, int i2, Object obj) {
            AFLambdaS378S0000000_20 aFLambdaS378S0000000_20 = function1;
            boolean z3 = z;
            Throwable th2 = th;
            String str3 = str;
            if (obj == null) {
                String str4 = "";
                if ((i2 & 2) != 0) {
                    str3 = "";
                }
                if ((i2 & 4) == 0) {
                    str4 = str2;
                }
                if ((i2 & 8) != 0) {
                    th2 = null;
                }
                boolean z4 = false;
                if ((i2 & 16) != 0) {
                    z3 = false;
                }
                if ((i2 & 32) == 0) {
                    z4 = z2;
                }
                if ((i2 & 64) != 0) {
                    aFLambdaS378S0000000_20 = AFLambdaS378S0000000_20.get$arr$(0);
                }
                iBstInnerService.monitor(i, str3, str4, th2, z3, z4, aFLambdaS378S0000000_20);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitor");
        }
    }
}
