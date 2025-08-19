package X;

import X.C1EGP;
import X.InterfaceC5809028e;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderErrorResponse;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.028c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5807028c extends C029E implements AnonymousClass0292 {
    public final WeakReference<C1EGP> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Lazy LJ;

    @Override // X.AnonymousClass0292
    public final Map<String, Object> getGlobalProps() {
        return this.LIZJ;
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        ((LinkedHashMap) this.LIZJ).clear();
    }

    @Override // X.AnonymousClass0292
    public final Map<String, Object> LJIILLIIL(C5808028d c5808028d) {
        Map<String, Object> mapEmptyMap;
        Object objCreateFailure;
        JSONObject rawJson;
        Set<String> setKeySet;
        Map<String, String> commonLogParams;
        Context context = c5808028d.LIZ;
        if (context != null) {
            mapEmptyMap = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(context);
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC5809028e interfaceC5809028e = (InterfaceC5809028e) this.LJ.getValue();
        if (interfaceC5809028e != null && (commonLogParams = interfaceC5809028e.getCommonLogParams()) != null) {
            linkedHashMap.putAll(commonLogParams);
        }
        if (mapEmptyMap != null && (setKeySet = mapEmptyMap.keySet()) != null) {
            for (Object obj : setKeySet) {
                Object obj2 = mapEmptyMap.get(obj);
                if (obj2 != null) {
                    linkedHashMap.put(obj, obj2);
                }
            }
        }
        Map<String, Object> map = c5808028d.LIZJ;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Map<String, Object> map2 = c5808028d.LIZIZ;
        if (map2 != null) {
            try {
                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof BlenderErrorResponse) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("blender_error_code", ((BlenderErrorResponse) value).getBlenderErrorCode());
                        jSONObject.put("blender_error_message", ((BlenderErrorResponse) value).getBlenderErrorMessage());
                        linkedHashMap.put(key, jSONObject);
                    } else if (value instanceof BlenderResponse) {
                        JSONObject rawJson2 = ((BlenderResponse) value).getRawJson();
                        Intrinsics.checkNotNull(rawJson2, "null cannot be cast to non-null type kotlin.Any");
                        linkedHashMap.put(key, rawJson2);
                    } else if (value instanceof C5726024z) {
                        Pair[] pairArr = new Pair[5];
                        BlenderResponse blenderResponse = ((C5726024z) value).LIZ;
                        if (blenderResponse != null) {
                            rawJson = blenderResponse.getRawJson();
                        } else {
                            rawJson = null;
                        }
                        pairArr[0] = TuplesKt.to("response", rawJson);
                        pairArr[1] = TuplesKt.to("apiName", ((C5726024z) value).LIZIZ);
                        pairArr[2] = TuplesKt.to("updateTime", ((C5726024z) value).LIZJ);
                        pairArr[3] = TuplesKt.to("apiVersion", ((C5726024z) value).LJ);
                        pairArr[4] = TuplesKt.to(Scene.SCENE_SERVICE, ((C5726024z) value).LIZLLL);
                        linkedHashMap.put(key, MapsKt__MapsKt.mapOf(pairArr));
                    } else {
                        linkedHashMap.put(key, value);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.ble4", "makglpro7", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.LIZJ(thM1869exceptionOrNullimpl);
            }
        }
        linkedHashMap.putAll(this.LIZJ);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807028c(String sessionId, String cardSchema, WeakReference blenderContext) {
        AnonymousClass0293 anonymousClass0293;
        JSONObject queryItems;
        Iterator<String> itKeys;
        super(blenderContext);
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        Intrinsics.checkNotNullParameter(cardSchema, "cardSchema");
        this.LIZIZ = blenderContext;
        this.LIZJ = new LinkedHashMap();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("blender_instance_id", sessionId);
        pairArr[1] = TuplesKt.to("blender_version", "1.0");
        Uri uri = Uri.parse(cardSchema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uri2 = Uri.parse(C1031910cqo.LIZJ(uri, "url", true));
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri2.buildUpon();
        C1EGP c1egp = (C1EGP) blenderContext.get();
        if (c1egp != null && (anonymousClass0293 = (AnonymousClass0293) c1egp.getService(AnonymousClass0293.class)) != null && (queryItems = anonymousClass0293.getQueryItems()) != null && (itKeys = queryItems.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = queryItems.optString(next);
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && !queryParameterNames.contains(next)) {
                    builderBuildUpon.appendQueryParameter(next, strOptString);
                }
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        pairArr[2] = TuplesKt.to("location", string);
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        this.LIZLLL = mapMutableMapOf;
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            mapMutableMapOf.put("deviceScore", Float.valueOf(fLIZ.floatValue()));
        }
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC5809028e>() { // from class: com.bytedance.android.blender.base.core.hybrid.BlenderGlobalPropsService$blenderCommonLog$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC5809028e invoke() {
                C1EGP c1egp2;
                WeakReference<C1EGP> weakReference = this.this$0.LIZIZ;
                if (weakReference != null && (c1egp2 = weakReference.get()) != null) {
                    return (InterfaceC5809028e) c1egp2.getService(InterfaceC5809028e.class);
                }
                return null;
            }
        });
    }
}
