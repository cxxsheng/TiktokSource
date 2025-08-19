package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21337018Vh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ Boolean c;
    public final /* synthetic */ C18VI d;

    public RunnableC21337018Vh(String str, Aweme aweme, Boolean bool, C18VI c18vi) {
        this.a = str;
        this.b = aweme;
        this.c = bool;
        this.d = c18vi;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String aid;
        String aid2;
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        SplashPublicLifecycleVM splashPublicLifecycleVMLIZ = C03HC.LIZ();
        String str3 = this.a;
        String aid3 = null;
        String strLIZ = "Brand";
        String str4 = "TopView";
        boolean zLIZJ = false;
        switch (str3.hashCode()) {
            case -2099925287:
                if (str3.equals("Insert")) {
                    Aweme aweme = this.b;
                    Boolean bool = this.c;
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSplashInsert, ");
                    sb.append(bool);
                    sb.append(' ');
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb.append(aid2);
                    splashAdLogger.i("SplashPublicLifecycle", StringBuilderCache.release(sb));
                    C1673830tYA<C21337218Vj> c1673830tYA = splashPublicLifecycleVMLIZ.LIZ;
                    Boolean bool2 = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool, bool2)) {
                        str4 = "NormalSplash";
                    }
                    if (Intrinsics.areEqual(bool, bool2)) {
                        strLIZ = C21337118Vi.LIZ(aweme);
                    }
                    if (Intrinsics.areEqual(bool, bool2)) {
                        zLIZJ = C21337118Vi.LIZJ(aweme);
                    }
                    c1673830tYA.setValue(new C21337218Vj("Insert", str4, strLIZ, zLIZJ));
                    break;
                }
                break;
            case -563013723:
                if (str3.equals("Showing")) {
                    C21337118Vi.LIZLLL(splashPublicLifecycleVMLIZ, this.b, this.c, false);
                    break;
                }
                break;
            case 2225343:
                if (str3.equals("Gone")) {
                    Aweme aweme2 = this.b;
                    Boolean bool3 = this.c;
                    C18VI c18vi = this.d;
                    Boolean bool4 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool3, bool4)) {
                        C21337418Vl value = splashPublicLifecycleVMLIZ.LIZIZ.getValue();
                        if (value != null && value.LIZ) {
                            splashPublicLifecycleVMLIZ.LIZIZ.setValue(new C21337418Vl(false, false, C21337118Vi.LIZ(aweme2), C21337118Vi.LIZIZ(aweme2), c18vi, 2));
                        }
                    } else {
                        C21337318Vk value2 = splashPublicLifecycleVMLIZ.LIZJ.getValue();
                        if (value2 != null && value2.LIZ) {
                            splashPublicLifecycleVMLIZ.LIZJ.setValue(new C21337318Vk(false, value2.LIZIZ, c18vi));
                        }
                    }
                    C21337218Vj value3 = splashPublicLifecycleVMLIZ.LIZ.getValue();
                    if (value3 != null) {
                        str2 = value3.LIZ;
                    } else {
                        str2 = null;
                    }
                    if (!Intrinsics.areEqual(str2, "Gone")) {
                        C1673830tYA<C21337218Vj> c1673830tYA2 = splashPublicLifecycleVMLIZ.LIZ;
                        if (!Intrinsics.areEqual(bool3, bool4)) {
                            str4 = "NormalSplash";
                        }
                        if (Intrinsics.areEqual(bool3, bool4)) {
                            strLIZ = C21337118Vi.LIZ(aweme2);
                        }
                        if (Intrinsics.areEqual(bool3, bool4)) {
                            zLIZJ = C21337118Vi.LIZJ(aweme2);
                        }
                        c1673830tYA2.setValue(new C21337218Vj("Gone", str4, strLIZ, zLIZJ));
                    }
                    SplashAdLogger splashAdLogger2 = SplashAdLogger.COMMON;
                    StringBuilder sb2 = new StringBuilder("onSplashGone, ");
                    sb2.append(bool3);
                    sb2.append(' ');
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    sb2.append(aid);
                    sb2.append(' ');
                    sb2.append(C21337118Vi.LIZ(aweme2));
                    sb2.append(' ');
                    sb2.append(C21337118Vi.LIZIZ(aweme2));
                    splashAdLogger2.i("SplashPublicLifecycle", sb2.toString());
                    break;
                }
                break;
            case 982065527:
                if (str3.equals("Pending")) {
                    Aweme aweme3 = this.b;
                    Boolean bool5 = this.c;
                    C21337218Vj value4 = splashPublicLifecycleVMLIZ.LIZ.getValue();
                    if (value4 != null) {
                        str = value4.LIZ;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str, "Pending")) {
                        splashPublicLifecycleVMLIZ.LIZ.setValue(new C21337218Vj("Pending", 14));
                    }
                    C21337418Vl value5 = splashPublicLifecycleVMLIZ.LIZIZ.getValue();
                    if (value5 != null && value5.LIZ) {
                        splashPublicLifecycleVMLIZ.LIZIZ.setValue(new C21337418Vl(false, false, null, null, null, 30));
                    }
                    C21337318Vk value6 = splashPublicLifecycleVMLIZ.LIZJ.getValue();
                    if (value6 != null && value6.LIZ) {
                        splashPublicLifecycleVMLIZ.LIZJ.setValue(new C21337318Vk(false, (String) null, 6));
                    }
                    SplashAdLogger splashAdLogger3 = SplashAdLogger.COMMON;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSplashPending, ");
                    sb3.append(bool5);
                    sb3.append(' ');
                    if (aweme3 != null) {
                        aid3 = aweme3.getAid();
                    }
                    sb3.append(aid3);
                    splashAdLogger3.i("SplashPublicLifecycle", StringBuilderCache.release(sb3));
                    break;
                }
                break;
            case 1086631937:
                if (str3.equals("Picking")) {
                    splashPublicLifecycleVMLIZ.LIZ.setValue(new C21337218Vj("Picking", 14));
                    SplashAdLogger splashAdLogger4 = SplashAdLogger.COMMON;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onSplashPicking, ");
                    sb4.append(this.c);
                    sb4.append(' ');
                    Aweme aweme4 = this.b;
                    if (aweme4 != null) {
                        aid3 = aweme4.getAid();
                    }
                    sb4.append(aid3);
                    splashAdLogger4.i("SplashPublicLifecycle", StringBuilderCache.release(sb4));
                    break;
                }
                break;
            case 1247968309:
                if (str3.equals("FadingOut")) {
                    C21337118Vi.LIZLLL(splashPublicLifecycleVMLIZ, this.b, this.c, true);
                    break;
                }
                break;
        }
    }
}
