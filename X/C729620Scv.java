package X;

import android.content.SharedPreferences;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Scv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729620Scv {
    public static final C729620Scv LIZ;
    public static boolean LIZIZ;
    public static final SharedPreferences LIZJ;
    public static final SharedPreferences LIZLLL;
    public static final Set<String> LJ;
    public static final Map<String, Integer> LJFF;

    static {
        C729620Scv c729620Scv = new C729620Scv();
        LIZ = c729620Scv;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "av_settings.xml", 0);
        LIZJ = sharedPreferences;
        LIZLLL = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "ai_music", 0);
        String string = sharedPreferences.getString("prompt_shown", "");
        Set<String> hashSet = new HashSet<>();
        if (string != null && string.length() > 0) {
            Object objFromJson = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), string, (Class<Object>) Set.class);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
            hashSet = TypeIntrinsics.asMutableSet(objFromJson);
        }
        String string2 = sharedPreferences.getString("prompt_shown_with_count", "");
        Map<String, Integer> map = new HashMap<>();
        if (string2 != null && string2.length() > 0) {
            Object objFromJson2 = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), string2, (Class<Object>) Map.class);
            Intrinsics.checkNotNull(objFromJson2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Int>");
            map = TypeIntrinsics.asMutableMap(objFromJson2);
        }
        LJ = hashSet;
        LJFF = map;
        if (!sharedPreferences.getBoolean("video_to_image_prompt_cleared", false)) {
            synchronized (c729620Scv) {
                if (map.containsKey("video_nav_to_images")) {
                    map.put("video_nav_to_images", 0);
                }
                sharedPreferences.edit().putString("prompt_shown_with_count", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), map)).apply();
            }
            sharedPreferences.edit().putBoolean("video_to_image_prompt_cleared", true).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LIZ(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)     // Catch: java.lang.Throwable -> L1b
            java.util.Set<java.lang.String> r0 = X.C729620Scv.LJ     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L18
            java.util.Map<java.lang.String, java.lang.Integer> r0 = X.C729620Scv.LJFF     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L18
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            monitor-exit(r1)
            return r0
        L1b:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C729620Scv.LIZ(java.lang.String):boolean");
    }

    public final void LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        HashSet hashSet = new HashSet();
        hashSet.add(tag);
        LJ(hashSet);
    }

    public final synchronized void LJ(Set<String> tagSet) {
        Intrinsics.checkNotNullParameter(tagSet, "tagSet");
        if (((HashSet) tagSet).isEmpty()) {
            return;
        }
        Set<String> set = LJ;
        if (!set.addAll(tagSet)) {
            return;
        }
        LIZJ.edit().putString("prompt_shown", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), set)).commit();
    }

    public static void LIZLLL(String tag) {
        C729620Scv c729620Scv = LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (c729620Scv) {
            Map<String, Integer> map = LJFF;
            if (map.containsKey(tag)) {
                Integer num = map.get(tag);
                Intrinsics.checkNotNull(num);
                map.put(tag, Integer.valueOf(num.intValue() + 1));
            } else {
                map.put(tag, 1);
            }
            LIZJ.edit().putString("prompt_shown_with_count", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), map)).apply();
        }
    }

    public final synchronized boolean LIZIZ(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, Integer> map = LJFF;
        boolean z = false;
        if (!map.containsKey(tag)) {
            return false;
        }
        Integer num = map.get(tag);
        Intrinsics.checkNotNull(num);
        if (num.intValue() >= i) {
            z = true;
        }
        return z;
    }
}
