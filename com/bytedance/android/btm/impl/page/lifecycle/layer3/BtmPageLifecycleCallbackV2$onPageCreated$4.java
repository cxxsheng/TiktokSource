package com.bytedance.android.btm.impl.page.lifecycle.layer3;

import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes47.dex */
public final class BtmPageLifecycleCallbackV2$onPageCreated$4 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $pageClassName;
    public final /* synthetic */ PageProp $prop;
    public final /* synthetic */ String $relatedPageBtm;
    public final /* synthetic */ String $relatedPageClassName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BtmPageLifecycleCallbackV2$onPageCreated$4(PageProp pageProp, String str, String str2, String str3) {
        super(0);
        this.$prop = pageProp;
        this.$relatedPageClassName = str;
        this.$relatedPageBtm = str2;
        this.$pageClassName = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 2312, null, null, null, false, new ALambdaS934S0100000_50(this, 25), 30, null);
        return Unit.INSTANCE;
    }
}
