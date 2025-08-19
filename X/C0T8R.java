package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.recommend.checker.PlayGidCheckerImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T8R, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T8R {
    public static String LIZ;
    public static final ArrayList<String> LIZIZ;
    public static final List<AbstractC747860TFd> LIZJ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("shoot", "record_video", "download", "click_upload_entrance", "enter_video_edit_page", "enter_video_post_page", "save_draft", "publish", "publish_finish", "enter_ai_create_queue", "exit_ai_create_queue");
        LIZIZ = arrayListArrayListOf;
        LIZJ = new ArrayList();
        try {
            String stringValue = ABManager.getInstance().getStringValue(true, "recommend_mob_event_list", 31744, "");
            if (stringValue != null && stringValue.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    arrayListArrayListOf.addAll(listSplit$default);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.rec2.che.CreativeRecommendMobCheckHelper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ArrayList arrayList = (ArrayList) LIZJ;
        arrayList.add(new PlayGidCheckerImpl());
        arrayList.add(new AbstractC747860TFd() { // from class: X.0T8c
            public final C746040T8d LIZ = new C746040T8d(null, null, null);
            public final Map<String, C746040T8d> LIZIZ = new LinkedHashMap();
            public final boolean LIZJ = ABManager.getInstance().getBooleanValue(true, "enable_correct_group_id", 31744, false);

            @Override // X.AbstractC747860TFd
            public final String LIZJ() {
                return "checker_from_group_id";
            }

            /* JADX WARN: Removed duplicated region for block: B:78:0x01e4 A[PHI: r2 r10
              0x01e4: PHI (r2v7 java.lang.String) = 
              (r2v6 java.lang.String)
              (r2v6 java.lang.String)
              (r2v9 java.lang.String)
              (r2v10 java.lang.String)
              (r2v10 java.lang.String)
              (r2v10 java.lang.String)
              (r2v10 java.lang.String)
              (r2v10 java.lang.String)
             binds: [B:50:0x0156, B:51:0x0158, B:59:0x0185, B:67:0x01b2, B:69:0x01b6, B:71:0x01bc, B:72:0x01be, B:74:0x01c8] A[DONT_GENERATE, DONT_INLINE]
              0x01e4: PHI (r10v6 boolean) = 
              (r10v5 boolean)
              (r10v5 boolean)
              (r10v7 boolean)
              (r10v8 boolean)
              (r10v8 boolean)
              (r10v8 boolean)
              (r10v8 boolean)
              (r10v8 boolean)
             binds: [B:50:0x0156, B:51:0x0158, B:59:0x0185, B:67:0x01b2, B:69:0x01b6, B:71:0x01bc, B:72:0x01be, B:74:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC747860TFd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13) {
                /*
                    Method dump skipped, instructions count: 499
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C746030T8c.LIZ(java.lang.String, java.util.Map):void");
            }

            public final void LIZLLL(String str, String str2, Map map) {
                if (this.LIZJ && str2 != null) {
                    map.put(str, str2);
                }
            }
        });
        arrayList.add(new AbstractC747860TFd() { // from class: X.0T8a
            @Override // X.AbstractC747860TFd
            public final String LIZJ() {
                return "checker_is_default";
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x00e5 A[PHI: r16
              0x00e5: PHI (r16v6 boolean) = (r16v3 boolean), (r16v2 boolean) binds: [B:40:0x00e3, B:36:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0135 A[PHI: r16
              0x0135: PHI (r16v5 boolean) = (r16v3 boolean), (r16v6 boolean), (r16v6 boolean), (r16v6 boolean), (r16v7 boolean), (r16v7 boolean) binds: [B:40:0x00e3, B:42:0x00e9, B:43:0x00eb, B:45:0x00f1, B:52:0x0105, B:54:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC747860TFd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19) {
                /*
                    Method dump skipped, instructions count: 322
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C746010T8a.LIZ(java.lang.String, java.util.Map):void");
            }
        });
        arrayList.add(new AbstractC747860TFd() { // from class: X.0T8b
            public String LIZ;

            @Override // X.AbstractC747860TFd
            public final String LIZJ() {
                return "checker_shoot_way";
            }

            @Override // X.AbstractC747860TFd
            public final void LIZ(String eventName, Map<String, String> paramsMap) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                if (Intrinsics.areEqual("shoot", eventName)) {
                    this.LIZ = paramsMap.get("shoot_way");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event name: ");
                sb.append(eventName);
                sb.append("---》shoot_way: ");
                sb.append(paramsMap.get("shoot_way"));
                sb.append("---》");
                String strRelease = StringBuilderCache.release(sb);
                String str = paramsMap.get("shoot_way");
                boolean z = true;
                if (str == null || str.length() == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(" shoot_way is empty");
                    strRelease = StringBuilderCache.release(sb2);
                    z = false;
                }
                if (!Intrinsics.areEqual("shoot", eventName) && !Intrinsics.areEqual(paramsMap.get("shoot_way"), this.LIZ)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" shoot_way is not match: ");
                    sb3.append(this.LIZ);
                    strRelease = StringBuilderCache.release(sb3);
                } else if (z) {
                    return;
                }
                LIZIZ(eventName, strRelease, paramsMap);
            }
        });
    }
}
