package com.bytedance.android.gamecp.host_api.im;

import X.C1484260ocP;
import X.C19776212Iz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class IMMessageListenerKt {
    public static final void decode(IMMessageListener iMMessageListener, String type, String msg) {
        LiveImType liveImType;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(iMMessageListener, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LiveImType[] liveImTypeArrValues = LiveImType.values();
        int length = liveImTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                liveImType = liveImTypeArrValues[i];
                if (Intrinsics.areEqual(liveImType.getWsMethod(), type)) {
                    break;
                } else {
                    i++;
                }
            } else {
                liveImType = null;
                break;
            }
        }
        if (liveImType == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(type);
            sb.append(" LiveMessage should register in LiveImType");
            C1484260ocP.LIZIZ("Gamecp-LiveMessage", StringBuilderCache.release(sb), false);
            return;
        }
        try {
            IMMessage iMMessage = (IMMessage) C19776212Iz.LIZJ.fromJson(msg, (Class) liveImType.getClz());
            Intrinsics.checkNotNull(iMMessage);
            iMMessageListener.onMessage(liveImType, iMMessage);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hos11.i.imm16", "dec", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("decode im ");
            sb2.append(type);
            sb2.append(" fail: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            C1484260ocP.LIZIZ("Gamecp-LiveMessage", StringBuilderCache.release(sb2), false);
        }
    }
}
