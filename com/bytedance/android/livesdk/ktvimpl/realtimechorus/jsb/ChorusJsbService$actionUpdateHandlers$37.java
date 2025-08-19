package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C07;
import X.C1295704vQ;
import X.C289910BHu;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.dialog.RealTimeChrousCellularDialog;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$37 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$37(Object obj) {
        super(1, obj, ChorusJsbService.class, "showCellularDialog", "showCellularDialog(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(((ChorusJsbService) this.receiver).LIZIZ.get());
        if (fragmentActivityLIZIZ != null) {
            RealTimeChrousCellularDialog.Companion.getClass();
            RealTimeChrousCellularDialog realTimeChrousCellularDialog = new RealTimeChrousCellularDialog();
            FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            realTimeChrousCellularDialog.show(supportFragmentManager, RealTimeChrousCellularDialog.TAG);
            PluginProperty<Long> pluginProperty = C0C07.LJJJJJ;
            C289910BHu.LJ(pluginProperty, Long.valueOf(pluginProperty.LIZ().longValue() + 1));
            PluginProperty<Long> pluginProperty2 = C0C07.LJJJJJL;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, lValueOf);
        }
        return new JsonObject();
    }
}
