package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting;

import X.C1469280oEF;
import X.C1471400oHf;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C268930AZc;
import X.C639570Ow4;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1469380oEP;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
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
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.MiniAppExplainCardApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardTitleEditorDialog;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes25.dex */
public final class ExplainCardTitleEditorDialog extends AppCompatDialogFragment {
    public static final C1471400oHf Companion = new Object() { // from class: X.0oHf
    };
    public final /* synthetic */ C639570Ow4 $$delegate_0 = new C639570Ow4();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy cardViewModel$delegate;
    public InterfaceC1469380oEP miniAppAnchorService;
    public String title;
    public String titleLabel;
    public int type;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dispose();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @JvmStatic
    public static final ExplainCardTitleEditorDialog newInstance() {
        Companion.getClass();
        return new ExplainCardTitleEditorDialog();
    }

    public final ExplainCardSettingViewModel getCardViewModel() {
        return (ExplainCardSettingViewModel) this.cardViewModel$delegate.getValue();
    }

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    private final String getInitTitle() {
        String str = this.title;
        if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(str) || str == null) {
            String string = getString(R.string.__res_0x7f11a893);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }

    public ExplainCardTitleEditorDialog() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
        this.cardViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 595));
        this.type = 1;
        this.titleLabel = "";
        this.title = "";
    }

    private final void initEditText() {
        TextView textView = (TextView) _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
        if (textView != null) {
            textView.setText(getInitTitle());
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.requestFocus();
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
        if (textView2 != null) {
            textView2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(15), new InputFilter() { // from class: X.0oHZ
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    if (new Regex("[\\uD83C-\\uDBFF\\uDC00-\\uDFFF]+").containsMatchIn(source)) {
                        return "";
                    }
                    return null;
                }
            }});
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
        if (textView3 != null) {
            textView3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05JP
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i, KeyEvent keyEvent) {
                    Editable text;
                    if (i != 4 && i != 6 && (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                        return false;
                    }
                    ExplainCardTitleEditorDialog explainCardTitleEditorDialog = this.a;
                    EditText editText = (EditText) explainCardTitleEditorDialog._$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
                    if (editText != null) {
                        text = editText.getText();
                    } else {
                        text = null;
                    }
                    explainCardTitleEditorDialog.startCheckContent(String.valueOf(text));
                    return true;
                }
            });
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04on
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    if (z) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ExplainCardTitleEditorDialog$initEditText$2_onFocusChange");
                        final ExplainCardTitleEditorDialog explainCardTitleEditorDialog = this.a;
                        transmitHandler.post(new Runnable() { // from class: X.04om
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Editable text;
                                EditText editText = (EditText) explainCardTitleEditorDialog._$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
                                if (editText != null) {
                                    EditText editText2 = (EditText) explainCardTitleEditorDialog._$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
                                    if (editText2 != null) {
                                        text = editText2.getText();
                                    } else {
                                        text = null;
                                    }
                                    editText.setSelection(String.valueOf(text).length());
                                }
                            }
                        });
                    }
                }
            });
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1);
        if (textView4 != null) {
            textView4.addTextChangedListener(new TextWatcher() { // from class: X.0oHb
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    ExplainCardTitleEditorDialog explainCardTitleEditorDialog = this.a;
                    if (editable == null || (string = editable.toString()) == null) {
                        string = "";
                    }
                    explainCardTitleEditorDialog.updateRelativeViewsByTitle(string);
                }
            });
        }
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

    public final void onTitleChangeSuccess(String str) {
        hideKeyBoard(getContext(), _$_findCachedViewById(R.id._0ol_res_0x7f0aadb1));
        ToastUtil.centerToast(R.string.__res_0x7f11a940);
        dismiss();
    }

    private final void updateConfirmButton(boolean z) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.c_d);
        if (textView != null) {
            textView.setEnabled(z);
        }
        if (z) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.c_d);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0620d3));
                return;
            }
            return;
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.c_d);
        if (textView3 == null) {
            return;
        }
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0620d2));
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

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(21);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getAttributes().windowAnimations = R.style.__res_0x7f120c2e;
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        boolean z;
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
        ((TextView) _$_findCachedViewById(R.id._0o7_res_0x7f0aadc7)).setText(this.titleLabel);
        initEditText();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.c_d);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 464));
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.title) && this.title.length() <= 15) {
            z = true;
        } else {
            z = false;
        }
        updateConfirmButton(z);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.dve);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 465));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.xtt);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        updateRelativeViewsByTitle(getInitTitle());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        String string;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("editor_type");
        } else {
            i = 1;
        }
        this.type = i;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("editor_label_title")) == null) {
            string = getString(R.string.__res_0x7f11a89d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        this.titleLabel = string;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("editor_title")) == null) {
            string2 = "";
        }
        this.title = string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, type: ");
        sb.append(this.type);
        sb.append(", label: ");
        sb.append(this.titleLabel);
        sb.append(", title: ");
        sb.append(this.title);
        C268930AZc.LIZJ("ExplainCardTitleEditorDialog", StringBuilderCache.release(sb));
    }

    public final void startCheckContent(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start check content, title: ");
        sb.append(str);
        C268930AZc.LIZJ("ExplainCardTitleEditorDialog", StringBuilderCache.release(sb));
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C941030aUE<StampSensitiveResponse>> observableCheckStamp = ((MiniAppExplainCardApi) C1474120oM3.LIZ().LIZ(MiniAppExplainCardApi.class)).checkStamp(4, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableCheckStamp.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(this, str, 10), 390), new AConsumerS117S0100000_30((Function1) AFLambdaS371S0000000_16.get$arr$(1), 390));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public final void updateRelativeViewsByTitle(String str) {
        int i;
        int length = str.length();
        TextView textView = (TextView) _$_findCachedViewById(R.id.dej);
        boolean z = true;
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f11a89a, Integer.valueOf(length), 15));
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.dve);
        if (imageView != null) {
            if (length > 0) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
        }
        if (length > 0) {
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.dve);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (length >= 15) {
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.dej);
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0620d0));
                }
                if (length != 15) {
                    z = false;
                }
                updateConfirmButton(z);
                return;
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.dej);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0620d1));
            }
            updateConfirmButton(true);
            return;
        }
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.dve);
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        updateConfirmButton(false);
    }

    private final void hideKeyBoard(Context context, View view) {
        if (context == null || view == null) {
            return;
        }
        try {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.exp40", "hikboa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        view.clearFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a2a, viewGroup, false);
    }
}
