package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293814Mb extends AbstractC20294314Mg<C1BC6> implements C14MZ {
    public final /* synthetic */ C20293914Mc LIZ;

    public C20293814Mb() {
        new AbstractC20294414Mh<C1BCY, K>(C2MobEventName.LIKE_ACTION) { // from class: X.14Mg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(event);
                Intrinsics.checkNotNullParameter(event, "event");
            }
        };
        this.LIZ = new C20293914Mc();
    }

    @Override // X.C14MZ
    public final void LIZ(FeedScene feedScene) {
        Intrinsics.checkNotNullParameter(feedScene, "<set-?>");
        C20293914Mc c20293914Mc = this.LIZ;
        c20293914Mc.getClass();
        c20293914Mc.LIZ = feedScene;
    }

    @Override // X.AbstractC20294414Mh
    public final Map LIZJ(C1B8Z c1b8z) {
        Object objValueOf;
        int size;
        C1BC6 extras = (C1BC6) c1b8z;
        Intrinsics.checkNotNullParameter(extras, "extras");
        Aweme aweme = extras.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        FeedScene feedScene = this.LIZ.LIZ;
        if (feedScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_scene");
            feedScene = null;
        }
        C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene, aweme);
        eventMapBuilderNewBuilder.appendParam("to_user_id", aweme.authorUserId);
        User author = aweme.getAuthor();
        if (author != null) {
            objValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            objValueOf = "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf.toString());
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C14MK.LJIIIIZZ(eventMapBuilderNewBuilder);
        C14MK.LJFF(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("enter_method", "hangout_outer");
        if (C21629519e6.LJJJIL(aweme) && Intrinsics.areEqual(extras.LIZLLL, "like")) {
            eventMapBuilderNewBuilder.appendParam("pic_location", 1);
            List<ImageUrlStruct> list = aweme.images;
            if (list == null) {
                size = 0;
            } else {
                size = list.size();
            }
            eventMapBuilderNewBuilder.appendParam("pic_cnt", size);
        }
        return eventMapBuilderNewBuilder.builder();
    }
}
