package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973060bJt {
    public static final Keva LIZ = Keva.getRepo("bottom_2_tab_replace");

    public static C963830b50 LIZ(String uid) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uid, "uid");
        String string = LIZ.getString("bottom_2_tab_replace_top_tips_flag" + uid, "");
        try {
            GsonUtil gsonUtil = GsonUtil.LIZ;
            Type type = new TypeToken<C963830b50>() { // from class: X.0bJu
            }.getType();
            gsonUtil.getClass();
            objCreateFailure = (C963830b50) GsonUtil.LIZ(string, type);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.edi.pop1.bot24", "gtopbotreptoptipfla", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[Bottom2ReplacePopviewHelper] getTopBottomReplaceTopTipsFlag err, " + thM1869exceptionOrNullimpl.getMessage());
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C963830b50 c963830b50 = (C963830b50) objCreateFailure;
        C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[Bottom2ReplacePopviewHelper] getTopBottomReplaceTopTipsFlag topTipsFlag " + c963830b50);
        return c963830b50;
    }

    public static void LIZIZ(Boolean bool, String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C963830b50 c963830b50 = new C963830b50(bool, str);
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Bottom2ReplacePopviewHelper] setTopBottomReplaceTopTipsFlag isNeedShow ");
        sb.append(bool);
        sb.append(", topTabId ");
        sb.append(str);
        c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        Keva keva = LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bottom_2_tab_replace_top_tips_flag");
        sb2.append(uid);
        String strRelease = StringBuilderCache.release(sb2);
        GsonUtil.LIZ.getClass();
        keva.storeString(strRelease, GsonUtil.LIZIZ(c963830b50));
    }
}
