package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19939612tD {
    public static AbstractC19939512tC LIZLLL() {
        return AbstractC19939512tC.LJIILJJIL;
    }

    @JvmStatic
    public static AbstractC19939512tC LJ(String str) {
        if (str != null) {
            return AbstractC19939512tC.LJIILIIL.get(str);
        }
        return null;
    }

    @JvmStatic
    public static AbstractC19939512tC LIZ(Aweme aweme) {
        String aid;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return null;
        }
        AbstractC19939512tC abstractC19939512tCLJ = LJ(aid);
        if (abstractC19939512tCLJ == null) {
            MLDataCenterService.Companion.getClass();
            abstractC19939512tCLJ = C19940212tJ.LIZ.createAwemeFeatureInfo(aid);
            if (abstractC19939512tCLJ == null) {
                return null;
            }
        }
        abstractC19939512tCLJ.LJJI(aweme);
        LJFF(aid, abstractC19939512tCLJ);
        return abstractC19939512tCLJ;
    }

    @JvmStatic
    public static AbstractC19939512tC LIZJ(String str) {
        boolean z;
        Aweme awemeLIZ;
        AbstractC19939512tC abstractC19939512tCLJ = LJ(str);
        if (abstractC19939512tCLJ != null) {
            return abstractC19939512tCLJ;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            MLCommonService.Companion.getClass();
            InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
            if (awemeAdapter != null && (awemeLIZ = ((C19895012m1) awemeAdapter).LIZ(str)) != null) {
                return LIZ(awemeLIZ);
            }
        }
        MLDataCenterService.Companion.getClass();
        AbstractC19939512tC abstractC19939512tCCreateAwemeFeatureInfo = C19940212tJ.LIZ.createAwemeFeatureInfo(str);
        if (abstractC19939512tCCreateAwemeFeatureInfo == null) {
            return null;
        }
        LJFF(str, abstractC19939512tCCreateAwemeFeatureInfo);
        return abstractC19939512tCCreateAwemeFeatureInfo;
    }

    @JvmStatic
    public static AbstractC19939512tC LIZIZ(Aweme aweme, String str) {
        if (aweme != null) {
            return LIZ(aweme);
        }
        if (str != null) {
            return LIZJ(str);
        }
        return null;
    }

    public static void LJFF(String aidKey, AbstractC19939512tC info) {
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
        Intrinsics.checkNotNullParameter(info, "info");
        ConcurrentHashMap<String, AbstractC19939512tC> concurrentHashMap = AbstractC19939512tC.LJIILIIL;
        if (concurrentHashMap.containsKey(aidKey)) {
            return;
        }
        concurrentHashMap.put(aidKey, info);
        AbstractC19939512tC.LJIILLIIL++;
        int i = AbstractC19939512tC.LJIILL + 1;
        AbstractC19939512tC.LJIILL = i;
        info.LIZJ = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putCache putIndex:");
        sb.append(AbstractC19939512tC.LJIILL);
        sb.append(" putCount:");
        sb.append(AbstractC19939512tC.LJIILLIIL);
        sb.append(" importantCount:");
        sb.append(AbstractC19939512tC.LJIJI);
        sb.append(" cache:");
        sb.append(concurrentHashMap.size());
        sb.append(' ');
        sb.append(aidKey);
        sb.append(' ');
        Aweme awemeLJIIJJI = info.LJIIJJI();
        if (awemeLJIIJJI != null && (author = awemeLJIIJJI.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        int i2 = AbstractC19939512tC.LJIILLIIL;
        int i3 = AbstractC19939512tC.LJIIZILJ;
        if (i2 > AbstractC19939512tC.LJIJ + i3 + AbstractC19939512tC.LJIJI) {
            int i4 = (AbstractC19939512tC.LJIILL - i3) - AbstractC19939512tC.LJIJI;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, AbstractC19939512tC> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().LIZJ < i4 && !entry.getValue().LIZLLL) {
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AbstractC19939512tC.LJIILIIL.remove(next);
                AbstractC19939512tC.LJIILLIIL--;
            }
        }
    }
}
