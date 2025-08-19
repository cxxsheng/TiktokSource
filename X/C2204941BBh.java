package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204941BBh extends DummyImageDisplayListener {
    public final /* synthetic */ C2RecBaseCard LIZIZ;
    public final /* synthetic */ C2ItemViewHolder LIZJ;

    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        C2RecBaseCard c2RecBaseCard = this.LIZIZ;
        if (this.LIZJ == null) {
            c2RecBaseCard.getClass();
        } else {
            c2RecBaseCard.i.getClass();
        }
    }

    public C2204941BBh(C2RecBaseCard c2RecBaseCard, C2ItemViewHolder c2ItemViewHolder, boolean z) {
        this.LIZIZ = c2RecBaseCard;
        this.LIZJ = c2ItemViewHolder;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        C2RecommendHolder c2RecommendHolder;
        View view2;
        C2ItemViewHolder c2ItemViewHolder = this.LIZJ;
        if (c2ItemViewHolder != null && (view2 = c2ItemViewHolder.getView(R.id.cx__res_0x7f0a175f)) != null) {
            view2.setVisibility(0);
        }
        C2ItemViewHolder c2ItemViewHolder2 = this.LIZJ;
        if ((c2ItemViewHolder2 instanceof C2RecommendHolder) && (c2RecommendHolder = (C2RecommendHolder) c2ItemViewHolder2) != null) {
            c2RecommendHolder.r = 2;
            C1BCK.LJIIJ(c2RecommendHolder);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        View view2;
        C2RecommendHolder c2RecommendHolder;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C2ItemViewHolder c2ItemViewHolder = this.LIZJ;
        Boolean boolValueOf3 = null;
        if ((c2ItemViewHolder instanceof C2RecommendHolder) && (c2RecommendHolder = (C2RecommendHolder) c2ItemViewHolder) != null) {
            c2RecommendHolder.r = 0;
            Long lValueOf = Long.valueOf(c2RecommendHolder.g);
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
            if (lValueOf == null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                C1BCK.LIZ(eventMapBuilderNewBuilder, c2RecommendHolder);
                Aweme aweme = c2RecommendHolder.getAweme();
                if (aweme != null) {
                    boolValueOf2 = Boolean.valueOf(C1BCM.LJIJ(aweme));
                } else {
                    boolValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_from_cache", boolValueOf2);
                Aweme aweme2 = c2RecommendHolder.getAweme();
                if (aweme2 != null) {
                    boolValueOf3 = Boolean.valueOf(C1BCM.LJIILL(aweme2));
                }
                eventMapBuilderNewBuilder.appendParam("is_from_single_feed", boolValueOf3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("double_column_card_shown_before_attach", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCoverLoadSuccess", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;)V", ProfileManager.VERSION);
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
                C1BCK.LIZ(eventMapBuilderNewBuilder2, c2RecommendHolder);
                eventMapBuilderNewBuilder2.appendParam("expose_to_show", System.currentTimeMillis() - lValueOf.longValue());
                Aweme aweme3 = c2RecommendHolder.getAweme();
                if (aweme3 != null) {
                    boolValueOf = Boolean.valueOf(C1BCM.LJIJ(aweme3));
                } else {
                    boolValueOf = null;
                }
                eventMapBuilderNewBuilder2.appendParam("is_from_cache", boolValueOf);
                Aweme aweme4 = c2RecommendHolder.getAweme();
                if (aweme4 != null) {
                    boolValueOf3 = Boolean.valueOf(C1BCM.LJIILL(aweme4));
                }
                eventMapBuilderNewBuilder2.appendParam("is_from_single_feed", boolValueOf3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("double_column_card_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCoverLoadSuccess", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;)V", ProfileManager.VERSION);
            }
            C1BCK.LJIIJ(c2RecommendHolder);
        }
        C2RecBaseCard c2RecBaseCard = this.LIZIZ;
        C2ItemViewHolder c2ItemViewHolder2 = this.LIZJ;
        if (c2ItemViewHolder2 == null) {
            c2RecBaseCard.getClass();
        } else {
            c2RecBaseCard.i.getClass();
            Set<C1BC4> set = c2RecBaseCard.p;
            ArrayList arrayList = new ArrayList();
            for (C1BC4 c1bc4 : set) {
                if (c1bc4.LIZ(c2RecBaseCard)) {
                    arrayList.add(c1bc4);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C1BC4) it.next()).LIZJ(c2RecBaseCard, c2ItemViewHolder2);
            }
        }
        C2ItemViewHolder c2ItemViewHolder3 = this.LIZJ;
        if (c2ItemViewHolder3 != null && (view2 = c2ItemViewHolder3.getView(R.id.cx__res_0x7f0a175f)) != null && view2.getVisibility() == 0) {
            view2.setVisibility(8);
        }
    }
}
