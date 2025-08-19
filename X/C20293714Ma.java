package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293714Ma extends AbstractC20294014Md implements C14MZ {
    public final /* synthetic */ C20293914Mc LIZ;

    public C20293714Ma() {
        super(C2MobEventName.DISLIKE);
        this.LIZ = new C20293914Mc();
    }

    @Override // X.C14MZ
    public final void LIZ(FeedScene feedScene) {
        Intrinsics.checkNotNullParameter(feedScene, "<set-?>");
        C20293914Mc c20293914Mc = this.LIZ;
        c20293914Mc.getClass();
        c20293914Mc.LIZ = feedScene;
    }

    @Override // X.AbstractC20294114Me
    public final Map<String, String> LIZIZ(Object obj) {
        Aweme aweme;
        FeedDislikeParam feedDislikeParam;
        FeedScene feedScene = null;
        if ((obj instanceof FeedDislikeParam) && (feedDislikeParam = (FeedDislikeParam) obj) != null) {
            aweme = feedDislikeParam.LIZ;
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme == null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            FeedScene feedScene2 = this.LIZ.LIZ;
            if (feedScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_scene");
            } else {
                feedScene = feedScene2;
            }
            C1068800doJ.LJFF(eventMapBuilderNewBuilder, feedScene.LJ, CollectionsKt__CollectionsKt.emptyList());
        } else {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            FeedScene feedScene3 = this.LIZ.LIZ;
            if (feedScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_scene");
            } else {
                feedScene = feedScene3;
            }
            C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene, aweme);
        }
        return eventMapBuilderNewBuilder.builder();
    }
}
