package com.bytedance.android.livesdk.chatroom.ui;

import X.C06SV;
import X.C0QIN;
import X.C1427720n9D;
import X.C1449210nhs;
import X.C1484260ocP;
import X.InterfaceC1427660n97;
import X.InterfaceC1449200nhr;
import X.InterfaceC1461790o2A;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.ATListenerS636S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS237S1100000_30;
import kotlin.jvm.internal.ALambdaS84S1200000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class EditIntroductionFragment extends LiveDialogFragment implements InterfaceC1427660n97 {
    public static final C1427720n9D Companion = new Object() { // from class: X.0n9D
    };
    public View mAddPicBtn;
    public EditText mEditView;
    public View mExitBtn;
    public View mFinishBtn;
    public SpannableStringBuilder mParsingHtml;
    public View mRootView;
    public InterfaceC1449200nhr mUploadCallback;
    public boolean openAsDialogFragment;
    public String mInitContent = "";
    public final IdentityHashMap<String, C1449210nhs> imgParsingMap = new IdentityHashMap<>();
    public int pageHeight = 686;
    public final EditIntroductionFragment$imageGetter$1 imageGetter = new Html.ImageGetter() { // from class: com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment$imageGetter$1
        @Override // android.text.Html.ImageGetter
        public final Drawable getDrawable(String str) {
            if (str == null) {
                return null;
            }
            EditIntroductionFragment editIntroductionFragment = this.LIZ;
            editIntroductionFragment.getImageSpanDrawable(str, new ALambdaS967S0100000_30(editIntroductionFragment, 103), new ALambdaS914S0100000_30(this.LIZ, 1073));
            return null;
        }
    };

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/EditIntroductionFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EditIntroductionFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_livesdk_chatroom_ui_EditIntroductionFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public void onUploadFail() {
    }

    private final void initEditTouchListener() {
        EditText editText = this.mEditView;
        if (editText != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new ATListenerS636S0100000_30(this, 2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String string;
        super.onDestroy();
        ((ArrayList) C0QIN.LIZIZ).remove(this);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("upload_callback_key")) == null) {
            string = "";
        }
        C0QIN.LIZ.remove(string);
    }

    public final void resetEditStatus() {
        EditText editText = this.mEditView;
        if (editText != null) {
            editText.setFocusable(true);
        }
        EditText editText2 = this.mEditView;
        if (editText2 != null) {
            editText2.setFocusableInTouchMode(true);
        }
        EditText editText3 = this.mEditView;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        EditText editText4 = this.mEditView;
        if (editText4 != null) {
            editText4.requestFocusFromTouch();
        }
    }

    public final void renderInitContent() {
        int length;
        if (this.imgParsingMap.isEmpty()) {
            EditText editText = this.mEditView;
            if (editText != null) {
                editText.setText(this.mParsingHtml);
            }
            EditText editText2 = this.mEditView;
            if (editText2 != null) {
                Editable text = editText2.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                editText2.setSelection(length);
            }
        }
    }

    private final void initData() {
        ImageSpan[] imageSpanArr;
        EditText editText;
        int spanStart;
        InterfaceC1449200nhr interfaceC1449200nhr;
        String string;
        String string2;
        Bundle arguments = getArguments();
        if (arguments != null && (string2 = arguments.getString("upload_callback_key")) != null) {
            this.mUploadCallback = C0QIN.LIZ.remove(string2);
        }
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 != null && (string = arguments2.getString("edit_content", "")) != null) {
            str = string;
        }
        this.mInitContent = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.getBoolean("add_image_directly", false) && (interfaceC1449200nhr = this.mUploadCallback) != null) {
            interfaceC1449200nhr.LIZJ(this);
        }
        if (this.mInitContent.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = null;
            Spanned spannedFromHtml = Html.fromHtml(this.mInitContent, this.imageGetter, null);
            if (spannedFromHtml instanceof SpannableStringBuilder) {
                spannableStringBuilder = (SpannableStringBuilder) spannedFromHtml;
            }
            this.mParsingHtml = spannableStringBuilder;
            if (spannableStringBuilder != null && (imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class)) != null) {
                for (ImageSpan imageSpan : imageSpanArr) {
                    String source = imageSpan.getSource();
                    if (source != null) {
                        SpannableStringBuilder spannableStringBuilder2 = this.mParsingHtml;
                        int spanEnd = -1;
                        if (spannableStringBuilder2 != null) {
                            spanStart = spannableStringBuilder2.getSpanStart(imageSpan);
                        } else {
                            spanStart = -1;
                        }
                        SpannableStringBuilder spannableStringBuilder3 = this.mParsingHtml;
                        if (spannableStringBuilder3 != null) {
                            spanEnd = spannableStringBuilder3.getSpanEnd(imageSpan);
                        }
                        this.imgParsingMap.put(source, new C1449210nhs(spanStart, spanEnd, imageSpan));
                    }
                }
                if (this.imgParsingMap.isEmpty() && (editText = this.mEditView) != null) {
                    editText.setText(this.mParsingHtml);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (this.openAsDialogFragment) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(false);
            dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.04sS
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    EditIntroductionFragment editIntroductionFragment = this.a;
                    editIntroductionFragment.finishEdit(editIntroductionFragment.mInitContent);
                }
            });
        }
        return dialogOnCreateDialog;
    }

    public final void finishEdit(String str) {
        InterfaceC1449200nhr interfaceC1449200nhr = this.mUploadCallback;
        if (interfaceC1449200nhr != null) {
            interfaceC1449200nhr.LJFF(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish edit ");
        sb.append(str);
        C1484260ocP.LIZLLL("EditIntroductionFragment", StringBuilderCache.release(sb), false);
        if (this.openAsDialogFragment) {
            dismiss();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("open_as_dialog_fragment");
        } else {
            z = false;
        }
        this.openAsDialogFragment = z;
        if (z) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                i = arguments2.getInt("page_height");
            } else {
                i = 686;
            }
            this.pageHeight = i;
            setStyle(1, R.style.__res_0x7f120bcc);
            setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nht
                @Override // X.InterfaceC1461790o2A
                public final boolean LIZ(int i2) {
                    return false;
                }

                @Override // X.InterfaceC1461790o2A
                public final boolean LIZIZ() {
                    return true;
                }
            });
        }
    }

    @Override // X.InterfaceC1427660n97
    public void onUploadSuccess(String str) {
        if ((getActivity() instanceof Context) && str != null && str.length() != 0) {
            getImageSpanDrawable(str, new ALambdaS237S1100000_30(str, this, 2), AFLambdaS388S0000000_30.get$arr$(277));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        Window window;
        super.onActivityCreated(bundle);
        if (this.openAsDialogFragment && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._0_p_res_0x7f0ab13d);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, layoutParams);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = (int) C06SV.LIZ(window.getContext(), this.pageHeight);
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initData();
        initEditTouchListener();
        ((ArrayList) C0QIN.LIZIZ).add(this);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", "direct_shoot"), TuplesKt.to("live_type", "video_live"));
        View view2 = this.mFinishBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(mapMutableMapOf, this, 114));
        }
        View view3 = this.mExitBtn;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(mapMutableMapOf, this, 115));
        }
        View view4 = this.mAddPicBtn;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 596));
        }
    }

    public void com_bytedance_android_livesdk_chatroom_ui_EditIntroductionFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1449200nhr interfaceC1449200nhr = this.mUploadCallback;
        if (interfaceC1449200nhr != null) {
            interfaceC1449200nhr.LJI(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    public final void getImageSpanDrawable(final String str, Function2<? super String, ? super Drawable, Unit> function2, final Function1<? super String, Unit> function1) {
        LiveImageUtils.loadFirstAvailableImageBitmap(new ImageModel(null, CollectionsKt__CollectionsJVMKt.listOf(str)), 0, 0, true, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS84S1200000_2(this, (EditIntroductionFragment) function2, (Function2<? super String, ? super Drawable, Unit>) str, (String) 2), 472), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment$getImageSpanDrawable$dispose$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                function1.invoke(str);
                return Unit.INSTANCE;
            }
        }, 472));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        EditText editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3c81, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l5__res_0x7f0a51e6);
        } else {
            editText = null;
        }
        this.mEditView = editText;
        View view = this.mRootView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5t_res_0x7f0a054c);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mAddPicBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.mRootView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iqy);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.mFinishBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.mRootView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.h1s);
        }
        this.mExitBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        return this.mRootView;
    }
}
