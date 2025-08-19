package X;

import X.C19UR;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.experiment.EachChapterShareEnable;
import com.ss.android.ugc.aweme.feed.chapter.experiment.EachChapterShareLandscapeEnable;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21590819Ux<T extends C19UR> extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public C21590619Uv a;
    public T b;
    public C1671950tV8 c;

    public void m2(T chapterItemBean, C21590619Uv c21590619Uv, int i) {
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
    }

    public final boolean j2() {
        C21590619Uv c21590619Uv = this.a;
        if (c21590619Uv == null || !c21590619Uv.LIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC21590819Ux(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final boolean l2(C21590619Uv c21590619Uv) {
        boolean zBooleanValue;
        String str;
        if (j2()) {
            zBooleanValue = ((Boolean) EachChapterShareLandscapeEnable.LIZ.getValue()).booleanValue();
        } else {
            zBooleanValue = EachChapterShareEnable.LIZIZ;
        }
        if (zBooleanValue) {
            if (c21590619Uv != null) {
                str = c21590619Uv.LJII;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "0")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Triple i2(int i, Aweme aweme, boolean z) {
        int i2;
        int i3 = 0;
        if (z) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        if (ChapterListFilterExperiment.LIZ() && aweme != null && aweme.removedIntroduction) {
            i3 = 1;
        }
        return new Triple(Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i + i2 + i3));
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [X.0tV8] */
    public final void k2(C19UQ chapterItemBean, int i, final C21590619Uv c21590619Uv, boolean z) {
        Serializable serializableExtra;
        FeedParam feedParam;
        boolean z2;
        String str;
        String nickname;
        String str2;
        UrlModel originCover;
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        Aweme aweme = chapterItemBean.LIZ;
        if (aweme == null) {
            return;
        }
        final Activity activityLIZ = C1220130hkO.LIZ(this.itemView.getContext());
        if (activityLIZ == null && (activityLIZ = ActivityStack.getTopActivity()) == null) {
            return;
        }
        Intent intent = activityLIZ.getIntent();
        String str3 = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("key_detail_feed_param");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof FeedParam) {
            feedParam = (FeedParam) serializableExtra;
        } else {
            feedParam = null;
        }
        if (feedParam != null && Intrinsics.areEqual(feedParam.getFrom(), "from_profile_self") && feedParam.getVideoType() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Triple tripleI2 = i2(i, aweme, z);
        ((Number) tripleI2.getFirst()).intValue();
        ((Number) tripleI2.getSecond()).intValue();
        int iIntValue = ((Number) tripleI2.getThird()).intValue();
        Bundle bundle = new Bundle();
        bundle.putInt("share_aweme_dialog_style", 0);
        String str4 = "";
        if (c21590619Uv == null || (str = c21590619Uv.LIZIZ) == null) {
            str = "";
        }
        bundle.putString("event_type", str);
        if (((Number) EachChapterShareEnable.LIZ.getValue()).intValue() == 2 && AccountProxyService.userService().isLogin() && IMProxy.get().getContactService().LJIILJJIL("SharePanelModelSimple-buildSharePanel") > 0) {
            bundle.putBoolean("im_share_chapter_show_subtitle", true);
        }
        bundle.putString("aid", String.valueOf(aweme.getAid()));
        bundle.putBoolean("in_my_publish", z2);
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        bundle.putString("author_name", String.valueOf(nickname));
        if (AccountProxyService.userService().isMe(aweme.getAuthorUid())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        bundle.putString("is_chapter_author", str2);
        Video video = aweme.getVideo();
        if (video == null || (originCover = video.getCover()) == null) {
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                originCover = video2.getOriginCover();
            } else {
                originCover = null;
            }
        }
        bundle.putSerializable("aweme_cover_list", originCover);
        bundle.putString("im_share_chapter_title", chapterItemBean.LJ);
        C19UD.LIZ.getClass();
        if (!C19UD.LJII(aweme) && !C19UD.LJI(aweme)) {
            bundle.putString("im_share_chapter_detail", chapterItemBean.LJIIIIZZ);
        }
        bundle.putString("im_share_chapter_cover_url", chapterItemBean.LJII);
        bundle.putInt("media_type", aweme.mediaType);
        bundle.putInt("item_mask_status", aweme.itemMaskStatus);
        bundle.putInt("im_share_chapter_start_time", chapterItemBean.LJFF);
        bundle.putInt("im_share_chapter_timestamp", (int) (System.currentTimeMillis() / 1000));
        bundle.putInt("chapter_share_index", iIntValue);
        bundle.putInt("is_recommend_chapter", C19UD.LJI(aweme) ? 1 : 0);
        if (this.c == null) {
            this.c = new InterfaceC2238708j8() { // from class: X.0tV8
                @Override // X.InterfaceC2238708j8
                public final void onInternalEvent(C21629419e5 c21629419e5) {
                    DialogFragment dialogFragment;
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
                    C21590619Uv c21590619Uv2 = c21590619Uv;
                    if (c21590619Uv2 != null && (interfaceC2238708j8 = c21590619Uv2.LJIIIZ) != null) {
                        interfaceC2238708j8.onInternalEvent(c21629419e5);
                    }
                    Object obj = null;
                    if (c21629419e5 != null) {
                        obj = c21629419e5.LIZIZ;
                    }
                    if ((obj instanceof DeleteItemParam) && obj != null) {
                        Activity activity = activityLIZ;
                        if (activity instanceof FragmentActivity) {
                            Fragment fragmentFindFragmentByTag = ((FragmentActivity) activity).getSupportFragmentManager().findFragmentByTag("ChapterListDialogFragment");
                            if ((fragmentFindFragmentByTag instanceof ChapterListDialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null && dialogFragment.isAdded()) {
                                dialogFragment.dismiss();
                            }
                        }
                    }
                }
            };
        }
        ShareService shareService = ShareProxyService.shareService();
        C1671950tV8 c1671950tV8 = this.c;
        Intrinsics.checkNotNull(c1671950tV8);
        shareService.shareAweme(activityLIZ, null, aweme, false, c1671950tV8, bundle);
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        int i2 = iIntValue + 1;
        if (c21590619Uv != null) {
            str3 = c21590619Uv.LIZIZ;
        }
        c21588019Tv.getClass();
        ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
        if (str3 == null) {
            str3 = "";
        }
        clickMoreButtonEvent.LIZJ = str3;
        clickMoreButtonEvent.LJJJJIZL(aweme);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        clickMoreButtonEvent.LJJJJZ = authorUid;
        String aid = aweme.getAid();
        if (aid != null) {
            str4 = aid;
        }
        clickMoreButtonEvent.LJJIIJZLJL = str4;
        clickMoreButtonEvent.LJLIL = i2;
        clickMoreButtonEvent.post();
    }

    public void h2(T chapterItemBean, C21590619Uv c21590619Uv, int i, C05GK c05gk, boolean z) {
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        this.b = chapterItemBean;
        this.a = c21590619Uv;
    }
}
