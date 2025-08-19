package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog;

import X.C05F3;
import X.C0PS7;
import X.C0PWP;
import X.C269950AbG;
import X.C651920Pat;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomFeedbackGuideDialog extends BaseKtvDialogFragment {
    public static final C651920Pat Companion = new C651920Pat();
    public DialogInterface.OnDismissListener outDismissListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public KtvMusicFeedbackDialog.FeedbackType feedbackType = KtvMusicFeedbackDialog.FeedbackType.KSONG_SONG_INFO;
    public C0PS7 predicateContent = new C0PS7("", "");

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "KtvRoomFeedbackHintDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39ec;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public void showBackDialogFragment() {
        KtvContext.L1.getClass();
        if ((C269950AbG.LIZJ(C0PWP.LJI()) != null && (!r0.isEmpty())) || C0PWP.LJI().Fl1()) {
            super.showBackDialogFragment();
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.n06), new ACListenerS40S0100000_2(this, 799));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.n07), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 595)));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.container);
        if (view_$_findCachedViewById != null) {
            KtvOrderSongThemeManager.LIZIZ(1, view_$_findCachedViewById);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.nz2);
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.n06);
        if (view_$_findCachedViewById2 != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LIZIZ, view_$_findCachedViewById2);
        }
    }
}
