package com.bytedance.android.gamecp_business_impl.service.commentlynx;

import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* loaded from: classes18.dex */
public abstract class BaseFeedGamePromoteModule extends FeedPriorityModule {
    public boolean a;

    public BaseFeedGamePromoteModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (this.a) {
            return 0;
        }
        return 8;
    }
}
