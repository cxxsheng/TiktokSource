package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741020SvJ {
    public static final String LIZ(List<TextContent> list) {
        if (list == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((TextContent) it.next()).getValue());
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final TextTemplateParam LIZIZ(String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            objCreateFailure = (TextTemplateParam) CukaieManifest.LJ().fromJson(str, TextTemplateParam.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.tex.tem.tex65", "ttetempar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (TextTemplateParam) obj;
    }
}
