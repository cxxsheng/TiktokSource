package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.TreeSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250800iXr {
    public static C1233710i6I LIZ(String str) {
        Object objCreateFailure;
        TreeSet treeSet;
        List listSplit$default;
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.nsr.RecordEntry$Companion", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return null;
        }
        Uri uri = (Uri) objCreateFailure;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(uri.getScheme());
        stringBuffer.append("://");
        stringBuffer.append(uri.getAuthority());
        stringBuffer.append(uri.getPath());
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n         …              .toString()");
        String query = uri.getQuery();
        if (query != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new char[]{'&'}, false, 0, 6, (Object) null)) != null) {
            treeSet = new TreeSet(listSplit$default);
        } else {
            treeSet = new TreeSet();
        }
        return new C1233710i6I(string, treeSet);
    }
}
