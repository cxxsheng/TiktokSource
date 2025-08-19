package X;

import X.C0ME3;
import X.C1068860doP;
import X.C1229190hz0;
import X.C1229290hzA;
import X.C1230520i19;
import X.C1231650i2y;
import X.InterfaceC2205021BBp;
import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.related_recommend.RelatedRecExitEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231380i2X {
    public static final C1231380i2X LIZ = new C1231380i2X();

    public static InterfaceC1231300i2P LIZ(final C1068860doP pageData, final C1071660dsv rootPageVM) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(rootPageVM, "rootPageVM");
        return C1231290i2O.LIZ(C2Scene.FEED_RECOMMEND_PAGE, new Function3<C2FeedArguments.Builder, C0ME3, InterfaceC2205021BBp, Unit>() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.related_recommend.PhotoPageRelatedRecommendUtil$buildC2Param$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C2FeedArguments.Builder builder, C0ME3 c0me3, InterfaceC2205021BBp interfaceC2205021BBp) {
                String eventType;
                C2FeedArguments.Builder builder2 = builder;
                C0ME3 archContext = c0me3;
                InterfaceC2205021BBp pageContext = interfaceC2205021BBp;
                Intrinsics.checkNotNullParameter(builder2, "<this>");
                Intrinsics.checkNotNullParameter(archContext, "archContext");
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                C1068860doP c1068860doP = pageData;
                Aweme aweme = c1068860doP.LIZIZ;
                String eventType2 = c1068860doP.LIZ.getEventType();
                if (Intrinsics.areEqual(eventType2, "homepage_follow")) {
                    eventType = "follow_feed";
                } else if (Intrinsics.areEqual(eventType2, "homepage_hot")) {
                    eventType = MiPushMessage.KEY_TITLE;
                } else {
                    eventType = pageData.LIZ.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                }
                C1230520i19 c1230520i19 = new C1230520i19(aweme, eventType, false, null);
                C1068860doP c1068860doP2 = pageData;
                c1230520i19.qU(null);
                C1229190hz0 c1229190hz0 = C1229290hzA.LIZ;
                c1229190hz0.getClass();
                c1229190hz0.LIZJ(SystemClock.uptimeMillis(), "sc_click_to_api");
                c1229190hz0.LIZLLL = true;
                c1229190hz0.LIZIZ("sc_api_to_data");
                c1229190hz0.LIZ("sc_data_from", 0);
                c1229190hz0.LIZ("rec_from_group_aweme_type", Integer.valueOf(c1068860doP2.LIZIZ.getAwemeType()));
                builder2.LJ = c1230520i19;
                builder2.LIZ = new ALambdaS518S0200000_46(pageData, rootPageVM, 13);
                builder2.LIZJ = new C1231650i2y(pageData, rootPageVM) { // from class: X.0i2b
                    public final C1068860doP g;

                    @Override // X.C1231650i2y
                    public final Map<String, String> LIZIZ(C1BBY pageMobInfo) {
                        String uid;
                        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        C2Scene c2Scene = C2Scene.FEED_RECOMMEND_PAGE;
                        eventMapBuilderNewBuilder.appendParam("scene_name", c2Scene.getValue());
                        eventMapBuilderNewBuilder.appendParam("enter_from", this.g.LIZ.getEventType());
                        eventMapBuilderNewBuilder.appendParam("enter_method", C1231410i2a.LIZ(this.g.LIZ.getEnterMethod()));
                        eventMapBuilderNewBuilder.appendParam("group_id", this.g.LIZIZ.getAid());
                        User author = this.g.LIZIZ.getAuthor();
                        if (author != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        eventMapBuilderNewBuilder.appendParam("aweme_type", this.g.LIZIZ.getAwemeType());
                        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId(c2Scene.getValue()));
                        return eventMapBuilderNewBuilder.builder();
                    }

                    @Override // X.C1231650i2y
                    public final Map<String, String> LIZ(C1BBI cardMobInfo) {
                        Integer numValueOf;
                        String aid;
                        String uid;
                        Integer numValueOf2;
                        User author;
                        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", C2Scene.FEED_RECOMMEND_PAGE.getValue());
                        eventMapBuilderNewBuilder.appendParam("previous_page", this.g.LIZ.getEventType());
                        Aweme aweme2 = cardMobInfo.LIZ;
                        String requestId = null;
                        if (aweme2 != null) {
                            numValueOf = Integer.valueOf(aweme2.getAwemeType());
                        } else {
                            numValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("from_group_aweme_type", numValueOf);
                        eventMapBuilderNewBuilder.appendParam("from_group_id", this.g.LIZIZ.getAid());
                        Aweme aweme3 = cardMobInfo.LIZ;
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        } else {
                            aid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        Aweme aweme4 = cardMobInfo.LIZ;
                        if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        Aweme aweme5 = cardMobInfo.LIZ;
                        if (aweme5 != null) {
                            numValueOf2 = Integer.valueOf(aweme5.getAwemeType());
                        } else {
                            numValueOf2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf2);
                        C882420Ycn c882420Ycn = C1972707hK.LIZ;
                        Aweme aweme6 = cardMobInfo.LIZ;
                        if (aweme6 != null) {
                            requestId = aweme6.getRequestId();
                        }
                        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
                        return eventMapBuilderNewBuilder.builder();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C2MobEventName.EXIT_DUAL_SCENE, new RelatedRecExitEvent(rootPageVM))), 0, 30);
                        Intrinsics.checkNotNullParameter(pageData, "pageData");
                        Intrinsics.checkNotNullParameter(rootPageVM, "rootPageVM");
                        this.g = pageData;
                    }
                };
                builder2.LIZIZ = new ALambdaS930S0100000_46(pageData, 46);
                return Unit.INSTANCE;
            }
        });
    }
}
