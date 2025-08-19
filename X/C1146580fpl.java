package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

@ABKey("lucky_long_video_limit_time_config_android")
/* renamed from: X.0fpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146580fpl {
    public static final C0ZM8[] LIZ;

    static {
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), " [\n      {\n        \"current_scene\": \"video_detail\",\n        \"video_limit_time\": 30,\n        \"video_limit_tip\": \"本视频奖励已达上限\",\n        \"from_scene\": [\n          \"search_general\",\n          \"search_video\"\n        ]\n      },\n      {\n        \"current_scene\": \"search_general\",\n        \"video_limit_time\": 30,\n        \"video_limit_tip\": \"本视频奖励已达上限\",\n        \"from_scene\": []\n      },\n      {\n        \"current_scene\": \"search_video\",\n        \"video_limit_time\": 30,\n        \"video_limit_tip\": \"本视频奖励已达上限\",\n        \"from_scene\": []\n      }\n    ]", (Class<Object>) C0ZM8[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        C0ZM8[] c0zm8Arr = (C0ZM8[]) objFromJson;
        C0ZM8[] c0zm8Arr2 = (C0ZM8[]) ABManager.getInstance().getValueSafely(true, "lucky_long_video_limit_time_config_android", 31744, C0ZM8[].class, c0zm8Arr);
        if (c0zm8Arr2 != null) {
            c0zm8Arr = c0zm8Arr2;
        }
        LIZ = c0zm8Arr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x004c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0ZM8 LIZ(java.lang.String r8, java.lang.String r9) {
        /*
            r5 = 1
            if (r8 == 0) goto L16
            int r0 = r8.length()
            if (r0 == 0) goto L16
            r0 = 0
        La:
            r7 = 0
            if (r0 == 0) goto L18
            if (r9 == 0) goto L15
            int r0 = r9.length()
            if (r0 != 0) goto L18
        L15:
            return r7
        L16:
            r0 = 1
            goto La
        L18:
            X.0ZM8[] r4 = X.C1146580fpl.LIZ
            int r3 = r4.length
            r2 = 0
        L1c:
            if (r2 >= r3) goto La8
            r6 = r4[r2]
            if (r8 == 0) goto La4
            java.lang.String r0 = r6.LIZ()
            boolean r0 = r8.equals(r0)
            if (r0 != r5) goto La4
            java.util.List r0 = r6.LIZIZ()
            if (r0 == 0) goto L4c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4c
            java.util.List r1 = r6.LIZIZ()
            if (r9 == 0) goto L45
            int r0 = r9.hashCode()
            switch(r0) {
                case -2084096361: goto L99;
                case -1799782064: goto L8e;
                case -929698173: goto L82;
                case -352746994: goto L77;
                case 197801949: goto L6c;
                case 452151140: goto L61;
                case 462197774: goto L56;
                case 707647226: goto L4d;
                default: goto L45;
            }
        L45:
            r0 = r9
        L46:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto La4
        L4c:
            return r6
        L4d:
            java.lang.String r0 = "from_search_mix"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L8b
            goto L45
        L56:
            java.lang.String r0 = "from_search_live"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = "search_live"
            goto L46
        L61:
            java.lang.String r0 = "poi_page"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = "poi_detail"
            goto L46
        L6c:
            java.lang.String r0 = "from_search"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = "search_video"
            goto L46
        L77:
            java.lang.String r0 = "from_challenge"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = "challenge_detail"
            goto L46
        L82:
            java.lang.String r0 = "from_mix_video"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L8b
            goto L45
        L8b:
            java.lang.String r0 = "search_general"
            goto L46
        L8e:
            java.lang.String r0 = "from_music"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = "music_detail"
            goto L46
        L99:
            java.lang.String r0 = "from_profile_self"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = "user_tab"
            goto L46
        La4:
            int r2 = r2 + 1
            goto L1c
        La8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1146580fpl.LIZ(java.lang.String, java.lang.String):X.0ZM8");
    }
}
