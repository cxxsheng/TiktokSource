package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.14Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20286214Jd {
    public static final C20286214Jd LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C19511611Ff LIZJ;
    public static boolean LIZLLL;
    public static final C1024200ceN LJ;
    public static final C19511611Ff LJFF;
    public static boolean LJI;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C20286214Jd.class, "hasShownTip", "getHasShownTip()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C20286214Jd.class, "familiarMainTabBubbleShowMillis", "getFamiliarMainTabBubbleShowMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C20286214Jd.class, "clickTipValid", "getClickTipValid()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new C20286214Jd();
        LIZJ = new C19511611Ff(10, "familiar_migrate_tab_tip", null, false);
        LJ = new C1024200ceN(10, "familiar_migrate_bubble_show_millis", (String) null, false);
        LJFF = new C19511611Ff(10, "familiar_migrate_click_tip_valid", null, false);
    }

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_move_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.notice.FamiliarMainTabBubbleManager", "com.ss.android.ugc.aweme.familiar.notice.FamiliarMainTabBubbleManager", "mobGuideAction", "(Ljava/lang/String;)V", "0");
    }
}
