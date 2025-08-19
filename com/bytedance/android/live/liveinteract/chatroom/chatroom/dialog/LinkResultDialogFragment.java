package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.C0BP0;
import X.C0BP1;
import X.C0BP5;
import X.C1621630sBy;
import X.C291770BOy;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkResultDialogFragment extends LiveDialogFragment {
    public static final C0BP0 Companion = new C0BP0();
    public static final String TAG = "LinkResultDialogFragment";
    public long mAddFollowerCount;
    public C0BP1 mBannerCallback;
    public long mLinkDuration;
    public long mScoreBeyond;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public String mFanTicket = "0";

    @JvmStatic
    public static final LinkResultDialogFragment newInstance(ILeaveChannelResponse iLeaveChannelResponse, C0BP1 c0bp1) {
        Companion.getClass();
        return C0BP0.LIZ(iLeaveChannelResponse, c0bp1);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/LinkResultDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LinkResultDialogFragment";
    }

    public static final String getTAG() {
        Companion.getClass();
        return TAG;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.clear();
    }

    private final void initListener() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C291770BOy.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 80), 38), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(38), 38)), this.compositeDisposable);
    }

    private final void initView() {
        IRoom value;
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        widgetManagerOf.load(R.id.iu__res_0x7f0a3cdd, new BannerWidget(value, 25L, "chat_effect_feedback_panel", _$_findCachedViewById(R.id._3e__res_0x7f0abf2c), this.mBannerCallback));
        int i = 0;
        if (this.mAddFollowerCount <= 0 && TextUtils.equals(this.mFanTicket, "0")) {
            ((TextView) _$_findCachedViewById(R.id._3fe_res_0x7f0abf32)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f95));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f97);
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119f96);
            String str = String.format("%s%%", Arrays.copyOf(new Object[]{String.valueOf(this.mScoreBeyond)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            spannableStringBuilder.append((CharSequence) strLJJIII).append((CharSequence) str).append((CharSequence) strLJJIII2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f062060)), strLJJIII.length(), strLJJIII.length() + str.length(), 17);
            ((TextView) _$_findCachedViewById(R.id._3fe_res_0x7f0abf32)).setText(spannableStringBuilder);
        }
        if (this.mLinkDuration < 60) {
            ((TextView) _$_findCachedViewById(R.id._2k3_res_0x7f0ab9ca)).setText(String.valueOf(this.mLinkDuration));
            ((TextView) _$_findCachedViewById(R.id._2k2_res_0x7f0ab9c9)).setText(R.string.__res_0x7f119f92);
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id._2k3_res_0x7f0ab9ca);
            long j = this.mLinkDuration;
            long j2 = 60;
            long j3 = j / j2;
            if (j % j2 > 0) {
                i = 1;
            }
            textView.setText(String.valueOf(j3 + i));
            ((TextView) _$_findCachedViewById(R.id._2k2_res_0x7f0ab9c9)).setText(R.string.__res_0x7f119f91);
        }
        ((TextView) _$_findCachedViewById(R.id._1_g_res_0x7f0ab7a4)).setText(this.mFanTicket);
        ((TextView) _$_findCachedViewById(R.id._1l__res_0x7f0ab3ad)).setText(String.valueOf(this.mAddFollowerCount));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xaq), new ACListenerS43S0100000_6(this, 103));
    }

    @JvmStatic
    public static final LinkResultDialogFragment newInstance(ILeaveChannelResponse leaveChannelRsp) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(leaveChannelRsp, "leaveChannelRsp");
        return C0BP0.LIZ(leaveChannelRsp, null);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
            C0BP5.LIZIZ(window, 0, 14);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        long j;
        long j2;
        String string;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        Bundle arguments = getArguments();
        long j3 = 0;
        if (arguments != null) {
            j = arguments.getLong("KEY_LINK_DURATION", 0L);
        } else {
            j = 0;
        }
        this.mLinkDuration = j;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            j2 = arguments2.getLong("KEY_ADD_FOLLOWER_COUNT", 0L);
        } else {
            j2 = 0;
        }
        this.mAddFollowerCount = j2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            j3 = arguments3.getLong("KEY_SCORE_BEYOND", 0L);
        }
        this.mScoreBeyond = j3;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string = arguments4.getString("KEY_FAN_TICKET", "0")) == null) {
            string = "0";
        }
        this.mFanTicket = string;
        if (TextUtils.isEmpty(string)) {
            this.mFanTicket = "0";
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d39f6, viewGroup, false);
    }
}
