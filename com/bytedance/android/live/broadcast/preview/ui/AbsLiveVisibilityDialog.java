package com.bytedance.android.live.broadcast.preview.ui;

import O.O;
import X.C05B4;
import X.C05B6;
import X.C13472058x;
import X.C1408750mec;
import X.C1440730nUC;
import X.C1441190nUw;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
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
import androidx.fragment.app.DialogFragment;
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
public abstract class AbsLiveVisibilityDialog extends LiveDialogFragment {
    public static final C1440730nUC Companion = new Object() { // from class: X.0nUC
    };
    public final CompositeDisposable compositeDisposable;
    public final String logTag;
    public final Function2<Integer, StartLiveVisibilityItemView, Unit> mItemClickListener;
    public final Function1<Integer, Unit> mItemEditClickListener;
    public View mRootView;
    public final Map<Integer, StartLiveVisibilityItemView> mSettingItemMap;
    public final Map<Integer, String> mSettingItemUserCountSuffixMap;
    public final Map<Integer, String> mSettingItemUserNameSuffixMap;
    public final Map<Integer, String> mSettingItemUserSubTitleMap;
    public final Lazy settingItemAllowList$delegate;
    public final Lazy settingItemFan$delegate;
    public final Lazy settingItemFriends$delegate;
    public final Lazy settingItemPaidLive$delegate;
    public final Lazy settingItemPublic$delegate;
    public final Lazy settingItemSomeCan$delegate;
    public final Lazy settingItemSomeNotCan$delegate;
    public Disposable showLimitFragmentDisposable;

    public abstract DialogFragment createStreamAllowlistDialog(StartLiveVisibilityContext startLiveVisibilityContext, boolean z);

    public abstract boolean getMIsSecretUser();

    public abstract InterfaceC1162204Zt<Integer> getSelectedStartLiveVisibility();

    public abstract StartLiveVisibilityContext getVisibilityContext();

    public abstract Boolean hasCreatePaidLivePermission();

    public abstract Integer paidLiveType();

    public abstract void postOpenPaidLivePanelEvent(String str, String str2);

    public abstract void sendOnResumeLog(Map<Integer, StartLiveVisibilityItemView> map, String str);

    public abstract void sendVisibleRangeSettingClickLog(String str, String str2);

    public abstract void setMIsSecretUser(boolean z);

    public abstract void setSelectedStartLiveVisibility(InterfaceC1162204Zt<Integer> interfaceC1162204Zt);

    public abstract void setVisibilityContext(StartLiveVisibilityContext startLiveVisibilityContext);

    /* renamed from: com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog$showChooseLimitDialog$1, reason: invalid class name */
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

    private final StartLiveVisibilityItemView getSettingItemAllowList() {
        return (StartLiveVisibilityItemView) this.settingItemAllowList$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemFan() {
        return (StartLiveVisibilityItemView) this.settingItemFan$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemFriends() {
        return (StartLiveVisibilityItemView) this.settingItemFriends$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemPaidLive() {
        return (StartLiveVisibilityItemView) this.settingItemPaidLive$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemPublic() {
        return (StartLiveVisibilityItemView) this.settingItemPublic$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemSomeCan() {
        return (StartLiveVisibilityItemView) this.settingItemSomeCan$delegate.getValue();
    }

    private final StartLiveVisibilityItemView getSettingItemSomeNotCan() {
        return (StartLiveVisibilityItemView) this.settingItemSomeNotCan$delegate.getValue();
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

    public final String getMCurrentUserId() {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Map<Integer, StartLiveVisibilityItemView> map = this.mSettingItemMap;
        String mCurrentUserId = getMCurrentUserId();
        Intrinsics.checkNotNullExpressionValue(mCurrentUserId, "<get-mCurrentUserId>(...)");
        sendOnResumeLog(map, mCurrentUserId);
    }

    public final void logPaidLiveEntranceClick() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_paid_click", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", getMCurrentUserId()), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
    }

    public final void refreshSetStatus() {
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null) {
            int iIntValue = selectedStartLiveVisibility.getValue().intValue();
            for (Map.Entry<Integer, StartLiveVisibilityItemView> entry : this.mSettingItemMap.entrySet()) {
                boolean z = true;
                if (entry.getKey().intValue() == -2) {
                    if (3 != iIntValue && 5 != iIntValue && 2 != iIntValue) {
                        z = false;
                    }
                    entry.getValue().setSelect(z);
                    entry.getValue().setTitleSuffix(iIntValue);
                } else {
                    StartLiveVisibilityItemView value = entry.getValue();
                    if (entry.getKey().intValue() != iIntValue) {
                        z = false;
                    }
                    value.setSelect(z);
                }
            }
        }
    }

    public AbsLiveVisibilityDialog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsLiveVisibilityDialog[");
        sb.append(hashCode());
        sb.append(']');
        this.logTag = StringBuilderCache.release(sb);
        this.compositeDisposable = new CompositeDisposable();
        this.mSettingItemMap = new LinkedHashMap();
        this.mSettingItemUserNameSuffixMap = new LinkedHashMap();
        this.mSettingItemUserCountSuffixMap = new LinkedHashMap();
        this.mSettingItemUserSubTitleMap = new LinkedHashMap();
        this.settingItemPublic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 176));
        this.settingItemFan$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 173));
        this.settingItemFriends$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 174));
        this.settingItemAllowList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 172));
        this.settingItemSomeCan$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 177));
        this.settingItemSomeNotCan$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 178));
        this.settingItemPaidLive$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 175));
        this.mItemClickListener = new ALambdaS967S0100000_30(this, 32);
        this.mItemEditClickListener = new ALambdaS914S0100000_30(this, 206);
    }

    public final void initItemMap() {
        AbsLiveVisibilityDialog absLiveVisibilityDialog = this;
        absLiveVisibilityDialog.mSettingItemMap.clear();
        Integer value = C05B4.LIZ.getValue();
        if (value != null) {
            if (value.intValue() == 0) {
                absLiveVisibilityDialog.dismiss();
                return;
            }
            if (value.intValue() == 1) {
                initItemMap$addDefaultItem(absLiveVisibilityDialog);
                addItem$default(absLiveVisibilityDialog, absLiveVisibilityDialog.mSettingItemMap, 4, absLiveVisibilityDialog.getSettingItemSomeNotCan(), false, 4, null);
            } else if (value.intValue() == 2) {
                initItemMap$addDefaultItem(absLiveVisibilityDialog);
                addItem$default(absLiveVisibilityDialog, absLiveVisibilityDialog.mSettingItemMap, 3, absLiveVisibilityDialog.getSettingItemSomeCan(), false, 4, null);
                Map<Integer, StartLiveVisibilityItemView> map = absLiveVisibilityDialog.mSettingItemMap;
                StartLiveVisibilityItemView settingItemSomeNotCan = absLiveVisibilityDialog.getSettingItemSomeNotCan();
                absLiveVisibilityDialog = absLiveVisibilityDialog;
                addItem$default(absLiveVisibilityDialog, map, 4, settingItemSomeNotCan, false, 4, null);
            } else if (value.intValue() == 3 || value.intValue() == 4) {
                initItemMap$addDefaultItem(absLiveVisibilityDialog);
                addItem$default(absLiveVisibilityDialog, absLiveVisibilityDialog.mSettingItemMap, -2, absLiveVisibilityDialog.getSettingItemAllowList(), false, 4, null);
                Map<Integer, StartLiveVisibilityItemView> map2 = absLiveVisibilityDialog.mSettingItemMap;
                StartLiveVisibilityItemView settingItemSomeNotCan2 = absLiveVisibilityDialog.getSettingItemSomeNotCan();
                absLiveVisibilityDialog = absLiveVisibilityDialog;
                addItem$default(absLiveVisibilityDialog, map2, 4, settingItemSomeNotCan2, false, 4, null);
            }
        }
        if (Intrinsics.areEqual(absLiveVisibilityDialog.hasCreatePaidLivePermission(), Boolean.TRUE) && C1408750mec.LIZ.getValue().booleanValue()) {
            addItem$default(absLiveVisibilityDialog, absLiveVisibilityDialog.mSettingItemMap, 7, absLiveVisibilityDialog.getSettingItemPaidLive(), false, 4, null);
        }
        absLiveVisibilityDialog.setRootViewClickListener(absLiveVisibilityDialog.mSettingItemMap, absLiveVisibilityDialog.mItemClickListener);
        StartLiveVisibilityItemView settingItemSomeCan = absLiveVisibilityDialog.getSettingItemSomeCan();
        if (settingItemSomeCan != null) {
            settingItemSomeCan.setOnEditIconClickListener(absLiveVisibilityDialog.mItemEditClickListener);
        }
        StartLiveVisibilityItemView settingItemSomeNotCan3 = absLiveVisibilityDialog.getSettingItemSomeNotCan();
        if (settingItemSomeNotCan3 != null) {
            settingItemSomeNotCan3.setOnEditIconClickListener(absLiveVisibilityDialog.mItemEditClickListener);
        }
        String str = absLiveVisibilityDialog.logTag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initItem map done,size:");
        sb.append(absLiveVisibilityDialog.mSettingItemMap.size());
        sb.append(",group:");
        sb.append(value);
        ALogger.d(str, StringBuilderCache.release(sb));
    }

    public final void initSuffixStringMap() {
        String strC;
        String strLIZIZ;
        StartLiveVisibilityContext visibilityContext = getVisibilityContext();
        if (visibilityContext != null) {
            User user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) visibilityContext.rl1().getValue());
            String strC2 = null;
            if (user != null) {
                strC = user.getNickName();
            } else {
                strC = null;
            }
            User user2 = (User) CollectionsKt___CollectionsKt.firstOrNull((List) visibilityContext.tl1().getValue());
            if (user2 != null) {
                strC2 = user2.getNickName();
            }
            if (strC != null) {
                try {
                    if (lengthWithChinese(strC) > 12) {
                        new StringBuilder();
                        String strSubstring = strC.substring(0, 6);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        strC = O.C(strSubstring, "...");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.abs61", "insufstrma", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(this.logTag, "initSuffixStringMap lengthCheck error,skip", e);
                }
            }
            if (strC2 != null && lengthWithChinese(strC2) > 12) {
                new StringBuilder();
                String strSubstring2 = strC2.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                strC2 = O.C(strSubstring2, "...");
            }
            this.mSettingItemUserNameSuffixMap.put(-2, C1621630sBy.LJJIII(R.string.__res_0x7f11b040));
            this.mSettingItemUserNameSuffixMap.put(3, strC);
            this.mSettingItemUserNameSuffixMap.put(4, strC2);
            this.mSettingItemUserCountSuffixMap.put(-2, "");
            this.mSettingItemUserCountSuffixMap.put(3, String.valueOf(visibilityContext.sl1().getValue().intValue()));
            this.mSettingItemUserCountSuffixMap.put(4, String.valueOf(visibilityContext.ul1().getValue().intValue()));
            Map<Integer, String> map = this.mSettingItemUserSubTitleMap;
            Integer numPaidLiveType = paidLiveType();
            if (numPaidLiveType != null && numPaidLiveType.intValue() == 1) {
                strLIZIZ = C05B6.LIZ.getValue().LIZ();
            } else {
                strLIZIZ = C05B6.LIZ.getValue().LIZIZ();
            }
            map.put(7, strLIZIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        setShouldUseNewPanel(true);
    }

    public static final void initItemMap$addDefaultItem(AbsLiveVisibilityDialog absLiveVisibilityDialog) {
        if (!absLiveVisibilityDialog.getMIsSecretUser()) {
            addItem$default(absLiveVisibilityDialog, absLiveVisibilityDialog.mSettingItemMap, 0, absLiveVisibilityDialog.getSettingItemPublic(), false, 4, null);
        } else {
            absLiveVisibilityDialog.addItem(absLiveVisibilityDialog.mSettingItemMap, 1, absLiveVisibilityDialog.getSettingItemFan(), absLiveVisibilityDialog.getMIsSecretUser());
        }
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

    private final void setRootViewClickListener(Map<Integer, StartLiveVisibilityItemView> map, Function2<? super Integer, ? super StartLiveVisibilityItemView, Unit> function2) {
        for (Map.Entry<Integer, StartLiveVisibilityItemView> entry : map.entrySet()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(entry.getValue(), new ACListenerS16S0200000_2(function2, entry, 62));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Observable<Integer> observableOnValueChanged;
        Observable<Integer> observableOnValueChanged2;
        Integer value;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null && (observableOnValueChanged2 = selectedStartLiveVisibility.onValueChanged()) != null) {
            InterfaceC1162204Zt<Integer> selectedStartLiveVisibility2 = getSelectedStartLiveVisibility();
            if (selectedStartLiveVisibility2 != null) {
                value = selectedStartLiveVisibility2.getValue();
            } else {
                value = null;
            }
            Observable<Integer> observableStartWith = observableOnValueChanged2.startWith((Observable<Integer>) value);
            if (observableStartWith != null && (disposableSubscribe = observableStartWith.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 207), 122))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            }
        }
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility3 = getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility3 != null && (observableOnValueChanged = selectedStartLiveVisibility3.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 208), 122));
        }
        StartLiveVisibilityContext visibilityContext = getVisibilityContext();
        if (visibilityContext != null) {
            Disposable disposableSubscribe2 = visibilityContext.rl1().onValueChanged().startWith((Observable<List<User>>) visibilityContext.rl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 209), 122));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.compositeDisposable);
            }
            Disposable disposableSubscribe3 = visibilityContext.tl1().onValueChanged().startWith((Observable<List<User>>) visibilityContext.tl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 210), 122));
            if (disposableSubscribe3 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.compositeDisposable);
            }
            Disposable disposableSubscribe4 = ((InterfaceC1616790s4A) visibilityContext.S.LIZ(visibilityContext, StartLiveVisibilityContext.T[24])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 211), 122));
            if (disposableSubscribe4 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.compositeDisposable);
            }
        }
    }

    public final boolean showChooseLimitDialog(int i, Function0<Unit> function0) {
        DialogFragment dialogFragmentCreateStreamAllowlistDialog;
        String str = this.logTag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to show LimitDialog for [");
        sb.append(i);
        sb.append(']');
        ALogger.d(str, StringBuilderCache.release(sb));
        Integer num = 77;
        if (i != -2) {
            if (i != 3) {
                if (i == 4) {
                    num = 79;
                    C1441190nUw c1441190nUw = ChooseLimitUserRootFragment.Companion;
                    StartLiveVisibilityContext visibilityContext = getVisibilityContext();
                    int iIntValue = num.intValue();
                    boolean mIsSecretUser = getMIsSecretUser();
                    c1441190nUw.getClass();
                    dialogFragmentCreateStreamAllowlistDialog = C1441190nUw.LIZ(visibilityContext, iIntValue, mIsSecretUser, null);
                }
                String str2 = this.logTag;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showChooseLimitDialog: invalid selectedType:[");
                sb2.append(i);
                sb2.append(']');
                ALogger.e(str2, StringBuilderCache.release(sb2));
                return false;
            }
            C1441190nUw c1441190nUw2 = ChooseLimitUserRootFragment.Companion;
            StartLiveVisibilityContext visibilityContext2 = getVisibilityContext();
            int iIntValue2 = num.intValue();
            boolean mIsSecretUser2 = getMIsSecretUser();
            c1441190nUw2.getClass();
            dialogFragmentCreateStreamAllowlistDialog = C1441190nUw.LIZ(visibilityContext2, iIntValue2, mIsSecretUser2, null);
        } else {
            dialogFragmentCreateStreamAllowlistDialog = createStreamAllowlistDialog(getVisibilityContext(), getMIsSecretUser());
        }
        if (dialogFragmentCreateStreamAllowlistDialog != null) {
            if (getContext() instanceof FragmentActivity) {
                C13472058x c13472058x = LiveDialogFragment.Companion;
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c13472058x.getClass();
                C13472058x.LIZ((FragmentActivity) context, dialogFragmentCreateStreamAllowlistDialog);
                function0.invoke();
                String str3 = this.logTag;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("show LimitDialog for [");
                sb3.append(i);
                sb3.append("] success ,dialog type:");
                sb3.append(num);
                ALogger.d(str3, StringBuilderCache.release(sb3));
                return true;
            }
            String str4 = this.logTag;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("showChooseLimitDialog: error context[");
            sb4.append(getContext());
            sb4.append("] is not FragmentActivity");
            ALogger.e(str4, StringBuilderCache.release(sb4));
        }
        String str22 = this.logTag;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("showChooseLimitDialog: invalid selectedType:[");
        sb22.append(i);
        sb22.append(']');
        ALogger.e(str22, StringBuilderCache.release(sb22));
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38a6, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void addItem(Map<Integer, StartLiveVisibilityItemView> map, int i, StartLiveVisibilityItemView startLiveVisibilityItemView, boolean z) {
        boolean z2;
        if (startLiveVisibilityItemView == null) {
            return;
        }
        map.put(Integer.valueOf(i), startLiveVisibilityItemView);
        UtilityKotlinExtentionsKt.LJIL(startLiveVisibilityItemView);
        String str = this.mSettingItemUserNameSuffixMap.get(Integer.valueOf(i));
        String str2 = this.mSettingItemUserCountSuffixMap.get(Integer.valueOf(i));
        String str3 = this.mSettingItemUserSubTitleMap.get(Integer.valueOf(i));
        Integer numPaidLiveType = paidLiveType();
        if (numPaidLiveType != null && numPaidLiveType.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        startLiveVisibilityItemView.E1(i, str, str2, z, z2);
        startLiveVisibilityItemView.setSubTitleOrGone(str3);
    }

    public static /* synthetic */ void addItem$default(AbsLiveVisibilityDialog absLiveVisibilityDialog, Map map, int i, StartLiveVisibilityItemView startLiveVisibilityItemView, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            absLiveVisibilityDialog.addItem(map, i, startLiveVisibilityItemView, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItem");
    }
}
