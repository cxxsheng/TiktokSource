package com.bytedance.android.gamecp.host_api.service.aircompress;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AirCompressResult {
    public final int checkSumCost;
    public final int deflateCost;
    public final int err;
    public final int halfDeflateCost;
    public final boolean isAcpFileDownloaded;
    public final int lzmaCost;
    public final int memoryCost;
    public final String msg;
    public final int newFileCheckSum;
    public final String remainList;
    public final int streamCost;
    public final int totalCost;
    public final int writeCost;
    public final int writeCount;
    public final int writeSemaphoreWait;
    public final int zstdCost;

    public final AirCompressResult copy(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, String remainList, boolean z) {
        Intrinsics.checkNotNullParameter(remainList, "remainList");
        return new AirCompressResult(i, str, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, remainList, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AirCompressResult)) {
            return false;
        }
        AirCompressResult airCompressResult = (AirCompressResult) obj;
        return this.err == airCompressResult.err && Intrinsics.areEqual(this.msg, airCompressResult.msg) && this.writeCost == airCompressResult.writeCost && this.writeCount == airCompressResult.writeCount && this.writeSemaphoreWait == airCompressResult.writeSemaphoreWait && this.totalCost == airCompressResult.totalCost && this.streamCost == airCompressResult.streamCost && this.memoryCost == airCompressResult.memoryCost && this.lzmaCost == airCompressResult.lzmaCost && this.zstdCost == airCompressResult.zstdCost && this.deflateCost == airCompressResult.deflateCost && this.halfDeflateCost == airCompressResult.halfDeflateCost && this.checkSumCost == airCompressResult.checkSumCost && this.newFileCheckSum == airCompressResult.newFileCheckSum && Intrinsics.areEqual(this.remainList, airCompressResult.remainList) && this.isAcpFileDownloaded == airCompressResult.isAcpFileDownloaded;
    }

    public int hashCode() {
        int i = this.err * 31;
        String str = this.msg;
        return ((((((((((((((((((((((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.writeCost) * 31) + this.writeCount) * 31) + this.writeSemaphoreWait) * 31) + this.totalCost) * 31) + this.streamCost) * 31) + this.memoryCost) * 31) + this.lzmaCost) * 31) + this.zstdCost) * 31) + this.deflateCost) * 31) + this.halfDeflateCost) * 31) + this.checkSumCost) * 31) + this.newFileCheckSum) * 31) + this.remainList.hashCode()) * 31) + (this.isAcpFileDownloaded ? 1231 : 1237);
    }

    public String toString() {
        return "AirCompressResult(err=" + this.err + ", msg=" + this.msg + ", writeCost=" + this.writeCost + ", writeCount=" + this.writeCount + ", writeSemaphoreWait=" + this.writeSemaphoreWait + ", totalCost=" + this.totalCost + ", streamCost=" + this.streamCost + ", memoryCost=" + this.memoryCost + ", lzmaCost=" + this.lzmaCost + ", zstdCost=" + this.zstdCost + ", deflateCost=" + this.deflateCost + ", halfDeflateCost=" + this.halfDeflateCost + ", checkSumCost=" + this.checkSumCost + ", newFileCheckSum=" + this.newFileCheckSum + ", remainList=" + this.remainList + ", isAcpFileDownloaded=" + this.isAcpFileDownloaded + ')';
    }

    public final int getCheckSumCost() {
        return this.checkSumCost;
    }

    public final int getDeflateCost() {
        return this.deflateCost;
    }

    public final int getErr() {
        return this.err;
    }

    public final int getHalfDeflateCost() {
        return this.halfDeflateCost;
    }

    public final int getLzmaCost() {
        return this.lzmaCost;
    }

    public final int getMemoryCost() {
        return this.memoryCost;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getNewFileCheckSum() {
        return this.newFileCheckSum;
    }

    public final String getRemainList() {
        return this.remainList;
    }

    public final int getStreamCost() {
        return this.streamCost;
    }

    public final int getTotalCost() {
        return this.totalCost;
    }

    public final int getWriteCost() {
        return this.writeCost;
    }

    public final int getWriteCount() {
        return this.writeCount;
    }

    public final int getWriteSemaphoreWait() {
        return this.writeSemaphoreWait;
    }

    public final int getZstdCost() {
        return this.zstdCost;
    }

    public final boolean isAcpFileDownloaded() {
        return this.isAcpFileDownloaded;
    }

    public AirCompressResult(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, String remainList, boolean z) {
        Intrinsics.checkNotNullParameter(remainList, "remainList");
        this.err = i;
        this.msg = str;
        this.writeCost = i2;
        this.writeCount = i3;
        this.writeSemaphoreWait = i4;
        this.totalCost = i5;
        this.streamCost = i6;
        this.memoryCost = i7;
        this.lzmaCost = i8;
        this.zstdCost = i9;
        this.deflateCost = i10;
        this.halfDeflateCost = i11;
        this.checkSumCost = i12;
        this.newFileCheckSum = i13;
        this.remainList = remainList;
        this.isAcpFileDownloaded = z;
    }
}
