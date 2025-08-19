package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.Empty;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405150Fnq {
    @JvmStatic
    public static final Object LIZ(InterfaceC399540Fen interfaceC399540Fen) {
        Object obj;
        if (!(interfaceC399540Fen instanceof InterfaceC405140Fnp)) {
            return null;
        }
        InterfaceC405140Fnp interfaceC405140Fnp = (InterfaceC405140Fnp) interfaceC399540Fen;
        if (!interfaceC405140Fnp.getContainer().containsKey("awemeRawAd")) {
            InterfaceC405160Fnr interfaceC405160Fnr = interfaceC405140Fnp.getCommonModelFactory().get("awemeRawAd");
            if (interfaceC405160Fnr != null) {
                AwemeRawAd awemeRawAdLIZ = interfaceC405160Fnr.LIZ(interfaceC399540Fen, "awemeRawAd");
                Map<String, Object> container = interfaceC405140Fnp.getContainer();
                Intrinsics.checkNotNullExpressionValue(container, "getContainer(...)");
                if (awemeRawAdLIZ == null) {
                    obj = Empty.INSTANCE;
                } else {
                    obj = awemeRawAdLIZ;
                }
                container.put("awemeRawAd", obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("find: ");
                sb.append("awemeRawAd");
                sb.append(" : ");
                Object obj2 = interfaceC405140Fnp.getContainer().get("awemeRawAd");
                Intrinsics.checkNotNull(obj2);
                sb.append(obj2.getClass().getSimpleName());
                ALog.d("CommonModelManager", StringBuilderCache.release(sb));
                return awemeRawAdLIZ;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("There is no such key ");
            sb2.append("awemeRawAd");
            sb2.append(" in the factory, please check your model annotation");
            String strRelease = StringBuilderCache.release(sb2);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        Object obj3 = interfaceC405140Fnp.getContainer().get("awemeRawAd");
        if (obj3 instanceof Empty) {
            return null;
        }
        return obj3;
    }

    public static Map LIZIZ(InterfaceC399540Fen interfaceC399540Fen) {
        if ((interfaceC399540Fen instanceof InterfaceC405140Fnp) && interfaceC399540Fen != null) {
            InterfaceC405140Fnp interfaceC405140Fnp = (InterfaceC405140Fnp) interfaceC399540Fen;
            if (!interfaceC405140Fnp.isInitContainer()) {
                Map<String, Object> container = interfaceC405140Fnp.getContainer();
                Map<String, InterfaceC405160Fnr> commonModelFactory = interfaceC405140Fnp.getCommonModelFactory();
                Intrinsics.checkNotNullExpressionValue(commonModelFactory, "getCommonModelFactory(...)");
                for (Map.Entry<String, InterfaceC405160Fnr> entry : commonModelFactory.entrySet()) {
                    String key = entry.getKey();
                    InterfaceC405160Fnr value = entry.getValue();
                    if (!container.containsKey(key)) {
                        Intrinsics.checkNotNull(container);
                        Intrinsics.checkNotNull(key);
                        Object objLIZ = value.LIZ(interfaceC399540Fen, key);
                        if (objLIZ == null) {
                            objLIZ = Empty.INSTANCE;
                        }
                        container.put(key, objLIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fillContainer: ");
                        sb.append(key);
                        sb.append(" : ");
                        Object obj = container.get(key);
                        Intrinsics.checkNotNull(obj);
                        sb.append(obj.getClass().getSimpleName());
                        ALog.d("CommonModelManager", StringBuilderCache.release(sb));
                    }
                }
                interfaceC405140Fnp.setInitContainer();
            }
            Intrinsics.checkNotNull(interfaceC399540Fen, "null cannot be cast to non-null type com.ss.android.ugc.aweme.api.CommonModel");
            Map<String, Object> container2 = interfaceC405140Fnp.getContainer();
            Intrinsics.checkNotNullExpressionValue(container2, "getContainer(...)");
            return container2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C405150Fnq.class);
        sb2.append(" is not a common model");
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @JvmStatic
    public static final void LIZLLL(InterfaceC399540Fen source, InterfaceC399540Fen updated) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Map mapLIZIZ = LIZIZ(updated);
        for (Map.Entry entry : LIZIZ(source).entrySet()) {
            if (entry.getValue() instanceof InterfaceC405170Fns) {
                Object obj = mapLIZIZ.get(entry.getKey());
                Object obj2 = Empty.INSTANCE;
                String simpleName = null;
                if (!(!Intrinsics.areEqual(obj, obj2))) {
                    obj = null;
                }
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.function.CommonModelUpdate<kotlin.Any>");
                ((InterfaceC405170Fns) value).update(obj);
                if (obj != null) {
                    obj2 = obj;
                }
                LIZJ(source, str, obj2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update: ");
                sb.append((String) entry.getKey());
                sb.append(" : ");
                Object obj3 = LIZIZ(source).get(entry.getKey());
                if (obj3 != null) {
                    simpleName = obj3.getClass().getSimpleName();
                }
                sb.append(simpleName);
                ALog.d("CommonModelManager", StringBuilderCache.release(sb));
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(InterfaceC399540Fen interfaceC399540Fen, String fieldName, Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC399540Fen, "<this>");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (interfaceC399540Fen instanceof InterfaceC405140Fnp) {
            InterfaceC405140Fnp interfaceC405140Fnp = (InterfaceC405140Fnp) interfaceC399540Fen;
            if (interfaceC405140Fnp.getCommonModelFactory().get(fieldName) != null) {
                Map<String, Object> container = interfaceC405140Fnp.getContainer();
                Intrinsics.checkNotNullExpressionValue(container, "getContainer(...)");
                if (obj == null) {
                    obj = Empty.INSTANCE;
                }
                container.put(fieldName, obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("putValue: ");
                sb.append(fieldName);
                sb.append(" : ");
                Object obj2 = interfaceC405140Fnp.getContainer().get(fieldName);
                Intrinsics.checkNotNull(obj2);
                sb.append(obj2.getClass().getSimpleName());
                ALog.d("CommonModelManager", StringBuilderCache.release(sb));
                return;
            }
            "Only field injector can set value".toString();
            throw new IllegalStateException("Only field injector can set value");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(interfaceC399540Fen.getClass());
        sb2.append(" is not a common model");
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
