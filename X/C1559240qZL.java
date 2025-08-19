package X;

import X.C1516800pSt;
import X.C1516820pSv;
import X.C1572290quO;
import X.InterfaceC1559290qZQ;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.lynx_adapter_impl.LynxBehaviorFactory$createLynxBehavior$1;
import com.bytedance.ies.lynx.lynx_adapter.annotation.LynxPropWrapper;
import com.bytedance.ies.lynx.lynx_adapter.annotation.LynxUIMethodWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.BehaviorClassWarmer;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.PaintingContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.utils.LynxUIMethodsExecutor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559240qZL {
    public static final C1559240qZL LIZ = new C1559240qZL();

    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.ies.bullet.lynx_adapter_impl.LynxBehaviorFactory$createLynxBehavior$1] */
    public static LynxBehaviorFactory$createLynxBehavior$1 LIZ(final AbstractC1559250qZM abstractC1559250qZM) {
        final String str = abstractC1559250qZM.LIZ;
        final boolean z = abstractC1559250qZM.LIZIZ;
        return new Behavior(str, z) { // from class: com.bytedance.ies.bullet.lynx_adapter_impl.LynxBehaviorFactory$createLynxBehavior$1
            @Override // com.lynx.tasm.behavior.Behavior
            public final BehaviorClassWarmer createClassWarmer() {
                abstractC1559250qZM.getClass();
                return null;
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                abstractC1559250qZM.getClass();
                return new ShadowNode() { // from class: com.bytedance.ies.bullet.lynx_adapter_impl.LynxBehaviorFactoryKt$transform$2
                    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
                    public final void onCollectExtraUpdates(PaintingContext paintingContext) {
                        super.onCollectExtraUpdates(paintingContext);
                    }
                };
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                abstractC1559250qZM.getClass();
                return null;
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                final LynxUIWrapper<? extends View> lynxUIWrapperLIZ = abstractC1559250qZM.LIZ(new C1572290quO(lynxContext.getBaseContext()));
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                Method[] declaredMethods = lynxUIWrapperLIZ.getClass().getDeclaredMethods();
                Intrinsics.checkExpressionValueIsNotNull(declaredMethods, "this.javaClass.declaredMethods");
                ArrayList arrayList = new ArrayList();
                for (Method it : declaredMethods) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    Annotation[] annotations = it.getAnnotations();
                    Intrinsics.checkExpressionValueIsNotNull(annotations, "it.annotations");
                    for (Annotation annotation : annotations) {
                        if ((annotation instanceof LynxPropWrapper) || (annotation instanceof LynxUIMethodWrapper)) {
                            arrayList.add(it);
                            break;
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Method method = (Method) it2.next();
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    Annotation[] annotations2 = method.getAnnotations();
                    Intrinsics.checkExpressionValueIsNotNull(annotations2, "method.annotations");
                    int length = annotations2.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Annotation annotation2 = annotations2[i];
                        if (annotation2 instanceof LynxPropWrapper) {
                            if (annotation2 != null) {
                                linkedHashMap.put(((LynxPropWrapper) annotation2).name(), method);
                            }
                        } else {
                            i++;
                        }
                    }
                    Annotation[] annotations3 = method.getAnnotations();
                    Intrinsics.checkExpressionValueIsNotNull(annotations3, "method.annotations");
                    int length2 = annotations3.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            Annotation annotation3 = annotations3[i2];
                            if (annotation3 instanceof LynxUIMethodWrapper) {
                                if (annotation3 != null) {
                                    lynxUIWrapperLIZ.getMUIMethods().put(method.getName(), method);
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                lynxUIWrapperLIZ.setMPropSetter(new C1516820pSv() { // from class: X.0pSu
                    /* JADX WARN: Removed duplicated region for block: B:73:0x00fe  */
                    @Override // X.C1516820pSv, X.InterfaceC1516830pSw
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void setProperty(java.lang.String r7, java.lang.Object r8) {
                        /*
                            Method dump skipped, instructions count: 281
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1516810pSu.setProperty(java.lang.String, java.lang.Object):void");
                    }
                });
                final LynxBehaviorFactoryKt$transform$3 lynxBehaviorFactoryKt$transform$3 = new LynxBehaviorFactoryKt$transform$3(lynxUIWrapperLIZ, lynxContext, lynxContext);
                try {
                    if (!lynxUIWrapperLIZ.getMUIMethods().isEmpty()) {
                        Field field = LynxUIMethodsExecutor.class.getDeclaredField("LYNX_UI_METHOD_INVOKER_MAP");
                        Intrinsics.checkExpressionValueIsNotNull(field, "field");
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (obj != null) {
                            ((HashMap) obj).put(LynxBehaviorFactoryKt$transform$3.class, new LynxUIMethodInvokerProxy() { // from class: com.bytedance.ies.bullet.lynx_adapter_impl.LynxBehaviorFactory$createLynxBehavior$1$createUI$2$1
                                @Override // com.bytedance.ies.bullet.lynx_adapter_impl.LynxUIMethodInvokerProxy, com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
                                public final /* bridge */ /* synthetic */ void invoke(LynxBaseUI lynxBaseUI, String str2, ReadableMap readableMap, Callback callback) {
                                    LIZ((LynxUI) lynxBaseUI, str2, readableMap, callback);
                                }

                                @Override // com.bytedance.ies.bullet.lynx_adapter_impl.LynxUIMethodInvokerProxy
                                public final void LIZ(LynxUI<? extends View> lynxUI, String str2, ReadableMap readableMap, final Callback callback) {
                                    Method method2 = lynxUIWrapperLIZ.getMUIMethods().get(str2);
                                    if (method2 != null) {
                                        try {
                                            Class<?>[] paramTypes = method2.getParameterTypes();
                                            Intrinsics.checkExpressionValueIsNotNull(paramTypes, "paramTypes");
                                            if (paramTypes.length == 0) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxUIWrapperLIZ, new Object[0]);
                                                return;
                                            }
                                            InterfaceC1559290qZQ interfaceC1559290qZQ = null;
                                            if (paramTypes.length == 1) {
                                                Class<?> cls = paramTypes[0];
                                                if (Intrinsics.areEqual(cls, ReadableMap.class)) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxUIWrapperLIZ, new Object[]{readableMap});
                                                    return;
                                                }
                                                if (Intrinsics.areEqual(cls, Callback.class)) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxUIWrapperLIZ, new Object[]{callback});
                                                    return;
                                                }
                                                if (Intrinsics.areEqual(cls, ReadableMapWrapper.class)) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxUIWrapperLIZ, new Object[]{C1516800pSt.LIZIZ(readableMap)});
                                                    return;
                                                }
                                                if (Intrinsics.areEqual(cls, InterfaceC1559290qZQ.class)) {
                                                    LynxUIWrapper lynxUIWrapper = lynxUIWrapperLIZ;
                                                    Object[] objArr = new Object[1];
                                                    if (callback != null) {
                                                        interfaceC1559290qZQ = new InterfaceC1559290qZQ() { // from class: X.0qZP
                                                            @Override // X.InterfaceC1559290qZQ
                                                            public final void invoke(Object... objArr2) {
                                                                callback.invoke(objArr2);
                                                            }
                                                        };
                                                    }
                                                    objArr[0] = interfaceC1559290qZQ;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxUIWrapper, objArr);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (paramTypes.length == 2) {
                                                if (Intrinsics.areEqual(paramTypes[0], ReadableMap.class) && Intrinsics.areEqual(paramTypes[1], Callback.class)) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxBehaviorFactoryKt$transform$3, new Object[]{readableMap, callback});
                                                    return;
                                                }
                                                if (Intrinsics.areEqual(paramTypes[0], ReadableMapWrapper.class) && Intrinsics.areEqual(paramTypes[1], InterfaceC1559290qZQ.class)) {
                                                    LynxUI lynxUI2 = lynxBehaviorFactoryKt$transform$3;
                                                    Object[] objArr2 = new Object[2];
                                                    objArr2[0] = C1516800pSt.LIZIZ(readableMap);
                                                    if (callback != null) {
                                                        interfaceC1559290qZQ = new InterfaceC1559290qZQ() { // from class: X.0qZP
                                                            @Override // X.InterfaceC1559290qZQ
                                                            public final void invoke(Object... objArr22) {
                                                                callback.invoke(objArr22);
                                                            }
                                                        };
                                                    }
                                                    objArr2[1] = interfaceC1559290qZQ;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, lynxUI2, objArr2);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (callback != null) {
                                                new InterfaceC1559290qZQ() { // from class: X.0qZP
                                                    @Override // X.InterfaceC1559290qZQ
                                                    public final void invoke(Object... objArr22) {
                                                        callback.invoke(objArr22);
                                                    }
                                                }.invoke(4);
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ie.bul.lynx_adapter_impl.LynxBehaviorFactory$createLynxBehavior$1$createUI$2$1", "handleUIMethod", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        }
                                    }
                                }
                            });
                            return lynxBehaviorFactoryKt$transform$3;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.HashMap<java.lang.Class<*>, com.lynx.tasm.behavior.utils.LynxUIMethodInvoker<*>> /* = java.util.HashMap<java.lang.Class<*>, com.lynx.tasm.behavior.utils.LynxUIMethodInvoker<*>> */");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.lynx_adapter_impl.LynxBehaviorFactory$createLynxBehavior$1", "createUI", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return lynxBehaviorFactoryKt$transform$3;
            }
        };
    }
}
