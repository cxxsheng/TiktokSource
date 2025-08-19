package com.bytedance.android.annie.ng;

import X.C1223240hpP;
import X.C1482770oa0;
import X.C1482780oa1;
import X.C1482790oa2;
import X.C1482800oa3;
import X.C1482900oaD;
import X.C1483290oaq;
import X.InterfaceC1483140oab;
import X.InterfaceC1483320oat;
import android.app.Application;
import com.bytedance.android.annie.Annie;
import com.bytedance.ies.bullet.base.BulletSdk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnieGlobalConfig {
    public final C1223240hpP LIZ;
    public final C1483290oaq LIZIZ;
    public final C1482770oa0 LIZJ;

    public static final class Builder {
        public final Application LIZ;

        public final void initConfig() {
            BulletSdk.INSTANCE.ensureDefaultBidReady(this.LIZ);
            Application application = this.LIZ;
            Application application2 = C1482800oa3.LIZ;
            Intrinsics.checkNotNullParameter(application, "<set-?>");
            C1482800oa3.LIZ = application;
            C1482800oa3.LIZIZ = new AnnieGlobalConfig(C1482780oa1.LIZIZ, C1482780oa1.LIZJ, C1482780oa1.LIZLLL);
            Map<String, InterfaceC1483140oab> map = C1482900oaD.LIZIZ;
            synchronized (map) {
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1483140oab) ((Map.Entry) it.next()).getValue()).LIZ();
                }
            }
        }

        public final void LIZ() {
            BulletSdk.INSTANCE.ensureDefaultBidReady(this.LIZ);
            Application application = this.LIZ;
            Application application2 = C1482800oa3.LIZ;
            Intrinsics.checkNotNullParameter(application, "<set-?>");
            C1482800oa3.LIZ = application;
            AnnieGlobalConfig annieGlobalConfig = new AnnieGlobalConfig(C1482780oa1.LIZIZ, C1482780oa1.LIZJ, C1482780oa1.LIZLLL);
            new Object() { // from class: X.0oaZ
            };
            C1482800oa3.LIZIZ = annieGlobalConfig;
            C1482790oa2 c1482790oa2 = new C1482790oa2("host");
            AFLambdaS388S0000000_30 block = AFLambdaS388S0000000_30.get$arr$(1);
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(c1482790oa2.LIZLLL);
            AFLambdaS388S0000000_30 block2 = AFLambdaS388S0000000_30.get$arr$(2);
            Intrinsics.checkNotNullParameter(block2, "block");
            block2.invoke(c1482790oa2.LIZIZ);
            AFLambdaS388S0000000_30 block3 = AFLambdaS388S0000000_30.get$arr$(3);
            Intrinsics.checkNotNullParameter(block3, "block");
            block3.invoke(c1482790oa2.LIZJ);
            AFLambdaS388S0000000_30 block4 = AFLambdaS388S0000000_30.get$arr$(4);
            Intrinsics.checkNotNullParameter(block4, "block");
            block4.invoke(c1482790oa2.LJ);
            c1482790oa2.LIZ();
            if (!C1482800oa3.LJI) {
                ((InterfaceC1483320oat) Annie.LJIIIZ(InterfaceC1483320oat.class, "host")).init();
            }
            C1482800oa3.LJI = true;
            Map<String, InterfaceC1483140oab> map = C1482900oaD.LIZIZ;
            synchronized (map) {
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1483140oab) ((Map.Entry) it.next()).getValue()).LIZ();
                }
            }
        }

        public Builder(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.LIZ = application;
        }
    }

    public AnnieGlobalConfig(C1223240hpP c1223240hpP, C1483290oaq c1483290oaq, C1482770oa0 c1482770oa0) {
        this.LIZ = c1223240hpP;
        this.LIZIZ = c1483290oaq;
        this.LIZJ = c1482770oa0;
    }
}
