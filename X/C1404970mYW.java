package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.experiment.EnableNewMomentAnim;
import com.ss.android.ugc.aweme.closefriends.moment3.container.MomentActivity;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsColorRingTriggerBeat;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0mYW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404970mYW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(Activity activity) {
        if ((!(activity instanceof AnonymousClass1463) || !activity.getIntent().getBooleanExtra("is_cf", false)) && !(activity instanceof MomentActivity)) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str) {
        if (C8284035j.LIZ()) {
            if (str != null) {
                return str;
            }
            return "";
        }
        if (str == null) {
            return "";
        }
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        Map<String, String> map = BrandService.LIZIZ;
        return brandService.getString(StringsKt__StringsJVMKt.replace$default(str, brandService.getString(R.string.__res_0x7f110012, map), brandService.getString(R.string.__res_0x7f1125e5, map), false, 4, (Object) null));
    }

    public static void LIZLLL(Aweme aweme) {
        VideoMuteStruct videoMuteStatus;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getVideoMuteStatus() != null && (videoMuteStatus = aweme.getVideoMuteStatus()) != null && !videoMuteStatus.isMute()) {
            VideoMuteStruct videoMuteStatus2 = aweme.getVideoMuteStatus();
            if (videoMuteStatus2 != null) {
                videoMuteStatus2.setMute(true);
                return;
            }
            return;
        }
        VideoMuteStruct videoMuteStruct = new VideoMuteStruct();
        videoMuteStruct.setMute(true);
        aweme.setVideoMuteStatus(videoMuteStruct);
    }

    public static void LIZIZ(Context context, final MomentPageEnterParamsBuilder enterParams, Integer num) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        Bundle bundleLIZLLL;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        if (context == null && (context = ActivityStack.getValidTopActivity()) == null) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        boolean z = false;
        if (LIZJ(topActivity) && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
            final boolean z2 = !Intrinsics.areEqual(enterParams.getEnterType(), "feed");
            EventBusWrapper.post(new Object(z2, enterParams) { // from class: X.07xh
                public final boolean LIZ;
                public final MomentPageEnterParamsBuilder LIZIZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C2074207xh)) {
                        return false;
                    }
                    C2074207xh c2074207xh = (C2074207xh) obj;
                    return this.LIZ == c2074207xh.LIZ && Intrinsics.areEqual(this.LIZIZ, c2074207xh.LIZIZ);
                }

                public final int hashCode() {
                    int i = (this.LIZ ? 1231 : 1237) * 31;
                    MomentPageEnterParamsBuilder momentPageEnterParamsBuilder = this.LIZIZ;
                    return i + (momentPageEnterParamsBuilder == null ? 0 : momentPageEnterParamsBuilder.hashCode());
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EmptyViewClickEvent(isPublishMoment=");
                    sb.append(this.LIZ);
                    sb.append(", enterParams=");
                    sb.append(this.LIZIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = z2;
                    this.LIZIZ = enterParams;
                }
            });
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (LIZJ(activity) && !activity.isFinishing() && !activity.isDestroyed()) {
                activity.finish();
            }
        }
        List<InterfaceC1404990mYY> list = C2387801ISp.LIZ;
        List<InterfaceC1404990mYY> list2 = C2387801ISp.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((InterfaceC1404990mYY) obj).LIZIZ(enterParams)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1404990mYY) it2.next()).LIZ(enterParams);
        }
        C1404980mYX c1404980mYX = new C1404980mYX(context);
        enterParams.setEventType("close_friends_moment");
        c1404980mYX.withParam("page_type", 35000);
        c1404980mYX.withParam("enter_from", enterParams.getEnterFrom());
        c1404980mYX.withParam("enter_method", enterParams.getEnterMethodValue());
        c1404980mYX.withParam("relation_tag", enterParams.getRelationTag());
        c1404980mYX.withParam("shoot_way", enterParams.getShootWay());
        c1404980mYX.withParam("previous_page", enterParams.getPreviousPage());
        c1404980mYX.withParam("head_count", enterParams.getHeadCount());
        c1404980mYX.withParam("need_frame_holder", enterParams.getNeedFrameHolder());
        c1404980mYX.withParam("is_cf", true);
        c1404980mYX.withParam("route_from_moment_feed_router", true);
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
            c1404980mYX.withParam("enter_type", enterParams.getEnterType());
        }
        if (C8389039k.LIZ() && enterParams.getColorRingReadStatus() == 2 && !(!CloseFriendsColorRingTriggerBeat.LJ.LIZIZ())) {
            ((C1D5L) CloseFriendsColorRingTriggerBeat.LJFF.getValue()).trigger();
        }
        List<Aweme> awemeList = enterParams.getAwemeList();
        if (awemeList == null || awemeList.isEmpty()) {
            z = true;
        }
        if (!z) {
            enterParams.setAwemeList(null);
        }
        C0M2K.LIZJ(c1404980mYX, "key_moment_feed_param", enterParams);
        if ((!enterParams.getShowShareAnimEnter() && !enterParams.getShowShareAnimExit()) || (true ^ EnableNewMomentAnim.LIZ()) || (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(c1404980mYX.LIZ)) == null) {
            bundleLIZLLL = null;
        } else {
            bundleLIZLLL = C1I30.LIZIZ.LIZLLL(fragmentActivityTryAsFragmentActivity, enterParams.getViewToAnimAvatar(), enterParams.getViewToAnimContent(), enterParams.getShowShareAnimEnter(), enterParams.getTransitionScene());
        }
        c1404980mYX.withBundleAnimation(bundleLIZLLL);
        enterParams.setViewToAnimContent(null);
        enterParams.setViewToAnimAvatar(null);
        enterParams.setViewToAnim(null);
        c1404980mYX.withUrl("//aweme/closefriends/moments");
        if (num != null) {
            c1404980mYX.addFlags(num.intValue());
        }
        c1404980mYX.open();
    }
}
