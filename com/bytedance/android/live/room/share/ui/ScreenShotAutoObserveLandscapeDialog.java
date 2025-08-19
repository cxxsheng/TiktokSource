package com.bytedance.android.live.room.share.ui;

import X.C0HJN;
import X.C1745906lq;
import X.C1746206lt;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1745806lp;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS5S0300000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ScreenShotAutoObserveLandscapeDialog extends LiveDialogFragment {
    public static final C1745906lq Companion = new C1745906lq();
    public InterfaceC1745806lp dismissCallback;
    public Disposable disposable;
    public boolean isDissmissSelf;
    public MatchShareParam params;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String imageUrl = "";

    @JvmStatic
    public static final ScreenShotAutoObserveLandscapeDialog getInstance(MatchShareParam matchShareParam, InterfaceC1745806lp interfaceC1745806lp) {
        Companion.getClass();
        return C1745906lq.LIZ(matchShareParam, interfaceC1745806lp);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final void dismissSelf() {
        this.isDissmissSelf = true;
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public ScreenShotAutoObserveLandscapeDialog() {
        setNoTitleAndCancelOutside(true);
        setVertical(false);
    }

    private final View initImChatView() {
        View itemView = getItemView();
        Intrinsics.checkNotNull(itemView);
        updateView(itemView, R.drawable.__res_0x7f086b92, "私信好友");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0100000_3(this, 90));
        return itemView;
    }

    public final View getItemView() {
        return LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3dd3, (ViewGroup) null);
    }

    private final View initInformView() {
        IRoom room;
        Room room2;
        User owner;
        View itemView = getItemView();
        MatchShareParam matchShareParam = this.params;
        if (matchShareParam != null) {
            room = matchShareParam.getRoom();
        } else {
            room = null;
        }
        if (!(room instanceof Room) || (room2 = (Room) room) == null || (owner = room2.getOwner()) == null) {
            return null;
        }
        Intrinsics.checkNotNull(itemView);
        updateView(itemView, R.drawable.__res_0x7f086b9c, "举报");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS5S0300000_3(this, owner, room2, 2));
        return itemView;
    }

    private final View initWechatView() {
        if (!C0HJN.LIZIZ(getContext(), "com.tencent.mm")) {
            return null;
        }
        View itemView = getItemView();
        Intrinsics.checkNotNull(itemView);
        updateView(itemView, R.drawable.__res_0x7f086ba1, "分享微信");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0100000_3(this, 91));
        return itemView;
    }

    public final HashMap<String, String> getCommonParams(HashMap<String, String> map) {
        map.put("request_page", "live_screenshot");
        return map;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C1746206lt.LIZ.getValue().booleanValue()) {
            setStyle(1, R.style.__res_0x7f120bf4);
        } else {
            setStyle(1, R.style.__res_0x7f120bf3);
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
            window.setGravity(5);
            window.setLayout(UtilityKotlinExtentionsKt.LJIIJ(375), ScreenUtils.getScreenHeight());
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setDimAmount(0.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1745806lp interfaceC1745806lp;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDismiss(dialog);
        try {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commit();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.ui.scr23", "odis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALogger.e("ScreenShotAutoObserveLandscapeDialog", e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.r.sha.ui.scr23", "odis", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ScreenShotAutoObserveLandscapeDialog", e2);
        }
        if (!this.isDissmissSelf && (interfaceC1745806lp = this.dismissCallback) != null) {
            interfaceC1745806lp.onDismiss();
        }
    }

    public final void addView(List<View> list, View view) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (view == null) {
            return;
        }
        list.add(view);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._0_h_res_0x7f0ab1ad);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(375), ScreenUtils.getScreenHeight()));
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.wx_);
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            ArrayList arrayList = new ArrayList();
            addView(arrayList, initImChatView());
            addView(arrayList, initWechatView());
            addView(arrayList, initInformView());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                addView(linearLayout, (View) it.next(), UtilityKotlinExtentionsKt.LJIIJ(18));
            }
        }
        this.disposable = Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 138), 66));
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.iv_back);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS41S0100000_3(this, 92));
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap<String, String> map = new HashMap<>();
        getCommonParams(map);
        iLiveLoggerLIZLLL.sendLog("livesdk_screenshot_pannel_show", map, Room.class, C274780Aj3.class);
    }

    public final void addView(LinearLayout viewGroup, View view, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (view == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 64.0f), -2);
        layoutParams.leftMargin = i;
        viewGroup.addView(view, layoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3dd2, viewGroup, false);
    }

    public final void updateView(View view, int i, String title) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(title, "title");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wya);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wyd);
        if (textView != null) {
            textView.setText(title);
        }
    }
}
