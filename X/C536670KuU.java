package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverCropActivity;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536670KuU {
    public final Fragment LIZ;
    public final boolean LIZIZ;
    public final Activity LIZJ;
    public final String[] LIZLLL;
    public File LJ;
    public String LJFF;

    public final Activity LIZ() {
        FragmentActivity activity;
        Fragment fragment = this.LIZ;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return activity;
        }
        Activity activity2 = this.LIZJ;
        Intrinsics.checkNotNull(activity2);
        return activity2;
    }

    public C536670KuU(Activity activity, Fragment fragment, boolean z) {
        this.LIZ = fragment;
        this.LIZIZ = z;
        if (activity == null) {
            if (fragment != null) {
                if (this.LIZJ == null) {
                    Intrinsics.checkNotNull(fragment);
                    this.LIZJ = fragment.getActivity();
                }
            } else {
                throw new IllegalArgumentException("Must have a activity or a fragment");
            }
        } else {
            this.LIZJ = activity;
        }
        Activity activity2 = this.LIZJ;
        Intrinsics.checkNotNull(activity2);
        Resources resources = activity2.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.LIZLLL = C539970Kzo.LIZ(resources, 0, 1, 2, 4);
    }

    public final void LIZIZ(int i, int i2, Intent intent) {
        if (this.LIZJ == null || i2 == 0) {
            return;
        }
        Uri uri = null;
        String absolutePath = null;
        uri = null;
        uri = null;
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                if (this.LJ == null) {
                    if (intent == null) {
                        return;
                    }
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(this.LIZJ, intent.getData());
                    if (StringUtils.isEmpty(strConvertUriToPath)) {
                        Activity activity = this.LIZJ;
                        Intrinsics.checkNotNull(activity);
                        UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189bc);
                        return;
                    }
                    this.LJ = new File(strConvertUriToPath);
                }
                File file = this.LJ;
                Intrinsics.checkNotNull(file);
                if (!file.exists()) {
                    Activity activity2 = this.LIZJ;
                    Intrinsics.checkNotNull(activity2);
                    UIUtils.displayToastWithIcon(activity2, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189bc);
                    return;
                }
                Activity context = this.LIZJ;
                Intrinsics.checkNotNull(context);
                File file2 = this.LJ;
                if (file2 != null) {
                    absolutePath = file2.getAbsolutePath();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intent intent2 = new Intent(context, (Class<?>) TeenProfileCoverCropActivity.class);
                intent2.putExtra("cover_url", absolutePath);
                intent2.putExtra("cover_source", 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                if (this.LIZIZ) {
                    Activity activity3 = this.LIZJ;
                    Intrinsics.checkNotNull(activity3);
                    activity3.finish();
                    return;
                }
                return;
            }
            return;
        }
        if (intent == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "teen_change_cover_upload");
        eventMapBuilderNewBuilder.appendParam("type", "tools");
        eventMapBuilderNewBuilder.appendParam("creation_id", this.LJFF);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null || !(!parcelableArrayListExtra.isEmpty())) {
            z = false;
        }
        if (z) {
            MediaModel mediaModel = (MediaModel) parcelableArrayListExtra.get(0);
            if (!TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                uri = Uri.parse(mediaModel.getFileLocalUriPath());
            } else if (TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "local uri path is empty");
            }
        } else {
            eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModels are empty");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.presenter.TeenChangeCoverPresenter", "com.ss.android.ugc.aweme.teen.profile.presenter.TeenChangeCoverPresenter", "onActivityResult", "(IILandroid/content/Intent;)V", "0");
        String strConvertUriToPath2 = BdFileUtils.convertUriToPath(this.LIZJ, uri);
        if (StringUtils.isEmpty(strConvertUriToPath2)) {
            Activity activity4 = this.LIZJ;
            Intrinsics.checkNotNull(activity4);
            UIUtils.displayToastWithIcon(activity4, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189bc);
            return;
        }
        File file3 = new File(strConvertUriToPath2);
        this.LJ = file3;
        Intrinsics.checkNotNull(file3);
        if (!file3.exists()) {
            Activity activity5 = this.LIZJ;
            Intrinsics.checkNotNull(activity5);
            UIUtils.displayToastWithIcon(activity5, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189bc);
            return;
        }
        Activity context2 = this.LIZJ;
        Intrinsics.checkNotNull(context2);
        File file4 = this.LJ;
        Intrinsics.checkNotNull(file4);
        String absolutePath2 = file4.getAbsolutePath();
        Intrinsics.checkNotNullParameter(context2, "context");
        Intent intent3 = new Intent(context2, (Class<?>) TeenProfileCoverCropActivity.class);
        intent3.putExtra("cover_url", absolutePath2);
        intent3.putExtra("cover_source", 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent3);
        if (this.LIZIZ) {
            Activity activity6 = this.LIZJ;
            Intrinsics.checkNotNull(activity6);
            activity6.finish();
        }
    }
}
