package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.hook.api.config.Constant$HookType;
import java.util.HashSet;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248890iUm {
    public static boolean LIZ;
    public static InterfaceC1248930iUq LIZIZ;
    public static InterfaceC1248930iUq LIZJ;
    public static InterfaceC1248930iUq LIZLLL;
    public static InterfaceC1248930iUq LJ;
    public static boolean LJFF;
    public static final HashSet<Constant$HookType> LJI = new HashSet<>();

    public static InterfaceC1248930iUq LIZ(String str) throws IllegalAccessException, InstantiationException {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
            if (objNewInstance != null) {
                return (InterfaceC1248930iUq) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type T");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.hoo.im.NetHookEntry", "buildINetworkHookService", "java/lang/Exception", ProfileManager.VERSION);
            C1242730iKq.LIZ("buildINetworkHookService", e);
            return null;
        }
    }

    public static InterfaceC1248930iUq LIZIZ(Constant$HookType constant$HookType) {
        if (LJI.contains(constant$HookType) && constant$HookType != null) {
            int i = C1248900iUn.LIZ[constant$HookType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            InterfaceC1248930iUq interfaceC1248930iUq = LJ;
                            if (interfaceC1248930iUq != null) {
                                return interfaceC1248930iUq;
                            }
                            InterfaceC1248930iUq interfaceC1248930iUqLIZ = LIZ("com.bytedance.timon.network.hook.webview.WebViewHookServiceImpl");
                            LJ = interfaceC1248930iUqLIZ;
                            if (interfaceC1248930iUqLIZ != null) {
                                return interfaceC1248930iUqLIZ;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type T");
                        }
                    } else {
                        InterfaceC1248930iUq interfaceC1248930iUq2 = LIZLLL;
                        if (interfaceC1248930iUq2 != null) {
                            return interfaceC1248930iUq2;
                        }
                        InterfaceC1248930iUq interfaceC1248930iUqLIZ2 = LIZ("com.bytedance.timon.network.hook.urlconnection.UrlConnectionHookServiceImpl");
                        LIZLLL = interfaceC1248930iUqLIZ2;
                        if (interfaceC1248930iUqLIZ2 != null) {
                            return interfaceC1248930iUqLIZ2;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type T");
                    }
                } else {
                    InterfaceC1248930iUq interfaceC1248930iUq3 = LIZJ;
                    if (interfaceC1248930iUq3 != null) {
                        return interfaceC1248930iUq3;
                    }
                    InterfaceC1248930iUq interfaceC1248930iUqLIZ3 = LIZ("com.bytedance.timon.network.hook.okhttp.OkHttpHookServiceImpl");
                    LIZJ = interfaceC1248930iUqLIZ3;
                    if (interfaceC1248930iUqLIZ3 != null) {
                        return interfaceC1248930iUqLIZ3;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type T");
                }
            } else {
                InterfaceC1248930iUq interfaceC1248930iUq4 = LIZIZ;
                if (interfaceC1248930iUq4 != null) {
                    return interfaceC1248930iUq4;
                }
                InterfaceC1248930iUq interfaceC1248930iUqLIZ4 = LIZ("com.bytedance.timon.network.hook.ttnet.TTNetHookServiceImpl");
                LIZIZ = interfaceC1248930iUqLIZ4;
                if (interfaceC1248930iUqLIZ4 != null) {
                    return interfaceC1248930iUqLIZ4;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
        }
        return null;
    }

    public static void LIZJ(List list) {
        LIZ = true;
        LJFF = true;
        if (list.isEmpty()) {
            LJI.add(Constant$HookType.TTNET);
        }
        for (Object obj : list) {
            Constant$HookType constant$HookType = Constant$HookType.TTNET;
            if (Intrinsics.areEqual(obj, constant$HookType.getTypeName())) {
                LJI.add(constant$HookType);
            } else {
                Constant$HookType constant$HookType2 = Constant$HookType.OKHTTP;
                if (Intrinsics.areEqual(obj, constant$HookType2.getTypeName())) {
                    LJI.add(constant$HookType2);
                } else {
                    Constant$HookType constant$HookType3 = Constant$HookType.URL_CONNECTION;
                    if (Intrinsics.areEqual(obj, constant$HookType3.getTypeName())) {
                        LJI.add(constant$HookType3);
                    } else {
                        Constant$HookType constant$HookType4 = Constant$HookType.WEBVIEW;
                        if (Intrinsics.areEqual(obj, constant$HookType4.getTypeName())) {
                            LJI.add(constant$HookType4);
                        } else {
                            LJI.add(constant$HookType);
                        }
                    }
                }
            }
        }
    }
}
