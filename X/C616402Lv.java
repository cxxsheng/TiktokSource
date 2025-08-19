package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.window.shop.repository.dto.GsonDeserializer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C616402Lv {
    public static final Map<Type, JsonDeserializer<?>> LIZ;
    public static final Gson LIZIZ;

    static {
        Map<Type, JsonDeserializer<?>> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(C608900Nnh.class, new GsonDeserializer.WrapperJsonDeserializer()), TuplesKt.to(C608920Nnj.class, new GsonDeserializer.WrapperJsonDeserializer()), TuplesKt.to(C608910Nni.class, new GsonDeserializer.WrapperJsonDeserializer()));
        LIZ = mapMapOf;
        GsonBuilder gsonBuilder = new GsonBuilder();
        Iterator<T> it = mapMapOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            gsonBuilder.registerTypeAdapter((Type) entry.getKey(), entry.getValue());
        }
        LIZIZ = gsonBuilder.create();
    }

    public static final <T> T LIZ(JsonElement json, Class<T> classOfT) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        try {
            return (T) GsonProtectorUtils.fromJson(LIZIZ, json, (Class) classOfT);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.rep.dt.mix18", "jsoob", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }
}
