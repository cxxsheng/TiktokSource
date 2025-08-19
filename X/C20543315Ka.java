package X;

import com.GlobalProxyLancet;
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

/* renamed from: X.15Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20543315Ka {
    public final long LJI;
    public List<C20544415Kl> LJIIIIZZ;
    public final String LIZ = "sky_eye_global_dialog_handle_history_repo";
    public final String LIZIZ = "pending_data_key";
    public final String LIZJ = "last_handle_time";
    public final String LIZLLL = "handle_result";
    public final String LJ = "handle_content";
    public final String LJFF = "handle_time";
    public String LJII = "";

    public final Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public C20543315Ka(long j) {
        this.LJI = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List<X.15Kl>] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List<X.15Kl>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList, java.util.List<X.15Kl>] */
    public final List<C20544415Kl> LIZ(Keva keva) {
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        if (!Intrinsics.areEqual(this.LJII, curUserId)) {
            this.LJIIIIZZ = null;
        }
        ?? arrayList = this.LJIIIIZZ;
        if (arrayList == 0) {
            arrayList = new ArrayList();
            this.LJII = curUserId;
            this.LJIIIIZZ = arrayList;
            String[] stringArray = keva.getStringArray(this.LIZIZ, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            for (String str : stringArray) {
                try {
                    SkyEyeSettingsConfig skyEyeSettingsConfig = (SkyEyeSettingsConfig) GsonUtil.LJ(SkyEyeSettingsConfig.class, str);
                    if (skyEyeSettingsConfig != null) {
                        arrayList.add(new C20544415Kl(skyEyeSettingsConfig, str));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sec.det3.sky1.glo.glo26", "cacpen1d", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        return arrayList;
    }

    public final void LIZJ(long j, String toastCode) {
        C20544415Kl next;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        Keva kevaLIZIZ = LIZIZ();
        List<C20544415Kl> listLIZ = LIZ(kevaLIZIZ);
        Iterator<C20544415Kl> it = listLIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C20544415Kl c20544415Kl = next;
                if (Intrinsics.areEqual(c20544415Kl.LIZ.LIZLLL(), toastCode) && (lLIZ = c20544415Kl.LIZ.LIZ()) != null && lLIZ.longValue() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C20544415Kl c20544415Kl2 = next;
        if (c20544415Kl2 != null) {
            String[] stringArray = kevaLIZIZ.getStringArray(this.LIZIZ, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
            mutableList.remove(c20544415Kl2.LIZIZ);
            kevaLIZIZ.storeStringArray(this.LIZIZ, (String[]) mutableList.toArray(new String[0]));
            listLIZ.remove(c20544415Kl2);
        }
    }
}
