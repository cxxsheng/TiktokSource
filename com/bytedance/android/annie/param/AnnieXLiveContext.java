package com.bytedance.android.annie.param;

import X.C1538300q1Z;
import X.InterfaceC1483710obW;
import X.InterfaceC1538840q2R;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLiveContext extends C1538300q1Z {
    public Uri _uri;
    public Map<String, ? extends Object> globalProps;
    public InterfaceC1483710obW latchProcess;
    public LoggerContext logContext;

    public final Map<String, Object> getGlobalProps() {
        return this.globalProps;
    }

    public final InterfaceC1483710obW getLatchProcess() {
        return this.latchProcess;
    }

    public final LoggerContext getLogContext() {
        return this.logContext;
    }

    public final Uri getUri() {
        return this._uri;
    }

    public final void release() {
        setCommonLifecycle(null);
    }

    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.globalProps = map;
    }

    public final void setLatchProcess(InterfaceC1483710obW interfaceC1483710obW) {
        this.latchProcess = interfaceC1483710obW;
    }

    public final void reload(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this._uri = uri;
    }

    public final void setLogContext(LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(loggerContext, "<set-?>");
        this.logContext = loggerContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLiveContext(Uri uri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle, String str, InterfaceC1483710obW interfaceC1483710obW) {
        super(interfaceC1538840q2R, bundle, str);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.latchProcess = interfaceC1483710obW;
        setMonitorID(getUuid());
        if (bundle != null) {
            bundle.putString("annie_uuid_key", getUuid());
        }
        this._uri = uri;
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", getUuid());
        this.logContext = loggerContext;
    }
}
