package com.bytedance.android.ec.core.opt.monitor;

import X.C0E5M;
import X.C0E5R;
import X.C317520CPz;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ReportDuration implements C0E5R {
    public static final C317520CPz Companion = new Object() { // from class: X.0CPz
    };

    @JvmStatic
    public static final void register() {
        Companion.getClass();
        C0E5M.LIZ.LIZIZ(new ReportDuration());
    }

    @Override // X.C0E5R
    public void onReport(String business, JSONObject data) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(data, "data");
        ECEventService.INSTANCE.logV3(business, data);
    }
}
