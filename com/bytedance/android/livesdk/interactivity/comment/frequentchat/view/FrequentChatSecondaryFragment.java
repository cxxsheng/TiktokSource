package com.bytedance.android.livesdk.interactivity.comment.frequentchat.view;

import X.AbstractC1582200rAN;
import X.C0UIE;
import X.C0XNL;
import X.C1303204wd;
import X.C1472090oIm;
import X.C1483580obJ;
import X.C1576230r0k;
import X.C1577630r30;
import X.C1582890rBU;
import X.C1583280rC7;
import X.C1583980rDF;
import X.C1584370rDs;
import X.C1584390rDu;
import X.C1584410rDw;
import X.C1584440rDz;
import X.C1585130rF6;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2443709b6;
import X.C2581809xN;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1581650r9U;
import X.InterfaceC1584400rDv;
import Y.ACListenerS32S0200000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS69S0100000_32;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.common.keyboard.KeyBoardObservable;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.interactivity.api.IExpressionService;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.api.FrequentChatApi;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatSubPanelSource;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.ALambdaS208S1100000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class FrequentChatSecondaryFragment extends AbsLiveInputSecondaryFragment {
    public static final C1584440rDz Companion = new Object() { // from class: X.0rDz
    };
    public View bottomArea;
    public final InterfaceC1584400rDv callback;
    public TextView cancelBtn;
    public final CompositeDisposable cd;
    public int curEditTextLength;
    public int curKeyboardHeight;
    public final long editChatId;
    public EditText editTextView;
    public View emojiEntrance;
    public View emojiEntranceContainer;
    public FrameLayout emojiPanelContainer;
    public View hideKeyBoardArea;
    public FrameLayout inputEditTextContainer;
    public final C1584390rDu keyBoardObserver;
    public final boolean needControlHeight;
    public final String originContent;
    public final FrequentChatSubPanelSource originSource;
    public final AbstractC1582200rAN panelBridge;
    public TextView panelTitle;
    public View recommendChatContainer;
    public final List<String> recommendChatList;
    public RecyclerView recommendChatListView;
    public View recommendChatTitle;
    public View rootView;
    public TextView saveBtn;
    public final FrequentChatSecondaryFragment$textWatcher$1 textWatcher;
    public final int topHeight;

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/comment/frequentchat/view/FrequentChatSecondaryFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FrequentChatSecondaryFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public String getTAG() {
        return "FrequentChatSecondaryFragment";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public boolean getNeedControlHeight() {
        return this.needControlHeight;
    }

    private final int getCurKeyboardHeight() {
        int i = this.curKeyboardHeight;
        if (i <= 0) {
            return this.panelBridge.LJJJIL();
        }
        return i;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment
    public int getPageHeight() {
        return this.topHeight + getEmojiEntranceHeight() + getCurKeyboardHeight();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.cd.clear();
    }

    public final void backToMainPage() {
        KeyBoardObservable keyBoardObservable;
        MeasureLinearLayout measureLinearLayoutLJJJJJ = this.panelBridge.LJJJJJ();
        if (measureLinearLayoutLJJJJJ != null && (keyBoardObservable = measureLinearLayoutLJJJJJ.getKeyBoardObservable()) != null) {
            keyBoardObservable.unRegister(this.keyBoardObserver);
        }
        tryHideSoftKeyBoard();
        this.panelBridge.LJJI(InputDialogFragmentSwitchType.NONE, this);
    }

    public final void deleteEmoji() {
        EditText editText = this.editTextView;
        if (editText == null) {
            return;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
    }

    public final String getEditStatus() {
        int i = C0UIE.LIZ[this.originSource.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return "revise";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "first";
    }

    public final void hideBottomArea() {
        FrameLayout frameLayout = this.emojiPanelContainer;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
        }
        View view = this.recommendChatContainer;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        View view2 = this.emojiEntranceContainer;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIL(view2);
        }
        View view3 = this.emojiEntrance;
        if (view3 != null) {
            view3.setSelected(false);
        }
    }

    public final void sendLiveInputEvent() {
        RxBus.LIZJ().LIZ(new C1483580obJ(getPageHeight(), true));
    }

    public final void tryHideSoftKeyBoard() {
        EditText editText;
        Context contextLJJIJL = this.panelBridge.LJJIJL();
        if (contextLJJIJL == null || (editText = this.editTextView) == null) {
            return;
        }
        C1303204wd.LIZ(contextLJJIJL, editText);
    }

    public final void tryShowSoftKeyBoard() {
        EditText editText;
        Context contextLJJIJL = this.panelBridge.LJJIJL();
        if (contextLJJIJL == null || (editText = this.editTextView) == null) {
            return;
        }
        C1303204wd.LIZIZ(contextLJJIJL, editText);
    }

    private final int getEmojiEntranceHeight() {
        Integer numValueOf;
        View view = this.emojiEntranceContainer;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.emojiEntranceContainer;
            if (view2 == null) {
                return 0;
            }
            numValueOf = Integer.valueOf(view2.getHeight());
        } else {
            numValueOf = 0;
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public final boolean canBeSaved() {
        Editable text;
        EditText editText = this.editTextView;
        if (editText == null || (text = editText.getText()) == null || Intrinsics.areEqual(this.originContent, text.toString()) || (this.originSource == FrequentChatSubPanelSource.EDIT && text.length() == 0)) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        KeyBoardObservable keyBoardObservable;
        super.onResume();
        if (this.originSource == FrequentChatSubPanelSource.ADD) {
            showRecommendPanel();
            sendLiveInputEvent();
        } else {
            hideBottomArea();
            final EditText editText = this.editTextView;
            if (editText != null) {
                TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.04r2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            editText.requestFocus();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.v.FrequentChatSecondaryFragment$onResume$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("InputPanelV3", e);
                        }
                    }
                });
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04r1
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        final FrequentChatSecondaryFragment frequentChatSecondaryFragment = this;
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.04r0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Window window;
                                if (!frequentChatSecondaryFragment.isAdded()) {
                                    return;
                                }
                                FragmentActivity activity = frequentChatSecondaryFragment.getActivity();
                                if (activity != null && (window = activity.getWindow()) != null) {
                                    window.setSoftInputMode(48);
                                }
                                frequentChatSecondaryFragment.tryShowSoftKeyBoard();
                                frequentChatSecondaryFragment.sendLiveInputEvent();
                            }
                        }, 100L);
                        editText.setOnFocusChangeListener(null);
                    }
                });
            }
        }
        MeasureLinearLayout measureLinearLayoutLJJJJJ = this.panelBridge.LJJJJJ();
        if (measureLinearLayoutLJJJJJ != null && (keyBoardObservable = measureLinearLayoutLJJJJJ.getKeyBoardObservable()) != null) {
            keyBoardObservable.register(this.keyBoardObserver);
        }
    }

    public final void showEmojiPanel() {
        FrameLayout frameLayout = this.emojiPanelContainer;
        if (frameLayout != null) {
            LayoutParamExtensionsKt.LJIIJ(frameLayout, getCurKeyboardHeight());
        }
        FrameLayout frameLayout2 = this.emojiPanelContainer;
        if (frameLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout2);
        }
        View view = this.emojiEntranceContainer;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        View view2 = this.recommendChatContainer;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
    }

    public final void showRecommendPanel() {
        View view = this.recommendChatContainer;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, getCurKeyboardHeight());
        }
        View view2 = this.emojiEntrance;
        if (view2 != null) {
            view2.setSelected(false);
        }
        View view3 = this.emojiEntranceContainer;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view3);
        }
        FrameLayout frameLayout = this.emojiPanelContainer;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
        }
        View view4 = this.recommendChatContainer;
        if (view4 != null) {
            UtilityKotlinExtentionsKt.LJIL(view4);
        }
    }

    public final void trySaveChatContent() {
        Editable text;
        String string;
        Context contextLJJIJL;
        EditText editText = this.editTextView;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null || (contextLJJIJL = this.panelBridge.LJJIJL()) == null) {
            return;
        }
        if (this.callback.LJJIJIL(string)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SaveRepeatedChatConfirmDialog(contextLJJIJL, new ALambdaS863S0100000_32(this, 244), new ALambdaS208S1100000_32(this, string, 1)));
        } else {
            saveChatContent(string);
        }
    }

    private final void initRecommendChatList() {
        Context contextLJJIJL;
        Observable<C941030aUE<C2581809xN>> recommendChat;
        Disposable disposableSubscribe;
        RecyclerView recyclerView = this.recommendChatListView;
        if (recyclerView == null) {
            return;
        }
        AbstractC1582200rAN abstractC1582200rAN = this.panelBridge;
        if (abstractC1582200rAN != null) {
            contextLJJIJL = abstractC1582200rAN.LJJIJL();
        } else {
            contextLJJIJL = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(contextLJJIJL, 1, false));
        recyclerView.addItemDecoration(new C1472090oIm(1, C1621630sBy.LIZJ(12.0f), true));
        recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.0Uuh
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.recommendChatList.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d42d3, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Ug8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.vi__res_0x7f0a8d41);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                textView.setText(this.a.recommendChatList.get(i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS32S0200000_19(this.a, textView, 0));
            }
        });
        FrequentChatApi.LIZ.getClass();
        FrequentChatApi frequentChatApiLIZ = C1584410rDw.LIZ();
        if (frequentChatApiLIZ != null && (recommendChat = frequentChatApiLIZ.getRecommendChat(this.panelBridge.LJJJJIZL())) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = recommendChat.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS505S0200000_32(this, recyclerView, 192), 18), new AConsumerS106S0100000_19((Function1) AFLambdaS390S0000000_32.get$arr$(261), 18))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
            }
        }
    }

    public final void updateRecordKeyboardHeight(int i) {
        this.curKeyboardHeight = i;
    }

    public final void saveChatContent(String str) {
        int i = C0UIE.LIZ[this.originSource.ordinal()];
        if (i != 1) {
            if (i == 2) {
                trySaveEditChat(str);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        trySaveAddChat(str);
    }

    private final View initEmojiPanel(FrameLayout frameLayout) {
        Context contextLJJIJL = this.panelBridge.LJJIJL();
        if (contextLJJIJL == null) {
            return null;
        }
        View viewCreateExpressionPanelV3 = ((IExpressionService) ServiceManager.LJIIJ(IExpressionService.class)).createExpressionPanelV3(contextLJJIJL, new C1583980rDF(true, false, false, false, new InterfaceC1581650r9U() { // from class: X.0rDr
            @Override // X.InterfaceC1581650r9U
            public final void LIZJ(String str, String str2) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LIZLLL(IActivityEmoji iActivityEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJFF(FusionEmoji fusionEmoji) {
            }

            @Override // X.InterfaceC1581650r9U
            public final /* synthetic */ void LJI(String str) {
            }

            @Override // X.InterfaceC1581650r9U
            public final void dismissDialog() {
            }

            @Override // X.InterfaceC1581650r9U
            public final void sendMsg() {
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZ() {
                this.LIZ.deleteEmoji();
            }

            @Override // X.InterfaceC1581650r9U
            public final Object LJ() {
                return this.LIZ.panelBridge.LJJIL();
            }

            @Override // X.InterfaceC1581650r9U
            public final void LIZIZ(BaseEmoji baseEmoji, String str) {
                this.LIZ.selectEmoji(baseEmoji, str);
            }
        }));
        frameLayout.addView(viewCreateExpressionPanelV3);
        return viewCreateExpressionPanelV3;
    }

    private final void trySaveAddChat(String str) {
        Observable<C941030aUE<C2443709b6>> observableAddFrequentChat;
        Disposable disposableSubscribe;
        FrequentChatApi.LIZ.getClass();
        FrequentChatApi frequentChatApiLIZ = C1584410rDw.LIZ();
        if (frequentChatApiLIZ != null && (observableAddFrequentChat = frequentChatApiLIZ.addFrequentChat(this.panelBridge.LJJJJIZL(), str)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableAddFrequentChat.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS157S1100000_32(this, str, 10), 18), new AConsumerS106S0100000_19((Function1) new ALambdaS916S0100000_32(this, 677), 18))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
                this.callback.LJIL(true);
            }
        }
    }

    private final void trySaveEditChat(String str) {
        Observable<C941030aUE<Object>> observableUpdateFrequentChat;
        Disposable disposableSubscribe;
        FrequentChatApi.LIZ.getClass();
        FrequentChatApi frequentChatApiLIZ = C1584410rDw.LIZ();
        if (frequentChatApiLIZ != null && (observableUpdateFrequentChat = frequentChatApiLIZ.updateFrequentChat(this.panelBridge.LJJJJIZL(), this.editChatId, str)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableUpdateFrequentChat.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS157S1100000_32(this, str, 11), 18), new AConsumerS106S0100000_19((Function1) new ALambdaS916S0100000_32(this, 678), 18))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
                this.callback.LJIL(true);
            }
        }
    }

    public final void selectEmoji(BaseEmoji baseEmoji, String str) {
        EditText editText = this.editTextView;
        if (editText == null || baseEmoji == null) {
            return;
        }
        int i = this.curEditTextLength + 1;
        Integer num = C1583280rC7.LJI;
        if (i > num.intValue()) {
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a83, num));
            return;
        }
        if (TextUtils.isEmpty(baseEmoji.getDescription())) {
            return;
        }
        int selectionStart = editText.getSelectionStart();
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String description = baseEmoji.getDescription();
        LivePortraitInputDialogV3.Companion.getClass();
        text.insert(selectionStart, C1585130rF6.LJI(description, C1576230r0k.LIZ()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        EditText editText;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int i2 = C0UIE.LIZ[this.originSource.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = R.string.__res_0x7f113335;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R.string.__res_0x7f113334;
        }
        TextView textView = this.panelTitle;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(i));
        }
        if (this.originSource == FrequentChatSubPanelSource.EDIT && (editText = this.editTextView) != null) {
            editText.setText(this.originContent);
            editText.setSelection(editText.length());
        }
        FrameLayout frameLayout = this.inputEditTextContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 732));
        }
        EditText editText2 = this.editTextView;
        if (editText2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editText2, new ACListenerS40S0100000_2(this, 733));
        }
        TextView textView2 = this.cancelBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment.onViewCreated.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass4.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view2) {
                    String simpleName;
                    try {
                        if (FrequentChatSecondaryFragment.this.canBeSaved()) {
                            Context contextLJJIJL = FrequentChatSecondaryFragment.this.panelBridge.LJJIJL();
                            if (contextLJJIJL != null && !FrequentChatSecondaryFragment.this.callback.LJJJJI()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new QuitSubPanelConfirmDialog(contextLJJIJL, new ALambdaS863S0100000_32(FrequentChatSecondaryFragment.this, 242), new ALambdaS863S0100000_32(FrequentChatSecondaryFragment.this, 243)));
                                C1577630r30.LIZ("livesdk_common_comment_edit_cancel_popup_show", Boolean.valueOf(FrequentChatSecondaryFragment.this.panelBridge.LJJJLZIJ()), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("edit_status", FrequentChatSecondaryFragment.this.getEditStatus())));
                            }
                            if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass4.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                                return;
                            }
                            return;
                        }
                        FrequentChatSecondaryFragment.this.backToMainPage();
                        if (!ReplayContext.LJFF.LIZIZ) {
                            return;
                        } else {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.v.FrequentChatSecondaryFragment$onViewCreated$4", "com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatSecondaryFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                    C1577630r30.LIZ("livesdk_common_comment_edit_panel_click", Boolean.valueOf(FrequentChatSecondaryFragment.this.panelBridge.LJJJLZIJ()), MapsKt__MapsKt.mapOf(TuplesKt.to("status", "cancel"), TuplesKt.to("edit_status", FrequentChatSecondaryFragment.this.getEditStatus())));
                }
            });
        }
        View view2 = this.emojiEntrance;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 734));
        }
        View view3 = this.hideKeyBoardArea;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 735));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c65, viewGroup, false);
        FrameLayout inputContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hhx);
        this.inputEditTextContainer = inputContainer;
        this.cancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b5b);
        this.saveBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u_6_res_0x7f0a8bd1);
        this.panelTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        int i = C1584370rDs.LIZ;
        Context contextLJJIJL = this.panelBridge.LJJIJL();
        FrequentChatSecondaryFragment$textWatcher$1 frequentChatSecondaryFragment$textWatcher$1 = this.textWatcher;
        Intrinsics.checkNotNullParameter(inputContainer, "inputContainer");
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IExpressionService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        GradientEditText gradientEditTextCreateEmojiEditText = ((IExpressionService) iServiceLJIIJ).createEmojiEditText(contextLJJIJL, C1584370rDs.LIZ);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gradientEditTextCreateEmojiEditText, layoutParams);
        gradientEditTextCreateEmojiEditText.setImeOptions(268435460);
        gradientEditTextCreateEmojiEditText.setInputType(1);
        gradientEditTextCreateEmojiEditText.setLineSpacing(C1621630sBy.LIZJ(3.0f), gradientEditTextCreateEmojiEditText.getLineSpacingMultiplier());
        gradientEditTextCreateEmojiEditText.setTextAlignment(5);
        gradientEditTextCreateEmojiEditText.setInputType(131072);
        gradientEditTextCreateEmojiEditText.setSingleLine(false);
        gradientEditTextCreateEmojiEditText.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06208b));
        gradientEditTextCreateEmojiEditText.setTextSize(1, 15.0f);
        gradientEditTextCreateEmojiEditText.setPadding(0, 0, 0, 0);
        gradientEditTextCreateEmojiEditText.setHorizontallyScrolling(false);
        gradientEditTextCreateEmojiEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0rDy
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        gradientEditTextCreateEmojiEditText.setBackground(null);
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(gradientEditTextCreateEmojiEditText, Integer.valueOf(R.drawable.__res_0x7f086706));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.uti.fre22", "inedte", "java/lang/Exception", ProfileManager.VERSION);
            C1582890rBU.LIZ(e, "V3 emoji key board mCursorDrawableRes");
        }
        gradientEditTextCreateEmojiEditText.addTextChangedListener(frequentChatSecondaryFragment$textWatcher$1);
        gradientEditTextCreateEmojiEditText.setHintTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d5c));
        gradientEditTextCreateEmojiEditText.setHint(R.string.__res_0x7f113325);
        inputContainer.addView(gradientEditTextCreateEmojiEditText);
        this.editTextView = gradientEditTextCreateEmojiEditText;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hl__res_0x7f0a352c);
        this.emojiPanelContainer = frameLayout;
        initEmojiPanel(frameLayout);
        this.emojiEntrance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hl__res_0x7f0a352e);
        this.hideKeyBoardArea = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.km8);
        this.emojiEntranceContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hl__res_0x7f0a352f);
        this.bottomArea = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bsm);
        this.recommendChatContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vk6);
        this.recommendChatListView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vk7);
        if (this.originSource == FrequentChatSubPanelSource.ADD) {
            initRecommendChatList();
        }
        this.recommendChatTitle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vk8);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0rDu] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment$textWatcher$1] */
    public FrequentChatSecondaryFragment(AbstractC1582200rAN panelBridge, InterfaceC1584400rDv callback, FrequentChatSubPanelSource originSource, long j, String originContent) {
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(originSource, "originSource");
        Intrinsics.checkNotNullParameter(originContent, "originContent");
        this.panelBridge = panelBridge;
        this.callback = callback;
        this.originSource = originSource;
        this.editChatId = j;
        this.originContent = originContent;
        this.cd = new CompositeDisposable();
        this.recommendChatList = new ArrayList();
        this.topHeight = UtilityKotlinExtentionsKt.LJIIJ(144);
        this.keyBoardObserver = new KeyBoardObserver() { // from class: X.0rDu
            @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
            public final void updateSoftKeyboardState(boolean z, int i) {
                View view = this.a.emojiEntrance;
                if (view == null) {
                    return;
                }
                if (z && i < (ScreenUtils.getScreenHeight() * 2) / 3) {
                    this.a.updateRecordKeyboardHeight(i);
                }
                if (view.isSelected()) {
                    if (!z) {
                        this.a.showEmojiPanel();
                    }
                } else if (z) {
                    this.a.hideBottomArea();
                } else {
                    this.a.showRecommendPanel();
                }
                this.a.sendLiveInputEvent();
            }
        };
        this.textWatcher = new TextWatcher() { // from class: com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment$textWatcher$1
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int iLIZ;
                boolean zCanBeSaved = this.a.canBeSaved();
                if (zCanBeSaved) {
                    iLIZ = ResCacheOpt.LIZ(R.color.__res_0x7f061f5e, AFLambdaS326S0000000_28.get$arr$(11));
                } else {
                    iLIZ = ResCacheOpt.LIZ(R.color.__res_0x7f061d5c, AFLambdaS326S0000000_28.get$arr$(12));
                }
                TextView textView = this.a.saveBtn;
                if (textView != null) {
                    textView.setTextColor(iLIZ);
                }
                if (zCanBeSaved) {
                    FrequentChatSecondaryFragment frequentChatSecondaryFragment = this.a;
                    TextView textView2 = frequentChatSecondaryFragment.saveBtn;
                    if (textView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS69S0100000_32(frequentChatSecondaryFragment, 12));
                    }
                } else {
                    TextView textView3 = this.a.saveBtn;
                    if (textView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, null);
                    }
                }
                FrequentChatSecondaryFragment frequentChatSecondaryFragment2 = this.a;
                EditText editText = frequentChatSecondaryFragment2.editTextView;
                if (editText != null) {
                    frequentChatSecondaryFragment2.curEditTextLength = C1583280rC7.LIZJ(editText, false);
                }
            }
        };
        this.needControlHeight = true;
    }
}
