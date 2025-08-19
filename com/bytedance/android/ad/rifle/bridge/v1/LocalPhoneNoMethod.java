package com.bytedance.android.ad.rifle.bridge.v1;

import X.AbstractC1513890pOC;
import X.C526480Ke3;
import X.InterfaceC1515590pQw;
import X.InterfaceC1515600pQx;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LocalPhoneNoMethod extends AbstractC1513890pOC {
    public final String b = "localPhoneNo";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
        super.setProviderFactory(xContextProviderFactory);
        if (provideContext(InterfaceC1515600pQx.class) == null) {
            Intrinsics.checkExpressionValueIsNotNull(InterfaceC1515600pQx.class.getSimpleName(), "T::class.java.simpleName");
        }
    }

    /* renamed from: com.bytedance.android.ad.rifle.bridge.v1.LocalPhoneNoMethod$handle$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function3<InterfaceC1515600pQx, JSONObject, InterfaceC1515590pQw, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getPhoneToken";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(InterfaceC1515600pQx.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getPhoneToken(Lorg/json/JSONObject;Lcom/bytedance/android/ad/rifle/service/CarrierInfoService$ResultCallback;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1515600pQx interfaceC1515600pQx, JSONObject jSONObject, InterfaceC1515590pQw interfaceC1515590pQw) {
            interfaceC1515600pQx.LIZ();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1515600pQx interfaceC1515600pQx, JSONObject jSONObject, InterfaceC1515590pQw interfaceC1515590pQw) {
            invoke2(interfaceC1515600pQx, jSONObject, interfaceC1515590pQw);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.ad.rifle.bridge.v1.LocalPhoneNoMethod$handle$2, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReference implements Function3<InterfaceC1515600pQx, JSONObject, InterfaceC1515590pQw, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(3);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getPhoneMask";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(InterfaceC1515600pQx.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getPhoneMask(Lorg/json/JSONObject;Lcom/bytedance/android/ad/rifle/service/CarrierInfoService$ResultCallback;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1515600pQx interfaceC1515600pQx, JSONObject jSONObject, InterfaceC1515590pQw interfaceC1515590pQw) {
            interfaceC1515600pQx.LIZIZ();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1515600pQx interfaceC1515600pQx, JSONObject jSONObject, InterfaceC1515590pQw interfaceC1515590pQw) {
            invoke2(interfaceC1515600pQx, jSONObject, interfaceC1515590pQw);
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, final XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        boolean z;
        Function3 function3;
        Object objProvideContext = provideContext(InterfaceC1515600pQx.class);
        if (objProvideContext == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "carrier service missing", null, 8, null);
            return;
        }
        boolean z2 = false;
        if (C526480Ke3.LIZ(xReadableMap, "getToken") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C526480Ke3.LIZ(xReadableMap, "getMask") == 1) {
            z2 = true;
        }
        if (z) {
            function3 = AnonymousClass1.INSTANCE;
        } else if (z2) {
            function3 = AnonymousClass2.INSTANCE;
        } else {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, "none of mask and token requested", null, 8, null);
            return;
        }
        function3.invoke(objProvideContext, new JSONObject(), new InterfaceC1515590pQw() { // from class: X.0pQv
        });
    }
}
