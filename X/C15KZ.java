package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeSettingsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15KZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15KZ {
    public final long LJII;
    public List<C20544515Km> LJIIIZ;
    public final String LIZ = "sky_eye_global_floater_handle_history_repo";
    public final String LIZIZ = "pending_data_key";
    public final String LIZJ = "last_handle_time";
    public final String LIZLLL = "handle_result";
    public final String LJ = "handle_content";
    public final String LJFF = "handle_time";
    public final String LJI = "handle_shown_count";
    public String LJIIIIZZ = "";

    public final Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public C15KZ(long j) {
        this.LJII = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List<X.15Km>] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List<X.15Km>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList, java.util.List<X.15Km>] */
    public final List<C20544515Km> LIZ(Keva keva) {
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        if (!Intrinsics.areEqual(this.LJIIIIZZ, curUserId)) {
            this.LJIIIZ = null;
        }
        ?? arrayList = this.LJIIIZ;
        if (arrayList == 0) {
            arrayList = new ArrayList();
            this.LJIIIIZZ = curUserId;
            this.LJIIIZ = arrayList;
            String[] stringArray = keva.getStringArray(this.LIZIZ, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            for (String str : stringArray) {
                try {
                    SkyEyeSettingsConfig skyEyeSettingsConfig = (SkyEyeSettingsConfig) GsonUtil.LJ(SkyEyeSettingsConfig.class, str);
                    if (skyEyeSettingsConfig != null) {
                        arrayList.add(new C20544515Km(skyEyeSettingsConfig, str));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sec.det3.sky1.glo.flo38.glo26", "cacpen1d", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 14);
                }
            }
        }
        return arrayList;
    }

    public final void LIZLLL(long j, String toastCode) {
        C20544515Km next;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        Keva kevaLIZIZ = LIZIZ();
        List<C20544515Km> listLIZ = LIZ(kevaLIZIZ);
        Iterator<C20544515Km> it = listLIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C20544515Km c20544515Km = next;
                if (Intrinsics.areEqual(c20544515Km.LIZ.LIZLLL(), toastCode) && (lLIZ = c20544515Km.LIZ.LIZ()) != null && lLIZ.longValue() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C20544515Km c20544515Km2 = next;
        if (c20544515Km2 != null) {
            String[] stringArray = kevaLIZIZ.getStringArray(this.LIZIZ, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
            mutableList.remove(c20544515Km2.LIZIZ);
            kevaLIZIZ.storeStringArray(this.LIZIZ, (String[]) mutableList.toArray(new String[0]));
            listLIZ.remove(c20544515Km2);
        }
    }

    public final int LIZJ(long j, Keva keva, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append('-');
        sb.append(str);
        sb.append('-');
        sb.append(j);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }
}
