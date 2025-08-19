package com.bytedance.android.livesdk.gecko;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ILiveGeckoClient {

    public interface DownloadEntry {
    }

    Long LIZ(String str);

    List<String> allLocalChannels();

    boolean deleteChannel(String str);

    Observable<DownloadEntry> downloadGeckoSource(GeckoArgs geckoArgs, boolean z);

    void downloadGeckoSourceByUrl(String str);

    boolean fileExists(String str);

    String getChannelPath(String str);

    Long getChannelVersion(String str);

    InputStream getInputStream(String str, String str2);

    String getWebcastAccessKey();

    WebResourceResponse interceptRequest(WebView webView, String str);

    void releaseOfflineResource(String str);

    boolean resourceExist(String str);

    void update(GeckoUpdateListenerWrapper geckoUpdateListenerWrapper);

    public static final class Cache {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Cache) {
                return CheckNpe.checkEqual(((Cache) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ILiveGeckoClient$Cache:%s,%s,%s", LIZ());
        }

        public final String getAccessKey() {
            return this.LIZ;
        }

        public final String getChannel() {
            return this.LIZIZ;
        }

        public Cache(String accessKey, String channel, String version) {
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(version, "version");
            this.LIZ = accessKey;
            this.LIZIZ = channel;
            this.LIZJ = version;
        }
    }

    public static final class DownloadResultEntry implements DownloadEntry {
        public final boolean LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DownloadResultEntry) {
                return CheckNpe.checkEqual(((DownloadResultEntry) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ILiveGeckoClient$DownloadResultEntry:%s,%s", LIZ());
        }

        public final String getPath() {
            return this.LIZIZ;
        }

        public DownloadResultEntry(boolean z, String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.LIZ = z;
            this.LIZIZ = path;
        }
    }

    public static final class GeckoArgs {
        public final String LIZ;
        public final String LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GeckoArgs)) {
                return false;
            }
            GeckoArgs geckoArgs = (GeckoArgs) obj;
            return Intrinsics.areEqual(this.LIZ, geckoArgs.LIZ) && Intrinsics.areEqual(this.LIZIZ, geckoArgs.LIZIZ);
        }

        public final int hashCode() {
            String str = this.LIZ;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.LIZIZ;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GeckoArgs(channel=");
            sb.append(this.LIZ);
            sb.append(", version=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getChannel() {
            return this.LIZ;
        }

        public final String getVersion() {
            return this.LIZIZ;
        }

        public GeckoArgs(String str, String str2) {
            this.LIZ = str;
            this.LIZIZ = str2;
        }
    }

    public static final class DummyImpl implements ILiveGeckoClient {
        public static final DummyImpl INSTANCE = new DummyImpl();

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final Long LIZ(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return null;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final boolean deleteChannel(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return false;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final void downloadGeckoSourceByUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final boolean fileExists(String relativePath) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            return false;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final String getChannelPath(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return "";
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final Long getChannelVersion(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return null;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final InputStream getInputStream(String relativePath, String channel) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            Intrinsics.checkNotNullParameter(channel, "channel");
            return null;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final String getWebcastAccessKey() {
            return "";
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final WebResourceResponse interceptRequest(WebView webView, String str) {
            return null;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final void releaseOfflineResource(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final boolean resourceExist(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return false;
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final void update(GeckoUpdateListenerWrapper geckoUpdateListenerWrapper) {
            Intrinsics.checkNotNullParameter(geckoUpdateListenerWrapper, "geckoUpdateListenerWrapper");
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final List<String> allLocalChannels() {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
        public final Observable<DownloadEntry> downloadGeckoSource(GeckoArgs args, boolean z) {
            Intrinsics.checkNotNullParameter(args, "args");
            Observable<DownloadEntry> observableError = Observable.error(new Throwable("not impl"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
    }

    public static final class DownloadProgressEntry implements DownloadEntry {
        public final float LIZ;

        public final Object[] LIZ() {
            return new Object[]{Float.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DownloadProgressEntry) {
                return CheckNpe.checkEqual(((DownloadProgressEntry) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ILiveGeckoClient$DownloadProgressEntry:%s", LIZ());
        }

        public DownloadProgressEntry(float f) {
            this.LIZ = f;
        }
    }
}
