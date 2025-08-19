package com.bytedance.android.live.ktv.common.ordersong.feedback;

import X.C05F3;
import X.C0PS7;
import X.C1621630sBy;
import X.C651350PZy;
import X.C654100PeP;
import X.C654110PeQ;
import X.InterfaceC651360PZz;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS153S0100000_15;
import Y.ATListenerS622S0100000_15;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.rank.model.IssueCategory;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes8.dex */
public final class KtvMusicFeedbackDialog extends BaseKtvDialogFragment {
    public static final C654100PeP Companion = new C654100PeP();
    public LinearLayout contentLL;
    public boolean enableFontScale;
    public ScrollView mainContentSv;
    public KtvMusicFeedbackViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int panelHeight = C1621630sBy.LIZJ(484.0f);
    public String requestPage = "";
    public FeedbackType feedbacktType = FeedbackType.KSONG_SONG_INFO;
    public C0PS7 predicateContent = new C0PS7("", "");
    public final C654110PeQ watcher = new TextWatcher() { // from class: X.0PeQ
        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            this.a.checkSubmitEnable();
        }
    };

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "KtvMusicFeedbackDialog";
    }

    public final void showEmpty() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeedbackType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedbackType[] $VALUES;
        public static final FeedbackType KSONG_SONG_INFO;
        public static final FeedbackType PERSONAL_KARAOKE;
        public final int scene = 0;
        public final String thirdParty;

        public static EnumEntries<FeedbackType> getEntries() {
            return $ENTRIES;
        }

        public final int getScene() {
            return this.scene;
        }

        public final String getThirdParty() {
            return this.thirdParty;
        }

        public static FeedbackType[] values() {
            return (FeedbackType[]) $VALUES.clone();
        }

        static {
            FeedbackType feedbackType = new FeedbackType("KSONG_SONG_INFO", 0, "ksong_song_info");
            KSONG_SONG_INFO = feedbackType;
            FeedbackType feedbackType2 = new FeedbackType("PERSONAL_KARAOKE", 1, "personal_karaoke");
            PERSONAL_KARAOKE = feedbackType2;
            FeedbackType[] feedbackTypeArr = {feedbackType, feedbackType2};
            $VALUES = feedbackTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedbackTypeArr);
        }

        public static FeedbackType valueOf(String str) {
            return (FeedbackType) Enum.valueOf(FeedbackType.class, str);
        }

        public FeedbackType(String str, int i, String str2) {
            this.thirdParty = str2;
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        if (this.enableFontScale) {
            return R.layout.__res_0x7f0d39ea;
        }
        return KtvOrderSongThemeManager.LIZ(400);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = this.viewModel;
        if (ktvMusicFeedbackViewModel != null) {
            ktvMusicFeedbackViewModel.LIZJ.clear();
        }
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final boolean getCategoryLegal() {
        return !((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili)).getSelectedSet().isEmpty();
    }

    private final void initData() {
        NextLiveData<Boolean> nextLiveData;
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = new KtvMusicFeedbackViewModel();
        this.viewModel = ktvMusicFeedbackViewModel;
        NextLiveData<List<IssueCategory>> nextLiveData2 = ktvMusicFeedbackViewModel.LIZLLL;
        if (nextLiveData2 != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 18));
        }
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel2 = this.viewModel;
        if (ktvMusicFeedbackViewModel2 != null && (nextLiveData = ktvMusicFeedbackViewModel2.LJ) != null) {
            nextLiveData.observe(this, new AObjectS142S0100000_2(this, 6));
        }
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel3 = this.viewModel;
        if (ktvMusicFeedbackViewModel3 != null) {
            ktvMusicFeedbackViewModel3.LIZIZ(this.feedbacktType.getScene(), this.feedbacktType.getThirdParty());
        }
    }

    public final void checkSubmitEnable() {
        float f;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.n08);
        if (getNameLegal() && getCategoryLegal()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        view_$_findCachedViewById.setAlpha(f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.n08), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 92)));
    }

    public final boolean getNameLegal() {
        boolean z;
        String string;
        Editable text = ((EditText) _$_findCachedViewById(R.id.rtd)).getText();
        if (text != null && (string = text.toString()) != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    private final void initView() {
        LinearLayout linearLayout;
        ((TextView) _$_findCachedViewById(R.id.rtd)).setText(this.predicateContent.LIZ);
        ((TextView) _$_findCachedViewById(R.id.ruf)).setText(this.predicateContent.LIZIZ);
        ((TextView) _$_findCachedViewById(R.id.rtd)).addTextChangedListener(this.watcher);
        ((TextView) _$_findCachedViewById(R.id.rtd)).setCursorVisible(false);
        ((TextView) _$_findCachedViewById(R.id.ruf)).setCursorVisible(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.rtd), new ATListenerS622S0100000_15(this, 2));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.ruf), new ATListenerS622S0100000_15(this, 3));
        ((TextView) _$_findCachedViewById(R.id.rtd)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0PeR
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        ((TextView) _$_findCachedViewById(R.id.ruf)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0PeS
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nzz), new ACListenerS40S0100000_2(this, 347));
        ((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili)).setOnIssueSelectListener(new ALambdaS1002S0100000_15(this, 1));
        checkSubmitEnable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dx7), new ACListenerS40S0100000_2(this, 348));
        View rootView = getRootView();
        ScrollView scrollView = null;
        if (rootView != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e42);
        } else {
            linearLayout = null;
        }
        this.contentLL = linearLayout;
        if (linearLayout != null) {
            LayoutParamExtensionsKt.LJIIJ(linearLayout, this.panelHeight);
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            scrollView = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.qd__res_0x7f0a6d05);
        }
        this.mainContentSv = scrollView;
        if (this.panelHeight == -1 && scrollView != null) {
            LayoutParamExtensionsKt.LJIIJ(scrollView, -2);
        }
    }

    public final void submitFeedback() {
        String string;
        String string2;
        String string3;
        String str = "";
        String strSubstring = "";
        for (String str2 : ((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili)).getSelectedSet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append(str2);
            sb.append(',');
            strSubstring = StringBuilderCache.release(sb);
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Editable text = ((EditText) _$_findCachedViewById(R.id.mi9)).getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = this.viewModel;
        if (ktvMusicFeedbackViewModel != null) {
            String str3 = this.requestPage;
            int scene = this.feedbacktType.getScene();
            String thirdParty = this.feedbacktType.getThirdParty();
            Editable text2 = ((EditText) _$_findCachedViewById(R.id.rtd)).getText();
            if (text2 == null || (string2 = text2.toString()) == null) {
                string2 = "";
            }
            Editable text3 = ((EditText) _$_findCachedViewById(R.id.ruf)).getText();
            if (text3 != null && (string3 = text3.toString()) != null) {
                str = string3;
            }
            ktvMusicFeedbackViewModel.LIZ(scene, str3, thirdParty, string2, str, strSubstring, string);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(32);
        }
        return dialogOnCreateDialog;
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

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        Window window;
        super.onActivityCreated(bundle);
        if (this.panelHeight == -1 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
        String requestPage = this.requestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIJJLI(requestPage);
        }
    }
}
