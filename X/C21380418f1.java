package X;

import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService;
import com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21380418f1 implements ICommercializeCrashDataManagerService {
    public static final C21380418f1 LIZ = new C21380418f1();
    public static final HashMap<String, ICommercializeCrashDataRecorder<?>> LIZIZ = new HashMap<>();
    public static ICommercializeCrashDataRecorder<?> LIZJ;
    public static InterfaceC21380718f4 LIZLLL;

    static {
        C21380518f2 c21380518f2 = new AttachUserData() { // from class: X.18f2
            @Override // com.bytedance.crash.AttachUserData
            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                C21379118eo c21379118eoLIZIZ;
                Map<? extends String, ? extends String> mapLIZIZ;
                ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder = C21380418f1.LIZJ;
                if (iCommercializeCrashDataRecorder == null || (c21379118eoLIZIZ = iCommercializeCrashDataRecorder.LIZIZ()) == null || !c21379118eoLIZIZ.isValid() || (mapLIZIZ = c21379118eoLIZIZ.LIZIZ()) == null) {
                    InterfaceC21380718f4 interfaceC21380718f4 = C21380418f1.LIZLLL;
                    if (interfaceC21380718f4 != null && interfaceC21380718f4.isValid()) {
                        return interfaceC21380718f4.LIZIZ();
                    }
                    return new HashMap();
                }
                return mapLIZIZ;
            }
        };
        CrashType crashType = CrashType.ALL;
        Npth.addAttachUserData(c21380518f2, crashType);
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.18f3
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType2, String str, Thread thread) {
                InterfaceC21380718f4 interfaceC21380718f4;
                Map<? extends String, ? extends String> mapLIZ;
                C21379118eo c21379118eoLIZIZ;
                Intrinsics.checkNotNullParameter(crashType2, "<unused var>");
                ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder = C21380418f1.LIZJ;
                if (((iCommercializeCrashDataRecorder != null && (c21379118eoLIZIZ = iCommercializeCrashDataRecorder.LIZIZ()) != null && c21379118eoLIZIZ.isValid() && (mapLIZ = c21379118eoLIZIZ.LIZ()) != null) || ((interfaceC21380718f4 = C21380418f1.LIZLLL) != null && interfaceC21380718f4.isValid() && (mapLIZ = interfaceC21380718f4.LIZ()) != null)) && (!mapLIZ.isEmpty())) {
                    Npth.addTags(mapLIZ);
                }
            }
        }, crashType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void LIZ(Aweme aweme) {
        LIZIZ(2, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onBind(Object obj) {
        LIZIZ(0, obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onSelected(Object obj) {
        LIZIZ(1, obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onPagePause(String pageType) {
        String pageType2;
        C21379118eo c21379118eoLIZIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder = LIZJ;
        if (iCommercializeCrashDataRecorder != null) {
            pageType2 = iCommercializeCrashDataRecorder.getPageType();
        } else {
            pageType2 = null;
        }
        if (!Intrinsics.areEqual(pageType, pageType2)) {
            return;
        }
        ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder2 = LIZJ;
        if (iCommercializeCrashDataRecorder2 != null) {
            c21379118eoLIZIZ = iCommercializeCrashDataRecorder2.LIZIZ();
        } else {
            c21379118eoLIZIZ = null;
        }
        LIZLLL = c21379118eoLIZIZ;
        if (c21379118eoLIZIZ != null) {
            c21379118eoLIZIZ.LIZLLL = false;
        }
        LIZJ = null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void unRegisterPage(String pageType) {
        String pageType2;
        C21379118eo c21379118eoLIZIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder = LIZJ;
        if (iCommercializeCrashDataRecorder != null) {
            pageType2 = iCommercializeCrashDataRecorder.getPageType();
        } else {
            pageType2 = null;
        }
        if (Intrinsics.areEqual(pageType, pageType2)) {
            onPagePause(pageType);
        }
        if (Intrinsics.areEqual(LIZIZ.remove(pageType), LIZJ)) {
            ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder2 = LIZJ;
            if (iCommercializeCrashDataRecorder2 != null) {
                c21379118eoLIZIZ = iCommercializeCrashDataRecorder2.LIZIZ();
            } else {
                c21379118eoLIZIZ = null;
            }
            LIZLLL = c21379118eoLIZIZ;
            if (c21379118eoLIZIZ != null) {
                c21379118eoLIZIZ.LIZLLL = false;
            }
            LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onPageResume(String pageType) {
        String pageType2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder = LIZJ;
        if (iCommercializeCrashDataRecorder != null) {
            pageType2 = iCommercializeCrashDataRecorder.getPageType();
        } else {
            pageType2 = null;
        }
        if (Intrinsics.areEqual(pageType, pageType2)) {
            return;
        }
        if (LIZJ != null) {
            LIZ.onPagePause(pageType);
        }
        ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder2 = LIZIZ.get(pageType);
        LIZJ = iCommercializeCrashDataRecorder2;
        if (iCommercializeCrashDataRecorder2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No recorder for page [");
            sb.append(pageType);
            sb.append("], please call the registerPage() function first.");
            EnsureManager.ensureNotReachHere(new IllegalStateException(StringBuilderCache.release(sb)));
        }
    }

    public static void LIZIZ(int i, Object obj) {
        ICommercializeCrashDataRecorder<?> iCommercializeCrashDataRecorder = LIZJ;
        if (iCommercializeCrashDataRecorder != null) {
            iCommercializeCrashDataRecorder.LIZ(i, obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void registerPage(String pageType, ICommercializeCrashDataRecorder<?> recorder) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        HashMap<String, ICommercializeCrashDataRecorder<?>> map = LIZIZ;
        if (map.get(pageType) != null) {
            return;
        }
        map.put(pageType, recorder);
    }
}
