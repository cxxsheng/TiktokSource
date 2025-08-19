package X;

import X.C01OX;
import X.C19340010eh;
import X.C19460310y6;
import X.C2050407tr;
import X.C2245708kG;
import X.C556160Lkp;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.repository.FollowingListTopApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194766111t {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        FollowingGroupApi.LIZ.getClass();
        Intrinsics.checkNotNullExpressionValue(C0G0B.LIZ(C1489270okU.LIZ().createFollowingGroup(name)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS145S1100000_20(name, context, 5), 69), new AConsumerS125S0100000_38((Function1) new ALambdaS906S0100000_22(context, 569), 69)), "subscribe(...)");
    }

    public static Disposable LIZIZ(final String uid, String secUserId, final int i, final Context context, final String enterFrom, C2050407tr c2050407tr, int i2, Function0 function0, int i3) {
        final C2050407tr c2050407tr2 = c2050407tr;
        final int i4 = i2;
        final AFLambdaS336S0000000_38 onSuccess = function0;
        final AFLambdaS336S0000000_38 onFailed = null;
        if ((i3 & 32) != 0) {
            c2050407tr2 = null;
        }
        if ((i3 & 64) != 0) {
            i4 = -1;
        }
        if ((i3 & 128) != 0) {
            onSuccess = AFLambdaS336S0000000_38.get$arr$(312);
        }
        if ((i3 & 256) != 0) {
            onFailed = AFLambdaS336S0000000_38.get$arr$(313);
        }
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        final String str = "";
        FollowingListTopApi.LIZ.getClass();
        if (C194770111x.LIZIZ == null) {
            C194770111x.LIZIZ = (FollowingListTopApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowingListTopApi.class);
        }
        FollowingListTopApi followingListTopApi = C194770111x.LIZIZ;
        Intrinsics.checkNotNull(followingListTopApi);
        Observable observableLIZ = C0G0B.LIZ(followingListTopApi.updateFollowingUserTopStatus(uid, i, secUserId, "", ""));
        final User user = null;
        Disposable disposableSubscribe = observableLIZ.subscribe(new AConsumerS125S0100000_38((Function1) new Function1<C01OX, Unit>() { // from class: com.ss.android.ugc.aweme.following.FollowingUserStatusManager$updateFollowingUserTopStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [X.07tF] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C01OX c01ox) {
                boolean z;
                String str2;
                C01OX c01ox2 = c01ox;
                int iLIZ = c01ox2.LIZ();
                int i5 = 0;
                if (iLIZ != 0) {
                    if (iLIZ != 3002138) {
                        DmtToast.makeNeutralToast(context, c01ox2.LIZIZ()).show();
                        onFailed.invoke();
                    } else {
                        Map<Integer, String> map = C19460310y6.LIZ;
                        String str3 = enterFrom;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("top_following_limit_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logTopLimitToastShow", "(Ljava/lang/String;)V", "0");
                        DmtToast.makeNeutralToast(context, c01ox2.LIZIZ()).show();
                        onFailed.invoke();
                    }
                } else {
                    int i6 = i;
                    if (i6 != 2) {
                        String str4 = uid;
                        if (i6 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C19340010eh c19340010eh = new C19340010eh(i4, str4, enterFrom, z);
                        C2050407tr c2050407tr3 = c2050407tr2;
                        if (c2050407tr3 != null) {
                            Intrinsics.checkNotNullParameter(c2050407tr3.LIZJ, "<set-?>");
                        }
                        C556160Lkp.LIZ.LJIJJ(c19340010eh);
                    } else {
                        C556160Lkp.LIZ.LJJJJ(new Object(str) { // from class: X.07tF
                            public final String LIZ;

                            public final int hashCode() {
                                return Objects.hash(this.LIZ);
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("TopFollowingOrderModel:%s", this.LIZ);
                            }

                            {
                                Intrinsics.checkNotNullParameter(uidListStr, "uidListStr");
                                this.LIZ = uidListStr;
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C2046607tF)) {
                                    return false;
                                }
                                return CheckNpe.checkEqual(new Object[]{((C2046607tF) obj).LIZ}, new Object[]{this.LIZ});
                            }
                        });
                    }
                    onSuccess.invoke();
                }
                if (user != null && Intrinsics.areEqual(enterFrom, "top_following_edit_page")) {
                    Map<Integer, String> map2 = C19460310y6.LIZ;
                    String str5 = enterFrom;
                    User user2 = user;
                    int i7 = i;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            str2 = "";
                        } else {
                            str2 = "top";
                        }
                    } else {
                        str2 = "untop";
                    }
                    int iLIZ2 = c01ox2.LIZ();
                    if (iLIZ2 != 0) {
                        if (iLIZ2 != 3002138) {
                            i5 = -1;
                        }
                    } else {
                        i5 = 1;
                    }
                    Intrinsics.checkNotNullParameter(user2, "user");
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", str5);
                    eventMapBuilderNewBuilder2.appendParam("to_user_id", user2.getUid());
                    eventMapBuilderNewBuilder2.appendParam("relation_tag", C2245708kG.LIZ(Integer.valueOf(user2.getFollowStatus())));
                    eventMapBuilderNewBuilder2.appendParam("button_type", str2);
                    eventMapBuilderNewBuilder2.appendParam("status", i5);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("top_following", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobTopClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;I)V", "0");
                }
                return Unit.INSTANCE;
            }
        }, 69), new AConsumerS125S0100000_38((Function1) new ALambdaS477S0200000_4(context, (Context) onFailed, (Function0<Unit>) 33), 69));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
