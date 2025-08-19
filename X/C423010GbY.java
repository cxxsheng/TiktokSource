package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSDK;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423010GbY {
    static {
        TemplateSDK.LIZ.LIZ();
    }

    public static String LIZ() {
        Object objCreateFailure;
        ArrayList arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1 = NLETemplateJNI.NLETemplateModel_getSupportFeatureBits__SWIG_1();
        Intrinsics.checkNotNullExpressionValue(arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1, "getSupportFeatureBits(...)");
        List list = CollectionsKt___CollectionsKt.toList(arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Long) it.next()).toString());
        }
        try {
            objCreateFailure = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(arrayList);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.dat.NLEInfo", "featureBits", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }
}
