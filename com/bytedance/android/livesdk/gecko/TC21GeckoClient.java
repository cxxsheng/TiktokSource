package com.bytedance.android.livesdk.gecko;

import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface TC21GeckoClient {
    Observable<ILiveGeckoClient.DownloadEntry> downloadGeckoSource(GeckoArgs geckoArgs, boolean z);

    public static final class GeckoArgs {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GeckoArgs)) {
                return false;
            }
            GeckoArgs geckoArgs = (GeckoArgs) obj;
            return Intrinsics.areEqual(this.LIZ, geckoArgs.LIZ) && Intrinsics.areEqual(this.LIZIZ, geckoArgs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, geckoArgs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, geckoArgs.LIZLLL);
        }

        public final int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            String str = this.LIZIZ;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LIZLLL;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GeckoArgs(accessKey=");
            sb.append(this.LIZ);
            sb.append(", channel=");
            sb.append(this.LIZIZ);
            sb.append(", version=");
            sb.append(this.LIZJ);
            sb.append(", sourceFile=");
            sb.append(this.LIZLLL);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAccessKey() {
            return this.LIZ;
        }

        public final String getChannel() {
            return this.LIZIZ;
        }

        public final String getSourceFile() {
            return this.LIZLLL;
        }

        public final String getVersion() {
            return this.LIZJ;
        }

        public GeckoArgs(String accessKey, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            this.LIZ = accessKey;
            this.LIZIZ = str;
            this.LIZJ = str2;
            this.LIZLLL = str3;
        }
    }
}
