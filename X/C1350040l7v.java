package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.MvInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS1013S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0l7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350040l7v {
    public static final C1350040l7v LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1350040l7v.class, "value", "<v#0>", 0);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference0Impl};
        LIZ = new C1350040l7v();
    }

    public static String LIZLLL(Aweme aweme) {
        String mid;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Music music = aweme.getMusic();
        if (music == null || (mid = music.getMid()) == null || StringsKt__StringsKt.isBlank(mid)) {
            return null;
        }
        return mid;
    }

    public static String LIZIZ(Challenge challenge) {
        String mid;
        Intrinsics.checkNotNullParameter(challenge, "<this>");
        List<Music> connectMusics = challenge.getConnectMusics();
        if (connectMusics != null) {
            for (Music music : connectMusics) {
                if (music != null && (mid = music.getMid()) != null && !StringsKt__StringsKt.isBlank(mid)) {
                    return mid;
                }
            }
        }
        return null;
    }

    public static Iterable LIZJ(Aweme aweme) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String stickerIDs = aweme.getStickerIDs();
        if (stickerIDs != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!StringsKt__StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static MvInfo LJ(Aweme aweme) {
        MvInfo mvInfo;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<MvInfo> list = aweme.mvInfo;
        if (list == null || (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (i = mvInfo.mvType) == 1 || i == 13 || (str = mvInfo.id) == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        return mvInfo;
    }

    public static void LIZ(C1075790dza clientServerExtra, Aweme aweme) {
        JSONObject jSONObject;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(clientServerExtra, "clientServerExtra");
        if (aweme == null) {
            return;
        }
        ALambdaS1013S0100000_28 aLambdaS1013S0100000_28 = new ALambdaS1013S0100000_28(aweme, 5);
        String str = (String) clientServerExtra.LIZ(LIZIZ[0]);
        JSONObject jSONObject2 = null;
        if (str != null) {
            jSONObject = CommonUtilsKt.LJJIIJZLJL(str);
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("ugc_extra_info");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        JSONObject jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strOptString);
        if (jSONObjectLJJIIJZLJL == null) {
            jSONObjectLJJIIJZLJL = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectLJJIIJZLJL.optJSONObject("pass_through_extras");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        aLambdaS1013S0100000_28.invoke(jSONObject, jSONObjectLJJIIJZLJL, jSONObjectOptJSONObject);
        try {
            if (!CommonUtilsKt.LJIIL(jSONObjectOptJSONObject)) {
                jSONObject2 = jSONObjectOptJSONObject;
            }
            objCreateFailure = jSONObjectLJJIIJZLJL.putOpt("pass_through_extras", jSONObject2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.uti.UGCTopicUtil", "updateClientServerExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
        }
        try {
            objCreateFailure2 = jSONObject.putOpt("ugc_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIJZLJL));
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.top6.uti.UGCTopicUtil", "updateClientServerExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
            LogLevel logLevel2 = LogLevel.VERBOSE;
        }
        if (!CommonUtilsKt.LJIIL(jSONObject)) {
            clientServerExtra.LIZIZ(LIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
