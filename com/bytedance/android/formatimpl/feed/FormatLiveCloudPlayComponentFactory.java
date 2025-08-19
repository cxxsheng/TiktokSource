package com.bytedance.android.formatimpl.feed;

import X.C1E0O;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FormatLiveCloudPlayComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile FormatLiveCloudPlayComponentFactory a;

    public static FormatLiveCloudPlayComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (FormatLiveCloudPlayComponentFactory.class) {
                if (a == null) {
                    a = new FormatLiveCloudPlayComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FormatLiveCloudPlayComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        boolean z = false;
        try {
            if (!C1E0O.LIZ().LIZIZ()) {
                z = true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.f.FormatLiveCloudPlayComponentFactory", "ismeecon18", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return z;
        }
    }
}
