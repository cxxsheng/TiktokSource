package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.021p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5638021p {
    public static final List<Regex> LIZ;
    public static final List<String> LIZIZ;
    public static final List<Regex> LIZJ;
    public static final List<String> LIZLLL;

    static {
        Object objCreateFailure;
        Object objCreateFailure2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Regex("/aweme/v\\d+/minor/"));
        arrayList.add(new Regex("/aweme/v\\d+/guest/"));
        LIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("/aweme/v1/search/tvideo/");
        arrayList2.add("/aweme/v1/search/teen/discover/");
        arrayList2.add("/aweme/v1/compliance/settings/");
        arrayList2.add("/luckycat/aweme/v1/wallet/sidebar_take_cash_entrance");
        arrayList2.add("/webcast/wallet_api/sidebar_entrance");
        LIZIZ = arrayList2;
        LIZJ = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("/api/suggest_words/");
        LIZLLL = arrayList3;
        String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("teen_common_parameters_api_white_list", String[].class, C3282018z.LIZ);
        if (strArr == null) {
            strArr = new String[0];
        }
        for (String str : strArr) {
            try {
                objCreateFailure2 = new Regex(str);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.hos.se.ne.int2.TeenApiFilterHelper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl != null) {
                    thM1869exceptionOrNullimpl.getMessage();
                }
            } else if (!Result.m1872isFailureimpl(objCreateFailure2) && objCreateFailure2 != null) {
                ((ArrayList) LIZ).add(objCreateFailure2);
            }
        }
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("teen_common_parameters_api_black_list", String[].class, C3281018y.LIZ);
        if (strArr2 == null) {
            strArr2 = new String[0];
        }
        for (String str2 : strArr2) {
            try {
                objCreateFailure = new Regex(str2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.hos.se.ne.int2.TeenApiFilterHelper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 != null) {
                    thM1869exceptionOrNullimpl2.getMessage();
                }
            } else if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                ((ArrayList) LIZJ).add(objCreateFailure);
            }
        }
    }

    public static boolean LIZ(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String url = request.getUrl();
        Iterator it = ((ArrayList) LIZJ).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Intrinsics.checkNotNull(url);
            if (((Regex) next).containsMatchIn(url)) {
                return false;
            }
            i = i2;
        }
        Iterator it2 = ((ArrayList) LIZ).iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Intrinsics.checkNotNull(url);
            if (((Regex) next2).containsMatchIn(url)) {
                return true;
            }
            i3 = i4;
        }
        Iterator it3 = ((ArrayList) LIZIZ).iterator();
        int i5 = 0;
        while (it3.hasNext()) {
            Object next3 = it3.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Intrinsics.checkNotNull(url);
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) next3, false, 2, (Object) null)) {
                return true;
            }
            i5 = i6;
        }
        Iterator it4 = ((ArrayList) LIZLLL).iterator();
        int i7 = 0;
        while (it4.hasNext()) {
            Object next4 = it4.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Intrinsics.checkNotNull(url);
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) next4, false, 2, (Object) null) && Intrinsics.areEqual(ProfileManager.VERSION, Uri.parse(request.getUrl()).getQueryParameter("teen_mode"))) {
                return true;
            }
            i7 = i8;
        }
        return false;
    }
}
