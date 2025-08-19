package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.KeyframeType;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaMessageListener;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ebG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099150ebG extends NLEMediaMessageListener {
    public final boolean LIZ;
    public final List<InterfaceC1099160ebH> LIZIZ = new ArrayList();

    public C1099150ebG(boolean z) {
        this.LIZ = z;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEMediaMessageListener
    public final void onKeyFrameProcess(String parentId, long j, String str) {
        Unit unit;
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        try {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1099160ebH) it.next()).LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.NLEMediaJNIClient", "onKeyFrameProcess", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                String strLIZJ = C1146840fqB.LIZJ(th);
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener == null) {
                    unit = null;
                } else {
                    LogLevel logLevel = LogLevel.LEVEL_ERROR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NLEVEPublic2: onKeyFrameProcess exception! errorMsg: ");
                    sb.append((Object) th.getMessage());
                    sb.append(" stack: ");
                    sb.append(strLIZJ);
                    nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.nl.med15.NLEMediaJNIClient", "onKeyFrameProcess", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEMediaMessageListener
    public final void onInfo(int i, long j, float f, String str) {
        Unit unit;
        if (this.LIZ) {
            try {
                Iterator<InterfaceC1099160ebH> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(i, j, f, str);
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.NLEMediaJNIClient", "oi", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    String strLIZJ = C1146840fqB.LIZJ(th);
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener == null) {
                        unit = null;
                    } else {
                        LogLevel logLevel = LogLevel.LEVEL_ERROR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NLEVEPublic2: onInfo exception! errorMsg: ");
                        sb.append((Object) th.getMessage());
                        sb.append(" stack: ");
                        sb.append(strLIZJ);
                        nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.nl.med15.NLEMediaJNIClient", "oi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return;
                }
            }
        }
        Iterator<InterfaceC1099160ebH> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ(i, j, f, str);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEMediaMessageListener
    public final void onKeyFrameProcessWithType(String str, long j, String str2, KeyframeType keyframeType) {
        Unit unit;
        try {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1099160ebH) it.next()).LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.NLEMediaJNIClient", "onKeyFrameProcessWithType", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                String strLIZJ = C1146840fqB.LIZJ(th);
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener == null) {
                    unit = null;
                } else {
                    LogLevel logLevel = LogLevel.LEVEL_ERROR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NLEVEPublic2: onKeyFrameProcessWithType exception! errorMsg: ");
                    sb.append((Object) th.getMessage());
                    sb.append(" stack: ");
                    sb.append(strLIZJ);
                    nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.nl.med15.NLEMediaJNIClient", "onKeyFrameProcessWithType", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEMediaMessageListener
    public final void onError(int i, int i2, float f, String str) {
        Unit unit;
        String str2;
        String str3;
        if (this.LIZ) {
            try {
                for (InterfaceC1099160ebH interfaceC1099160ebH : this.LIZIZ) {
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    interfaceC1099160ebH.LIZIZ(i, i2, f, str2);
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.NLEMediaJNIClient", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    String strLIZJ = C1146840fqB.LIZJ(th);
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener == null) {
                        unit = null;
                    } else {
                        LogLevel logLevel = LogLevel.LEVEL_ERROR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NLEVEPublic2: onError exception! errorMsg: ");
                        sb.append((Object) th.getMessage());
                        sb.append(" stack: ");
                        sb.append(strLIZJ);
                        nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.nl.med15.NLEMediaJNIClient", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return;
                }
            }
        }
        for (InterfaceC1099160ebH interfaceC1099160ebH2 : this.LIZIZ) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            interfaceC1099160ebH2.LIZIZ(i, i2, f, str3);
        }
    }
}
