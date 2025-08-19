package com.bytedance.android.livesdk.chatroom.liverecord;

import X.C1768806pX;
import X.C1768906pY;
import X.InterfaceC1768706pW;
import Y.ACListenerS17S0200000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecordEntranceDialog extends DialogFragment {
    public static final C1768806pX Companion = new C1768806pX();
    public List<C1768906pY> actionItems;
    public InterfaceC1768706pW itemSelectedListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isPortrait = true;

    @JvmStatic
    public static final void open(Context context, List<C1768906pY> list, InterfaceC1768706pW interfaceC1768706pW, boolean z) {
        Companion.getClass();
        C1768806pX.LIZ(context, list, interfaceC1768706pW, z);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final int getMLayoutId() {
        if (this.isPortrait) {
            return R.layout.__res_0x7f0d3a12;
        }
        return R.layout.__res_0x7f0d3a13;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.isPortrait) {
            i = R.style.__res_0x7f120b77;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (this.isPortrait) {
                window.setLayout(-1, -2);
                window.setGravity(80);
            } else {
                window.setGravity(8388693);
                window.setLayout((int) UtilityKotlinExtentionsKt.LJIIIZ(375), -1);
            }
            window.setDimAmount(0.0f);
        }
    }

    private final void initView(Context context) {
        LinearLayout.LayoutParams layoutParams;
        List<C1768906pY> list = this.actionItems;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1768906pY c1768906pY = (C1768906pY) obj;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d40b0, (ViewGroup) null);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._19l_res_0x7f0ab758)).setText(c1768906pY.LIZIZ);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mx7)).setImageDrawable(c1768906pY.LIZJ);
                if (this.isPortrait) {
                    layoutParams = new LinearLayout.LayoutParams(0, UtilityKotlinExtentionsKt.LJIIJ(115), 1.0f);
                    if (i != 0) {
                        layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(15);
                    }
                } else {
                    layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(80), 0, 1.0f);
                }
                ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.us);
                if (viewGroup != null) {
                    viewGroup.addView(viewInflate, layoutParams);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS17S0200000_3(this, c1768906pY, 25));
                i = i2;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initView(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getMLayoutId(), viewGroup, false);
    }
}
