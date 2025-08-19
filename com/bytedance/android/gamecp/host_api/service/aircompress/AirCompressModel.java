package com.bytedance.android.gamecp.host_api.service.aircompress;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AirCompressModel {
    public static final Companion Companion = new Companion();
    public final AirCompressListener airCompressListener;
    public final int checkInterval;
    public final boolean clear;
    public final int decompressThreadCount;
    public final boolean enableChecksum;
    public final boolean isDownloaded;
    public final boolean isForceRestore;
    public final boolean isRetryRestore;
    public final int maxCheckCount;
    public final String oldFilePath;
    public final String sourceFilePath;
    public final String targetFilePath;
    public final int writeThreadCount;

    @JvmStatic
    public static final AirCompressBuilder newBuilder() {
        return Companion.newBuilder();
    }

    public static final class AirCompressBuilder {
        public AirCompressListener airCompressListener;
        public int checkInterval;
        public boolean clear;
        public boolean enableChecksum;
        public boolean isDownloaded;
        public boolean isForceRestore;
        public boolean isRetryRestore;
        public int maxCheckCount;
        public String oldFilePath;
        public String sourceFilePath;
        public String targetFilePath;
        public int decompressThreadCount = 5;
        public int writeThreadCount = 2;

        public final AirCompressListener getAirCompressListener() {
            return this.airCompressListener;
        }

        public final int getCheckInterval() {
            return this.checkInterval;
        }

        public final boolean getClear() {
            return this.clear;
        }

        public final int getDecompressThreadCount() {
            return this.decompressThreadCount;
        }

        public final boolean getEnableChecksum() {
            return this.enableChecksum;
        }

        public final int getMaxCheckCount() {
            return this.maxCheckCount;
        }

        public final String getOldFilePath() {
            return this.oldFilePath;
        }

        public final String getSourceFilePath() {
            return this.sourceFilePath;
        }

        public final String getTargetFilePath() {
            return this.targetFilePath;
        }

        public final int getWriteThreadCount() {
            return this.writeThreadCount;
        }

        public final boolean isDownloaded() {
            return this.isDownloaded;
        }

        public final boolean isForceRestore() {
            return this.isForceRestore;
        }

        public final boolean isRetryRestore() {
            return this.isRetryRestore;
        }

        public final AirCompressModel build() {
            return new AirCompressModel(this);
        }

        /* renamed from: setAirCompressListener, reason: collision with other method in class */
        public final void m268setAirCompressListener(AirCompressListener airCompressListener) {
            this.airCompressListener = airCompressListener;
        }

        public final AirCompressBuilder setCheckInterval(int i) {
            this.checkInterval = i;
            return this;
        }

        public final AirCompressBuilder setChecksum(boolean z) {
            this.enableChecksum = z;
            return this;
        }

        /* renamed from: setClear, reason: collision with other method in class */
        public final void m270setClear(boolean z) {
            this.clear = z;
        }

        public final AirCompressBuilder setDecompressThreadCount(int i) {
            this.decompressThreadCount = i;
            return this;
        }

        public final AirCompressBuilder setDownloaded(boolean z) {
            this.isDownloaded = z;
            return this;
        }

        public final void setEnableChecksum(boolean z) {
            this.enableChecksum = z;
        }

        public final AirCompressBuilder setForceRestore(boolean z) {
            this.isForceRestore = z;
            return this;
        }

        /* renamed from: setMaxCheckCount, reason: collision with other method in class */
        public final void m274setMaxCheckCount(int i) {
            this.maxCheckCount = i;
        }

        /* renamed from: setOldFilePath, reason: collision with other method in class */
        public final void m275setOldFilePath(String str) {
            this.oldFilePath = str;
        }

        /* renamed from: setRetryRestore, reason: collision with other method in class */
        public final void m276setRetryRestore(boolean z) {
            this.isRetryRestore = z;
        }

        /* renamed from: setSourceFilePath, reason: collision with other method in class */
        public final void m277setSourceFilePath(String str) {
            this.sourceFilePath = str;
        }

        /* renamed from: setTargetFilePath, reason: collision with other method in class */
        public final void m278setTargetFilePath(String str) {
            this.targetFilePath = str;
        }

        public final AirCompressBuilder setWriteThreadCount(int i) {
            this.writeThreadCount = i;
            return this;
        }

        public final AirCompressBuilder setAirCompressListener(AirCompressListener airCompressListener) {
            Intrinsics.checkNotNullParameter(airCompressListener, "airCompressListener");
            this.airCompressListener = airCompressListener;
            return this;
        }

        /* renamed from: setCheckInterval, reason: collision with other method in class */
        public final void m269setCheckInterval(int i) {
            this.checkInterval = i;
        }

        public final AirCompressBuilder setClear(boolean z) {
            this.clear = z;
            return this;
        }

        /* renamed from: setDecompressThreadCount, reason: collision with other method in class */
        public final void m271setDecompressThreadCount(int i) {
            this.decompressThreadCount = i;
        }

        /* renamed from: setDownloaded, reason: collision with other method in class */
        public final void m272setDownloaded(boolean z) {
            this.isDownloaded = z;
        }

        /* renamed from: setForceRestore, reason: collision with other method in class */
        public final void m273setForceRestore(boolean z) {
            this.isForceRestore = z;
        }

        public final AirCompressBuilder setMaxCheckCount(int i) {
            this.maxCheckCount = i;
            return this;
        }

        public final AirCompressBuilder setOldFilePath(String oldFilePath) {
            Intrinsics.checkNotNullParameter(oldFilePath, "oldFilePath");
            this.oldFilePath = oldFilePath;
            return this;
        }

        public final AirCompressBuilder setRetryRestore(boolean z) {
            this.isRetryRestore = z;
            return this;
        }

        public final AirCompressBuilder setSourceFilePath(String sourceFilePath) {
            Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
            this.sourceFilePath = sourceFilePath;
            return this;
        }

        public final AirCompressBuilder setTargetFilePath(String targetFilePath) {
            Intrinsics.checkNotNullParameter(targetFilePath, "targetFilePath");
            this.targetFilePath = targetFilePath;
            return this;
        }

        /* renamed from: setWriteThreadCount, reason: collision with other method in class */
        public final void m279setWriteThreadCount(int i) {
            this.writeThreadCount = i;
        }
    }

    public final AirCompressListener getAirCompressListener() {
        return this.airCompressListener;
    }

    public final int getCheckInterval() {
        return this.checkInterval;
    }

    public final boolean getClear() {
        return this.clear;
    }

    public final int getDecompressThreadCount() {
        return this.decompressThreadCount;
    }

    public final boolean getEnableChecksum() {
        return this.enableChecksum;
    }

    public final int getMaxCheckCount() {
        return this.maxCheckCount;
    }

    public final String getOldFilePath() {
        return this.oldFilePath;
    }

    public final String getSourceFilePath() {
        return this.sourceFilePath;
    }

    public final String getTargetFilePath() {
        return this.targetFilePath;
    }

    public final int getWriteThreadCount() {
        return this.writeThreadCount;
    }

    public final boolean isDownloaded() {
        return this.isDownloaded;
    }

    public final boolean isForceRestore() {
        return this.isForceRestore;
    }

    public final boolean isRetryRestore() {
        return this.isRetryRestore;
    }

    public static final class Companion {
        @JvmStatic
        public final AirCompressBuilder newBuilder() {
            return new AirCompressBuilder();
        }
    }

    public String toString() {
        return "AirCompressModel(sourceFilePath=" + this.sourceFilePath + ", targetFilePath=" + this.targetFilePath + ", oldFilePath=" + this.oldFilePath + ", airCompressListener=" + this.airCompressListener + ", decompressThreadCount=" + this.decompressThreadCount + ", writeThreadCount=" + this.writeThreadCount + ", enableChecksum=" + this.enableChecksum + ", isDownloaded=" + this.isDownloaded + ", isForceRestore=" + this.isForceRestore + ", isRetryRestore=" + this.isRetryRestore + ", checkInterval=" + this.checkInterval + ", maxCheckCount=" + this.maxCheckCount + ", clear =" + this.clear + ')';
    }

    public AirCompressModel(AirCompressBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.sourceFilePath = builder.getSourceFilePath();
        this.targetFilePath = builder.getTargetFilePath();
        this.oldFilePath = builder.getOldFilePath();
        this.airCompressListener = builder.getAirCompressListener();
        this.decompressThreadCount = builder.getDecompressThreadCount();
        this.writeThreadCount = builder.getWriteThreadCount();
        this.enableChecksum = builder.getEnableChecksum();
        this.isDownloaded = builder.isDownloaded();
        this.isForceRestore = builder.isForceRestore();
        this.isRetryRestore = builder.isRetryRestore();
        this.checkInterval = builder.getCheckInterval();
        this.maxCheckCount = builder.getMaxCheckCount();
        this.clear = builder.getClear();
    }
}
