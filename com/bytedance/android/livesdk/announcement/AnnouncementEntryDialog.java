package com.bytedance.android.livesdk.announcement;

import X.C1487890oiG;
import X.C18AF;
import X.C18AG;
import X.C18AH;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementEntryDialog extends LiveDialogFragment {
    public static final C18AF Companion = new C18AF();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy announcementWidget$delegate;
    public C18AH closeCallback;
    public String liveType;
    public String requestPage;
    public final Lazy themeInfo$delegate;
    public boolean whiteTheme;
    public final Lazy widgetManager$delegate;

    @JvmStatic
    public static final void open(Context context, boolean z, String str, C18AH c18ah, String str2) {
        Companion.getClass();
        C18AF.LIZ(context, z, str, c18ah, str2);
    }

    public final C18AH getCloseCallback() {
        return this.closeCallback;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final boolean getWhiteTheme() {
        return this.whiteTheme;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final AnnouncementEntryWidget getAnnouncementWidget() {
        return (AnnouncementEntryWidget) this.announcementWidget$delegate.getValue();
    }

    private final C18AG getThemeInfo() {
        return (C18AG) this.themeInfo$delegate.getValue();
    }

    private final WidgetManager getWidgetManager() {
        return (WidgetManager) this.widgetManager$delegate.getValue();
    }

    public AnnouncementEntryDialog() {
        setNoTitleAndCancelOutside(true);
        this.liveType = "";
        this.requestPage = "";
        this.themeInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 50));
        this.announcementWidget$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 49));
        this.widgetManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 51));
    }

    public final void setCloseCallback(C18AH c18ah) {
        this.closeCallback = c18ah;
    }

    public final void setWhiteTheme(boolean z) {
        this.whiteTheme = z;
    }

    public final void setLiveType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveType = str;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C18AH c18ah = this.closeCallback;
        if (c18ah != null) {
            c18ah.onClose();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            C1487890oiG c1487890oiG = IAnnouncementService.Companion;
            String requestPage = this.requestPage;
            c1487890oiG.getClass();
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            if (!C1487890oiG.LIZIZ.contains(requestPage)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
                window.setDimAmount(0.5f);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getWidgetManager().load(R.id.qb__res_0x7f0a6cb5, getAnnouncementWidget());
        _$_findCachedViewById(R.id.qdf).setBackground(getThemeInfo().LIZ);
        ((TextView) _$_findCachedViewById(R.id.qdg)).setTextColor(getThemeInfo().LIZIZ);
        _$_findCachedViewById(R.id.qby).setBackgroundColor(getThemeInfo().LIZJ);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3921, viewGroup, false);
    }
}
