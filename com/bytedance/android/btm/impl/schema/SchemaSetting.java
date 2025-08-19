package com.bytedance.android.btm.impl.schema;

import X.C1F0C;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class SchemaSetting {
    public static final /* synthetic */ KProperty[] LIZ;
    public static boolean LIZIZ;
    public static C1F0C LIZJ;
    public static final LazySet LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final SchemaSetting LJI;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(SchemaSetting.class), "isInitialized", "isInitialized()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LJI = new SchemaSetting();
        LIZIZ = true;
        LIZJ = new C1F0C();
        LIZLLL = new LazySet(AFLambdaS348S0000000_50.get$arr$(172));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(170));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(171));
    }

    public static void LIZ() {
        String setting;
        ISettingDepend schemaSettingDepend = BtmHostDependManager.INSTANCE.getSchemaSettingDepend();
        if (schemaSettingDepend != null && (setting = schemaSettingDepend.getSetting()) != null) {
            try {
                LIZIZ = false;
                Object objFromJson = ((Gson) LJFF.getValue()).fromJson(setting, C1F0C.class);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(originSche…maRulesModel::class.java)");
                LIZJ = (C1F0C) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.sc.SchemaSetting", "parseSync", "java/lang/Exception", ProfileManager.VERSION);
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1005, "", null, null, false, 28, null);
            }
        }
    }
}
