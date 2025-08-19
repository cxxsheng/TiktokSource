package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pa3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521240pa3 implements InterfaceC1521610pae {
    public static final C1521250pa4 LIZIZ = new Function3<Context, AbstractBridge, LatchProcessOptions, InterfaceC1521610pae>() { // from class: X.0pa4
        @Override // kotlin.jvm.functions.Function3
        public final InterfaceC1521610pae invoke(Context context, AbstractBridge abstractBridge, LatchProcessOptions options) {
            Context context2 = context;
            AbstractBridge bridge = abstractBridge;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(bridge, "bridge");
            Intrinsics.checkNotNullParameter(options, "options");
            return new C1521240pa3(context2, (C1517570pU8) bridge);
        }
    };
    public final JsBridge2 LIZ;

    @Override // X.InterfaceC1521610pae
    public final void release() {
        this.LIZ.release();
    }

    public C1521240pa3(Context context, C1517570pU8 bridgeImpl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bridgeImpl, "bridgeImpl");
        AbstractC1520060pY9 abstractC1520060pY9 = new AbstractC1520060pY9() { // from class: X.0pa5
            @Override // X.AbstractC1520060pY9
            public final View LIZIZ() {
                return null;
            }
        };
        C1520300pYX c1520300pYX = JsBridge2.LJI;
        Environment environment = new Environment(abstractC1520060pY9);
        environment.LIZJ = bridgeImpl;
        environment.LJFF = context;
        environment.setShouldFlattenData(true);
        environment.setJsObjectName("ToutiaoJSBridge");
        environment.disableAllPermissionCheck();
        environment.setDataConverter(new IDataConverter() { // from class: X.01kG
            public final Gson LIZ = new Gson();

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T t2) {
                String json = GsonProtectorUtils.toJson(this.LIZ, t2);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(value)");
                return json;
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                return (T) GsonProtectorUtils.fromJson(this.LIZ, data, type);
            }
        });
        JsBridge2 jsBridge2Build = environment.build();
        Intrinsics.checkNotNullExpressionValue(jsBridge2Build, "create(object : AbsHybri…      })\n        .build()");
        this.LIZ = jsBridge2Build;
    }
}
