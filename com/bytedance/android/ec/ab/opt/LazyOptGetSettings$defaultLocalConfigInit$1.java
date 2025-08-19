package com.bytedance.android.ec.ab.opt;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.ab.opt.LazyOptGetSettings", f = "LazyOptSettings.kt", i = {}, l = {48}, m = "defaultLocalConfigInit", n = {}, s = {})
/* loaded from: classes17.dex */
public final class LazyOptGetSettings$defaultLocalConfigInit$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LazyOptGetSettings<Config> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyOptGetSettings$defaultLocalConfigInit$1(LazyOptGetSettings<Config> lazyOptGetSettings, Continuation<? super LazyOptGetSettings$defaultLocalConfigInit$1> continuation) {
        super(continuation);
        this.this$0 = lazyOptGetSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
