package com.bytedance.android.live.network.chunk;

import X.C1291110jas;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.chunk.LiveNetXChunkObserver;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LiveNetXChunkSource<R> extends NetXChunkSource {
    public final TypedInput d;
    public final Converter<TypedInput, R> e;

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource, com.bytedance.frameworks.baselib.netx.chunk.INetXChunkSource
    public final void enable() {
        super.enable();
    }

    public final void subscribeChunk(final LiveNetXChunkObserver<R> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        try {
            final Converter<TypedInput, R> converter = this.e;
            subscribe(new NetXChunkObserver<C1291110jas>(observer, converter) { // from class: X.0jb8
                public final LiveNetXChunkObserver<R> LIZ;
                public final Converter<TypedInput, ?> LIZIZ;

                @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                public final void onComplete() {
                    this.LIZ.onComplete();
                }

                @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                public final void onFailed(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZ.onFailed(e);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                public final void onDowngrade(NetXChunk netXChunk) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    C1291110jas chunk = (C1291110jas) netXChunk;
                    Intrinsics.checkNotNullParameter(chunk, "chunk");
                    Object objConvert = chunk.LJI.convert(chunk.LJII);
                    if (objConvert instanceof ExtraResponse) {
                        LIZ((ExtraResponse) objConvert, chunk);
                    }
                    this.LIZ.onDowngrade(objConvert);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                public final void onNext(NetXChunk netXChunk) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    C1291110jas chunk = (C1291110jas) netXChunk;
                    Intrinsics.checkNotNullParameter(chunk, "chunk");
                    Object objConvert = chunk.LJI.convert(chunk.LJII);
                    if (objConvert instanceof ExtraResponse) {
                        LIZ((ExtraResponse) objConvert, chunk);
                    }
                    this.LIZ.onNext(objConvert);
                }

                {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    Intrinsics.checkNotNullParameter(converter, "converter");
                    this.LIZ = observer;
                    this.LIZIZ = converter;
                }

                public static void LIZ(ExtraResponse extra, C1291110jas chunk) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    String string;
                    Object objCreateFailure;
                    String string2;
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Intrinsics.checkNotNullParameter(chunk, "chunk");
                    Object obj = chunk.getExtra().get("logId");
                    String str = "";
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    Object obj2 = chunk.getExtra().get("traceId");
                    if (obj2 != null && (string2 = obj2.toString()) != null) {
                        str = string2;
                    }
                    extra.LIZIZ = str;
                    try {
                        objCreateFailure = extra.getClass().getField("logId");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.n.chu.inn30", "fil1ex", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Field field = (Field) objCreateFailure;
                    if (field != null) {
                        field.setAccessible(true);
                        field.set(extra, string);
                    }
                }

                @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                public final NetXChunk createChunk(int i, InputStream stream, String str, Map extra) {
                    Intrinsics.checkNotNullParameter(stream, "stream");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    return new C1291110jas(i, stream, str, extra, this.LIZIZ);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.n.chu.liv618", "sub1chu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveNetXChunkSource", "关播请求");
            observer.onFailed(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNetXChunkSource(TypedInput value, Converter<TypedInput, R> originalConverter) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(originalConverter, "originalConverter");
        this.d = value;
        this.e = originalConverter;
    }
}
