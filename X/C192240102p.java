package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.mask.ab.AWENewFeedVideoMask;
import com.ss.android.ugc.aweme.feed.mask.ab.FeedVideoInteractionOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.102p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192240102p {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (!C814680Vqp.LIZ(aweme)) {
            return false;
        }
        if ((!Intrinsics.areEqual(((C1918760zvD) AWENewFeedVideoMask.LIZIZ.getValue()).LIZ(), Boolean.TRUE) || (!LIZIZ(aweme) && !LIZLLL(aweme) && !LIZJ(aweme))) && !((Boolean) FeedVideoInteractionOptimize.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        if (!Intrinsics.areEqual(((C1918760zvD) AWENewFeedVideoMask.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE) || aweme == null) {
            return false;
        }
        String desc = aweme.getDesc();
        if (desc != null && !StringsKt__StringsKt.isBlank(desc)) {
            return false;
        }
        if (C1667410tNo.LJFF(aweme) && (AppMonitor.INSTANCE.getCurrentActivity() instanceof AnonymousClass1463)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        if (Intrinsics.areEqual(((C1918760zvD) AWENewFeedVideoMask.LIZIZ.getValue()).LIZJ(), Boolean.TRUE) && C1667410tNo.LJFF(aweme) && (AppMonitor.INSTANCE.getCurrentActivity() instanceof AnonymousClass1463)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Aweme aweme) {
        String desc;
        if (Intrinsics.areEqual(((C1918760zvD) AWENewFeedVideoMask.LIZIZ.getValue()).LIZLLL(), Boolean.TRUE)) {
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(desc)) {
                if (!C1667410tNo.LJFF(aweme) || !(AppMonitor.INSTANCE.getCurrentActivity() instanceof AnonymousClass1463)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
