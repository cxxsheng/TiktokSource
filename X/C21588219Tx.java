package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.19Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588219Tx implements IVideoConvertPhotoService {
    public static final C21588219Tx LIZ = new C21588219Tx();
    public static volatile boolean LIZIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void init() {
        if (LIZIZ) {
            return;
        }
        Task.call(new Callable() { // from class: X.0toc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (!C21588219Tx.LIZIZ) {
                    C21588219Tx.LIZIZ = true;
                    EventBusWrapper.register(C21588219Tx.LIZ);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LIZ(Bundle bundle) {
        return LJIIIZ(bundle, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LJII(Aweme aweme) {
        if (aweme != null && aweme.convertAweme != null && C21629519e6.LJJJIL(aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle LJIIJ(Context context) {
        Intent intent;
        if (context instanceof InterfaceC1678980tgT) {
            return ((InterfaceC1678980tgT) context).LLLLLJLJLL();
        }
        if ((context instanceof Activity) && (intent = ((Activity) context).getIntent()) != null) {
            return intent.getExtras();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LJ(SpannableStringBuilder spannableStringBuilder) {
        C19U4[] c19u4Arr;
        boolean z = false;
        if (spannableStringBuilder == null || (c19u4Arr = (C19U4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C19U4.class)) == null) {
            return false;
        }
        if (c19u4Arr.length == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final IVideoConvertPhotoService.JumpTargetType LJIIIIZZ(Aweme aweme) {
        Aweme aweme2;
        if (aweme != null && (aweme2 = aweme.convertAweme) != null) {
            if (C21629519e6.LJJJIL(aweme)) {
                return IVideoConvertPhotoService.JumpTargetType.VIDEO;
            }
            if (AwemeUtilKt.isFromNotes(aweme2) && CreateImageAlbumNoteFeedExperiment.getEnable()) {
                return IVideoConvertPhotoService.JumpTargetType.NOTE;
            }
            return IVideoConvertPhotoService.JumpTargetType.PHOTO;
        }
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishStatus(C16EX c16ex) {
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        Aweme aweme2;
        String aid;
        IAwemeService iAwemeServiceLJIJI;
        Aweme awemeById;
        if (c16ex != null && c16ex.LIZ == 10) {
            CreateBaseAwemeResponse createBaseAwemeResponse = c16ex.LJI;
            if (!(createBaseAwemeResponse instanceof CreateAwemeResponse) || (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) == null || (aweme = createAwemeResponse.aweme) == null || (aweme2 = aweme.convertAweme) == null || (aid = aweme2.getAid()) == null || (iAwemeServiceLJIJI = AwemeService.LJIJI()) == null || (awemeById = iAwemeServiceLJIJI.getAwemeById(aid)) == null) {
                return;
            }
            aweme.convertAweme = awemeById;
            awemeById.convertAweme = aweme;
            EventBusWrapper.post(new C19896012mB(aid));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void LIZLLL(Aweme aweme) {
        Aweme aweme2;
        Aweme awemeById;
        if (aweme == null || (aweme2 = aweme.convertAweme) == null) {
            return;
        }
        String aid = aweme2.getAid();
        aweme2.convertAweme = null;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(aid)) != null) {
            aweme2 = awemeById;
        }
        aweme2.convertAweme = null;
        if (!C21629519e6.LJJJIL(aweme)) {
            EventBusWrapper.post(new DeleteAwemeEvent(aweme2, "", "VideoConvertPhoto_delete_video"));
            EventBusWrapper.post(new C21629419e5(2, aid));
        } else {
            if (aid == null) {
                return;
            }
            EventBusWrapper.post(new C19896012mB(aid));
        }
    }

    public static boolean LJIIIZ(Bundle bundle, Aweme aweme) {
        String string;
        if (bundle != null) {
            string = bundle.getString("extra_video_jump_photo_target_aid");
        } else {
            string = null;
        }
        if (string == null || string.length() == 0) {
            return false;
        }
        if (aweme == null) {
            return true;
        }
        return TextUtils.equals(string, aweme.getAid());
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void LJI(Context context, Bundle bundle) {
        String string;
        Bundle bundleLJIIJ = LJIIJ(context);
        if (bundleLJIIJ != null && (string = bundleLJIIJ.getString("extra_video_jump_photo_target_aid")) != null && string.length() != 0) {
            bundle.putString("extra_video_jump_photo_target_aid", string);
            String string2 = bundleLJIIJ.getString("extra_video_jump_photo_previous_page");
            if (string2 != null && string2.length() != 0) {
                bundle.putString("extra_video_jump_photo_previous_page", string2);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LIZJ(Context context, Aweme aweme, String str) {
        Bundle bundleLJIIJ;
        if (aweme == null || aweme.convertAweme == null) {
            return false;
        }
        if (context != null) {
            bundleLJIIJ = LJIIJ(context);
        } else {
            bundleLJIIJ = null;
        }
        if (LJIIIZ(bundleLJIIJ, aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void LJFF(Aweme aweme, Context context, Function2<? super String, ? super String, ? extends Object> appendParam) {
        String aid;
        boolean z;
        String str;
        String string;
        Intrinsics.checkNotNullParameter(appendParam, "appendParam");
        if (aweme == null) {
            return;
        }
        Aweme aweme2 = aweme.convertAweme;
        Bundle bundleLJIIJ = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (aid != null && aid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        appendParam.invoke("is_video_trans_pic", str);
        if (z2) {
            if (context != null) {
                bundleLJIIJ = LJIIJ(context);
            }
            boolean zLJIIIZ = LJIIIZ(bundleLJIIJ, aweme);
            if (aid == null) {
                aid = "";
            }
            appendParam.invoke("twin_id", aid);
            if (zLJIIIZ) {
                appendParam.invoke("is_click_trans", ProfileManager.VERSION);
                if (bundleLJIIJ != null && (string = bundleLJIIJ.getString("extra_video_jump_photo_previous_page")) != null && string.length() != 0) {
                    appendParam.invoke("previous_page", string);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012f  */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0GdT] */
    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.text.SpannableStringBuilder LIZIZ(final android.content.Context r30, final com.ss.android.ugc.aweme.feed.model.Aweme r31, final java.lang.String r32, java.lang.Integer r33, boolean r34, int r35, java.lang.Integer r36, boolean r37, java.lang.Integer r38, final kotlin.jvm.functions.Function0<java.lang.Boolean> r39) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21588219Tx.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.Integer, boolean, int, java.lang.Integer, boolean, java.lang.Integer, kotlin.jvm.functions.Function0):android.text.SpannableStringBuilder");
    }
}
