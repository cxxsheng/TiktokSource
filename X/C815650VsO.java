package X;

import android.net.Uri;
import android.webkit.URLUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0VsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815650VsO {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public static void LIZ() {
        if (LIZLLL.compareAndSet(false, true)) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            LIZ = curUserId;
            String serverDeviceId = TeaAgent.getServerDeviceId();
            Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
            LIZIZ = serverDeviceId;
            String sessionKey = AccountProxyService.userService().getSessionKey();
            Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
            LIZJ = sessionKey;
            AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0VsN
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "ParamsProcessor";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) {
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    try {
                        String curUserId2 = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                        C815650VsO.LIZ = curUserId2;
                        String sessionKey2 = AccountProxyService.userService().getSessionKey();
                        Intrinsics.checkNotNullExpressionValue(sessionKey2, "getSessionKey(...)");
                        C815650VsO.LIZJ = sessionKey2;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.ParamsProcessor$init$1", "onUserSwitched", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }

    public static Map LIZIZ(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        LIZ();
        Pair pairLJ = LJ(urlString);
        if (pairLJ != null) {
            Map map = (Map) pairLJ.getSecond();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String strLIZLLL = LIZLLL((String) entry.getValue());
                if (linkedHashMap.containsKey(strLIZLLL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) linkedHashMap.get(strLIZLLL));
                    sb.append('|');
                    sb.append(str);
                    linkedHashMap.put(strLIZLLL, StringBuilderCache.release(sb));
                } else {
                    linkedHashMap.put(strLIZLLL, str);
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public static String LIZLLL(String str) {
        String str2 = null;
        if (!StringsKt__StringsKt.startsWith$default((CharSequence) str, '/', false, 2, (Object) null) && !URLUtil.isNetworkUrl(str)) {
            String str3 = LIZ;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uid");
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, str)) {
                return "uid";
            }
            String str4 = LIZIZ;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("did");
                str4 = null;
            }
            if (Intrinsics.areEqual(str4, str)) {
                return "did";
            }
            String str5 = LIZJ;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionId");
            } else {
                str2 = str5;
            }
            if (Intrinsics.areEqual(str2, str)) {
                return "session_id";
            }
            return "string";
        }
        return "http_url";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map] */
    public static Pair LJ(String str) {
        Object objCreateFailure;
        Object linkedHashMap;
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.par33", "paur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrElse(...)");
            Uri uri = (Uri) objCreateFailure;
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            if (uri.isOpaque() || uri.getQueryParameterNames().isEmpty()) {
                linkedHashMap = MapsKt__MapsKt.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    linkedHashMap.put(str2, queryParameter);
                }
            }
            return new Pair(path, linkedHashMap);
        }
        return null;
    }

    public static Pair LIZJ(String urlString, Map reportableKeys) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(reportableKeys, "reportableKeys");
        LIZ();
        C026X c026x = new C026X();
        for (Map.Entry entry : reportableKeys.entrySet()) {
            String str = (String) entry.getKey();
            Object obj = ((Map) entry.getValue()).get("reportable_keys");
            if (obj != null) {
                c026x.LIZ(obj, str);
            }
        }
        Pair pairLJ = LJ(urlString);
        if (pairLJ == null) {
            return null;
        }
        String strDropLast = (String) pairLJ.getFirst();
        Map map = (Map) pairLJ.getSecond();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            String strLIZLLL = LIZLLL((String) entry2.getValue());
            if (linkedHashMap.containsKey(strLIZLLL)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) linkedHashMap.get(strLIZLLL));
                sb.append('|');
                sb.append(str2);
                linkedHashMap.put(strLIZLLL, StringBuilderCache.release(sb));
            } else {
                linkedHashMap.put(strLIZLLL, str2);
            }
        }
        if (StringsKt__StringsKt.endsWith$default((CharSequence) strDropLast, '/', false, 2, (Object) null)) {
            strDropLast = StringsKt___StringsKt.dropLast(strDropLast, 1);
        }
        List list = (List) c026x.LIZIZ(strDropLast);
        if (list != null) {
            for (Object obj2 : list) {
                if (map.containsKey(obj2)) {
                    Object obj3 = map.get(obj2);
                    Intrinsics.checkNotNull(obj3);
                    linkedHashMap2.put(obj2, obj3);
                }
            }
        }
        return new Pair(linkedHashMap, linkedHashMap2);
    }
}
