package X;

import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TDI, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TDI {
    public final PublishData LIZ;
    public final PageApi LIZIZ;
    public final C747000TBv LIZJ;
    public final AbstractC747520TDv LIZLLL;
    public final FeaturePublishSettings LJ;

    public /* synthetic */ C0TDI(PublishData publishData, PageApi pageApi, C747000TBv c747000TBv, AbstractC747520TDv abstractC747520TDv) {
        this(publishData, pageApi, c747000TBv, abstractC747520TDv, null);
    }

    public C0TDI(PublishData publishData, PageApi pageApi, C747000TBv settingsApi, AbstractC747520TDv defaultPositionCalculator, FeaturePublishSettings featurePublishSettings) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(pageApi, "pageApi");
        Intrinsics.checkNotNullParameter(settingsApi, "settingsApi");
        Intrinsics.checkNotNullParameter(defaultPositionCalculator, "defaultPositionCalculator");
        this.LIZ = publishData;
        this.LIZIZ = pageApi;
        this.LIZJ = settingsApi;
        this.LIZLLL = defaultPositionCalculator;
        this.LJ = featurePublishSettings;
    }
}
