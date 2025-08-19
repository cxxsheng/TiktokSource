package cn.ever.cloud.sdk;

import cn.ever.cloud.sdk.depend.AuthDelegate;
import cn.ever.cloud.sdk.depend.EventDelegate;
import cn.ever.cloud.sdk.depend.ExtDelegate;
import cn.ever.cloud.sdk.depend.LoggerDelegate;
import cn.ever.cloud.sdk.depend.NetworkDelegate;
import cn.ever.cloud.sdk.depend.OsRuntimeDelegate;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DependConfig {
    public final AuthDelegate authDelegate;
    public final EventDelegate eventDelegate;
    public final ExtDelegate extDelegate;
    public final LoggerDelegate loggerDelegate;
    public final NetworkDelegate networkDelegate;
    public final OsRuntimeDelegate osRuntimeDelegate;

    public final AuthDelegate getAuthDelegate() {
        return this.authDelegate;
    }

    public final EventDelegate getEventDelegate() {
        return this.eventDelegate;
    }

    public final ExtDelegate getExtDelegate() {
        return this.extDelegate;
    }

    public final LoggerDelegate getLoggerDelegate() {
        return this.loggerDelegate;
    }

    public final NetworkDelegate getNetworkDelegate() {
        return this.networkDelegate;
    }

    public final OsRuntimeDelegate getOsRuntimeDelegate() {
        return this.osRuntimeDelegate;
    }

    public static final class Builder {
        public AuthDelegate authDelegate;
        public EventDelegate eventDelegate;
        public ExtDelegate extDelegate;
        public LoggerDelegate loggerDelegate;
        public NetworkDelegate networkDelegate;
        public OsRuntimeDelegate osRuntimeDelegate;

        @Deprecated(message = "not implement")
        public final Builder networkDelegate(NetworkDelegate networkDelegate) {
            Intrinsics.checkNotNullParameter(networkDelegate, "networkDelegate");
            return this;
        }

        public final DependConfig build() {
            AuthDelegate authDelegate = this.authDelegate;
            Intrinsics.checkNotNull(authDelegate);
            return new DependConfig(authDelegate, this.networkDelegate, this.osRuntimeDelegate, this.eventDelegate, this.loggerDelegate, this.extDelegate);
        }

        public final Builder authDelegate(AuthDelegate authDelegate) {
            Intrinsics.checkNotNullParameter(authDelegate, "authDelegate");
            this.authDelegate = authDelegate;
            return this;
        }

        public final Builder eventDelegate(EventDelegate eventDelegate) {
            Intrinsics.checkNotNullParameter(eventDelegate, "eventDelegate");
            this.eventDelegate = eventDelegate;
            return this;
        }

        public final Builder extDelegate(ExtDelegate extDelegate) {
            Intrinsics.checkNotNullParameter(extDelegate, "extDelegate");
            this.extDelegate = extDelegate;
            return this;
        }

        public final Builder loggerDelegate(LoggerDelegate loggerDelegate) {
            Intrinsics.checkNotNullParameter(loggerDelegate, "loggerDelegate");
            this.loggerDelegate = loggerDelegate;
            return this;
        }

        @Deprecated(message = "not use")
        public final Builder osRuntimeDelegate(OsRuntimeDelegate osRuntimeDelegate) {
            Intrinsics.checkNotNullParameter(osRuntimeDelegate, "osRuntimeDelegate");
            this.osRuntimeDelegate = osRuntimeDelegate;
            return this;
        }
    }

    public DependConfig(AuthDelegate authDelegate, NetworkDelegate networkDelegate, OsRuntimeDelegate osRuntimeDelegate, EventDelegate eventDelegate, LoggerDelegate loggerDelegate, ExtDelegate extDelegate) {
        this.authDelegate = authDelegate;
        this.networkDelegate = networkDelegate;
        this.osRuntimeDelegate = osRuntimeDelegate;
        this.eventDelegate = eventDelegate;
        this.loggerDelegate = loggerDelegate;
        this.extDelegate = extDelegate;
    }
}
