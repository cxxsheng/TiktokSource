package X;

import X.C1246500iQv;
import X.C1279450jI4;
import X.C832600Wed;
import X.C832620Wef;
import X.C832730Weq;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Wed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832600Wed implements InterfaceC832540WeX {
    public static String a;

    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    @Override // X.InterfaceC832540WeX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r14) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C832600Wed.handleMessage(android.os.Message):boolean");
    }

    public final synchronized void LIZ(int i, String str, String str2) {
        String strRelease;
        if (a == null) {
            if (str2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('#');
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('#');
                sb2.append(i);
                sb2.append('#');
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
            a = strRelease;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("firstStartComponent is ");
            sb3.append(a);
            C832730Weq.LIZ(StringBuilderCache.release(sb3));
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.bytedance.bdauditsdkbase.core.problemscan.AutoStartObserver$recordFirstStartComponent$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C832600Wed c832600Wed = this.this$0;
                    if (TMEnv.LJ == null) {
                        Intrinsics.throwNpe();
                    }
                    String strLIZ = C1246500iQv.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    c832600Wed.getClass();
                    Application application = TMEnv.LJ;
                    if (application == null) {
                        Intrinsics.throwNpe();
                    }
                    if (C1246500iQv.LIZJ(application) && Build.VERSION.SDK_INT >= 30) {
                        Application application2 = TMEnv.LJ;
                        if (application2 == null) {
                            Intrinsics.throwNpe();
                        }
                        Object systemService = application2.getSystemService("activity");
                        if (systemService != null) {
                            ActivityManager activityManager = (ActivityManager) systemService;
                            Application application3 = TMEnv.LJ;
                            if (application3 == null) {
                                Intrinsics.throwNpe();
                            }
                            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(application3.getPackageName(), 0, 0);
                            Intrinsics.checkExpressionValueIsNotNull(historicalProcessExitReasons, "am.getHistoricalProcessE…tion!!.packageName, 0, 0)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : historicalProcessExitReasons) {
                                ApplicationExitInfo it = (ApplicationExitInfo) obj;
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                String processName = it.getProcessName();
                                if (TMEnv.LJ == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (Intrinsics.areEqual(processName, C1246500iQv.LIZ())) {
                                    arrayList.add(obj);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                ApplicationExitInfo lastReason = (ApplicationExitInfo) CollectionsKt___CollectionsKt.first((List) arrayList);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("lastReason: ");
                                Intrinsics.checkExpressionValueIsNotNull(lastReason, "lastReason");
                                sb4.append(lastReason.getReason());
                                sb4.append(" description: ");
                                sb4.append(lastReason.getDescription());
                                C832730Weq.LIZ(StringBuilderCache.release(sb4));
                                List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Cleaner", "single-cleaner"});
                                if (lastReason.getReason() != 10 && !Intrinsics.areEqual(lastReason.getDescription(), "SwipeUpClean")) {
                                    if (Intrinsics.areEqual(Build.BRAND, "vivo") && lastReason.getReason() == 3 && (!(listListOf instanceof Collection) || !listListOf.isEmpty())) {
                                        for (String str3 : listListOf) {
                                            String description = lastReason.getDescription();
                                            if (description != null && StringsKt__StringsKt.contains$default((CharSequence) description, (CharSequence) str3, false, 2, (Object) null)) {
                                                C832620Wef c832620Wef = new C832620Wef(null, Long.valueOf(lastReason.getTimestamp()), null, strLIZ, InfoReason.ExitFromApi.name(), null, 42);
                                                C1279450jI4 c1279450jI4 = C1279450jI4.LIZ;
                                                String strLIZ2 = c832620Wef.LIZ();
                                                File fileLIZ = C1279450jI4.LIZ(strLIZ);
                                                c1279450jI4.LIZIZ(fileLIZ, new ProcessInfoPersist$append$$inlined$let$lambda$1(fileLIZ, strLIZ2, strLIZ));
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    C832620Wef c832620Wef2 = new C832620Wef(null, Long.valueOf(lastReason.getTimestamp()), null, strLIZ, InfoReason.ExitFromApi.name(), null, 42);
                                    C1279450jI4 c1279450jI42 = C1279450jI4.LIZ;
                                    String strLIZ22 = c832620Wef2.LIZ();
                                    File fileLIZ2 = C1279450jI4.LIZ(strLIZ);
                                    c1279450jI42.LIZIZ(fileLIZ2, new ProcessInfoPersist$append$$inlined$let$lambda$1(fileLIZ2, strLIZ22, strLIZ));
                                    break;
                                }
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
                        }
                    }
                    this.this$0.getClass();
                    if (TMEnv.LJ == null) {
                        Intrinsics.throwNpe();
                    }
                    String strLIZ3 = C1246500iQv.LIZ();
                    String str4 = C832600Wed.a;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("invoke append in ");
                    sb5.append(C832600Wed.class.getName());
                    sb5.append(" recordAutoStartInfo");
                    C832730Weq.LIZ(StringBuilderCache.release(sb5));
                    C1279450jI4 c1279450jI43 = C1279450jI4.LIZ;
                    Long lValueOf = Long.valueOf(System.nanoTime());
                    Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
                    String strName = InfoReason.Enter.name();
                    if (str4 == null) {
                        str4 = "";
                    }
                    String strLIZ4 = new C832620Wef(lValueOf, null, lValueOf2, strLIZ3, strName, str4, 4).LIZ();
                    if (strLIZ3 == null) {
                        Intrinsics.throwNpe();
                    }
                    File fileLIZ3 = C1279450jI4.LIZ(strLIZ3);
                    c1279450jI43.LIZIZ(fileLIZ3, new ProcessInfoPersist$append$$inlined$let$lambda$1(fileLIZ3, strLIZ4, strLIZ3));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
