package X;

import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.view.LoadingDialogFragment;
import com.ss.android.excitingvideo.view.LoadingDialogStyle;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.18rE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21456118rE {
    public static void LIZ() {
        LoadingDialogFragment loadingDialogFragment;
        Dialog dialog;
        LoadingDialogFragment loadingDialogFragment2;
        WeakReference<LoadingDialogFragment> weakReference = LoadingDialogFragment.dialogFragment;
        if (weakReference != null && (loadingDialogFragment = weakReference.get()) != null && (dialog = loadingDialogFragment.getDialog()) != null && dialog.isShowing()) {
            WeakReference<LoadingDialogFragment> weakReference2 = LoadingDialogFragment.dialogFragment;
            if (weakReference2 != null && (loadingDialogFragment2 = weakReference2.get()) != null) {
                loadingDialogFragment2.dismissAllowingStateLoss();
            }
            LoadingDialogFragment.dialogFragment = null;
        }
    }

    public static void LIZJ(ExcitingAdParamsModel paramsModel) {
        C2005107mY c2005107mYLJJIFFI;
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
        if (paramsModel.isShowRequestLoading() && paramsModel.getRequestLoadingStyle() != LoadingDialogStyle.NO_LOADING) {
            LIZIZ(paramsModel.getRequestLoadingStyle().getStyle(), paramsModel);
            return;
        }
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings == null || (c2005107mYLJJIFFI = settings.LJJIFFI()) == null || c2005107mYLJJIFFI.LIZIZ() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(paramsModel.getAdFrom());
        sb.append('_');
        sb.append(paramsModel.getCreatorId());
        String strRelease = StringBuilderCache.release(sb);
        for (String str : c2005107mYLJJIFFI.LIZ()) {
            Regex regex = LoadingDialogFragment.regexMap.get(str);
            if (regex == null) {
                regex = new Regex(str);
                LoadingDialogFragment.regexMap.put(str, regex);
            }
            if (regex.matches(strRelease)) {
                LIZIZ(c2005107mYLJJIFFI.LIZIZ(), paramsModel);
                return;
            }
        }
    }

    public static void LIZIZ(int i, ExcitingAdParamsModel excitingAdParamsModel) {
        Activity activity;
        FragmentActivity fragmentActivity;
        LoadingDialogFragment loadingDialogFragment;
        LoadingDialogFragment loadingDialogFragment2;
        Dialog dialog;
        WeakReference<Activity> weakReference = C440450H8u.e;
        if (weakReference != null && (activity = weakReference.get()) != null && !activity.isFinishing()) {
            WeakReference<LoadingDialogFragment> weakReference2 = LoadingDialogFragment.dialogFragment;
            if (weakReference2 != null && (loadingDialogFragment2 = weakReference2.get()) != null && (dialog = loadingDialogFragment2.getDialog()) != null && dialog.isShowing()) {
                return;
            }
            WeakReference<LoadingDialogFragment> weakReference3 = new WeakReference<>(new LoadingDialogFragment(i, excitingAdParamsModel));
            LoadingDialogFragment.dialogFragment = weakReference3;
            if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null || (loadingDialogFragment = weakReference3.get()) == null) {
                return;
            }
            loadingDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "bdar_sdk_loading_fragment");
        }
    }
}
