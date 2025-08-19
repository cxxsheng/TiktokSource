package com.bytedance.android.live.broadcast.dialog;

import X.C1270804rP;
import X.C1270904rQ;
import X.C289910BHu;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.ChoosePVCountApi;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoomChoosePVCountDialog extends LiveDialogFragment {
    public static final C1270904rQ Companion = new Object() { // from class: X.04rQ
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Fragment _lifecycle;
    public boolean isNowPVCount;
    public boolean isSavedCountStatePV;
    public boolean needConfirm;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public RoomChoosePVCountDialog() {
        setNoTitleAndCancelOutside(true);
    }

    public final void onPVCountClick() {
        if (!this.isNowPVCount) {
            this.isNowPVCount = true;
            changeToPV();
            showConfirmButton();
        }
    }

    public final void onUVCountClick() {
        if (this.isNowPVCount) {
            this.isNowPVCount = false;
            changeToUV();
            showConfirmButton();
        }
    }

    private final void uploadPVCountState() {
        ChoosePVCountApi choosePVCountApi = (ChoosePVCountApi) LiveBroadcastBaseClient.LIZ(ChoosePVCountApi.class);
        Integer numLIZ = LivePluginProperties.AUDIENCE_DISPLAY_TYPE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        choosePVCountApi.updateSetting(3, numLIZ.intValue()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(11), 5), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(12), 5));
    }

    private final void showConfirmButton() throws Resources.NotFoundException {
        Resources resources;
        Resources resources2;
        String string = null;
        if (this.isNowPVCount != this.isSavedCountStatePV) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.djg);
            if (textView != null) {
                Context context = getContext();
                if (context != null && (resources2 = context.getResources()) != null) {
                    string = resources2.getString(R.string.__res_0x7f11ac70);
                }
                textView.setText(string);
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.djg);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setAlpha(1.0f);
            }
            this.needConfirm = true;
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.djg);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setAlpha(0.3f);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.djg);
        if (textView2 != null) {
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f11ac71);
            }
            textView2.setText(string);
        }
        this.needConfirm = false;
    }

    public final void onConfirmClick() {
        int i;
        String string;
        Resources resources;
        if (this.needConfirm) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.djg);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setAlpha(0.3f);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.djg);
            if (textView != null) {
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f11ac71);
                } else {
                    string = null;
                }
                textView.setText(string);
            }
            PluginProperty<Integer> pluginProperty = LivePluginProperties.AUDIENCE_DISPLAY_TYPE;
            if (this.isNowPVCount) {
                i = 2;
            } else {
                i = 1;
            }
            Integer numValueOf = Integer.valueOf(i);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            ToastUtil.centerToast(R.string.__res_0x7f1192e1);
            this.needConfirm = false;
            uploadPVCountState();
            dismiss();
        }
    }

    private final void changeToPV() throws Resources.NotFoundException {
        Resources resources;
        Drawable drawable;
        Resources resources2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.dkg);
        Drawable drawable2 = null;
        if (view_$_findCachedViewById != null) {
            Context context = getContext();
            if (context != null && (resources2 = context.getResources()) != null) {
                drawable = resources2.getDrawable(R.drawable.__res_0x7f086102);
            } else {
                drawable = null;
            }
            view_$_findCachedViewById.setBackground(drawable);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.dkg);
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.dka);
        if (view_$_findCachedViewById2 != null) {
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                drawable2 = resources.getDrawable(R.drawable.__res_0x7f086101);
            }
            view_$_findCachedViewById2.setBackground(drawable2);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.dka);
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        }
        C1270804rP c1270804rP = C1270804rP.LIZ;
        setImageView(c1270804rP.getValue().LIZIZ());
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.dj0);
        if (textView3 != null) {
            textView3.setText(c1270804rP.getValue().LIZ());
        }
    }

    private final void changeToUV() throws Resources.NotFoundException {
        Resources resources;
        Drawable drawable;
        Resources resources2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.dka);
        Drawable drawable2 = null;
        if (view_$_findCachedViewById != null) {
            Context context = getContext();
            if (context != null && (resources2 = context.getResources()) != null) {
                drawable = resources2.getDrawable(R.drawable.__res_0x7f086102);
            } else {
                drawable = null;
            }
            view_$_findCachedViewById.setBackground(drawable);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.dka);
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.dkg);
        if (view_$_findCachedViewById2 != null) {
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                drawable2 = resources.getDrawable(R.drawable.__res_0x7f086101);
            }
            view_$_findCachedViewById2.setBackground(drawable2);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.dkg);
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        }
        C1270804rP c1270804rP = C1270804rP.LIZ;
        setImageView(c1270804rP.getValue().LIZLLL());
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.dj0);
        if (textView3 != null) {
            textView3.setText(c1270804rP.getValue().LIZJ());
        }
    }

    private final void setImageView(String str) {
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.djz);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageURI(str);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setShouldUseNewPanel(true);
    }

    @JvmStatic
    public static final RoomChoosePVCountDialog requestOpen(FragmentActivity activity) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        RoomChoosePVCountDialog roomChoosePVCountDialog = new RoomChoosePVCountDialog();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        roomChoosePVCountDialog.show(supportFragmentManager, "RoomChoosePVCountDialog");
        return roomChoosePVCountDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openPreviewSettingDialog(getContext());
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.djg);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 212));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.dkg);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 213));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.dka);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 214));
        }
        Integer numLIZ = LivePluginProperties.AUDIENCE_DISPLAY_TYPE.LIZ();
        boolean z2 = false;
        if (numLIZ != null && numLIZ.intValue() != 1 && numLIZ.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.isSavedCountStatePV = z;
        if (z) {
            changeToPV();
            z2 = true;
        } else {
            changeToUV();
        }
        this.isNowPVCount = z2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a99, viewGroup, false);
    }
}
