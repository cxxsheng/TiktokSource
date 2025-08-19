package X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ComponentCallbacks2C1729540v01 implements InterfaceC20452714tm, ComponentCallbacks2 {
    public static final ComponentCallbacks2C1729540v01 a;
    public static final LinkedHashMap<String, Aweme> b;
    public static final RunnableC1729530v00 c;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        LIZLLL(0);
    }

    static {
        ComponentCallbacks2C1729540v01 componentCallbacks2C1729540v01 = new ComponentCallbacks2C1729540v01();
        a = componentCallbacks2C1729540v01;
        b = new LinkedHashMap<>();
        c = RunnableC1729530v00.a;
        C20437814rN.LIZ().LIZ(componentCallbacks2C1729540v01);
        C20437814rN.LJI();
        C1740710vI2.LIZJ().registerComponentCallbacks(componentCallbacks2C1729540v01);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i != 10 && i != 15) {
            return;
        }
        LIZLLL(0);
    }

    public final Aweme LIZ(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        String strLIZ = C01YA.LIZ(itemId);
        LinkedHashMap<String, Aweme> linkedHashMap = b;
        Aweme awemeRemove = linkedHashMap.remove(strLIZ);
        if (awemeRemove != null) {
            linkedHashMap.put(strLIZ, awemeRemove);
        }
        return linkedHashMap.get(strLIZ);
    }

    public final synchronized void LIZIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        b.remove(C01YA.LIZ(aid));
    }

    public final synchronized void LIZLLL(int i) {
        while (true) {
            LinkedHashMap<String, Aweme> linkedHashMap = b;
            if (linkedHashMap.size() > i) {
                Iterator<Map.Entry<String, Aweme>> it = linkedHashMap.entrySet().iterator();
                it.next();
                it.remove();
            }
        }
    }

    public final synchronized void LIZJ(Aweme aweme) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        String strLIZ = C01YA.LIZ(aid);
        LinkedHashMap<String, Aweme> linkedHashMap = b;
        Aweme aweme2 = linkedHashMap.get(strLIZ);
        long jLongValue = -1;
        if (aweme.fansGroupDigCount == -1) {
            if (aweme2 != null && (lValueOf = Long.valueOf(aweme2.fansGroupDigCount)) != null) {
                jLongValue = lValueOf.longValue();
            }
            aweme.fansGroupDigCount = jLongValue;
        }
        linkedHashMap.remove(strLIZ);
        linkedHashMap.put(strLIZ, aweme);
        PlatformAbility.LIZIZ.getAweme().LLIIIZ(aweme);
        LIZLLL(20);
    }

    @Override // X.InterfaceC20452714tm
    public final synchronized void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        b.clear();
    }
}
