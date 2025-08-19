package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.DialogWithWindowVisibility;
import com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.fragment.ClientParamsConfig;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.ugc.aweme.ReadingBarStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19MT, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C19MT implements C1EW0 {
    @Override // X.C1EW0
    public final long LIZIZ() {
        return C19MS.LIZJ;
    }

    @Override // X.C1EW0
    public final void onDestroy() {
        C19MS.LIZ = null;
        C19MS.LIZLLL = null;
    }

    @Override // X.C1EW0
    public final ClientParamsConfig LIZLLL() {
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null) {
            return ReadingBarDataHelperKt.getClientParams(aweme);
        }
        return null;
    }

    @Override // X.C1EW0
    public final DialogWithWindowVisibility LJIIIIZZ() {
        DitoCommonDialogFragment ditoCommonDialogFragment;
        C1EW5 c1ew5 = C19MS.LIZ;
        if (c1ew5 == null || (ditoCommonDialogFragment = c1ew5.LIZJ) == null) {
            return null;
        }
        return ditoCommonDialogFragment.getDialog();
    }

    @Override // X.C1EW0
    public final String LJFF() {
        String str;
        ReadingBarStruct readingBarStruct;
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        return C19MS.LIZJ(aweme, str);
    }

    @Override // X.C1EW0
    public final boolean LIZJ() {
        String str;
        String queryParameter;
        String queryParameter2;
        ReadingBarStruct readingBarStruct;
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel") || (queryParameter = uri.getQueryParameter("url")) == null || (queryParameter2 = Uri.parse(queryParameter).getQueryParameter("modules")) == null) {
                return false;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) queryParameter2, (CharSequence) "bottom_btn", false, 2, (Object) null)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee38", "con1tenasdivbut", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.C1EW0
    public final JSONObject LJ() throws JSONException {
        String str;
        String queryParameter;
        String str2;
        ReadingBarStruct readingBarStruct;
        ReadingBarStruct readingBarStruct2;
        try {
            Aweme aweme = C19MS.LIZIZ;
            if (aweme != null && (readingBarStruct2 = aweme.toutiaoReadingBar) != null) {
                str = readingBarStruct2.openUrl;
            } else {
                str = null;
            }
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel") && (queryParameter = uri.getQueryParameter("url")) != null) {
                Uri uri2 = Uri.parse(queryParameter);
                JSONObject jSONObject = new JSONObject();
                Aweme aweme2 = C19MS.LIZIZ;
                if (aweme2 != null && (readingBarStruct = aweme2.toutiaoReadingBar) != null) {
                    str2 = readingBarStruct.title;
                } else {
                    str2 = null;
                }
                jSONObject.putOpt("reading_bar_title", str2);
                jSONObject.putOpt("launch_from", uri2.getQueryParameter("launch_from"));
                jSONObject.putOpt("location", uri2.getQueryParameter("location"));
                jSONObject.putOpt("item_id", uri2.getQueryParameter("item_id"));
                jSONObject.putOpt("log_data", uri2.getQueryParameter("log_data"));
                jSONObject.putOpt("page_type", uri2.getQueryParameter("content_type"));
                return jSONObject;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee292", "gopurp", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C1EW0
    public final String LJI() {
        String str;
        ReadingBarStruct readingBarStruct;
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel")) {
                String string = new Uri.Builder().scheme("aweme").authority("lynxview").appendQueryParameter("url", C19MS.LIZ(uri.getQueryParameter("url"), uri.getQueryParameter("close_bar_url"))).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ALogService.LIZLLL("FeedBottomArticleAnchorDialogHelper", O.C("convertToCloseBarUri， ", string));
                return string;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee38", "con1tclobarur", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.C1EW0
    public final void LJIIIZ(View bottomSheet) {
        Context baseContext;
        Activity activity;
        ContextWrapper contextWrapper;
        boolean z;
        C1EW5 c1ew5;
        DitoCommonDialogFragment ditoCommonDialogFragment;
        DialogWithWindowVisibility dialog;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Context context = bottomSheet.getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            Context context2 = bottomSheet.getContext();
            if ((context2 instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (baseContext instanceof Activity) {
                activity = (Activity) baseContext;
            } else {
                activity = null;
            }
        }
        if (bottomSheet.getTop() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (activity != null && (c1ew5 = C19MS.LIZ) != null && (ditoCommonDialogFragment = c1ew5.LIZJ) != null && (dialog = ditoCommonDialogFragment.getDialog()) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
            immersionBarWith.statusBarDarkFont(z, 0.5f);
            immersionBarWith.init();
        }
    }

    @Override // X.C1EW0
    public final void onShowHeightPercentChange(float f) {
        ClientParamsConfig clientParams;
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null) {
            clientParams = ReadingBarDataHelperKt.getClientParams(aweme);
        } else {
            clientParams = null;
        }
        if (clientParams != null && clientParams.LIZ()) {
            ALogService.LIZLLL("FeedBottomArticleAnchorDialogHelper", "[onShowHeightPercentChange] enableUniteScreen is true");
            IArticleHalfScreenPanelCallback iArticleHalfScreenPanelCallback = C19MS.LIZLLL;
            if (iArticleHalfScreenPanelCallback != null) {
                iArticleHalfScreenPanelCallback.onShowHeightPercentChange(f);
                return;
            }
            return;
        }
        if (f == 1.0f) {
            if (!((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                return;
            }
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        } else {
            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                return;
            }
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        }
    }
}
