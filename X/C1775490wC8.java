package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.LoggerDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775490wC8 extends LoggerDelegate implements InterfaceC1775500wC9 {
    public final InterfaceC1775500wC9 LIZ;

    public C1775490wC8(InterfaceC1775500wC9 interfaceC1775500wC9) {
        this.LIZ = interfaceC1775500wC9;
    }

    @Override // X.InterfaceC1775500wC9
    public final void print(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i != LogSeverity.kLogWarn.swigValue() && i != LogSeverity.kLogDebug.swigValue() && i != LogSeverity.kLogError.swigValue() && i != LogSeverity.kLogFata.swigValue()) {
            LogSeverity.kLogInfo.swigValue();
        }
    }

    @Override // com.bytedance.ilasdk.jni.LoggerDelegate
    public final void Log(int i, String str, String str2) {
        Object objCreateFailure;
        InterfaceC1775500wC9 interfaceC1775500wC9;
        String str3;
        String str4;
        String str5;
        String str6;
        try {
            InterfaceC1775500wC9 interfaceC1775500wC92 = this.LIZ;
            if (interfaceC1775500wC92 != null) {
                if (str == null) {
                    str5 = "";
                } else {
                    str5 = str;
                }
                if (str2 == null) {
                    str6 = "";
                } else {
                    str6 = str2;
                }
                interfaceC1775500wC92.print(i, str5, str6);
            } else {
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                print(i, str3, str4);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.Logger", "Log", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && (interfaceC1775500wC9 = this.LIZ) != null) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            interfaceC1775500wC9.print(i, str, str2);
        }
    }
}
