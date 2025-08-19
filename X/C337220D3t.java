package X;

import com.bytedance.android.ec.common.impl.entranceinfo.config.EntranceInfoWriteAction;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337220D3t implements IEntranceInfo {
    public static final /* synthetic */ int LJII = 0;
    public JSONObject LIZ;
    public EntranceInfoScene LIZIZ;
    public boolean LIZJ;
    public final Set<String> LIZLLL = new LinkedHashSet();
    public final Set<String> LJ = new LinkedHashSet();
    public final Set<String> LJFF = new LinkedHashSet();
    public Function1<? super C337220D3t, Unit> LJI;

    public final EntranceInfoScene LIZ() {
        EntranceInfoScene entranceInfoScene = this.LIZIZ;
        if (entranceInfoScene != null) {
            return entranceInfoScene;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sceneInfo");
        return null;
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final String tag() {
        return LIZ().flag();
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Iterator<String> keys() {
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            jSONObject = null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        return itKeys;
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final String getEntranceInfoString() {
        try {
            if (this.LIZJ) {
                Function1<? super C337220D3t, Unit> function1 = this.LJI;
                if (function1 != null) {
                    function1.invoke(this);
                }
                this.LIZJ = false;
            }
            JSONObject jSONObject = this.LIZ;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                jSONObject = null;
            }
            return C337210D3s.LIZJ(jSONObject, LIZ(), this.LIZLLL, this.LJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ent7.ent27", "gentistr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final JSONObject getEntranceInfoJsonObject() {
        try {
            if (this.LIZJ) {
                Function1<? super C337220D3t, Unit> function1 = this.LJI;
                if (function1 != null) {
                    function1.invoke(this);
                }
                this.LIZJ = false;
            }
            JSONObject jSONObject = this.LIZ;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                jSONObject = null;
            }
            return C337210D3s.LIZLLL(jSONObject, LIZ(), this.LIZLLL, this.LJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ent7.ent27", "gentijob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            JSONObject jSONObject2 = this.LIZ;
            if (jSONObject2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                return null;
            }
            return jSONObject2;
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void replace(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void delete(String... keys) throws JSONException {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Iterator it = ArraysKt___ArraysKt.asSequence(keys).iterator();
        while (it.hasNext()) {
            LIZJ((String) it.next());
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void deleteAll(String[] keys) throws JSONException {
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (String str : keys) {
            LIZJ(str);
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            jSONObject = null;
        }
        return jSONObject.get(key);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void merge(IEntranceInfo iEntranceInfo) throws JSONException {
        Iterator<String> itKeys;
        if (iEntranceInfo != null && (itKeys = iEntranceInfo.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LIZIZ(iEntranceInfo.get(next), next);
            }
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJFF.add(key);
        JSONObject jSONObject = this.LIZ;
        JSONObject jSONObject2 = null;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            jSONObject = null;
        }
        if (!jSONObject.has(key)) {
            return null;
        }
        JSONObject jSONObject3 = this.LIZ;
        if (jSONObject3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
        } else {
            jSONObject2 = jSONObject3;
        }
        return Boolean.valueOf(jSONObject2.optBoolean(key));
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final Integer getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJFF.add(key);
        JSONObject jSONObject = this.LIZ;
        JSONObject jSONObject2 = null;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            jSONObject = null;
        }
        if (!jSONObject.has(key)) {
            return null;
        }
        JSONObject jSONObject3 = this.LIZ;
        if (jSONObject3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
        } else {
            jSONObject2 = jSONObject3;
        }
        return Integer.valueOf(jSONObject2.optInt(key));
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJFF.add(key);
        JSONObject jSONObject = this.LIZ;
        JSONObject jSONObject2 = null;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            jSONObject = null;
        }
        if (!jSONObject.has(key)) {
            return null;
        }
        JSONObject jSONObject3 = this.LIZ;
        if (jSONObject3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
        } else {
            jSONObject2 = jSONObject3;
        }
        return jSONObject2.optString(key);
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putAll(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            LIZIZ(jSONObject.get(next), next);
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putAll(Pair<String, ? extends Object>... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Pair pair : ArraysKt___ArraysKt.asSequence(params)) {
            LIZIZ(pair.getSecond(), (String) pair.getFirst());
        }
    }

    public final void LIZJ(String str) throws JSONException {
        JSONObject jSONObject = null;
        if (C0D2A.LIZ()) {
            if (C337210D3s.LIZIZ(EntranceInfoWriteAction.REMOVE.getValue(), LIZ(), str)) {
                JSONObject jSONObject2 = this.LIZ;
                if (jSONObject2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                } else {
                    jSONObject = jSONObject2;
                }
                jSONObject.remove(str);
                this.LJ.add(str);
                this.LIZJ = true;
                return;
            }
            EntranceInfoScene entranceInfoSceneLIZ = LIZ();
            JSONObject jSONObject3 = this.LIZ;
            if (jSONObject3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                jSONObject3 = null;
            }
            C337210D3s.LJ(entranceInfoSceneLIZ, jSONObject3, "action_check_failed", str, null);
            String page = LIZ().getPage();
            Intrinsics.checkNotNullParameter(page, "page");
            List<String> passFiltered = C0D2A.LIZJ().getPassFiltered();
            if (passFiltered != null && !passFiltered.contains(page)) {
                return;
            }
            JSONObject jSONObject4 = this.LIZ;
            if (jSONObject4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            } else {
                jSONObject = jSONObject4;
            }
            jSONObject.remove(str);
            this.LJ.add(str);
            this.LIZJ = true;
            return;
        }
        JSONObject jSONObject5 = this.LIZ;
        if (jSONObject5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
        } else {
            jSONObject = jSONObject5;
        }
        jSONObject.remove(str);
        this.LJ.add(str);
        this.LIZJ = true;
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putAll(Map<String, ? extends Object> params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            LIZIZ(entry.getValue(), entry.getKey());
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putWithValueFilter(Map<String, ? extends Object> params, Function1<Object, Boolean> filter) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filter, "filter");
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            if (filter.invoke(entry.getValue()).booleanValue()) {
                LIZIZ(entry.getValue(), entry.getKey());
            }
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putIf(Pair<String, ? extends Object>[] params, Function2<Object, Object, Boolean> condition) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(condition, "condition");
        for (Pair pair : ArraysKt___ArraysKt.asSequence(params)) {
            JSONObject jSONObject = this.LIZ;
            Object objOpt = null;
            JSONObject jSONObject2 = null;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                jSONObject = null;
            }
            if (jSONObject.has((String) pair.getFirst())) {
                JSONObject jSONObject3 = this.LIZ;
                if (jSONObject3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                } else {
                    jSONObject2 = jSONObject3;
                }
                objOpt = jSONObject2.opt((String) pair.getFirst());
            }
            if (condition.invoke(objOpt, pair.getSecond()).booleanValue()) {
                LIZIZ(pair.getSecond(), (String) pair.getFirst());
            }
        }
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putWithValueFilter(Pair<String, ? extends Object>[] params, Function1<Object, Boolean> filter) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filter, "filter");
        for (Pair pair : ArraysKt___ArraysKt.asSequence(params)) {
            if (filter.invoke(pair.getSecond()).booleanValue()) {
                LIZIZ(pair.getSecond(), (String) pair.getFirst());
            }
        }
    }

    public final void LIZIZ(Object obj, String key) throws JSONException {
        int value;
        JSONObject jSONObject = null;
        if (C0D2A.LIZ()) {
            EntranceInfoScene scene = LIZ();
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(key, "key");
            if (obj == null) {
                value = EntranceInfoWriteAction.REMOVE.getValue();
            } else {
                value = EntranceInfoWriteAction.PUT.getValue();
            }
            if (C337210D3s.LIZIZ(value, scene, key)) {
                JSONObject jSONObject2 = this.LIZ;
                if (jSONObject2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                } else {
                    jSONObject = jSONObject2;
                }
                C403201al.LIZ(jSONObject, key, obj);
                if (obj == null) {
                    this.LJ.add(key);
                } else {
                    this.LIZLLL.add(key);
                }
                this.LIZJ = true;
                return;
            }
            EntranceInfoScene entranceInfoSceneLIZ = LIZ();
            JSONObject jSONObject3 = this.LIZ;
            if (jSONObject3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                jSONObject3 = null;
            }
            C337210D3s.LJ(entranceInfoSceneLIZ, jSONObject3, "action_check_failed", key, obj);
            String page = LIZ().getPage();
            Intrinsics.checkNotNullParameter(page, "page");
            List<String> passFiltered = C0D2A.LIZJ().getPassFiltered();
            if (passFiltered != null && !passFiltered.contains(page)) {
                return;
            }
            JSONObject jSONObject4 = this.LIZ;
            if (jSONObject4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
            } else {
                jSONObject = jSONObject4;
            }
            C403201al.LIZ(jSONObject, key, obj);
            if (obj == null) {
                this.LJ.add(key);
            } else {
                this.LIZLLL.add(key);
            }
            this.LIZJ = true;
            return;
        }
        JSONObject jSONObject5 = this.LIZ;
        if (jSONObject5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
        } else {
            jSONObject = jSONObject5;
        }
        C403201al.LIZ(jSONObject, key, obj);
        if (obj == null) {
            this.LJ.add(key);
        } else {
            this.LIZLLL.add(key);
        }
        this.LIZJ = true;
    }

    @Override // com.bytedance.android.ec.model.entranceinfo.IEntranceInfo
    public final void putIf(Map<String, ? extends Object> params, Function2<Object, Object, Boolean> condition) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(condition, "condition");
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            JSONObject jSONObject = this.LIZ;
            Object objOpt = null;
            JSONObject jSONObject2 = null;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                jSONObject = null;
            }
            if (jSONObject.has(entry.getKey())) {
                JSONObject jSONObject3 = this.LIZ;
                if (jSONObject3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jsonObject");
                } else {
                    jSONObject2 = jSONObject3;
                }
                objOpt = jSONObject2.opt(entry.getKey());
            }
            if (condition.invoke(objOpt, entry.getValue()).booleanValue()) {
                LIZIZ(entry.getValue(), entry.getKey());
            }
        }
    }
}
