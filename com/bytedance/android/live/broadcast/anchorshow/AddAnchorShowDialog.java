package com.bytedance.android.live.broadcast.anchorshow;

import X.C1369605Hn;
import X.C1369805Hp;
import X.C1582890rBU;
import X.C1621630sBy;
import X.InterfaceC1369305Hk;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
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
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.anchorshow.AddAnchorShowDialog;
import com.bytedance.android.live.broadcast.anchorshow.AnchorShowFlowController;
import com.bytedance.android.live.common.keyboard.KeyBoardObservable;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdk.widget.MaxHeightScrollView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class AddAnchorShowDialog extends DialogFragment implements KeyBoardObserver {
    public static final C1369805Hp Companion = new Object() { // from class: X.05Hp
    };
    public InterfaceC1369305Hk callback;
    public Context mContext;
    public boolean mHasComplete;
    public boolean mKeyboardShown;
    public View mRootView;
    public int maxItemCount = 20;
    public int inputMaxLength = 10;
    public final Lazy mController$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 22));
    public final Lazy mAddShowRoot$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 19));
    public final Lazy mAddShowScroll$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 20));
    public final Lazy mAddShowComplete$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 15));
    public final Lazy mAddShowTint$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 21));
    public final Lazy mAddShowDisplayArea$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 16));
    public final Lazy mAddShowEdit$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 17));
    public final Lazy mAddShowInputClear$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 18));
    public final Lazy mAddShowAdd$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 14));
    public final Function1<Integer, Unit> mItemDeleteClickListener = new ALambdaS886S0100000_2(this, 18);
    public final TextWatcher mTextWatcher = new TextWatcher() { // from class: X.05Hm
        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Editable text;
            EditText mAddShowEdit = this.a.getMAddShowEdit();
            if (mAddShowEdit != null && (text = mAddShowEdit.getText()) != null && text.length() == 0) {
                ImageView mAddShowInputClear = this.a.getMAddShowInputClear();
                if (mAddShowInputClear != null) {
                    UtilityKotlinExtentionsKt.LJIJI(mAddShowInputClear);
                }
                TextView mAddShowAdd = this.a.getMAddShowAdd();
                if (mAddShowAdd != null) {
                    mAddShowAdd.setAlpha(0.5f);
                    mAddShowAdd.setClickable(false);
                    return;
                }
                return;
            }
            ImageView mAddShowInputClear2 = this.a.getMAddShowInputClear();
            if (mAddShowInputClear2 != null) {
                UtilityKotlinExtentionsKt.LJIL(mAddShowInputClear2);
            }
            TextView mAddShowAdd2 = this.a.getMAddShowAdd();
            if (mAddShowAdd2 == null) {
                return;
            }
            mAddShowAdd2.setAlpha(1.0f);
            mAddShowAdd2.setClickable(true);
        }
    };

    public final InterfaceC1369305Hk getCallback() {
        return this.callback;
    }

    public final int getInputMaxLength() {
        return this.inputMaxLength;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final int getMaxItemCount() {
        return this.maxItemCount;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        unregisterKeyboardListener();
    }

    private final TextView getMAddShowComplete() {
        return (TextView) this.mAddShowComplete$delegate.getValue();
    }

    private final MeasureLinearLayout getMAddShowRoot() {
        return (MeasureLinearLayout) this.mAddShowRoot$delegate.getValue();
    }

    private final TextView getMAddShowTint() {
        return (TextView) this.mAddShowTint$delegate.getValue();
    }

    public final TextView getMAddShowAdd() {
        return (TextView) this.mAddShowAdd$delegate.getValue();
    }

    public final FlowLayout getMAddShowDisplayArea() {
        return (FlowLayout) this.mAddShowDisplayArea$delegate.getValue();
    }

    public final EditText getMAddShowEdit() {
        return (EditText) this.mAddShowEdit$delegate.getValue();
    }

    public final ImageView getMAddShowInputClear() {
        return (ImageView) this.mAddShowInputClear$delegate.getValue();
    }

    public final MaxHeightScrollView getMAddShowScroll() {
        return (MaxHeightScrollView) this.mAddShowScroll$delegate.getValue();
    }

    public final AnchorShowFlowController getMController() {
        return (AnchorShowFlowController) this.mController$delegate.getValue();
    }

    private final void registerKeyboardListener() {
        KeyBoardObservable keyBoardObservable;
        if (this.mRootView != null && getMAddShowRoot() != null) {
            MeasureLinearLayout mAddShowRoot = getMAddShowRoot();
            if (mAddShowRoot != null && (keyBoardObservable = mAddShowRoot.getKeyBoardObservable()) != null) {
                keyBoardObservable.register(this);
            }
            C1582890rBU.LIZIZ("registerKeyboardListener with keyBoardObservable in AddAnchorShowDialog");
        }
    }

    private final void unregisterKeyboardListener() {
        KeyBoardObservable keyBoardObservable;
        if (this.mRootView != null && getMAddShowRoot() != null) {
            MeasureLinearLayout mAddShowRoot = getMAddShowRoot();
            if (mAddShowRoot != null && (keyBoardObservable = mAddShowRoot.getKeyBoardObservable()) != null) {
                keyBoardObservable.unRegister(this);
            }
            C1582890rBU.LIZIZ("unregisterKeyboardListener with keyBoardObservable in AddAnchorShowDialog");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (!this.mHasComplete) {
            ALogger.w("AddAnchorShowDialog", "has not complete, user cancel");
            InterfaceC1369305Hk interfaceC1369305Hk = this.callback;
            if (interfaceC1369305Hk != null) {
                interfaceC1369305Hk.onCancel();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        registerKeyboardListener();
        tryRestoreSoftKeyboard(100L, 1, 5);
        EditText mAddShowEdit = getMAddShowEdit();
        if (mAddShowEdit != null) {
            TimonTransmit.android_view_View_post(mAddShowEdit, new Runnable() { // from class: X.04wV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        EditText mAddShowEdit2 = this.a.getMAddShowEdit();
                        if (mAddShowEdit2 != null) {
                            mAddShowEdit2.requestFocus();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.anc98.AddAnchorShowDialog$onResume$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("AddAnchorShowDialog", "requestFocus failed:" + e);
                    }
                }
            });
        }
    }

    public final void setCallback(InterfaceC1369305Hk interfaceC1369305Hk) {
        this.callback = interfaceC1369305Hk;
    }

    public final void setInputMaxLength(int i) {
        this.inputMaxLength = i;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMaxItemCount(int i) {
        this.maxItemCount = i;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        AnchorShowFlowController mController = getMController();
        FlowLayout flowLayout = mController.LIZIZ;
        if (flowLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(flowLayout);
        }
        ((ArrayList) mController.LIZLLL).clear();
        mController.LIZJ = null;
    }

    private final void updateLeftTint(int i) {
        TextView mAddShowTint = getMAddShowTint();
        if (mAddShowTint != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("还可以添加");
            sb.append(this.maxItemCount - i);
            sb.append("个节目");
            mAddShowTint.setText(StringBuilderCache.release(sb));
        }
    }

    public final void addShowItemByInput(String str) {
        int size;
        Editable text;
        if (str == null || str.length() == 0) {
            return;
        }
        AnchorShowFlowController mController = getMController();
        mController.getClass();
        FlowLayout flowLayout = mController.LIZIZ;
        if (flowLayout == null) {
            ALogger.e("AddAnchorShowDialog", "null flowLayout, skip add");
            size = ((ArrayList) mController.LIZLLL).size();
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(flowLayout.getContext()), R.layout.__res_0x7f0d3e0a, mController.LIZIZ, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            AnchorShowFlowController.AnchorShowFlowItem anchorShowFlowItem = new AnchorShowFlowController.AnchorShowFlowItem(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            ((ArrayList) mController.LIZLLL).add(anchorShowFlowItem);
            size = ((ArrayList) mController.LIZLLL).size();
            Function1<? super Integer, Unit> function1 = mController.LIZJ;
            anchorShowFlowItem.LIZJ = str;
            Object value = anchorShowFlowItem.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(anchorShowFlowItem.LIZJ);
            anchorShowFlowItem.LIZIZ = size - 1;
            Object value2 = anchorShowFlowItem.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(String.valueOf(anchorShowFlowItem.LIZIZ + 1));
            if (function1 != null) {
                Object value3 = anchorShowFlowItem.LJFF.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS16S0200000_2(function1, anchorShowFlowItem, 48));
            }
            mController.LIZIZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View view = mController.LIZ;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(view, !((ArrayList) mController.LIZLLL).isEmpty());
            }
        }
        EditText mAddShowEdit = getMAddShowEdit();
        if (mAddShowEdit != null && (text = mAddShowEdit.getText()) != null) {
            text.clear();
        }
        updateLeftTint(size);
    }

    public final void removeShowItem(int i) {
        AnchorShowFlowController mController = getMController();
        mController.getClass();
        int i2 = 0;
        try {
            try {
                AnchorShowFlowController.AnchorShowFlowItem anchorShowFlowItem = (AnchorShowFlowController.AnchorShowFlowItem) ((ArrayList) mController.LIZLLL).remove(i);
                FlowLayout flowLayout = mController.LIZIZ;
                if (flowLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(flowLayout, anchorShowFlowItem.LIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.anc98.anc99", "remit", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("AddAnchorShowDialog", "remove item for index:" + i + " error," + e);
            }
            updateLeftTint(((ArrayList) mController.LIZLLL).size());
        } finally {
            int size = ((ArrayList) mController.LIZLLL).size();
            while (i2 < size) {
                AnchorShowFlowController.AnchorShowFlowItem anchorShowFlowItem2 = (AnchorShowFlowController.AnchorShowFlowItem) ((ArrayList) mController.LIZLLL).get(i2);
                anchorShowFlowItem2.LIZIZ = i2;
                Object value = anchorShowFlowItem2.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setText(String.valueOf(anchorShowFlowItem2.LIZIZ + 1));
                i2++;
            }
            View view = mController.LIZ;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(view, !((ArrayList) mController.LIZLLL).isEmpty());
            }
        }
    }

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
    public void updateSoftKeyboardState(boolean z, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSoftKeyboardState visible:");
        sb.append(z);
        sb.append(",keyBoardHeight:");
        sb.append(i);
        ALogger.d("AddAnchorShowDialog", StringBuilderCache.release(sb));
        this.mKeyboardShown = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        this.mHasComplete = false;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            window.setSoftInputMode(16);
        }
        super.onViewCreated(view, bundle);
        updateLeftTint(0);
        FlowLayout mAddShowDisplayArea = getMAddShowDisplayArea();
        if (mAddShowDisplayArea != null) {
            mAddShowDisplayArea.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(6));
        }
        FlowLayout mAddShowDisplayArea2 = getMAddShowDisplayArea();
        if (mAddShowDisplayArea2 != null) {
            mAddShowDisplayArea2.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(7));
        }
        EditText mAddShowEdit = getMAddShowEdit();
        if (mAddShowEdit != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f119179, Integer.valueOf(this.inputMaxLength));
            } else {
                string = null;
            }
            mAddShowEdit.setHint(string);
        }
        EditText mAddShowEdit2 = getMAddShowEdit();
        if (mAddShowEdit2 != null) {
            mAddShowEdit2.addTextChangedListener(this.mTextWatcher);
        }
        EditText mAddShowEdit3 = getMAddShowEdit();
        if (mAddShowEdit3 != null) {
            mAddShowEdit3.setOnKeyListener(new View.OnKeyListener() { // from class: X.05Ho
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (66 == i && 1 == event.getAction()) {
                        TextView mAddShowAdd = this.a.getMAddShowAdd();
                        if (mAddShowAdd != null) {
                            mAddShowAdd.performClick();
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
        EditText mAddShowEdit4 = getMAddShowEdit();
        if (mAddShowEdit4 != null) {
            final int i = this.inputMaxLength;
            mAddShowEdit4.setFilters(new C1369605Hn[]{new InputFilter(i) { // from class: X.05Hn
                public final int a;

                {
                    this.a = i;
                }

                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence source, int i2, int i3, Spanned dest, int i4, int i5) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    int length = this.a - (dest.length() - (i5 - i4));
                    if (length <= 0) {
                        return "";
                    }
                    if (length < i3 - i2) {
                        int i6 = length + i2;
                        if (Character.isHighSurrogate(source.charAt(i6 - 1)) && i6 - 1 == i2) {
                            return "";
                        }
                        return source.subSequence(i2, i6);
                    }
                    return source;
                }
            }});
        }
        TextView mAddShowAdd = getMAddShowAdd();
        if (mAddShowAdd != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mAddShowAdd, new ACListenerS40S0100000_2(this, 151));
        }
        ImageView mAddShowInputClear = getMAddShowInputClear();
        if (mAddShowInputClear != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mAddShowInputClear, new ACListenerS40S0100000_2(this, 152));
        }
        TextView mAddShowComplete = getMAddShowComplete();
        if (mAddShowComplete != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mAddShowComplete, new ACListenerS40S0100000_2(this, 153));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3846, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void tryRestoreSoftKeyboard(final long j, final int i, final int i2) {
        EditText mAddShowEdit;
        if (getMAddShowEdit() != null && i <= i2 && (mAddShowEdit = getMAddShowEdit()) != null) {
            TimonTransmit.android_view_View_postDelayed(mAddShowEdit, new Runnable() { // from class: X.04wW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.isResumed()) {
                        AddAnchorShowDialog addAnchorShowDialog = this.a;
                        if (!addAnchorShowDialog.mKeyboardShown && addAnchorShowDialog.getContext() != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start tryRestoreSoftKeyboard,count:");
                            sb.append(i);
                            ALogger.d("AddAnchorShowDialog", StringBuilderCache.release(sb));
                            C1303204wd.LIZIZ(this.a.getContext(), this.a.getMAddShowEdit());
                            this.a.tryRestoreSoftKeyboard(j, i + 1, i2);
                            return;
                        }
                    }
                    C1582890rBU.LIZIZ("tryRestoreSoftKeyboard return in AddAnchorShowDialog");
                }
            }, j);
        }
    }
}
