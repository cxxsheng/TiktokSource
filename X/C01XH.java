package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XH {
    public boolean LIZ;
    public Map<String, String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public JsonObject LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaRule(host=");
        String str = this.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", path=");
        String str3 = this.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", pattern=");
        String str4 = this.LJ;
        if (str4 != null) {
            str2 = str4;
        }
        sb.append(str2);
        sb.append(", hasBuilt=");
        sb.append(this.LIZ);
        sb.append(", blackList=");
        Object obj = this.LIZIZ;
        if (obj == null) {
            obj = "{}";
        }
        sb.append(obj);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map] */
    public final Map<String, String> LIZ() {
        JsonObject asJsonObject;
        ?? linkedHashMap;
        if (!this.LIZ) {
            JsonObject jsonObject = this.LJFF;
            if (jsonObject != null) {
                try {
                    asJsonObject = jsonObject.getAsJsonObject("validator_block");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dee.im.dat.SchemaRule", "parseCelLines", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (asJsonObject != null) {
                    linkedHashMap = new LinkedHashMap();
                    Set<String> setKeySet = asJsonObject.keySet();
                    Intrinsics.checkExpressionValueIsNotNull(setKeySet, "celLine.keySet()");
                    for (String key : setKeySet) {
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(key, "key");
                            JsonElement jsonElement = asJsonObject.get(key);
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement, "celLine.get(key)");
                            String asString = jsonElement.getAsString();
                            Intrinsics.checkExpressionValueIsNotNull(asString, "celLine.get(key).asString");
                            linkedHashMap.put(key, asString);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.dee.im.dat.SchemaRule", "parseCelLines", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                    this.LIZIZ = linkedHashMap;
                    this.LJFF = null;
                    this.LIZ = true;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                linkedHashMap = MapsKt__MapsKt.emptyMap();
                this.LIZIZ = linkedHashMap;
                this.LJFF = null;
                this.LIZ = true;
            } else {
                Result.m1866constructorimpl(Unit.INSTANCE);
                linkedHashMap = MapsKt__MapsKt.emptyMap();
                this.LIZIZ = linkedHashMap;
                this.LJFF = null;
                this.LIZ = true;
            }
        }
        return this.LIZIZ;
    }

    public C01XH(JsonObject jsonObject, String str, String str2, String str3) {
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = jsonObject;
    }
}
