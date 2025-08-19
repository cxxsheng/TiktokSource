package com.bytedance.android.live.broadcast.preview.ui;

import X.C13472058x;
import X.C1441190nUw;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserRootFragment;
import com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* loaded from: classes25.dex */
public abstract class AbsStreamAllowlistDialog extends LiveDialogFragment {
    public final CompositeDisposable compositeDisposable;
    public final String logTag;
    public final Function2<Integer, StartLiveVisibilityItemView, Unit> mItemClickListener;
    public final Function1<Integer, Unit> mItemEditClickListener;
    public View mRootView;
    public final Map<Integer, StartLiveVisibilityItemView> mSettingItemMap;
    public final Lazy settingItemCustom$delegate;
    public final Lazy settingItemFriends$delegate;
    public final Lazy settingItemPaid$delegate;
    public final Lazy settingItemVIP$delegate;
    public Disposable showLimitFragmentDisposable;

    private final String getActionByRange(int i) {
        return i != 2 ? i != 3 ? i != 5 ? i != 6 ? "" : "paid" : "member_only" : "customize" : "friends";
    }

    public abstract boolean getMIsSecretUser();

    public abstract InterfaceC1162204Zt<Integer> getSelectedStartLiveVisibility();

    public abstract StartLiveVisibilityContext getVisibilityContext();

    public abstract Boolean hasVIP();

    public abstract Integer paidLiveType();

    public abstract void setMIsSecretUser(boolean z);

    public abstract void setSelectedStartLiveVisibility(InterfaceC1162204Zt<Integer> interfaceC1162204Zt);

    public abstract void setVisibilityContext(StartLiveVisibilityContext startLiveVisibilityContext);

    /* renamed from: com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog$showCustomDialog$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        logShow();
    }

    private final StartLiveVisibilityItemView getSettingItemCustom() {
        return (StartLiveVisibilityItemView) this.settingItemCustom$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemFriends() {
        return (StartLiveVisibilityItemView) this.settingItemFriends$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemPaid() {
        return (StartLiveVisibilityItemView) this.settingItemPaid$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemVIP() {
        return (StartLiveVisibilityItemView) this.settingItemVIP$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.dispose();
        Disposable disposable = this.showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final String getMCurrentUserId() {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
    }

    private final void logShow() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_part_visible_panel_show", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", getMCurrentUserId()), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
    }

    public AbsStreamAllowlistDialog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamAllowlistDialog[");
        sb.append(hashCode());
        sb.append(']');
        this.logTag = StringBuilderCache.release(sb);
        this.settingItemCustom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 179));
        this.settingItemVIP$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 182));
        this.settingItemFriends$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 180));
        this.settingItemPaid$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 181));
        this.compositeDisposable = new CompositeDisposable();
        this.mSettingItemMap = new LinkedHashMap();
        this.mItemClickListener = new ALambdaS967S0100000_30(this, 33);
        this.mItemEditClickListener = new ALambdaS914S0100000_30(this, 212);
    }

    public final void initItemMap() {
        this.mSettingItemMap.clear();
        addItem$default(this, this.mSettingItemMap, 3, getSettingItemCustom(), false, 4, null);
        if (Intrinsics.areEqual(hasVIP(), Boolean.TRUE)) {
            addItem$default(this, this.mSettingItemMap, 5, getSettingItemVIP(), false, 4, null);
        }
        addItem$default(this, this.mSettingItemMap, 2, getSettingItemFriends(), false, 4, null);
        Integer numPaidLiveType = paidLiveType();
        if (numPaidLiveType == null || numPaidLiveType.intValue() != 0) {
            addItem$default(this, this.mSettingItemMap, 6, getSettingItemPaid(), false, 4, null);
        }
        setRootViewClickListener(this.mSettingItemMap, this.mItemClickListener);
        StartLiveVisibilityItemView settingItemCustom = getSettingItemCustom();
        if (settingItemCustom != null) {
            settingItemCustom.setOnEditIconClickListener(this.mItemEditClickListener);
        }
    }

    public final void onSomebodyCan() {
        String nickName;
        StartLiveVisibilityContext visibilityContext = getVisibilityContext();
        if (visibilityContext != null) {
            User user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) visibilityContext.rl1().getValue());
            if (user != null) {
                nickName = user.getNickName();
                if (nickName != null) {
                    try {
                        if (lengthWithChinese(nickName) > 12) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring = nickName.substring(0, 6);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append("...");
                            nickName = StringBuilderCache.release(sb);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.abs76", "osom2can", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(this.logTag, "initSuffixStringMap lengthCheck error,skip", e);
                    }
                }
            } else {
                nickName = null;
            }
            StartLiveVisibilityItemView settingItemCustom = getSettingItemCustom();
            if (settingItemCustom != null) {
                settingItemCustom.E1(3, nickName, String.valueOf(visibilityContext.sl1().getValue().intValue()), getMIsSecretUser(), false);
            }
        }
    }

    public final void refreshSetStatus() {
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null) {
            int iIntValue = selectedStartLiveVisibility.getValue().intValue();
            StartLiveVisibilityItemView startLiveVisibilityItemView = this.mSettingItemMap.get(Integer.valueOf(iIntValue));
            if (startLiveVisibilityItemView != null) {
                startLiveVisibilityItemView.setSelect(true);
            }
            Map<Integer, StartLiveVisibilityItemView> map = this.mSettingItemMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, StartLiveVisibilityItemView> entry : map.entrySet()) {
                if (entry.getKey().intValue() != iIntValue) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((StartLiveVisibilityItemView) ((Map.Entry) it.next()).getValue()).setSelect(false);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        setShouldUseNewPanel(true);
    }

    private final int lengthWithChinese(String str) {
        int i;
        Regex regex = new Regex("[一-龥]");
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 1;
            String strSubstring = str.substring(i2, i4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (regex.matches(strSubstring)) {
                i = 2;
            } else {
                i = 1;
            }
            i3 += i;
            i2 = i4;
        }
        return i3;
    }

    public final void logClick(int i) {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_part_visible_panel_click", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", getMCurrentUserId()), TuplesKt.to("event_page", "live_take_page"), TuplesKt.to("action_type", getActionByRange(i))), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(32);
        }
    }

    public final void showCustomDialog(Function0<Unit> function0) {
        C1441190nUw c1441190nUw = ChooseLimitUserRootFragment.Companion;
        StartLiveVisibilityContext visibilityContext = getVisibilityContext();
        boolean mIsSecretUser = getMIsSecretUser();
        c1441190nUw.getClass();
        ChooseLimitUserRootFragment chooseLimitUserRootFragmentLIZ = C1441190nUw.LIZ(visibilityContext, 77, mIsSecretUser, null);
        if (getContext() instanceof FragmentActivity) {
            C13472058x c13472058x = LiveDialogFragment.Companion;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c13472058x.getClass();
            C13472058x.LIZ((FragmentActivity) context, chooseLimitUserRootFragmentLIZ);
            function0.invoke();
        }
    }

    private final void setRootViewClickListener(Map<Integer, StartLiveVisibilityItemView> map, Function2<? super Integer, ? super StartLiveVisibilityItemView, Unit> function2) {
        for (Map.Entry<Integer, StartLiveVisibilityItemView> entry : map.entrySet()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(entry.getValue(), new ACListenerS16S0200000_2(function2, entry, 63));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Disposable disposableSubscribe;
        Observable<Integer> observableOnValueChanged;
        Integer value;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null && (observableOnValueChanged = selectedStartLiveVisibility.onValueChanged()) != null) {
            InterfaceC1162204Zt<Integer> selectedStartLiveVisibility2 = getSelectedStartLiveVisibility();
            if (selectedStartLiveVisibility2 != null) {
                value = selectedStartLiveVisibility2.getValue();
            } else {
                value = null;
            }
            Observable<Integer> observableStartWith = observableOnValueChanged.startWith((Observable<Integer>) value);
            if (observableStartWith != null && (disposableSubscribe2 = observableStartWith.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 213), 123))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.compositeDisposable);
            }
        }
        StartLiveVisibilityContext visibilityContext = getVisibilityContext();
        if (visibilityContext != null && (disposableSubscribe = visibilityContext.rl1().onValueChanged().startWith((Observable<List<User>>) visibilityContext.rl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 214), 123))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38b0, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void addItem(Map<Integer, StartLiveVisibilityItemView> map, int i, StartLiveVisibilityItemView startLiveVisibilityItemView, boolean z) {
        if (startLiveVisibilityItemView == null) {
            return;
        }
        map.put(Integer.valueOf(i), startLiveVisibilityItemView);
        UtilityKotlinExtentionsKt.LJIL(startLiveVisibilityItemView);
        startLiveVisibilityItemView.E1(i, null, null, z, false);
    }

    public static /* synthetic */ void addItem$default(AbsStreamAllowlistDialog absStreamAllowlistDialog, Map map, int i, StartLiveVisibilityItemView startLiveVisibilityItemView, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            absStreamAllowlistDialog.addItem(map, i, startLiveVisibilityItemView, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItem");
    }
}
