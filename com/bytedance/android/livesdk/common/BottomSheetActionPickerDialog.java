package com.bytedance.android.livesdk.common;

import X.C1621630sBy;
import X.C1882907Iy;
import X.C1883007Iz;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BottomSheetActionPickerDialog extends BaseLiveDialog {
    public static final C1883007Iz Companion = new Object() { // from class: X.07Iz
    };
    public final int cancel;
    public final PopupMenu.OnMenuItemClickListener cancelAction;
    public final Lazy cancelView$delegate;
    public final Lazy itemContainer$delegate;
    public final List<PopupMenu.OnMenuItemClickListener> optionActions;
    public final List<C1882907Iy> options;
    public final int title;
    public final Lazy titleView$delegate;

    private final TextView getCancelView() {
        return (TextView) this.cancelView$delegate.getValue();
    }

    private final ViewGroup getItemContainer() {
        return (ViewGroup) this.itemContainer$delegate.getValue();
    }

    private final TextView getTitleView() {
        return (TextView) this.titleView$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_common_BottomSheetActionPickerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
    }

    private final void initViews() {
        getTitleView().setText(this.title);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getItemContainer());
        int i = 0;
        for (Object obj : this.options) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1882907Iy c1882907Iy = (C1882907Iy) obj;
            TextView textView = new TextView(getContext());
            int iLJ = C1621630sBy.LJ(c1882907Iy.LIZJ);
            if (c1882907Iy.LIZIZ) {
                iLJ &= UserPublishActiveness.INVALID_VALUE;
            }
            textView.setTextColor(iLJ);
            textView.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
            textView.setTextSize(16.0f);
            textView.setGravity(17);
            PopupMenu.OnMenuItemClickListener onMenuItemClickListener = (PopupMenu.OnMenuItemClickListener) CollectionsKt___CollectionsKt.getOrNull(this.optionActions, i);
            if (onMenuItemClickListener == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action is null when add item: ");
                sb.append(c1882907Iy);
                ALogger.e("BottomPickerDialog", StringBuilderCache.release(sb));
                return;
            }
            textView.setText(c1882907Iy.LIZ);
            ViewGroup itemContainer = getItemContainer();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) C1621630sBy.LIZIZ(56.0f));
            layoutParams.topMargin = C1621630sBy.LIZJ(0.5f);
            itemContainer.addView(textView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS17S0200000_3(onMenuItemClickListener, this, 36));
            i = i2;
        }
        getCancelView().setText(this.cancel);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelView(), new ACListenerS41S0100000_3(this, 175));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_common_BottomSheetActionPickerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3943, (ViewGroup) null));
        initViews();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BottomSheetActionPickerDialog(Context context, int i, List<C1882907Iy> options, List<? extends PopupMenu.OnMenuItemClickListener> optionActions, int i2, PopupMenu.OnMenuItemClickListener onMenuItemClickListener) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(optionActions, "optionActions");
        this.title = i;
        this.options = options;
        this.optionActions = optionActions;
        this.cancel = i2;
        this.cancelAction = onMenuItemClickListener;
        this.titleView$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 331));
        this.itemContainer$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 330));
        this.cancelView$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 329));
    }
}
