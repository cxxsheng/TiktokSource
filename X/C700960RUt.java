package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700960RUt {
    public static final C700960RUt LIZ = new C700960RUt();

    public static boolean LIZ(C0GDR effectDownloader, Map effectPathCache, Map effectAlgorithmCache, Map effectModelCache, String tag, Effect effect) {
        boolean z;
        boolean zLJJJJJ;
        boolean z2;
        Object obj;
        Intrinsics.checkNotNullParameter(effectDownloader, "effectDownloader");
        Intrinsics.checkNotNullParameter(effectPathCache, "effectPathCache");
        Intrinsics.checkNotNullParameter(effectAlgorithmCache, "effectAlgorithmCache");
        Intrinsics.checkNotNullParameter(effectModelCache, "effectModelCache");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(effect, "effect");
        System.currentTimeMillis();
        char c = 0;
        if (effect.getUnzipPath().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            zLJJJJJ = true;
        } else {
            LinkedHashMap linkedHashMap = (LinkedHashMap) effectPathCache;
            Boolean bool = (Boolean) linkedHashMap.get(effect.getUnzipPath());
            if (bool != null) {
                zLJJJJJ = bool.booleanValue();
            } else {
                zLJJJJJ = effectDownloader.LJJJJJ(effect);
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreFetchBeautyData-Step #state#");
                sb.append(tag);
                sb.append(" checkEffectTag name=");
                sb.append(effect.getName());
                sb.append(", path=");
                sb.append(effect.getUnzipPath());
                sb.append(", state=");
                sb.append(zLJJJJJ);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                if (zLJJJJJ) {
                    linkedHashMap.put(effect.getUnzipPath(), Boolean.TRUE);
                }
            }
        }
        List<String> requirements = effect.getRequirements();
        if ((requirements instanceof Collection) && requirements.isEmpty()) {
            z2 = true;
        } else {
            for (String str : requirements) {
                LIZ.getClass();
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) effectAlgorithmCache;
                Object obj2 = linkedHashMap2.get(str);
                Object obj3 = obj2;
                if (obj2 == null) {
                    String[] strArr = new String[1];
                    strArr[c] = str;
                    Boolean boolValueOf = Boolean.valueOf(effectDownloader.LJJJJI(CollectionsKt__CollectionsKt.arrayListOf(strArr)));
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PreFetchBeautyData-Step #state#");
                    sb2.append(tag);
                    sb2.append(" checkAlgorithm algorithm=");
                    sb2.append(str);
                    sb2.append(", state=");
                    sb2.append(zBooleanValue);
                    CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
                    if (zBooleanValue) {
                        boolValueOf.booleanValue();
                        linkedHashMap2.put(str, Boolean.TRUE);
                        obj3 = boolValueOf;
                    } else {
                        obj3 = null;
                    }
                }
                if (!Intrinsics.areEqual(obj3, Boolean.TRUE)) {
                    z2 = false;
                    break;
                }
                c = 0;
            }
            z2 = true;
        }
        String model_names = effect.getModel_names();
        if (model_names == null) {
            obj = Boolean.TRUE;
        } else {
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) effectModelCache;
            Object obj4 = linkedHashMap3.get(model_names);
            obj = obj4;
            if (obj4 == null) {
                Boolean boolValueOf2 = Boolean.valueOf(effectDownloader.LJJJJLI(model_names));
                boolean zBooleanValue2 = boolValueOf2.booleanValue();
                InterfaceC1392410mEG interfaceC1392410mEG3 = CKBeautyLog.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PreFetchBeautyData-Step #state#");
                sb3.append(tag);
                sb3.append(" checkModel modelNames=");
                sb3.append(model_names);
                sb3.append(", state=");
                sb3.append(zBooleanValue2);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb3));
                if (zBooleanValue2) {
                    boolValueOf2.booleanValue();
                    linkedHashMap3.put(model_names, Boolean.TRUE);
                    obj = boolValueOf2;
                } else {
                    obj = null;
                }
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        if (zLJJJJJ && z2 && zAreEqual) {
            return true;
        }
        return false;
    }
}
