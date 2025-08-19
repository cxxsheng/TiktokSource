package com.bytedance.android.gamecp.common.network.biz.impl;

import X.C21248617yr;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FlexModelDecoderImpl<T> implements IProtoDecoder<T> {
    public final Class<T> type;

    public FlexModelDecoderImpl(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public T decode(ProtoReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return (T) C21248617yr.LIZIZ(reader, this.type);
    }
}
