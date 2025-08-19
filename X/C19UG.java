package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterData;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import com.ss.ugc.aweme.RecommendChapterInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19UG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UG implements SheetAction {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f0859bb;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "add_chapter";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f117ff4;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0859bb;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return !C19UF.LJI(this.a);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C19UG(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        CreatorDiagnoseSturct creatorDiagnoseSturct;
        RecommendChapterInfo recommendChapterInfo;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!C21629519e6.LJJLIIJ(this.a)) {
            DmtToast.makeNegativeToast(context, "章节修改仅允许视频类型").show();
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
        eventMapBuilderNewBuilder.appendParam("available_function", C19UF.LIZJ(this.a));
        eventMapBuilderNewBuilder.appendParam("chapter_status", C19UF.LIZLLL(this.a));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.AddChapterAction", "com.ss.android.ugc.aweme.share.improve.action.AddChapterAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        if (C19UF.LJI(this.a)) {
            Aweme aweme = this.a;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if ((System.currentTimeMillis() - (aweme.getCreateTime() * 1000)) / 86400000 > 30) {
                str = "视频已发布超过30天";
            } else if (aweme.chapterReviewStatus == 1) {
                str = "章节内容正在审核";
            } else if (C19UF.LJ(aweme)) {
                str = "智能章节正在生成";
            } else {
                ChapterData chapterData = aweme.chapterData;
                if (chapterData != null && chapterData.adChapterIndexList != null) {
                    str = "暂不支持编辑章节";
                } else {
                    str = "当前暂不支持设置章节";
                }
            }
            DmtToast.makeNegativeToast(context, str).show();
            return;
        }
        Aweme aweme2 = this.a;
        Intrinsics.checkNotNullParameter(aweme2, "aweme");
        CreatorDiagnoseSturct creatorDiagnoseSturct2 = aweme2.creatorDiagnose;
        if ((creatorDiagnoseSturct2 != null && creatorDiagnoseSturct2.getDiagnoseType() == 9) || ((creatorDiagnoseSturct = aweme2.creatorDiagnose) != null && creatorDiagnoseSturct.getDiagnoseType() == 10)) {
            EventBusWrapper.post(new C318780CUv(this.a.getAid()));
            return;
        }
        Aweme aweme3 = this.a;
        Intrinsics.checkNotNullParameter(aweme3, "aweme");
        RecommendChapterInfo recommendChapterInfo2 = aweme3.recommendChapterInfo;
        if (recommendChapterInfo2 != null && recommendChapterInfo2.chapterRecommendSource == 3) {
            EventBusWrapper.post(new C410410FwK(this.a.getAid(), false));
            return;
        }
        List<ChapterInfo> moreChapterList = this.a.getMoreChapterList();
        if (moreChapterList == null) {
            moreChapterList = new ArrayList<>();
        }
        Aweme aweme4 = this.a;
        String str2 = aweme4.chapterAbstract;
        String str3 = "";
        if (str2 == null && ((recommendChapterInfo = aweme4.recommendChapterInfo) == null || (str2 = recommendChapterInfo.chapterAbstract) == null)) {
            str2 = "";
        }
        Integer numValueOf = Integer.valueOf(ObjectExtKt.toInt(C778150UXq.LIZ(aweme4.getAid())));
        RecommendChapterInfo recommendChapterInfo3 = this.a.recommendChapterInfo;
        if (recommendChapterInfo3 != null) {
            if (recommendChapterInfo3.chapterRecommendSource == 1 && recommendChapterInfo3.generationStatus == 1) {
                str3 = ProfileManager.VERSION;
            } else if (recommendChapterInfo3.chapterRecommendSource == 2 && recommendChapterInfo3.generationStatus == 1) {
                str3 = "2";
            }
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().startEditAwemeChapterPage(C1280360jJX.LIZIZ(context), new ChapterLaunchConfig(moreChapterList, "chapter", "share", str2, false, numValueOf, str3), this.a, new IAVPublishService.ReeditChapterCallback() { // from class: X.0FwJ
            @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.ReeditChapterCallback
            public final void onReedit(List<ChapterInfo> list, String str4, Integer num, List<ChapterBarColorInfo> list2, int i) {
                List<ChapterBarColorInfo> mutableList;
                if (i == -1 && list != null && !list.isEmpty()) {
                    C19UG c19ug = this.LIZ;
                    Intrinsics.checkNotNull(num);
                    int iIntValue = num.intValue();
                    Aweme aweme5 = c19ug.a;
                    if (aweme5 != null) {
                        aweme5.chapterList = list;
                        aweme5.chapterAbstract = str4;
                        aweme5.chapterType = iIntValue;
                        if (list2 != null) {
                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        } else {
                            mutableList = null;
                        }
                        aweme5.chapterBarColor = mutableList;
                    }
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    if (iAwemeServiceLJIJI != null) {
                        iAwemeServiceLJIJI.LLIIIZ(c19ug.a);
                    }
                    EventBusWrapper.post(new C410410FwK(c19ug.a.getAid(), true));
                }
            }
        });
    }
}
