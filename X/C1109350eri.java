package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.f2.GlobalSettingStore;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109350eri {
    public final Context LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<String, GlobalSettingStore> LIZJ;
    public C1109480erv LIZLLL;

    public C1109350eri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "GlobalPopupManager";
        this.LIZJ = new ConcurrentHashMap<>();
        LIZIZ(new C2310931FQy[0]);
    }

    public final void LIZIZ(C2310931FQy[] c2310931FQyArr) {
        Boolean boolValueOf;
        for (Map.Entry<String, GlobalSettingStore> entry : this.LIZJ.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<String, GlobalSettingStore> entry2 = entry;
            C2310931FQy c2310931FQy = entry2.getValue().LJ;
            String strLIZLLL = null;
            if (c2310931FQy != null) {
                boolValueOf = Boolean.valueOf(c2310931FQy.LJIIJJI());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                try {
                    GlobalSettingStore globalSettingStoreRemove = this.LIZJ.remove(entry2.getKey());
                    String str = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GlobalPopupSettingStores [clean]: success=");
                    sb.append(globalSettingStoreRemove);
                    sb.append(' ');
                    C2310931FQy c2310931FQy2 = entry2.getValue().LJ;
                    if (c2310931FQy2 != null) {
                        strLIZLLL = c2310931FQy2.LIZLLL();
                    }
                    sb.append(strLIZLLL);
                    CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.f2.glo24", "cle", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GlobalPopupSettingStores [clean]: ");
                    sb2.append(e);
                    CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb2));
                }
            }
        }
        if (c2310931FQyArr != null) {
            for (C2310931FQy setting : c2310931FQyArr) {
                Intrinsics.checkNotNullParameter(setting, "setting");
                String strLIZLLL2 = setting.LIZLLL();
                if (strLIZLLL2 != null && strLIZLLL2.length() != 0) {
                    ConcurrentHashMap<String, GlobalSettingStore> concurrentHashMap = this.LIZJ;
                    GlobalSettingStore globalSettingStore = new GlobalSettingStore(this.LIZ);
                    globalSettingStore.LJ = setting;
                    concurrentHashMap.put(strLIZLLL2, globalSettingStore);
                } else {
                    CrashlyticsWrapper.log(4, this.LIZIZ, "GlobalPopupSettingStores [add]: popupId is empty");
                }
            }
        }
    }

    public static GlobalSettingStore LIZ(C1109350eri c1109350eri, String popupId) {
        c1109350eri.getClass();
        Intrinsics.checkNotNullParameter(popupId, "popupId");
        String str = c1109350eri.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupSettingStores [get]: popupId = ");
        sb.append(popupId);
        sb.append(": from stores ");
        sb.append(c1109350eri.LIZJ.size());
        sb.append(" -> ");
        sb.append(c1109350eri.LIZJ);
        CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
        return c1109350eri.LIZJ.get(popupId);
    }
}
