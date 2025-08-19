package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1GBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332271GBa {
    public static C2332321GBf LIZ(C2332381GBl c2332381GBl, String str) {
        Object objCreateFailure;
        C2332371GBk c2332371GBk;
        Object objCreateFailure2;
        C2332371GBk c2332371GBk2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String lastPathSegment;
        List listSplit$default;
        boolean zBooleanValue3 = false;
        if ((str != null && !StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) || str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "__pia_manifest__", false, 2, (Object) null)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        try {
            Object objFromJson = C2332321GBf.LJI.fromJson(uri.getQueryParameter("__pia_manifest__"), C2332291GBc.class);
            Intrinsics.checkNotNull(objFromJson);
            objCreateFailure = (C2332291GBc) objFromJson;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.PiaManifest$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            C2332291GBc c2332291GBc = (C2332291GBc) objCreateFailure;
            C1GBK.LJI(6, "[Manifest] Parse inline manifest (InlineManifest: " + c2332291GBc + ')', null);
            String strLIZIZ = c2332291GBc.LIZIZ();
            if (strLIZIZ == null && ((lastPathSegment = uri.getLastPathSegment()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) lastPathSegment, new char[]{'.'}, false, 0, 6, (Object) null)) == null || (strLIZIZ = (String) listSplit$default.get(0)) == null)) {
                return null;
            }
            C1GAW.LIZ.getClass();
            C1GAW.LIZLLL();
            String strLIZJ = c2332291GBc.LIZJ();
            if (strLIZJ != null) {
                try {
                    objCreateFailure2 = Uri.parse(strLIZJ);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.pi.co.PiaManifest$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure2) == null) {
                    Uri uri2 = (Uri) objCreateFailure2;
                    if (uri2 == null || uri2.isRelative()) {
                        return null;
                    }
                    if (!Intrinsics.areEqual(uri2.getScheme(), "http") && !Intrinsics.areEqual(uri2.getScheme(), "https")) {
                        return null;
                    }
                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    Boolean boolLJ = c2332291GBc.LJ();
                    if (boolLJ != null) {
                        zBooleanValue = boolLJ.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean boolLIZLLL = c2332291GBc.LIZLLL();
                    if (boolLIZLLL != null) {
                        zBooleanValue2 = boolLIZLLL.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    Boolean boolLIZ = c2332291GBc.LIZ();
                    if (boolLIZ != null) {
                        zBooleanValue3 = boolLIZ.booleanValue();
                    }
                    return new C2332321GBf(uri, strLIZIZ, uri2, zBooleanValue, zBooleanValue2, zBooleanValue3);
                }
                if (c2332381GBl != null && (c2332371GBk2 = c2332381GBl.LJIIIZ) != null) {
                    c2332371GBk2.LIZ("manifest", 1006);
                }
            }
            return null;
        }
        if (c2332381GBl != null && (c2332371GBk = c2332381GBl.LJIIIZ) != null) {
            c2332371GBk.LIZ("manifest", 1005);
        }
        return null;
    }
}
