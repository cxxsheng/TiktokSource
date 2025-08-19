package X;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1394380mHR {
    public final InterfaceC1815200xEB LIZ;
    public final List<BeautyCategory> LIZIZ;
    public volatile ConcurrentHashMap<String, C1394390mHS> LIZJ;
    public volatile ConcurrentHashMap<String, C1394390mHS> LIZLLL;
    public int LJ;

    public abstract void LJ();

    public abstract List LJFF(int i, List list);

    static {
        new Object() { // from class: X.0mHU
        };
    }

    public final synchronized void LJII() {
        String string = this.LIZ.getString("key_men_xr_beauty_resource_id", "");
        String string2 = this.LIZ.getString("key_women_xr_beauty_resource_id", "");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (string.length() > 0) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                arrayList.add(new C1394390mHS("", this.LIZ, (String) it.next()));
            }
        }
        if (string2.length() > 0) {
            Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C1394390mHS("", this.LIZ, (String) it2.next()));
            }
        }
        List<C1394390mHS> listLJFF = LJFF(0, arrayList);
        List<C1394390mHS> listLJFF2 = LJFF(1, arrayList2);
        this.LIZLLL.clear();
        this.LIZJ.clear();
        for (C1394390mHS c1394390mHS : listLJFF) {
            String str = c1394390mHS.LIZJ;
            String str2 = c1394390mHS.LIZLLL;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.LIZLLL.put(c1394390mHS.LIZJ, c1394390mHS);
            }
        }
        for (C1394390mHS c1394390mHS2 : listLJFF2) {
            String str3 = c1394390mHS2.LIZJ;
            String str4 = c1394390mHS2.LIZLLL;
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                this.LIZJ.put(c1394390mHS2.LIZJ, c1394390mHS2);
            }
        }
    }

    public static int LIZIZ(BeautyCategoryGender beautyCategoryGender) {
        int i = C1394290mHI.LIZ[beautyCategoryGender.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public final Map<String, C1394390mHS> LIZLLL(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.LJ;
        }
        if (iIntValue == 0) {
            return this.LIZLLL;
        }
        return this.LIZJ;
    }

    public AbstractC1394380mHR(InterfaceC1815200xEB keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = -1;
    }

    public final void LJI(boolean z) {
        String str;
        try {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(new ArrayList(LIZLLL(null).keySet()), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            InterfaceC1815200xEB interfaceC1815200xEB = this.LIZ;
            if (z) {
                if (this.LJ == 0) {
                    str = "men_xsbeauty_effect_list";
                } else {
                    str = "women_xsbeauty_effect_list";
                }
            } else if (this.LJ == 0) {
                str = "key_men_xr_beauty_resource_id";
            } else {
                str = "key_women_xr_beauty_resource_id";
            }
            interfaceC1815200xEB.LIZ(strJoinToString$default, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xf.ef.im.xqb", "saids", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveBeautyIdsByGender, caught exception=");
            sb.append(Log.getStackTraceString(e));
            ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public final float LIZJ(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String tag, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJII();
        Effect effect = composerBeauty.getEffect();
        String effectID = effect.getEffectId();
        String resourceId = effect.getResourceId();
        String name = effect.getName();
        int iLIZIZ = LIZIZ(gender);
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(name, "name");
        LJ();
        C1394390mHS c1394390mHS = LIZLLL(Integer.valueOf(iLIZIZ)).get(resourceId);
        if (c1394390mHS == null) {
            if (f > 0.0f) {
                LIZ(effect.getEffectId(), effect.getUnzipPath(), effect.getResourceId(), effect.getName(), LIZIZ(gender), tag, f);
            }
            return f;
        }
        String name2 = effect.getName();
        LJ();
        c1394390mHS.LJIIIIZZ(name2, false);
        int iLIZIZ2 = LIZIZ(gender);
        LJ();
        c1394390mHS.LJII(iLIZIZ2, false);
        Float f2 = c1394390mHS.LJ.get(tag);
        if (f2 == null) {
            LJ();
            c1394390mHS.LIZ(tag, f, false);
            return f;
        }
        return f2.floatValue();
    }

    public final void LIZ(String str, String path, String str2, String str3, int i, String str4, float f) {
        C1394390mHS c1394390mHS;
        boolean z;
        LJ();
        LJ();
        Map<String, C1394390mHS> mapLIZLLL = LIZLLL(Integer.valueOf(i));
        if (mapLIZLLL.containsKey(str2)) {
            C1394390mHS c1394390mHS2 = mapLIZLLL.get(str2);
            Intrinsics.checkNotNull(c1394390mHS2);
            c1394390mHS = c1394390mHS2;
            z = false;
        } else {
            c1394390mHS = new C1394390mHS(str, this.LIZ, str2);
            z = true;
        }
        c1394390mHS.LJIIIIZZ(str3, false);
        c1394390mHS.LJII(i, false);
        LJ();
        Intrinsics.checkNotNullParameter(path, "path");
        if (!Intrinsics.areEqual(path, c1394390mHS.LIZLLL)) {
            c1394390mHS.LIZLLL = path;
            c1394390mHS.LIZIZ.LIZ(path, c1394390mHS.LJI(c1394390mHS.LJI, false));
        }
        LJ();
        c1394390mHS.LIZ(str4, f, false);
        mapLIZLLL.put(str2, c1394390mHS);
        if (z) {
            LJI(false);
        }
    }
}
