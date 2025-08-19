package Y;

import X.C0GUX;
import X.C0TH7;
import X.C1301720jrz;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C746240T8x;
import X.C749690TMe;
import X.C752070TVi;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftFileChecker;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.publish.IPublishService;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;

/* loaded from: classes11.dex */
public class ARunnableS155S0200000_18 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS155S0200000_18 aRunnableS155S0200000_18) {
        AwemeDraft awemeDraft = (AwemeDraft) aRunnableS155S0200000_18.l0;
        IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback = (IPublishService.OnGetRecoverDraftCallback) aRunnableS155S0200000_18.l1;
        if (awemeDraft != null) {
            onGetRecoverDraftCallback.onSuccess(awemeDraft);
        } else {
            onGetRecoverDraftCallback.onFail();
        }
    }

    public static final void run$5(ARunnableS155S0200000_18 aRunnableS155S0200000_18) {
        IEffectService.OnVideoCoverCallback onVideoCoverCallback = (IEffectService.OnVideoCoverCallback) aRunnableS155S0200000_18.l0;
        Bitmap bitmap = (Bitmap) aRunnableS155S0200000_18.l1;
        if (onVideoCoverCallback != null) {
            if (bitmap != null) {
                onVideoCoverCallback.onGetVideoCoverSuccess(bitmap);
            } else {
                onVideoCoverCallback.onGetVideoCoverFailed(-1);
            }
        }
    }

    public static final void run$2(ARunnableS155S0200000_18 aRunnableS155S0200000_18) {
        C0TH7 c0th7 = (C0TH7) aRunnableS155S0200000_18.l0;
        IChapterEditData iChapterEditData = (IChapterEditData) aRunnableS155S0200000_18.l1;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0th7.S, R.id.h4w);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i).getVisibility() == 0) {
                c0th7.H3++;
            }
        }
        C752070TVi.LJIIIZ(iChapterEditData, "post_page", c0th7.H3);
    }

    public static final void run$1(ARunnableS155S0200000_18 aRunnableS155S0200000_18) {
        C0TH7 c0th7 = (C0TH7) aRunnableS155S0200000_18.l0;
        Bundle bundle = (Bundle) aRunnableS155S0200000_18.l1;
        AwemeDraft awemeDraftQueryDraft = AVExternalServiceImpl.LIZ().draftService().queryDraft(1, c0th7.F.getDraftPrimaryKey());
        if (awemeDraftQueryDraft != null && DraftFileChecker.LIZJ(5, awemeDraftQueryDraft).LIZ == 0) {
            PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
            publishModelLIZIZ.setDraft(awemeDraftQueryDraft);
            C0TH7.VV("real start pre publish in publish page");
            PublishScheduler.prestartOnePublsihTask(PreStartPublishServiceFrom.PUBLISH_PAGE, publishModelLIZIZ, "publishPage");
            c0th7.V2.LJ(Long.valueOf(System.currentTimeMillis()));
        }
        C1301720jrz.LIZ(new ARunnableS354S0100000_18(c0th7, 8));
    }

    public static final void run$3(ARunnableS155S0200000_18 aRunnableS155S0200000_18) {
        C746240T8x c746240T8x = (C746240T8x) aRunnableS155S0200000_18.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aRunnableS155S0200000_18.l1;
        c746240T8x.getClass();
        C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(awemeDraft);
        C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(c746240T8x.getContext(), awemeDraft);
        new SavePhotoStickerManager(c746240T8x.getContext(), new C0GUX(c746240T8x.getContext(), c746240T8x.LIZ.F)).LIZ(awemeDraft);
        C1301720jrz.LIZ(new ARunnableS354S0100000_18(c746240T8x, 6));
    }

    public static final void run$4(ARunnableS155S0200000_18 aRunnableS155S0200000_18) {
        C746240T8x c746240T8x = (C746240T8x) aRunnableS155S0200000_18.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aRunnableS155S0200000_18.l1;
        c746240T8x.getClass();
        awemeDraft.LLLLLLZ(1);
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJ(DraftSaveFrom.PUBLISH.getUniqueCode(), DraftVisibility.VISIBLE, awemeDraft);
        C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(awemeDraft);
        C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(c746240T8x.getContext(), awemeDraft);
        new SavePhotoStickerManager(c746240T8x.getContext(), new C0GUX(c746240T8x.getContext(), c746240T8x.LIZ.F)).LIZ(awemeDraft);
        C1301720jrz.LIZ(new ARunnableS354S0100000_18(c746240T8x, 5));
    }

    public ARunnableS155S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
