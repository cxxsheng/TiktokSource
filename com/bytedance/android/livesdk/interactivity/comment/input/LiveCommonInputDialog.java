package com.bytedance.android.livesdk.interactivity.comment.input;

import O.O;
import X.AbstractC1584510rE6;
import X.AbstractC212611182c;
import X.C07F3;
import X.C1427505ba;
import X.C1483580obJ;
import X.C1582890rBU;
import X.C1584570rEC;
import X.C1584590rEE;
import X.C1584600rEF;
import X.C1584700rEP;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1584170rDY;
import X.InterfaceC1584520rE7;
import X.InterfaceC1584680rEN;
import X.InterfaceC1584690rEO;
import X.InterfaceC1584710rEQ;
import X.InterfaceC1584730rES;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS69S0100000_32;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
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
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.common.keyboard.KeyBoardObservable;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.IExpressionService;
import com.bytedance.android.livesdk.interactivity.api.comment.CommonInputParams;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.comment.input.LiveCommonInputDialog;
import com.bytedance.android.livesdk.interactivity.comment.input.framework.InputPanelLayout;
import com.bytedance.android.livesdk.interactivity.comment.input.framework.PanelType;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class LiveCommonInputDialog extends DialogFragment implements InterfaceC1584730rES {
    public static final C1584700rEP Companion = new Object() { // from class: X.0rEP
    };
    public static final int textEmojiSizeInPx = C1621630sBy.LIZJ(18.0f);
    public InputPanelLayout bottomInputPanelLayout;
    public final TextView.OnEditorActionListener editorActionListener;
    public final C1584600rEF emojiPanelBridge;
    public View emptyView;
    public ImageView iconSwitchEmoji;
    public EditText inputEditText;
    public C1584590rEE inputSizeChecker;
    public final C1427505ba inputWatcher;
    public InterfaceC1584710rEQ onInputListener;
    public final C1584570rEC panelBridge;
    public MeasureLinearLayout rootView;
    public CommonInputParams commonInputParams = new CommonInputParams((String) null, false, (String) null, false, 31);
    public final List<TextWatcher> panelTextWatchers = new ArrayList();

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        unregisterKeyboardListener();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rEC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.05ba] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0rEF] */
    public LiveCommonInputDialog() {
        final ?? r1 = new InterfaceC1584520rE7() { // from class: X.0rEF
            @Override // X.InterfaceC1584520rE7
            public final void dismissDialog() {
                this.LIZ.dismissDialog();
            }

            @Override // X.InterfaceC1584520rE7
            public final void LIZ() {
                KeyEvent keyEvent = new KeyEvent(0, 67);
                EditText editText = this.LIZ.inputEditText;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                    editText = null;
                }
                editText.dispatchKeyEvent(keyEvent);
            }

            @Override // X.InterfaceC1584520rE7
            public final void LIZIZ(BaseEmoji baseEmoji, String str) {
                if (baseEmoji == null) {
                    return;
                }
                C1584590rEE c1584590rEE = this.LIZ.inputSizeChecker;
                EditText editText = null;
                if (c1584590rEE == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputSizeChecker");
                    c1584590rEE = null;
                }
                int i = c1584590rEE.LIZLLL + 1;
                LiveCommonInputDialog liveCommonInputDialog = this.LIZ;
                int i2 = liveCommonInputDialog.commonInputParams.e;
                if (i > i2) {
                    ToastUtil.centerToast(liveCommonInputDialog.getString(R.string.__res_0x7f119a83, Integer.valueOf(i2)), 1);
                    return;
                }
                if (TextUtils.isEmpty(baseEmoji.getDescription())) {
                    return;
                }
                EditText editText2 = this.LIZ.inputEditText;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                    editText2 = null;
                }
                int selectionStart = editText2.getSelectionStart();
                EditText editText3 = this.LIZ.inputEditText;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                } else {
                    editText = editText3;
                }
                Editable text = editText.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                text.insert(selectionStart, C1585130rF6.LJI(baseEmoji.getDescription(), LiveCommonInputDialog.textEmojiSizeInPx));
            }
        };
        this.emojiPanelBridge = r1;
        this.panelBridge = new AbstractC1584510rE6(r1) { // from class: X.0rEC
            @Override // X.AbstractC1584510rE6
            public final void LIZJ() {
            }

            @Override // X.AbstractC1584510rE6
            public final boolean LJ() {
                return this.LIZIZ.commonInputParams.a;
            }

            @Override // X.AbstractC1584510rE6
            public final void LJI() {
                this.LIZIZ.onSendInput();
            }

            @Override // X.AbstractC1584510rE6
            public final int LIZLLL() {
                Integer numLIZ;
                InputPanelLayout inputPanelLayout = this.LIZIZ.bottomInputPanelLayout;
                InputPanelLayout inputPanelLayout2 = null;
                if (inputPanelLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                    inputPanelLayout = null;
                }
                if (inputPanelLayout.getKeyboardHeight() == 0) {
                    if (LJ()) {
                        numLIZ = InterfaceC1584170rDY.LJIIIZ.LIZ();
                    } else {
                        numLIZ = InterfaceC1584170rDY.LJIIJ.LIZ();
                    }
                    Intrinsics.checkNotNull(numLIZ);
                    return numLIZ.intValue();
                }
                InputPanelLayout inputPanelLayout3 = this.LIZIZ.bottomInputPanelLayout;
                if (inputPanelLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                } else {
                    inputPanelLayout2 = inputPanelLayout3;
                }
                return inputPanelLayout2.getKeyboardHeight();
            }

            @Override // X.AbstractC1584510rE6
            public final void LJFF(C1584530rE8 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZIZ.panelTextWatchers.add(listener);
            }
        };
        this.editorActionListener = new TextView.OnEditorActionListener() { // from class: X.0rEH
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                EditText editText = this.a.inputEditText;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                    editText = null;
                }
                Editable text = editText.getText();
                if (text == null || StringsKt__StringsKt.isBlank(text)) {
                    return false;
                }
                this.a.onSendInput();
                return true;
            }
        };
        this.inputWatcher = new TextWatcherAdapter() { // from class: X.05ba
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Iterator<T> it = this.a.panelTextWatchers.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).afterTextChanged(editable);
                }
            }

            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                Iterator<T> it = this.a.panelTextWatchers.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).beforeTextChanged(charSequence, i, i2, i3);
                }
            }

            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                Iterator<T> it = this.a.panelTextWatchers.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).onTextChanged(charSequence, i, i2, i3);
                }
            }
        };
    }

    private final void registerKeyboardListener() {
        MeasureLinearLayout measureLinearLayout = this.rootView;
        InputPanelLayout inputPanelLayout = null;
        if (measureLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            measureLinearLayout = null;
        }
        KeyBoardObservable keyBoardObservable = measureLinearLayout.getKeyBoardObservable();
        InputPanelLayout inputPanelLayout2 = this.bottomInputPanelLayout;
        if (inputPanelLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
        } else {
            inputPanelLayout = inputPanelLayout2;
        }
        keyBoardObservable.register(inputPanelLayout);
        C1582890rBU.LIZIZ("registerKeyboardListener with keyBoardObservable");
    }

    private final void unregisterKeyboardListener() {
        MeasureLinearLayout measureLinearLayout = this.rootView;
        InputPanelLayout inputPanelLayout = null;
        if (measureLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            measureLinearLayout = null;
        }
        KeyBoardObservable keyBoardObservable = measureLinearLayout.getKeyBoardObservable();
        InputPanelLayout inputPanelLayout2 = this.bottomInputPanelLayout;
        if (inputPanelLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
        } else {
            inputPanelLayout = inputPanelLayout2;
        }
        keyBoardObservable.register(inputPanelLayout);
        C1582890rBU.LIZIZ("registerKeyboardListener with keyBoardObservable");
    }

    public final void dismissDialog() {
        try {
            InputPanelLayout inputPanelLayout = this.bottomInputPanelLayout;
            EditText editText = null;
            if (inputPanelLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                inputPanelLayout = null;
            }
            PanelType panelType = PanelType.NONE;
            EditText editText2 = this.inputEditText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            } else {
                editText = editText2;
            }
            inputPanelLayout.LIZIZ(panelType, editText);
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.liv578", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            C1582890rBU.LIZIZ(O.C("dismiss input dialog exception: ", e.getMessage()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        registerKeyboardListener();
        EditText editText = this.inputEditText;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText = null;
        }
        TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0rEL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditText editText3 = this.a.inputEditText;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                    editText3 = null;
                }
                editText3.requestFocus();
            }
        });
        EditText editText3 = this.inputEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
        } else {
            editText2 = editText3;
        }
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0rEK
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                final LiveCommonInputDialog liveCommonInputDialog = this.a;
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0rEJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentActivity activity;
                        Window window;
                        if (!liveCommonInputDialog.isAdded()) {
                            return;
                        }
                        if (liveCommonInputDialog.getActivity() != null && (activity = liveCommonInputDialog.getActivity()) != null && (window = activity.getWindow()) != null) {
                            window.setSoftInputMode(48);
                        }
                        Context context = liveCommonInputDialog.getContext();
                        EditText editText4 = liveCommonInputDialog.inputEditText;
                        if (editText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                            editText4 = null;
                        }
                        C1303204wd.LIZIZ(context, editText4);
                    }
                }, 100L);
                EditText editText4 = this.a.inputEditText;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                    editText4 = null;
                }
                editText4.setOnFocusChangeListener(null);
            }
        });
    }

    public final void onSendInput() {
        EditText editText = this.inputEditText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText = null;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        InterfaceC1584710rEQ interfaceC1584710rEQ = this.onInputListener;
        if (interfaceC1584710rEQ != null) {
            interfaceC1584710rEQ.LIZ(string);
        }
        dismissDialog();
    }

    public final void setSwitchIconToEmoji() {
        ImageView imageView = this.iconSwitchEmoji;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconSwitchEmoji");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f0869d1);
        ImageView imageView3 = this.iconSwitchEmoji;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconSwitchEmoji");
        } else {
            imageView2 = imageView3;
        }
        LiveAccessibilityHelper.LIZ(imageView2, C1621630sBy.LJJIII(R.string.__res_0x7f118dbc));
    }

    public final void setSwitchIconToKeyboard() {
        ImageView imageView = this.iconSwitchEmoji;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconSwitchEmoji");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f0869d3);
        ImageView imageView3 = this.iconSwitchEmoji;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconSwitchEmoji");
        } else {
            imageView2 = imageView3;
        }
        LiveAccessibilityHelper.LIZ(imageView2, C1621630sBy.LJJIII(R.string.__res_0x7f118dc1));
    }

    private final void initBottomPanel() {
        View viewLIZIZ;
        HashSet hashSet = new HashSet();
        hashSet.add(PanelType.EMOJI);
        hashSet.add(PanelType.KEYBOARD);
        InputPanelLayout inputPanelLayout = this.bottomInputPanelLayout;
        InputPanelLayout inputPanelLayout2 = null;
        if (inputPanelLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout = null;
        }
        inputPanelLayout.setPanelLayoutName("BottomPanelLayout");
        InputPanelLayout inputPanelLayout3 = this.bottomInputPanelLayout;
        if (inputPanelLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout3 = null;
        }
        inputPanelLayout3.setSupportPanels(hashSet);
        InputPanelLayout inputPanelLayout4 = this.bottomInputPanelLayout;
        if (inputPanelLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout4 = null;
        }
        inputPanelLayout4.setIsPortrait(this.commonInputParams.a);
        InputPanelLayout inputPanelLayout5 = this.bottomInputPanelLayout;
        if (inputPanelLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout5 = null;
        }
        C1584570rEC panelBridge = this.panelBridge;
        InterfaceC1584680rEN interfaceC1584680rEN = new InterfaceC1584680rEN() { // from class: X.0rE4
            public final PanelType LIZ = PanelType.EMOJI;
            public boolean LIZIZ;
            public View LIZJ;
            public AbstractC1584510rE6 LIZLLL;

            @Override // X.InterfaceC1584680rEN
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1584680rEN
            public final void onPanelClose() {
            }

            @Override // X.InterfaceC1584680rEN
            public final PanelType getPanelType() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1584680rEN
            public final void LIZ() {
                AbstractC1584510rE6 abstractC1584510rE6 = this.LIZLLL;
                if (abstractC1584510rE6 == null) {
                    return;
                }
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(275);
                if (abstractC1584510rE6.LIZLLL() != 0) {
                    iLJIIJ = abstractC1584510rE6.LIZLLL();
                }
                View view = this.LIZJ;
                if (view != null) {
                    LayoutParamExtensionsKt.LJIIJ(view, iLJIIJ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on panel switch to emoji, height: ");
                sb.append(iLJIIJ);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1582890rBU.LIZIZ(msg);
                InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
                if (interfaceC1576830r1iLJIIJJI != null) {
                    interfaceC1576830r1iLJIIJJI.lf0("emoji");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v17, types: [X.0rE8] */
            @Override // X.InterfaceC1584680rEN
            public final View LIZIZ(AbstractC1584510rE6 panelBridge2) {
                final InterfaceC1584560rEB interfaceC1584560rEB;
                Intrinsics.checkNotNullParameter(panelBridge2, "panelBridge");
                this.LIZLLL = panelBridge2;
                if (!this.LIZIZ) {
                    if (ServiceManager.getService(IMiddleWareHostContext.class) == null) {
                        C1582890rBU.LIZIZ("init emoji panel error IHostContext null");
                    } else {
                        Context context = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).context();
                        if (context == null) {
                            C1582890rBU.LIZIZ("init emoji panel error context null");
                        } else {
                            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(275);
                            IExpressionService iExpressionService = (IExpressionService) ServiceManager.LJIIJ(IExpressionService.class);
                            boolean zLJ = panelBridge2.LJ();
                            int iLJJI = C1621630sBy.LJJI();
                            C1583960rDD c1583960rDD = new C1583960rDD();
                            c1583960rDD.LIZ = true;
                            final C1584570rEC c1584570rEC = (C1584570rEC) panelBridge2;
                            View viewCreateNewEmojiSelectPanel = iExpressionService.createNewEmojiSelectPanel(context, zLJ, iLJJI, c1583960rDD, new InterfaceC1581650r9U() { // from class: X.0rE5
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
                                public final void LIZ() {
                                    c1584570rEC.LIZ();
                                }

                                @Override // X.InterfaceC1581650r9U
                                public final Object LJ() {
                                    c1584570rEC.LIZJ();
                                    return null;
                                }

                                @Override // X.InterfaceC1581650r9U
                                public final void dismissDialog() {
                                    c1584570rEC.dismissDialog();
                                }

                                @Override // X.InterfaceC1581650r9U
                                public final void sendMsg() {
                                    c1584570rEC.LJI();
                                }

                                @Override // X.InterfaceC1581650r9U
                                public final void LIZIZ(BaseEmoji baseEmoji, String str) {
                                    c1584570rEC.LIZIZ(baseEmoji, str);
                                }
                            });
                            this.LIZJ = viewCreateNewEmojiSelectPanel;
                            if ((viewCreateNewEmojiSelectPanel instanceof InterfaceC1584560rEB) && (interfaceC1584560rEB = (InterfaceC1584560rEB) viewCreateNewEmojiSelectPanel) != null) {
                                panelBridge2.LJFF(new TextWatcherAdapter() { // from class: X.0rE8
                                    @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
                                    public final void afterTextChanged(Editable editable) {
                                        String string;
                                        InterfaceC1584560rEB interfaceC1584560rEB2 = interfaceC1584560rEB;
                                        if (editable != null) {
                                            string = editable.toString();
                                        } else {
                                            string = null;
                                        }
                                        interfaceC1584560rEB2.LIZ(string);
                                    }
                                });
                            }
                            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, iLJIIJ);
                            View view = this.LIZJ;
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                            }
                            this.LIZIZ = true;
                            String msg = "emoji panel init, opt: true, height: " + iLJIIJ;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            C1582890rBU.LIZIZ(msg);
                        }
                    }
                }
                return this.LIZJ;
            }
        };
        inputPanelLayout5.getClass();
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        PanelType panelType = interfaceC1584680rEN.getPanelType();
        if (inputPanelLayout5.g.contains(panelType) && inputPanelLayout5.d.get(panelType) == null && (viewLIZIZ = interfaceC1584680rEN.LIZIZ(panelBridge)) != null) {
            inputPanelLayout5.e.put(panelType, interfaceC1584680rEN);
            inputPanelLayout5.d.put(panelType, viewLIZIZ);
            inputPanelLayout5.addView(viewLIZIZ);
            viewLIZIZ.setVisibility(8);
        }
        InputPanelLayout inputPanelLayout6 = this.bottomInputPanelLayout;
        if (inputPanelLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
        } else {
            inputPanelLayout2 = inputPanelLayout6;
        }
        InterfaceC1584690rEO interfaceC1584690rEO = new InterfaceC1584690rEO() { // from class: X.0rEM
            @Override // X.InterfaceC1584690rEO
            public final void LIZ(PanelType previousPanelType, PanelType currentPanelType) {
                Intrinsics.checkNotNullParameter(previousPanelType, "previousPanelType");
                Intrinsics.checkNotNullParameter(currentPanelType, "currentPanelType");
                if (currentPanelType == PanelType.EMOJI) {
                    this.LIZ.setSwitchIconToKeyboard();
                } else {
                    this.LIZ.setSwitchIconToEmoji();
                }
                this.LIZ.sendLiveInputEvent();
            }
        };
        inputPanelLayout2.getClass();
        inputPanelLayout2.f.add(interfaceC1584690rEO);
    }

    public final void sendLiveInputEvent() {
        boolean z;
        InputPanelLayout inputPanelLayout = this.bottomInputPanelLayout;
        InputPanelLayout inputPanelLayout2 = null;
        if (inputPanelLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout = null;
        }
        if (inputPanelLayout.getCurrentPanelType() != PanelType.NONE) {
            z = true;
        } else {
            z = false;
        }
        InputPanelLayout inputPanelLayout3 = this.bottomInputPanelLayout;
        if (inputPanelLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout3 = null;
        }
        View currentPanelView = inputPanelLayout3.getCurrentPanelView();
        InputPanelLayout inputPanelLayout4 = this.bottomInputPanelLayout;
        if (inputPanelLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout4 = null;
        }
        int keyboardHeight = inputPanelLayout4.getKeyboardHeight();
        InputPanelLayout inputPanelLayout5 = this.bottomInputPanelLayout;
        if (inputPanelLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout5 = null;
        }
        if (inputPanelLayout5.getCurrentPanelType() == PanelType.KEYBOARD) {
            InputPanelLayout inputPanelLayout6 = this.bottomInputPanelLayout;
            if (inputPanelLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            } else {
                inputPanelLayout2 = inputPanelLayout6;
            }
            keyboardHeight = inputPanelLayout2.getKeyboardHeight();
            if (this.commonInputParams.a && keyboardHeight != 0) {
                PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIIIZ;
                Integer numValueOf = Integer.valueOf(keyboardHeight);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, numValueOf);
            } else {
                PluginProperty<Integer> pluginProperty2 = InterfaceC1584170rDY.LJIIJ;
                Integer numValueOf2 = Integer.valueOf(keyboardHeight);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, numValueOf2);
            }
        } else {
            InputPanelLayout inputPanelLayout7 = this.bottomInputPanelLayout;
            if (inputPanelLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                inputPanelLayout7 = null;
            }
            if (inputPanelLayout7.getHeight() > 0) {
                InputPanelLayout inputPanelLayout8 = this.bottomInputPanelLayout;
                if (inputPanelLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                } else {
                    inputPanelLayout2 = inputPanelLayout8;
                }
                keyboardHeight = inputPanelLayout2.getHeight();
            } else if (currentPanelView != null && currentPanelView.getLayoutParams() != null && currentPanelView.getLayoutParams().height > 0) {
                keyboardHeight = currentPanelView.getLayoutParams().height;
            }
        }
        RxBus.LIZJ().LIZ(new C1483580obJ(keyboardHeight, z));
    }

    @Override // X.InterfaceC1584730rES
    public void setOnInputListener(InterfaceC1584710rEQ onInputListener) {
        Intrinsics.checkNotNullParameter(onInputListener, "onInputListener");
        this.onInputListener = onInputListener;
    }

    @JvmStatic
    public static final LiveCommonInputDialog newInstance(CommonInputParams commonInputParams) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(commonInputParams, "commonInputParams");
        LiveCommonInputDialog liveCommonInputDialog = new LiveCommonInputDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("common_input_params", commonInputParams);
        liveCommonInputDialog.setArguments(bundle);
        return liveCommonInputDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bd1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            CommonInputParams commonInputParams = (CommonInputParams) arguments.getParcelable("common_input_params");
            if (commonInputParams == null) {
                commonInputParams = new CommonInputParams((String) null, false, (String) null, false, 31);
            }
            this.commonInputParams = commonInputParams;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(19);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C07F3.LIZLLL().LIZJ = false;
        C07F3.LIZLLL().LJFF();
        RxBus.LIZJ().LIZ(new C1483580obJ(0, false));
        super.onDismiss(dialog);
    }

    @Override // X.InterfaceC1584730rES
    public void show(Activity activity, String tag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        show(supportFragmentManager, tag);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.show(manager, str);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_msg", "common input dialog show");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EditText editText = this.inputEditText;
        ImageView imageView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText = null;
        }
        editText.addTextChangedListener(this.inputWatcher);
        EditText editText2 = this.inputEditText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText2 = null;
        }
        editText2.setOnEditorActionListener(this.editorActionListener);
        EditText editText3 = this.inputEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText3 = null;
        }
        editText3.setHint(this.commonInputParams.c);
        if (this.commonInputParams.d.length() > 0) {
            EditText editText4 = this.inputEditText;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                editText4 = null;
            }
            editText4.setText(this.commonInputParams.d);
            EditText editText5 = this.inputEditText;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                editText5 = null;
            }
            TimonTransmit.android_view_View_post(editText5, new Runnable() { // from class: X.0rEI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText6 = this.a.inputEditText;
                    if (editText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                        editText6 = null;
                    }
                    editText6.setSelection(this.a.commonInputParams.d.length());
                }
            });
        }
        EditText editText6 = this.inputEditText;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText6 = null;
        }
        editText6.setImeOptions(268435460);
        EditText editText7 = this.inputEditText;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText7 = null;
        }
        editText7.setInputType(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.rootView = (MeasureLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.emptyView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 736));
        ImageView imageView2 = this.iconSwitchEmoji;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconSwitchEmoji");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS69S0100000_32(this, 13));
        initBottomPanel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d395d, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hye);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.inputEditText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b85);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.bottomInputPanelLayout = (InputPanelLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k1w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.iconSwitchEmoji = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.emptyView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        EditText editText = this.inputEditText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
            editText = null;
        }
        this.inputSizeChecker = new C1584590rEE(editText, this.commonInputParams);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
