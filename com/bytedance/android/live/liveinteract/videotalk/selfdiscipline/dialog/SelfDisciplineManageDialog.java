package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog;

import X.C05F3;
import X.C1127904Mo;
import X.C1295704vQ;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1566205xx;
import X.C1621630sBy;
import X.C297540Bef;
import X.C309360Bxj;
import X.C311330C2e;
import X.C312410C6i;
import X.C312540C6v;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class SelfDisciplineManageDialog extends CommonBottomDialog {
    public final Lazy mCloseDialog$delegate;
    public final CompositeDisposable mCompositeDisposable;
    public final boolean mIsSelfDisciplineOn;
    public final Lazy mSelectTargetCallback$delegate;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39d7;
    }

    private final RoomCenterDialog getMCloseDialog() {
        return (RoomCenterDialog) this.mCloseDialog$delegate.getValue();
    }

    private final C312540C6v getMSelectTargetCallback() {
        return (C312540C6v) this.mSelectTargetCallback$delegate.getValue();
    }

    private final String getModeName() {
        SelfDisciplineContext.i.getClass();
        return C311330C2e.LJ();
    }

    private final void initView() {
        initTitleRightRegion();
        initSettingRegion();
        initOperationBtn();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    public final void showCloseDialog() {
        if (!getMCloseDialog().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(getMCloseDialog());
        }
    }

    public final void showRoomIntroDialog() {
        IRoom value;
        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        iMiddlewareBroadcastService.openRoomIntroDialog(fragmentActivityLIZIZ, value, LiveMode.VIDEO, null, null, null, null);
    }

    public final void showTargetSelectDialog() {
        CharSequence text;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextView textView = (TextView) findViewById(R.id._29__res_0x7f0abdc2);
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SelfDisciplineTargetDialog(context, String.valueOf(text), LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().getTargetList(), getMSelectTargetCallback()));
    }

    private final void init() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableLJII;
        initView();
        SelfDisciplineContext.i.getClass();
        SelfDisciplineContext selfDisciplineContextLIZLLL = C311330C2e.LIZLLL();
        if (selfDisciplineContextLIZLLL != null && (interfaceC1162204ZtBl1 = selfDisciplineContextLIZLLL.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableLJII = RxUtilKt.LJII(observableOnValueChanged, new ALambdaS890S0100000_6(this, 401))) != null) {
            bind(disposableLJII);
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1127904Mo.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 402), 194));
        if (disposableSubscribe != null) {
            bind(disposableSubscribe);
        }
    }

    private final void initOperationBtn() {
        CharSequence text;
        if (this.mIsSelfDisciplineOn) {
            TextView textView = (TextView) findViewById(R.id.cls);
            if (textView != null) {
                textView.setSelected(false);
            }
            ((TextView) findViewById(R.id.cls)).setText(R.string.__res_0x7f11aef7);
        } else {
            TextView textView2 = (TextView) findViewById(R.id.cls);
            if (textView2 != null) {
                TextView textView3 = (TextView) findViewById(R.id._29__res_0x7f0abdc2);
                if (textView3 != null) {
                    text = textView3.getText();
                } else {
                    text = null;
                }
                textView2.setSelected(!StringsKt__StringsKt.isBlank(String.valueOf(text)));
            }
            ((TextView) findViewById(R.id.cls)).setText(R.string.__res_0x7f11aef1);
        }
        View viewFindViewById = findViewById(R.id.cls);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 403)));
        }
    }

    private final void initTitleRightRegion() {
        int i;
        ((TextView) findViewById(R.id.tv_title)).setText(getModeName());
        ImageView imageView = (ImageView) findViewById(R.id.m5f);
        int i2 = 4;
        if (this.mIsSelfDisciplineOn) {
            i = 4;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        View viewFindViewById = findViewById(R.id.m5f);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 406)));
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_close);
        if (this.mIsSelfDisciplineOn) {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        View viewFindViewById2 = findViewById(R.id.iv_close);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 407)));
        }
    }

    public final RoomCenterDialog buildCloseDialog() {
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 2);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a90;
        c1456850nuC.LIZ.LJFF = getContext().getResources().getString(R.string.__res_0x7f11aeec, getModeName());
        c1456850nuC.LIZIZ(R.string.__res_0x7f11aeeb);
        c1456850nuC.LIZ.LJII = 17;
        c1456850nuC.LIZJ(R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0C6w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c1456850nuC.LJ(R.string.__res_0x7f11a373, new DialogInterface.OnClickListener() { // from class: X.0C6t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                dialogInterface.dismiss();
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJLJJL(2);
                SelfDisciplineContext.i.getClass();
                C0C1Y c0c1yLJFF = C311330C2e.LJFF();
                if (c0c1yLJFF != null) {
                    c0c1yLJFF.setSelfDisciplineStatus(2, "", null);
                }
            }
        });
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJIJI = true;
        c1456860nuD.LJIJJ = false;
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        Intrinsics.checkNotNullExpressionValue(roomCenterDialogLIZ, "create(...)");
        return roomCenterDialogLIZ;
    }

    private final void initSettingRegion() {
        TextView textView = (TextView) findViewById(R.id._29__res_0x7f0abdc2);
        if (textView != null) {
            textView.setText(LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().getCurrentTarget());
        }
        View viewFindViewById = findViewById(R.id.xq8);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 404)));
        }
        if (Intrinsics.areEqual(getModeName(), C1621630sBy.LJJIII(R.string.__res_0x7f11aef6))) {
            ((TextView) findViewById(R.id._29__res_0x7f0abdc3)).setText(getContext().getResources().getString(R.string.__res_0x7f11aef4));
            ((TextView) findViewById(R.id.yb6)).setText(getContext().getResources().getString(R.string.__res_0x7f11aef2));
        } else {
            ((TextView) findViewById(R.id._29__res_0x7f0abdc3)).setText(getContext().getResources().getString(R.string.__res_0x7f11aef5));
            ((TextView) findViewById(R.id.yb6)).setText(getContext().getResources().getString(R.string.__res_0x7f11aef3));
        }
        View viewFindViewById2 = findViewById(R.id.wf2);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 405)));
        }
    }

    private final boolean bind(Disposable disposable) {
        return this.mCompositeDisposable.add(disposable);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        init();
    }

    private final boolean isSameTarget(String str) {
        return Intrinsics.areEqual(LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().getCurrentTarget(), str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfDisciplineManageDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCompositeDisposable = new CompositeDisposable();
        this.mCloseDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 122));
        SelfDisciplineContext.i.getClass();
        this.mIsSelfDisciplineOn = C311330C2e.LJI();
        this.mSelectTargetCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 123));
    }

    public final void handleTargetSelected(String target) {
        String str;
        Intrinsics.checkNotNullParameter(target, "target");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        C312410C6i.LIZ.getClass();
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LJI()) {
            str = "after_mode";
        } else {
            str = "before_mode";
        }
        linkedHashMap.put("edit_time", str);
        linkedHashMap.put("discipline_theme", target);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_set_discipline_theme_click", linkedHashMap, IRoom.class);
        TextView textView = (TextView) findViewById(R.id._29__res_0x7f0abdc2);
        if (textView != null) {
            textView.setText(target);
        }
        if (this.mIsSelfDisciplineOn) {
            TextView textView2 = (TextView) findViewById(R.id.cls);
            if (textView2 != null) {
                textView2.setSelected(!isSameTarget(target));
                return;
            }
            return;
        }
        TextView textView3 = (TextView) findViewById(R.id.cls);
        if (textView3 != null) {
            textView3.setSelected(true);
        }
        LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().setCurrentTarget(target);
    }
}
