package com.bytedance.android.ad.preload;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ad.preload.ManifestReader", f = "ManifestReader.kt", i = {0}, l = {BaseNotice.CREATOR}, m = "readCacheResInfo", n = {"adPreloadManifest"}, s = {"L$0"})
/* loaded from: classes26.dex */
public final class ManifestReader$readCacheResInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ManifestReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestReader$readCacheResInfo$1(ManifestReader manifestReader, Continuation<? super ManifestReader$readCacheResInfo$1> continuation) {
        super(continuation);
        this.this$0 = manifestReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
