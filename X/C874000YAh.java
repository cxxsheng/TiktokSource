package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoAiDesc;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullSummary;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874000YAh {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(IPaidLivePresenter iPaidLivePresenter) {
        if (iPaidLivePresenter != null && iPaidLivePresenter.LJIIIZ()) {
            return "regular";
        }
        return "try";
    }

    public static String LIZ(Aweme aweme) {
        if (aweme != null && aweme.chapterList != null) {
            if (aweme.chapterGenType == 1) {
                return "aigc";
            }
            return "ugc";
        }
        return "";
    }

    public static String LIZJ(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            int i = mixInfo.mixPicType;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return "picture";
                    }
                    return "";
                }
                return "video_pic_mix";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        return "";
    }

    public static String LJFF(Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        VideoFullSummary videoFullSummary;
        String contentText;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoFullSummary = searchExtraStruct.getVideoFullSummary()) != null && (contentText = videoFullSummary.getContentText()) != null && contentText.length() != 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJII(Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        VideoAiDesc videoAiDesc;
        String desc;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoAiDesc = searchExtraStruct.getVideoAiDesc()) != null && (desc = videoAiDesc.getDesc()) != null && desc.length() != 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJI(Aweme aweme) {
        if (aweme != null) {
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null) {
                if (searchExtraStruct.getVideoNotes() == null) {
                    if (aweme == null) {
                        return "0";
                    }
                } else {
                    return ProfileManager.VERSION;
                }
            }
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 != null && searchExtraStruct2.getVideoNotesV2() != null) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    public static String LIZIZ(Aweme aweme) {
        boolean z;
        User author;
        String str;
        Room roomLIZ;
        PaidLiveData paidLiveData;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (paidLiveData = roomLIZ.paidLiveData) != null && paidLiveData.paidType == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return ProfileManager.VERSION;
        }
        String string = null;
        if (aweme != null && (author = aweme.getAuthor()) != null && author.roomData != null) {
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                str = author2.roomData;
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, "")) {
                User author3 = aweme.getAuthor();
                Intrinsics.checkNotNull(author3);
                String str2 = author3.roomData;
                Intrinsics.checkNotNull(str2);
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("paid_live_data");
                    if (jSONObjectOptJSONObject != null) {
                        string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "paid_type");
                    }
                    if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                        return ProfileManager.VERSION;
                    }
                    return "0";
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.h.sea367", "gispai1livmva", "java/lang/Throwable", ProfileManager.VERSION);
                    return "0";
                }
            }
            return "0";
        }
        return "0";
    }

    @JvmStatic
    public static final String LJ(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        List<VideoTag> videoTags;
        VideoTag videoTag;
        String title;
        VideoTag videoTag2;
        String title2;
        if (!C1975207hj.LIZ(aweme) && aweme != null) {
            Video video = aweme.getVideo();
            if (video == null || (videoTag2 = video.getVideoTag()) == null || (title2 = videoTag2.getTitle()) == null) {
                Video video2 = aweme.getVideo();
                if (video2 == null || (videoTags = video2.getVideoTags()) == null || (videoTag = (VideoTag) CollectionsKt___CollectionsKt.firstOrNull((List) videoTags)) == null || (title = videoTag.getTitle()) == null) {
                    if (aweme != null && aweme.cooperationInfo != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && !list.isEmpty()) {
                        return "共创";
                    }
                } else {
                    return title;
                }
            } else {
                return title2;
            }
        }
        return "";
    }
}
