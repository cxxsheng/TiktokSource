package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.10Y8, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Y8 {
    public static final C10Y8 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1024190ceM LIZJ;
    public static final C1024180ceL LIZLLL;
    public static Disposable LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C10Y8.class, "removeFriendModalPanelShowCount", "getRemoveFriendModalPanelShowCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C10Y8.class, "lastShowFeedPendantDate", "getLastShowFeedPendantDate()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new C10Y8();
        LIZJ = new C1024190ceM(10, "familiar_remove_friend_modal_panel_show_count", null, true);
        LIZLLL = new C1024180ceL(14, "familiar_remove_friend_modal_panel_last_show_date", false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r10.LIZJ, "long_press") != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r1.equals("friends_list") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
    
        if (r1.equals("homepage_icon_friends_search_result") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        if (r1.equals("personal_homepage_search_result") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
    
        if (r1.equals("familiar_search_result") != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        r1 = X.C10Y8.LIZJ;
        r2 = X.C10Y8.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r1.LIZ(r8, r2[0]) >= 3) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a2, code lost:
    
        r3 = java.lang.Float.parseFloat(X.C10Y8.LIZLLL.LIZ(r8, r2[1]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        if (r3 == 0.0f) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b6, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r3) >= 8.64E7f) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.fri.rem10.fam9", "ghasho10tod", "java/lang/NumberFormatException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c7, code lost:
    
        r0 = X.C10Y8.LJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if (r0 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cb, code lost:
    
        r0.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ce, code lost:
    
        r2 = r11.getUid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d2, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d4, code lost:
    
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00de, code lost:
    
        if (com.ss.android.ugc.aweme.base.utils.NetworkStateManager.getInstance().LIZ() != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e0, code lost:
    
        com.bytedance.dux.toast.DuxToast.showFailToast(r9, r9.getString(com.ss.android.ugc.aweme.R.string.network_unavailable));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ea, code lost:
    
        X.C10Y8.LJ = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ed, code lost:
    
        r4 = com.ss.android.ugc.aweme.friends.remove.FamiliarMarkFriendApi.LIZ(r2, false).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new Y.AConsumerS125S0100000_38((kotlin.jvm.functions.Function1) new kotlin.jvm.internal.ALambdaS119S1200000_38(r2, r10, r9, 4), 95), new Y.AConsumerS125S0100000_38((kotlin.jvm.functions.Function1) new kotlin.jvm.internal.ALambdaS897S0100000_13(r9, 180), 95));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r9, X.C10YA r10, com.ss.android.ugc.aweme.profile.model.User r11) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10Y8.LIZ(android.content.Context, X.10YA, com.ss.android.ugc.aweme.profile.model.User):void");
    }
}
