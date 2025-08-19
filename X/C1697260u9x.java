package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697260u9x extends AbstractC1697240u9v {
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public InterfaceC1697150u9m LJIILJJIL;
    public final C1697300uA1 LJIILL;

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final void onUnBind() {
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697200u9r
    public final InterfaceC1697150u9m LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJIJ() {
        return this.LJIILL;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final String key() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final void onBind() {
        LIZLLL("first_page", this.LIZ);
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final String LJIIZILJ() {
        String strKey;
        boolean z;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ;
        InterfaceC1697150u9m interfaceC1697150u9m = this.LJIILJJIL;
        String strKey2 = null;
        if (interfaceC1697150u9m != null) {
            strKey = interfaceC1697150u9m.key();
        } else {
            strKey = null;
        }
        InterfaceC1697150u9m interfaceC1697150u9m2 = this.LJIILJJIL;
        if (interfaceC1697150u9m2 != null && (interfaceC1697150u9mLJIIIIZZ = interfaceC1697150u9m2.LJIIIIZZ()) != null) {
            strKey2 = interfaceC1697150u9mLJIIIIZZ.key();
        }
        StringBuilder sb = new StringBuilder(key());
        if (strKey != null && strKey.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(':');
            sb2.append(strKey);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (strKey2 != null && strKey2.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(':');
            sb3.append(strKey2);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697200u9r
    public final void LJIJJ(InterfaceC1697150u9m interfaceC1697150u9m) {
        this.LJIILJJIL = interfaceC1697150u9m;
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJI(String str) {
        return new C1697260u9x(str, null);
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJFF(InterfaceC1697150u9m newContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        LJJIII(newContext);
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZJ;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                newContext.LJIJI(entry.getKey(), entry.getValue());
            }
        }
        String params = getParams(this.LJIIJJI);
        LJJII(newContext, "from_content_id", true);
        LJJII(newContext, "from_content_type", true);
        LJJII(newContext, "play_video_type", true);
        LJJII(newContext, "first_page_openway", false);
        LJJII(newContext, "first_page_openway_ofday", false);
        LJJII(newContext, "install_name", false);
        if (this.LJIIIIZZ.LIZ(ActivityStack.getPreviousActivity(), null)) {
            String params2 = getParams("sub_entrance");
            String params3 = getParams("sub_enter_method");
            if (Intrinsics.areEqual(key(), "playlet_center_page_stream")) {
                if (params2 != null && params2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    newContext.LJIJI("sub_entrance", "feed");
                    newContext.LJJ(this.LJII, "feed");
                    LJJII(newContext, "sub_entrance", true);
                }
                if (params3 == null || params3.length() == 0) {
                    newContext.LJIJI("sub_enter_method", "feed");
                }
            } else {
                newContext.LJJ(this.LJII, getParams("sub_entrance"));
                LJJII(newContext, "sub_entrance", true);
            }
        }
        if (params != null && params.length() != 0) {
            newContext.LJIJI(this.LJIIJJI, params);
            newContext.LJIJI("feed_group_id", params);
            newContext.LJIJI("playlet_from_group_id", params);
        }
        newContext.LJIJI("play_video_method", "top1");
        ConcurrentHashMap<String, String> concurrentHashMap2 = this.LIZJ;
        if (concurrentHashMap2 != null) {
            for (Map.Entry<String, String> entry2 : concurrentHashMap2.entrySet()) {
                newContext.LJIIJJI(entry2.getKey(), entry2.getValue());
            }
        }
        String extraParams = getExtraParams(this.LJIILIIL);
        if (extraParams != null) {
            newContext.LJJ(this.LJIILIIL, extraParams);
        }
        String extraParams2 = getExtraParams(this.LJIIL);
        if (extraParams2 != null) {
            newContext.LJJ(this.LJIIL, extraParams2);
        }
        return newContext;
    }

    public C1697260u9x(String str, EnterData enterData) {
        String subEnterFrom;
        String previousPage;
        String previousPage2;
        super(str);
        this.LJIIJJI = "from_group_id";
        new C1697290uA0(this);
        this.LJIIL = "__temp_long_video_from_group_id";
        this.LJIILIIL = "__temp_from_playlet_id";
        this.LJIILL = new C1697300uA1();
        if (enterData != null && enterData.getPreviousPage() != null) {
            C1697220u9t c1697220u9t = C1697210u9s.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init pre_page: ");
            if (enterData != null) {
                previousPage = enterData.getPreviousPage();
            } else {
                previousPage = null;
            }
            sb.append(previousPage);
            String strRelease = StringBuilderCache.release(sb);
            c1697220u9t.getClass();
            C1697220u9t.LIZIZ(strRelease);
            if (enterData != null) {
                previousPage2 = enterData.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            LIZLLL("previous_page", previousPage2);
        }
        C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init eventType: ");
        sb2.append(str);
        String strRelease2 = StringBuilderCache.release(sb2);
        c1697220u9t2.getClass();
        C1697220u9t.LIZIZ(strRelease2);
        LIZLLL("enter_from", str);
        if (enterData != null && (subEnterFrom = enterData.getSubEnterFrom()) != null && subEnterFrom.length() != 0) {
            LIZLLL("sub_enter_from", enterData != null ? enterData.getSubEnterFrom() : null);
        }
        LIZLLL("is_landscape_status", "0");
    }
}
