package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.LynxModule;
import com.lynx.jsbridge.LynxModuleWrapper;
import com.lynx.jsbridge.MethodDescriptor;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.core.LynxEngineProxy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* renamed from: X.1Ehd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292541Ehd {
    public static void LIZ(LynxModuleWrapper lynxModuleWrapper, LynxEngineProxy lynxEngineProxy, ReadableMap readableMap, String str) {
        boolean z;
        ReadableMap map = readableMap.getMap("methodDetail", new JavaOnlyMap());
        map.getString("module", null);
        String string = map.getString("method", null);
        final boolean z2 = readableMap.getBoolean("fromPiper", false);
        final String string2 = readableMap.getString("tasmEntryName", null);
        final int i = readableMap.getInt("callbackId", -1);
        char c = 1;
        if (str.equals("call") || (string != null && string.length() != 0)) {
            z = true;
        } else {
            z = false;
        }
        try {
            for (MethodDescriptor methodDescriptor : lynxModuleWrapper.getMethodDescriptors()) {
                String name = methodDescriptor.getName();
                if (name != null && !name.isEmpty() && name.equals(str)) {
                    final WeakReference weakReference = new WeakReference(lynxEngineProxy);
                    if (z) {
                        Method method = methodDescriptor.getMethod();
                        LynxModule module = lynxModuleWrapper.getModule();
                        Object[] objArr = new Object[3];
                        objArr[0] = string;
                        objArr[c] = map;
                        objArr[2] = new Callback() { // from class: X.1Ehe
                            @Override // com.lynx.react.bridge.Callback
                            public final void invoke(Object... objArr2) {
                                LynxEngineProxy lynxEngineProxy2 = (LynxEngineProxy) weakReference.get();
                                if (lynxEngineProxy2 == null) {
                                    LLog.i("LynxLepusModule", "triggerLepusBridgeAsync failed, LynxEngine has been released.");
                                } else if (objArr2.length > 0 && !z2) {
                                    lynxEngineProxy2.invokeLepusApiCallback(i, string2, LepusBuffer.INSTANCE.encodeMessage(objArr2[0]));
                                }
                            }
                        };
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, module, objArr);
                    } else if (z2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodDescriptor.getMethod(), lynxModuleWrapper.getModule(), map.getArray("param", new JavaOnlyArray()).asArrayList().toArray());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodDescriptor.getMethod(), lynxModuleWrapper.getModule(), new Object[]{map, new Callback() { // from class: X.1Ehf
                            @Override // com.lynx.react.bridge.Callback
                            public final void invoke(Object... objArr2) {
                                LynxEngineProxy lynxEngineProxy2 = (LynxEngineProxy) weakReference.get();
                                if (lynxEngineProxy2 == null) {
                                    LLog.i("LynxLepusModule", "triggerLepusBridgeAsync failed, LynxEngine has been released.");
                                } else if (objArr2.length > 0) {
                                    lynxEngineProxy2.invokeLepusApiCallback(i, string2, LepusBuffer.INSTANCE.encodeMessage(objArr2[0]));
                                }
                            }
                        }});
                    }
                }
                c = 1;
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Lepus Module invokeAsync: ");
            sb.append(e.toString());
            LLog.e("LynxLepusModule", StringBuilderCache.release(sb));
        }
    }
}
