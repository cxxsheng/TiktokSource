package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.ColdCacheCoverCutSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1B4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203111B4g extends ElementPacker {
    public final int LIZIZ = PageLayoutSetting.LIZLLL().LJ();
    public final boolean LIZJ = IPadUIService.LIZ.getInstance().LJ().LJ();

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
    public final KClass<? extends ElementPacker> LIZLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
    public final boolean LIZJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
    public final int LJ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
    public final boolean LIZIZ(Aweme item) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        if (ColdCacheCoverCutSettings.LIZ(item) || ((chanFeedVideoStruct = item.chanFeedVideo) != null && (urlModel = chanFeedVideoStruct.smallCardUrl) != null && C1688520tvr.LIZIZ(urlModel))) {
            return true;
        }
        if (LiveCardUtilsForJingXuan.LIZJ(item) && !LiveCardUtilsForJingXuan.LIZIZ(item) && !LiveCardUtilsForJingXuan.LIZLLL(item)) {
            return true;
        }
        return false;
    }
}
