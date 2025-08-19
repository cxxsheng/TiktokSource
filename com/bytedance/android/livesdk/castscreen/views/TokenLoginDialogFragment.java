package com.bytedance.android.livesdk.castscreen.views;

import X.C1439205dT;
import X.InterfaceC1237404m1;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TokenLoginDialogFragment extends LiveDialogFragment {
    public static final C1439205dT Companion = new C1439205dT();
    public InterfaceC1237404m1 listener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int time = 10;
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 66));

    @JvmStatic
    public static final void open(Context context, InterfaceC1237404m1 interfaceC1237404m1) {
        Companion.getClass();
        C1439205dT.LIZ(context, interfaceC1237404m1);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/castscreen/views/TokenLoginDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TokenLoginDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.listener = null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        QmiHandler.removeMessages2(getHandler(), 100);
    }

    public final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        QmiHandler.removeMessages2(getHandler(), 100);
        startTiming();
    }

    public final void startTiming() {
        if (!isShowing()) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        getHandler().sendMessageDelayed(messageObtain, 1000L);
    }

    private final void initView() {
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        LiveImageUtils.LJIJJLI((ImageView) _$_findCachedViewById(R.id._0tb_res_0x7f0aae82), currentUser.getAvatarMedium(), R.drawable.__res_0x7f086941);
        ((TextView) _$_findCachedViewById(R.id._0ti_res_0x7f0aae89)).setText(currentUser.getNickName());
        setCancelBtnText(this.time);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0td_res_0x7f0aae84), new ACListenerS40S0100000_2(this, 541));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0tc_res_0x7f0aae83), new ACListenerS40S0100000_2(this, 542));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0te_res_0x7f0aae85), new ACListenerS40S0100000_2(this, 543));
    }

    public final void setStartTime(int i) {
        this.time = i;
    }

    public final void setListener(InterfaceC1237404m1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120b77);
        setAnimationType("bottom");
        setShouldUseNewPanel(true);
    }

    public final void setTitle(String title) {
        TextView textView;
        Intrinsics.checkNotNullParameter(title, "title");
        if (!TextUtils.isEmpty(title) && (textView = (TextView) _$_findCachedViewById(R.id._0th_res_0x7f0aae88)) != null) {
            textView.setText(title);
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

    public final void setCancelBtnText(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R.id._0tc_res_0x7f0aae83);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不登录（");
            sb.append(i);
            sb.append("s）");
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    public final void setHint(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        TextView textView = (TextView) _$_findCachedViewById(R.id._0tg_res_0x7f0aae87);
        if (TextUtils.isEmpty(hint)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(hint);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3acf, viewGroup, false);
    }
}
