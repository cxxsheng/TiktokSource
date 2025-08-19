package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.social.switchs.OriginBlackList;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.021E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021E {
    public static final C021E LIZLLL = new C021E(new OriginBlackList(null, 1, null, 1, null, 1));
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;
    public final Set<String> LIZJ;

    public C021E(OriginBlackList originBlackList) {
        Intrinsics.checkNotNullParameter(originBlackList, "originBlackList");
        HashSet hashSetLIZ = LIZ(originBlackList.getEnterFromList());
        Integer enterFromAllowNull = originBlackList.getEnterFromAllowNull();
        if (enterFromAllowNull == null || enterFromAllowNull.intValue() != 1) {
            hashSetLIZ.add("");
        }
        this.LIZ = hashSetLIZ;
        HashSet hashSetLIZ2 = LIZ(originBlackList.getShootWayList());
        Integer shootWayAllowNull = originBlackList.getShootWayAllowNull();
        if (shootWayAllowNull == null || shootWayAllowNull.intValue() != 1) {
            hashSetLIZ2.add("");
        }
        this.LIZIZ = hashSetLIZ2;
        HashSet hashSetLIZ3 = LIZ(originBlackList.getShootWayList());
        Integer composerFromAllowNull = originBlackList.getComposerFromAllowNull();
        if (composerFromAllowNull == null || composerFromAllowNull.intValue() != 1) {
            hashSetLIZ3.add("");
        }
        this.LIZJ = hashSetLIZ3;
    }

    public static HashSet LIZ(String str) {
        List listSplit$default;
        String str2 = str;
        try {
            if (!(!TextUtils.isEmpty(str2))) {
                str2 = null;
            }
            if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (!TextUtils.isEmpty((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
                if (hashSet != null) {
                    return hashSet;
                }
            }
            return new HashSet();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.swi19.par37", "tse", "java/lang/Exception", ProfileManager.VERSION);
            return new HashSet();
        }
    }
}
