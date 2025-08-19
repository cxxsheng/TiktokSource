package X;

import X.C085S;
import X.C1052170dNU;
import X.C1053630dPq;
import X.C1093670eSQ;
import Y.AConsumerS106S0100000_19;
import Y.AOSubscribeS81S1100000_8;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.FriendRoomCommentMobParams;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS54S1300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053630dPq {
    public static final /* synthetic */ int LJFF = 0;
    public C1093670eSQ LIZ;
    public C085S LIZIZ;
    public Disposable LIZJ;
    public final Map<String, Aweme> LIZLLL = new LinkedHashMap();
    public FragmentActivity LJ;

    public static void LIZIZ(Fragment fragment) {
        if (fragment == null || fragment.getContext() == null) {
            return;
        }
        DmtToast.makeNeutralToast(fragment.getContext(), R.string.__res_0x7f110945, 1).show();
    }

    public final void LIZ(final Fragment fragment, final String str, final String str2, final FriendRoomCommentMobParams mobParams, final C1054130dQe listener) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        this.LJ = fragment.getActivity();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", mobParams.getFunctionType());
        eventMapBuilderNewBuilder.appendParam("anchor_id", mobParams.getAnchorId());
        eventMapBuilderNewBuilder.appendParam("room_id", mobParams.getRoomId());
        eventMapBuilderNewBuilder.appendParam("privacy_status", mobParams.getPrivacyStatus());
        eventMapBuilderNewBuilder.appendParam("group_id", mobParams.getGroupId());
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", mobParams.getEnterFromMerge());
        eventMapBuilderNewBuilder.appendParam("enter_method", mobParams.getEnterMethod());
        eventMapBuilderNewBuilder.appendParam("action_type", mobParams.getActionType());
        eventMapBuilderNewBuilder.appendParam("co_play_user_type", mobParams.getCoPlayUserType());
        eventMapBuilderNewBuilder.appendParam("belong_user_type", mobParams.getBelongUserType());
        eventMapBuilderNewBuilder.appendParam("video_enter_from", mobParams.getVideoEnterFrom());
        eventMapBuilderNewBuilder.appendParam("tab_name", mobParams.getTabName());
        eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", mobParams.getBelongUserType());
        eventMapBuilderNewBuilder.appendParam("enter_from", mobParams.getVideoEnterFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_guest_comment_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "sendCoPlayGuestCommentButtonClickEvent", "(Lcom/ss/android/ugc/aweme/comment/param/FriendRoomCommentMobParams;)V", ProfileManager.VERSION);
        if (str != null && str.length() != 0) {
            this.LIZJ = Observable.create(new AOSubscribeS81S1100000_8(this, str, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<Aweme, Unit>() { // from class: com.ss.android.ugc.aweme.comment.manager.Live520RoomCommentManager$requestAwemeModel$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Aweme aweme) {
                    String str3;
                    Aweme aweme2 = aweme;
                    if (aweme2 != null) {
                        C1053630dPq c1053630dPq = this.this$0;
                        Fragment fragment2 = fragment;
                        String str4 = str2;
                        FriendRoomCommentMobParams friendRoomCommentMobParams = mobParams;
                        if (c1053630dPq.LIZ == null) {
                            if (c1053630dPq.LIZIZ != null) {
                                c1053630dPq.LIZIZ = C085S.a;
                            }
                            if (str4 == null) {
                                str3 = "";
                            } else {
                                str3 = str4;
                            }
                            C1093670eSQ c1093670eSQ = new C1093670eSQ(str3, 0, c1053630dPq.LIZIZ);
                            c1053630dPq.LIZ = c1093670eSQ;
                            Intrinsics.checkNotNull(c1093670eSQ);
                            c1093670eSQ.LIZIZ(fragment2.getActivity(), fragment2);
                            C1093670eSQ c1093670eSQ2 = c1053630dPq.LIZ;
                            Intrinsics.checkNotNull(c1093670eSQ2);
                            c1093670eSQ2.LJFF();
                        }
                        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme2.getAid(), str4, 0, CommentListScene.PLAY_REMOTE);
                        videoCommentPageParam.setFriendRoomCommentMobParams(friendRoomCommentMobParams);
                        CommentListPanelConfig.Companion.getClass();
                        C1052170dNU c1052170dNU = new C1052170dNU();
                        c1052170dNU.LIZ = "scene_friend_room";
                        c1052170dNU.LJ = true;
                        c1052170dNU.LJI = true;
                        c1052170dNU.LIZIZ = true;
                        c1052170dNU.LIZLLL = true;
                        c1052170dNU.LJII = true;
                        videoCommentPageParam.setCommentListPanelConfig(c1052170dNU.LIZ());
                        videoCommentPageParam.setEnterFullScreen(true);
                        FeedCommentDialogParam.LJII(fragment2, videoCommentPageParam, aweme2);
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LJJJJ(fragment2.getActivity(), aweme2, videoCommentPageParam);
                    } else {
                        listener.LIZ(new IllegalArgumentException("aweme model in response is null!"));
                        C1053630dPq c1053630dPq2 = this.this$0;
                        Fragment fragment3 = fragment;
                        c1053630dPq2.getClass();
                        C1053630dPq.LIZIZ(fragment3);
                    }
                    return Unit.INSTANCE;
                }
            }, 118), new AConsumerS106S0100000_19((Function1) new ALambdaS54S1300000_24(listener, str, this, fragment, 0), 118));
        } else {
            LIZIZ(fragment);
        }
    }
}
