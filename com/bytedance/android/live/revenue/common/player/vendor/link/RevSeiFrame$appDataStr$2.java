package com.bytedance.android.live.revenue.common.player.vendor.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$appDataStr$2 extends FunctionReferenceImpl implements Function0<String> {
    public RevSeiFrame$appDataStr$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseAppDataStr", "parseAppDataStr()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int iIndexOf$default;
        int i;
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        revSeiFrame.getClass();
        Object obj = null;
        try {
            int i2 = 0;
            if (!StringsKt__StringsKt.contains$default((CharSequence) revSeiFrame.LIZ, (CharSequence) "TTLiveSDK_", false, 2, (Object) null) && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) revSeiFrame.LIZ, "app_data", 0, false, 6, (Object) null)) != -1) {
                int length = revSeiFrame.LIZ.length();
                while (iIndexOf$default < length && revSeiFrame.LIZ.charAt(iIndexOf$default) != '{') {
                    iIndexOf$default++;
                }
                if (iIndexOf$default < length && revSeiFrame.LIZ.charAt(iIndexOf$default) == '{') {
                    i = iIndexOf$default;
                } else {
                    i = -1;
                }
                if (i != -1) {
                    while (iIndexOf$default < length) {
                        if (revSeiFrame.LIZ.charAt(iIndexOf$default) == '{') {
                            i2++;
                        } else if (revSeiFrame.LIZ.charAt(iIndexOf$default) == '}') {
                            i2--;
                        }
                        if (i2 == 0) {
                            break;
                        }
                        iIndexOf$default++;
                    }
                    if (i2 == 0) {
                        String strSubstring = revSeiFrame.LIZ.substring(i, iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return strSubstring;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "paappdstr2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (String) obj;
        }
    }
}
