package com.bytedance.android.live.broadcast.dialog;

import X.C1267504qs;
import X.C289910BHu;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoomIntroMediaDialog extends LiveDialogFragment {
    public static final C1267504qs Companion = new Object() { // from class: X.04qs
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public RoomIntroMediaDialog() {
        setNoTitleAndCancelOutside(true);
    }

    public final void onHelpClick() {
        ILiveBroadcastSDKService iLiveBroadcastSDKService = (ILiveBroadcastSDKService) ServiceManager.getService(ILiveBroadcastSDKService.class);
        if (iLiveBroadcastSDKService != null) {
            iLiveBroadcastSDKService.showMediaIntroDialog(getContext());
        }
    }

    public final void onSaveClick() {
        String string;
        Editable text;
        EditText editText = (EditText) _$_findCachedViewById(R.id.qn4);
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        updateRoomIntro(string);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InputMethodUtil.hideImm((EditText) _$_findCachedViewById(R.id.qn4));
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
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    private final void updateRoomIntro(String str) throws Resources.NotFoundException {
        Integer numValueOf;
        Resources resources;
        if (str != null) {
            numValueOf = Integer.valueOf(str.length());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 200) {
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                Context context2 = getContext();
                String string = resources.getString(R.string.__res_0x7f11a482, "200");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                UIToastUtil.showTextToast$default(uIToastUtil, context2, string, 0, true, false, 16, (Object) null);
                return;
            }
            return;
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_PREVIEW_MEDEA_INTRODUCTION;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, str);
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        TextView textView;
        String string;
        Resources resources;
        int length;
        Editable text;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.qn5);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 215));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.qn7);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 216));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.qn3);
        if (textView2 != null) {
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                Object[] objArr = new Object[1];
                EditText editText = (EditText) _$_findCachedViewById(R.id.qn4);
                if (editText != null && (text = editText.getText()) != null && (string2 = text.toString()) != null) {
                    length = string2.length();
                } else {
                    length = 0;
                }
                objArr[0] = Integer.valueOf(length);
                string = resources.getString(R.string.__res_0x7f11a605, objArr);
            } else {
                string = null;
            }
            textView2.setText(string);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.qn4);
        if (textView3 != null) {
            textView3.addTextChangedListener(new TextWatcher() { // from class: X.04qr
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                public final void LIZ(boolean z) {
                    if (z) {
                        TextView textView4 = (TextView) this.a._$_findCachedViewById(R.id.qn3);
                        if (textView4 != null) {
                            textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620bb));
                            return;
                        }
                        return;
                    }
                    TextView textView5 = (TextView) this.a._$_findCachedViewById(R.id.qn3);
                    if (textView5 == null) {
                        return;
                    }
                    textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620ba));
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
                    int length2;
                    String string3;
                    Resources resources2;
                    if (charSequence != null) {
                        length2 = charSequence.length();
                    } else {
                        length2 = 0;
                    }
                    TextView textView4 = (TextView) this.a._$_findCachedViewById(R.id.qn3);
                    if (textView4 != null) {
                        Context context2 = this.a.getContext();
                        if (context2 != null && (resources2 = context2.getResources()) != null) {
                            string3 = resources2.getString(R.string.__res_0x7f11a605, String.valueOf(length2));
                        } else {
                            string3 = null;
                        }
                        textView4.setText(string3);
                    }
                    if (length2 <= 200) {
                        LIZ(true);
                        View view_$_findCachedViewById3 = this.a._$_findCachedViewById(R.id.qn7);
                        if (view_$_findCachedViewById3 != null) {
                            view_$_findCachedViewById3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086109));
                        }
                        TextView textView5 = (TextView) this.a._$_findCachedViewById(R.id.qn7);
                        if (textView5 != null) {
                            textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062028));
                            return;
                        }
                        return;
                    }
                    LIZ(false);
                    View view_$_findCachedViewById4 = this.a._$_findCachedViewById(R.id.qn7);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086108));
                    }
                    TextView textView6 = (TextView) this.a._$_findCachedViewById(R.id.qn7);
                    if (textView6 == null) {
                        return;
                    }
                    textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062027));
                }
            });
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_PREVIEW_MEDEA_INTRODUCTION;
        if (!TextUtils.isEmpty(pluginProperty.LIZ()) && (textView = (TextView) _$_findCachedViewById(R.id.qn4)) != null) {
            textView.setText(pluginProperty.LIZ());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aa2, viewGroup, false);
    }
}
