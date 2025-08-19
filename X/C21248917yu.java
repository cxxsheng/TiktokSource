package X;

import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelInternalProcessor;
import com.google.gson.Gson;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.17yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21248917yu {
    public static final Gson LIZ = new Gson();
    public static volatile boolean LIZIZ;

    @JvmStatic
    public static final void LJFF() {
        if (!LIZIZ) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.tools.kcp.modelx.runtime.reflect.__ModelXReflectiveInitializer__").getDeclaredMethod("init", new Class[0]), null, new Object[0]);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
            LIZIZ = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
        }
    }

    public static Sequence LIZIZ(Class cls) {
        Sequence sequenceEmptySequence;
        Sequence sequenceSequenceOf = SequencesKt__SequencesKt.sequenceOf(cls);
        Class superclass = cls.getSuperclass();
        if (superclass == null || (sequenceEmptySequence = LIZIZ(superclass)) == null) {
            sequenceEmptySequence = SequencesKt__SequencesKt.emptySequence();
        }
        return SequencesKt___SequencesKt.plus(sequenceSequenceOf, sequenceEmptySequence);
    }

    public static Sequence LIZ(Type type) {
        return SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.filter(SequencesKt__SequencesKt.sequenceOf(type), new AObjectS134S0000000_43(84)), new AObjectS332S0100000_43(type, 153));
    }

    public static Class LIZJ(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            return (Class) rawType;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to get rawType from: ");
        sb.append(type);
        sb.append(", type: ");
        sb.append(type.getClass());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @JvmStatic
    public static final Object LJ(Class[] types, final InterfaceC21249317yy interfaceC21249317yy) {
        Intrinsics.checkNotNullParameter(types, "types");
        if (C21248617yr.LIZIZ) {
            StringBuilder sb = new StringBuilder("falling back to dynamic proxy: ");
            ArrayList arrayList = new ArrayList(types.length);
            for (Class cls : types) {
                arrayList.add(cls.getCanonicalName());
            }
            sb.append(arrayList);
            String string = sb.toString();
            if (string != null) {
                C21248617yr.LIZJ.error(string);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(((Class) ArraysKt___ArraysKt.first(types)).getClassLoader(), types, new AbstractC21249417yz(interfaceC21249317yy) { // from class: X.17yv
        });
    }

    @JvmStatic
    public static final <EXTENSION> EXTENSION LIZLLL(Class<? extends EXTENSION> type, String defaultJson, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(defaultJson, "defaultJson");
        if (z && C21248617yr.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("falling back to deserialization: ");
            sb.append(type.getCanonicalName());
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                C21248617yr.LIZJ.error(strRelease);
            }
        }
        try {
            return type.newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.t.kc.mod28.ru.in.ref24.ModelXReflections", "instantiateByDeserialization", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                Object obj = FlexModelInternalProcessor.LIZ;
                Constructor constructorLJFF = FlexModelInternalProcessor.LJFF(type);
                Intrinsics.checkNotNull(constructorLJFF, "null cannot be cast to non-null type java.lang.reflect.Constructor<EXTENSION of com.bytedance.tools.kcp.modelx.runtime.internal.reflect.ModelXReflections.instantiateByDeserialization>");
                ProtoReader protoReader = new ProtoReader();
                protoReader.setup(new C12XH(new byte[0]));
                return (EXTENSION) constructorLJFF.newInstance(protoReader);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.t.kc.mod28.ru.in.ref24.ModelXReflections", "instantiateByDeserialization", "java/lang/Throwable", ProfileManager.VERSION);
                return (EXTENSION) GsonProtectorUtils.fromJson(LIZ, defaultJson, (Class) type);
            }
        }
    }
}
