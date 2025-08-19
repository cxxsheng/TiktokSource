package Y;

import X.C1DZ7;
import X.C1DZC;
import X.C2245971Coi;
import X.C2262321DZz;
import X.InterfaceC2262521DaJ;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.LiveReplayCover;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ACallableS12S2100000_48 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS12S2100000_48 aCallableS12S2100000_48) {
        C2245971Coi.LJI((Message) aCallableS12S2100000_48.l2, aCallableS12S2100000_48.s0, aCallableS12S2100000_48.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS12S2100000_48 aCallableS12S2100000_48) {
        C2245971Coi.LJI((Message) aCallableS12S2100000_48.l2, aCallableS12S2100000_48.s0, aCallableS12S2100000_48.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS12S2100000_48 aCallableS12S2100000_48) {
        C2245971Coi.LJI((Message) aCallableS12S2100000_48.l2, aCallableS12S2100000_48.s0, aCallableS12S2100000_48.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS12S2100000_48 aCallableS12S2100000_48) {
        PostAwemeAdapter awemeAdapter;
        C1DZC c1dzc = (C1DZC) aCallableS12S2100000_48.l2;
        String str = aCallableS12S2100000_48.s0;
        String str2 = aCallableS12S2100000_48.s1;
        c1dzc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mLiveThumCallback.onCallback, liveId is ");
        sb.append(str);
        C1DZ7.LIZ(StringBuilderCache.release(sb));
        PostTabFragment2 postTabFragment2LIZ = c1dzc.LIZIZ.LIZ();
        if (postTabFragment2LIZ == null) {
            C1DZ7.LIZIZ("mLiveThumCallback.onCallback, fragment null");
        } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (c1dzc.LIZ.contains(str)) {
                C1DZ7.LIZIZ("liveId already called publishSuccess");
                return null;
            }
            c1dzc.LIZIZ.getClass();
            C2262321DZz c2262321DZz = postTabFragment2LIZ.E;
            if (c2262321DZz != null && (awemeAdapter = c2262321DZz.getAwemeAdapter()) != null) {
                LiveReplayCover liveReplayCover = new LiveReplayCover(str, str2);
                Iterator<LiveReplayCover> it = awemeAdapter.H1.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    LiveReplayCover next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (TextUtils.equals(next.LIZIZ(), liveReplayCover.LIZIZ())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addLiveReplayCover, liveId ");
                        sb2.append(liveReplayCover.LIZIZ());
                        sb2.append(" already existed");
                        C1DZ7.LIZIZ(StringBuilderCache.release(sb2));
                        return null;
                    }
                }
                awemeAdapter.y2 = true;
                awemeAdapter.H1.add(0, liveReplayCover);
                awemeAdapter.LLZZZZ();
                InterfaceC2262521DaJ interfaceC2262521DaJLJ = postTabFragment2LIZ.KV().LJ();
                if (interfaceC2262521DaJLJ != null) {
                    interfaceC2262521DaJLJ.LLLLLZL();
                    return null;
                }
            }
        } else {
            C1DZ7.LIZIZ("mLiveThumCallback.onCallback, invalid params");
            return null;
        }
        return null;
    }

    public ACallableS12S2100000_48(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
