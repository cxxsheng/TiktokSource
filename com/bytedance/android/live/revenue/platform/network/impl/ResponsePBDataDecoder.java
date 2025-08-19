package com.bytedance.android.live.revenue.platform.network.impl;

import X.C07VH;
import X.C12XH;
import X.C1430970nES;
import X.C1438450nQW;
import X.InterfaceC1430390nDW;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ResponsePBDataDecoder implements C07VH {
    public final InterfaceC1430390nDW a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* loaded from: classes16.dex */
    public static final class EmptyBodyProtoDecoder<T> implements IProtoDecoder<T> {
        public final Class<T> type;

        public EmptyBodyProtoDecoder(Class<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        private final <T> T createCustomData(Class<T> cls) {
            if (Intrinsics.areEqual(cls, Unit.class)) {
                return (T) Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(cls, Object.class)) {
                return (T) new Object();
            }
            return cls.newInstance();
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            long jBeginMessage = reader.beginMessage();
            while (reader.nextTag() != -1) {
                C1438450nQW.LIZIZ(reader);
            }
            reader.endMessage(jBeginMessage);
            return createCustomData(this.type);
        }
    }

    public ResponsePBDataDecoder(InterfaceC1430390nDW networkService) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        this.a = networkService;
    }

    public static final Class<?> LIZJ(ParameterizedType parameterizedType) {
        Class<?> cls;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        Type type = (Type) ArraysKt___ArraysKt.singleOrNull(actualTypeArguments);
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            type = (Type) ArraysKt___ArraysKt.singleOrNull(upperBounds);
        }
        if ((type instanceof Class) && (cls = (Class) type) != null) {
            return cls;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Type [");
        sb.append(parameterizedType);
        sb.append("] must be class or WildcardType");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final <T> T LIZ(ProtoReader protoReader, Class<T> cls) {
        IProtoDecoder<T> protoDecoder;
        if (Intrinsics.areEqual(cls, Object.class)) {
            protoDecoder = new EmptyBodyProtoDecoder<>(Object.class);
        } else if (Intrinsics.areEqual(cls, Unit.class)) {
            protoDecoder = new EmptyBodyProtoDecoder<>(Unit.class);
        } else {
            protoDecoder = this.a.getProtoDecoder(cls);
        }
        return protoDecoder.decode(protoReader);
    }

    public final <T extends Extra> T LIZIZ(Extra extra, Class<T> extraType) {
        T tNewInstance;
        C1430970nES c1430970nES;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        if ((extra instanceof C1430970nES) && (bArr = (c1430970nES = (C1430970nES) extra).a) != null && bArr.length != 0) {
            ProtoReader protoReader = new ProtoReader();
            protoReader.setup(new C12XH(c1430970nES.a));
            Intrinsics.checkNotNull(protoReader);
            tNewInstance = (T) LIZ(protoReader, extraType);
        } else {
            tNewInstance = extraType.newInstance();
        }
        tNewInstance.now = extra.now;
        tNewInstance.hasMore = extra.hasMore;
        return tNewInstance;
    }
}
