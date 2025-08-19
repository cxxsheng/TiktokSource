package X;

import com.ss.android.ugc.aweme.socialnotice.expriment.MineDanmakuNoticeAB;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0m6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387840m6t {
    public static final C1387840m6t LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C19511611Ff LIZJ;

    public final boolean LIZ() {
        if (!((Boolean) MineDanmakuNoticeAB.LIZ.getValue()).booleanValue() || LIZJ.LIZ(this, LIZIZ[0])) {
            return false;
        }
        return true;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1387840m6t.class, "showMineDanmakuGuidePointOnce", "getShowMineDanmakuGuidePointOnce()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new C1387840m6t();
        LIZJ = new C19511611Ff(12, "notice_danmaku_has_show", "notice_danmaku_guide_sp", false);
    }
}
