package cn.ever.cloud.sdk;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommonConfig {
    public final ISF ISF;
    public final String bizSecUid;
    public final String bizUid;
    public final String cacheFolderPath;
    public final Integer commonThreadPoolNThread;
    public final Context context;
    public final String dataFolderPath;
    public final long deviceId;
    public final long epUid;
    public final long installId;
    public final int logLevel;
    public final EcNetworkConfig networkConfig;
    public final String token;

    private Object[] getObjects() {
        return new Object[]{this.context, this.bizUid, this.bizSecUid, Long.valueOf(this.epUid), this.token, this.ISF, Long.valueOf(this.deviceId), Long.valueOf(this.installId), Integer.valueOf(this.logLevel), this.dataFolderPath, this.cacheFolderPath, this.networkConfig, this.commonThreadPoolNThread};
    }

    public final CommonConfig copy(Context context, String bizUid, String str, long j, String str2, ISF ISF, long j2, long j3, int i, String dataFolderPath, String cacheFolderPath, EcNetworkConfig ecNetworkConfig, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizUid, "bizUid");
        Intrinsics.checkNotNullParameter(ISF, "ISF");
        Intrinsics.checkNotNullParameter(dataFolderPath, "dataFolderPath");
        Intrinsics.checkNotNullParameter(cacheFolderPath, "cacheFolderPath");
        return new CommonConfig(context, bizUid, str, j, str2, ISF, j2, j3, i, dataFolderPath, cacheFolderPath, ecNetworkConfig, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonConfig) {
            return CheckNpe.checkEqual(((CommonConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBizSecUid() {
        return this.bizSecUid;
    }

    public final String getBizUid() {
        return this.bizUid;
    }

    public final String getCacheFolderPath() {
        return this.cacheFolderPath;
    }

    public final Integer getCommonThreadPoolNThread() {
        return this.commonThreadPoolNThread;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getDataFolderPath() {
        return this.dataFolderPath;
    }

    public final long getDeviceId() {
        return this.deviceId;
    }

    public final long getEpUid() {
        return this.epUid;
    }

    public final ISF getISF() {
        return this.ISF;
    }

    public final long getInstallId() {
        return this.installId;
    }

    public final int getLogLevel() {
        return this.logLevel;
    }

    public final EcNetworkConfig getNetworkConfig() {
        return this.networkConfig;
    }

    public final String getToken() {
        return this.token;
    }

    /* loaded from: classes5.dex */
    public static final class Builder {
        public final Context applicationContext;
        public String bizSecUid;
        public String bizUid;
        public String cacheFolderPath;
        public Integer commonThreadPoolNThread;
        public String dataFolderPath;
        public Long deviceId;
        public Long epUid;
        public Long installId;
        public Integer logLevel;
        public EcNetworkConfig networkConfig;
        public ISF sourceFrom;
        public String token;

        public final CommonConfig build() {
            int iIntValue;
            Context context = this.applicationContext;
            String str = this.bizUid;
            Intrinsics.checkNotNull(str);
            String str2 = this.bizSecUid;
            Long l = this.epUid;
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            String str3 = this.token;
            ISF isf = this.sourceFrom;
            if (isf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sourceFrom");
            }
            Long l2 = this.deviceId;
            Intrinsics.checkNotNull(l2);
            long jLongValue2 = l2.longValue();
            Long l3 = this.installId;
            Intrinsics.checkNotNull(l3);
            long jLongValue3 = l3.longValue();
            Integer num = this.logLevel;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 2;
            }
            String str4 = this.dataFolderPath;
            Intrinsics.checkNotNull(str4);
            String str5 = this.cacheFolderPath;
            Intrinsics.checkNotNull(str5);
            return new CommonConfig(context, str, str2, jLongValue, str3, isf, jLongValue2, jLongValue3, iIntValue, str4, str5, this.networkConfig, this.commonThreadPoolNThread);
        }

        public final Builder setNetworkConfig(EcNetworkConfig ecNetworkConfig) {
            this.networkConfig = ecNetworkConfig;
            return this;
        }

        public final Builder setToken(String str) {
            this.token = str;
            return this;
        }

        public final Builder setBizSecUid(String bizSecUid) {
            Intrinsics.checkNotNullParameter(bizSecUid, "bizSecUid");
            this.bizSecUid = bizSecUid;
            return this;
        }

        public final Builder setBizUid(String bizUid) {
            Intrinsics.checkNotNullParameter(bizUid, "bizUid");
            this.bizUid = bizUid;
            return this;
        }

        public final Builder setCacheFolderPath(String cacheFolderPath) {
            Intrinsics.checkNotNullParameter(cacheFolderPath, "cacheFolderPath");
            this.cacheFolderPath = cacheFolderPath;
            return this;
        }

        public final void setCommonThreadPoolNThread(int i) {
            this.commonThreadPoolNThread = Integer.valueOf(i);
        }

        public final Builder setDataFolderPath(String dataFolderPath) {
            Intrinsics.checkNotNullParameter(dataFolderPath, "dataFolderPath");
            this.dataFolderPath = dataFolderPath;
            return this;
        }

        public final Builder setDeviceId(long j) {
            this.deviceId = Long.valueOf(j);
            return this;
        }

        public final Builder setEpUid(long j) {
            this.epUid = Long.valueOf(j);
            return this;
        }

        public final Builder setInstallId(long j) {
            this.installId = Long.valueOf(j);
            return this;
        }

        public final Builder setLogLevel(int i) {
            this.logLevel = Integer.valueOf(i);
            return this;
        }

        public final Builder setSourceFrom(ISF sourceFrom) {
            Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
            this.sourceFrom = sourceFrom;
            return this;
        }

        public Builder(Context applicationContext) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            this.applicationContext = applicationContext;
        }
    }

    public CommonConfig(Context context, String bizUid, String str, long j, String str2, ISF ISF, long j2, long j3, int i, String dataFolderPath, String cacheFolderPath, EcNetworkConfig ecNetworkConfig, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizUid, "bizUid");
        Intrinsics.checkNotNullParameter(ISF, "ISF");
        Intrinsics.checkNotNullParameter(dataFolderPath, "dataFolderPath");
        Intrinsics.checkNotNullParameter(cacheFolderPath, "cacheFolderPath");
        this.context = context;
        this.bizUid = bizUid;
        this.bizSecUid = str;
        this.epUid = j;
        this.token = str2;
        this.ISF = ISF;
        this.deviceId = j2;
        this.installId = j3;
        this.logLevel = i;
        this.dataFolderPath = dataFolderPath;
        this.cacheFolderPath = cacheFolderPath;
        this.networkConfig = ecNetworkConfig;
        this.commonThreadPoolNThread = num;
    }
}
