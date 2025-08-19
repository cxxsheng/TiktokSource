package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog;

import X.C05F3;
import X.C05YH;
import X.C05YJ;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1621630sBy;
import X.C311330C2e;
import X.InterfaceC312560C6x;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS535S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class SelfDisciplineManagerDialogV2 extends CommonBottomDialog implements C05YJ, InterfaceC312560C6x {
    public final Lazy mCloseDialog$delegate;
    public ImageView mCloseImg;
    public Button mConfirmBtn;
    public ImageView mHelpImg;
    public final boolean mIsSelfDisciplineOn;
    public SelfDisciplineTargetAdapterV2 mSelfDisciplineTargetAdapter;
    public RecyclerView mSelfDisciplineTargetList;
    public TextView mSubTitle;
    public ViewGroup mTimerContainer;
    public TextView mTitle;
    public TextView punchTargetTv;
    public long selectedDuration;
    public String selectedTarget;
    public List<String> targetList;
    public TextView timeTv;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39ce;
    }

    private final RoomCenterDialog getMCloseDialog() {
        return (RoomCenterDialog) this.mCloseDialog$delegate.getValue();
    }

    private final String getModeName() {
        SelfDisciplineContext.i.getClass();
        return C311330C2e.LJ();
    }

    public final void showCloseDialog() {
        if (!getMCloseDialog().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(getMCloseDialog());
        }
    }

    public final void showDurationSelectDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SelfDisciplineDurationSelectDialog(context, this, (int) this.selectedDuration));
    }

    public final void sortTarget() {
        List<String> list = this.targetList;
        if (list != null && list.contains(this.selectedTarget)) {
            List<String> list2 = this.targetList;
            Intrinsics.checkNotNull(list2);
            list2.remove(this.selectedTarget);
            List<String> list3 = this.targetList;
            Intrinsics.checkNotNull(list3);
            list3.add(0, this.selectedTarget);
        }
    }

    public final RoomCenterDialog buildCloseDialog() {
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 2);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a90;
        c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIIJ(R.string.__res_0x7f11aeec, getModeName());
        c1456850nuC.LIZIZ(R.string.__res_0x7f11aeeb);
        c1456850nuC.LIZ.LJII = 17;
        c1456850nuC.LIZJ(R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0C6u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c1456850nuC.LJ(R.string.__res_0x7f11a373, new ACListenerS535S0100000_6(this, 43));
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJIJI = true;
        c1456860nuD.LJIJJ = false;
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        Intrinsics.checkNotNullExpressionValue(roomCenterDialogLIZ, "create(...)");
        return roomCenterDialogLIZ;
    }

    private final void initPanelHead() {
        String strLJJIII;
        String strLJJIII2;
        int i;
        ImageView imageView = this.mHelpImg;
        int i2 = 4;
        if (imageView != null) {
            if (this.mIsSelfDisciplineOn) {
                i = 4;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
        }
        ImageView imageView2 = this.mHelpImg;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 408)));
        }
        ImageView imageView3 = this.mCloseImg;
        if (imageView3 != null) {
            if (this.mIsSelfDisciplineOn) {
                i2 = 0;
            }
            imageView3.setVisibility(i2);
        }
        ImageView imageView4 = this.mCloseImg;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 409)));
        }
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setText(getModeName());
        }
        TextView textView2 = this.mSubTitle;
        if (textView2 != null) {
            if (Intrinsics.areEqual(getModeName(), C1621630sBy.LJJIII(R.string.__res_0x7f11aef6))) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11aef2);
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11aef3);
            }
            textView2.setText(strLJJIII2);
        }
        TextView textView3 = this.punchTargetTv;
        if (textView3 != null) {
            if (Intrinsics.areEqual(getModeName(), C1621630sBy.LJJIII(R.string.__res_0x7f11aef6))) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aeff);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af02);
            }
            textView3.setText(strLJJIII);
        }
    }

    private final void initView() {
        this.mTimerContainer = (ViewGroup) findViewById(R.id.xq5);
        this.timeTv = (TextView) findViewById(R.id._299_res_0x7f0abdc1);
        this.punchTargetTv = (TextView) findViewById(R.id._29__res_0x7f0abdc3);
        this.mCloseImg = (ImageView) findViewById(R.id.iv_close);
        this.mHelpImg = (ImageView) findViewById(R.id.m5f);
        this.mTitle = (TextView) findViewById(R.id.tv_title);
        this.mSubTitle = (TextView) findViewById(R.id.yb6);
        this.mConfirmBtn = (Button) findViewById(R.id.cls);
        this.mSelfDisciplineTargetList = (RecyclerView) findViewById(R.id.xq9);
        sortTarget();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelfDisciplineTargetAdapterV2 selfDisciplineTargetAdapterV2 = new SelfDisciplineTargetAdapterV2(context, this.targetList, this.selectedTarget, this);
        this.mSelfDisciplineTargetAdapter = selfDisciplineTargetAdapterV2;
        RecyclerView recyclerView = this.mSelfDisciplineTargetList;
        if (recyclerView != null) {
            recyclerView.setAdapter(selfDisciplineTargetAdapterV2);
        }
        RecyclerView recyclerView2 = this.mSelfDisciplineTargetList;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        ViewGroup viewGroup = this.mTimerContainer;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 417));
        }
        TextView textView = this.timeTv;
        if (textView != null) {
            textView.setText(C05YH.LIZ((int) this.selectedDuration));
        }
        initPanelHead();
        if (this.mIsSelfDisciplineOn) {
            Button button = this.mConfirmBtn;
            if (button != null) {
                button.setSelected(false);
            }
            Button button2 = this.mConfirmBtn;
            if (button2 != null) {
                button2.setText(R.string.__res_0x7f11aef7);
            }
        } else {
            Button button3 = this.mConfirmBtn;
            if (button3 != null) {
                button3.setSelected(!StringsKt__StringsKt.isBlank(this.selectedTarget));
            }
            Button button4 = this.mConfirmBtn;
            if (button4 != null) {
                button4.setText(R.string.__res_0x7f11aef1);
            }
        }
        Button button5 = this.mConfirmBtn;
        if (button5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button5, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 410)));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfDisciplineManagerDialogV2(Context context) {
        List<String> mutableList;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCloseDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 124));
        SelfDisciplineContext.i.getClass();
        this.mIsSelfDisciplineOn = C311330C2e.LJI();
        PluginProperty<ISelfDisciplineInfo> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
        String currentTarget = pluginProperty.LIZ().getCurrentTarget();
        this.selectedTarget = currentTarget == null ? "备考自习" : currentTarget;
        this.selectedDuration = pluginProperty.LIZ().getPunchDuration();
        List<String> targetList = pluginProperty.LIZ().getTargetList();
        if (targetList != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) targetList);
        } else {
            mutableList = null;
        }
        this.targetList = mutableList;
    }

    @Override // X.C05YJ
    public void onDurationConfirm(int i) {
        this.selectedDuration = i;
        boolean z = true;
        if (this.mIsSelfDisciplineOn) {
            Button button = this.mConfirmBtn;
            if (button != null) {
                PluginProperty<ISelfDisciplineInfo> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
                if (pluginProperty.LIZ().getPunchDuration() == this.selectedDuration && Intrinsics.areEqual(pluginProperty.LIZ().getCurrentTarget(), this.selectedTarget)) {
                    z = false;
                }
                button.setSelected(z);
            }
        } else {
            Button button2 = this.mConfirmBtn;
            if (button2 != null) {
                button2.setSelected(true);
            }
            LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().setPunchDuration(this.selectedDuration);
        }
        TextView textView = this.timeTv;
        if (textView != null) {
            textView.setText(C05YH.LIZ((int) this.selectedDuration));
        }
    }

    @Override // X.InterfaceC312560C6x
    public void onTargetConfirmed(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.selectedTarget = target;
        boolean z = true;
        if (this.mIsSelfDisciplineOn) {
            Button button = this.mConfirmBtn;
            if (button != null) {
                PluginProperty<ISelfDisciplineInfo> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
                if (pluginProperty.LIZ().getPunchDuration() == this.selectedDuration && Intrinsics.areEqual(pluginProperty.LIZ().getCurrentTarget(), this.selectedTarget)) {
                    z = false;
                }
                button.setSelected(z);
                return;
            }
            return;
        }
        Button button2 = this.mConfirmBtn;
        if (button2 != null) {
            button2.setSelected(true);
        }
        LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().setCurrentTarget(this.selectedTarget);
    }
}
