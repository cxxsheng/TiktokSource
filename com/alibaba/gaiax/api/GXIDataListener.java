package com.alibaba.gaiax.api;

import com.alibaba.gaiax.model.GXTextData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public interface GXIDataListener {

    public static final class DefaultImpls {
        public static CharSequence onTextProcess(GXIDataListener gXIDataListener, GXTextData gxTextData) {
            Intrinsics.checkNotNullParameter(gxTextData, "gxTextData");
            return null;
        }
    }

    CharSequence onTextProcess(GXTextData gXTextData);
}
