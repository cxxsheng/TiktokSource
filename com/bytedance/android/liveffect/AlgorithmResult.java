package com.bytedance.android.liveffect;

import X.C630470OhO;
import X.C630550OhW;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.buffer.VideoFrame;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AlgorithmResult extends NativeObject implements VideoFrame.IExtraData {
    public static final C630550OhW Companion = new Object() { // from class: X.0OhW
    };
    public long mContourInfo;
    public long mFlags;
    public long mMiniGameResult;
    public long mStRoiInfo;

    public final long getContourInfo() {
        return this.mContourInfo;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.IExtraData
    public long getExtraDataFlag() {
        return this.mFlags;
    }

    public final long getMContourInfo() {
        return this.mContourInfo;
    }

    public final long getMFlags() {
        return this.mFlags;
    }

    public final long getMMiniGameResult() {
        return this.mMiniGameResult;
    }

    public final long getMStRoiInfo() {
        return this.mStRoiInfo;
    }

    public final long getMiniGameResult() {
        return this.mMiniGameResult;
    }

    public final long mStRoiInfo() {
        return this.mStRoiInfo;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.IExtraData
    public int peekParcelSize() {
        EffectWrapper.Companion.getClass();
        return EffectWrapper.nativePeekParcelSize();
    }

    private final void setContourInfo(long j) {
        this.mContourInfo = j;
    }

    private final void setMiniGmeResult(long j) {
        this.mMiniGameResult = j;
    }

    private final void setStRoiInfo(long j) {
        this.mStRoiInfo = j;
    }

    public final void setMContourInfo(long j) {
        this.mContourInfo = j;
    }

    public final void setMFlags(long j) {
        this.mFlags = j;
    }

    public final void setMMiniGameResult(long j) {
        this.mMiniGameResult = j;
    }

    public final void setMStRoiInfo(long j) {
        this.mStRoiInfo = j;
    }

    public AlgorithmResult(long j) {
        setNativeObj(j);
    }

    @Override // com.ss.avframework.buffer.VideoFrame.IExtraData
    public void releaseExtraData(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        release();
    }

    @Override // com.ss.avframework.buffer.VideoFrame.IExtraData
    public int readParcel(ByteBuffer nativeBuffer) {
        Intrinsics.checkNotNullParameter(nativeBuffer, "nativeBuffer");
        C630470OhO c630470OhO = EffectWrapper.Companion;
        long j = this.mNativeObj;
        c630470OhO.getClass();
        return EffectWrapper.nativeReadParcel(j, nativeBuffer);
    }
}
