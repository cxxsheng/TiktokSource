package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.C05F3;
import X.C0BT6;
import X.C0C5M;
import X.C0CCE;
import X.C0Q6W;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C313420CAf;
import X.InterfaceC1702406ep;
import X.InterfaceC309910Byc;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkIntegrationGuidDialog;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkIntegrationGuidDialog extends CommonBottomDialog {
    public static final C0BT6 Companion = new Object() { // from class: X.0BT6
    };
    public final Animation animationBgIn;
    public final Animation animationBgOut;
    public final Animation animationIn;
    public final Animation animationOut;
    public DataCenter dataCenter;
    public boolean initSelectDynamic;
    public boolean initSelectEqual;
    public CompositeDisposable mCompositeDisposable;
    public boolean updateSelectDynamic;
    public boolean updateSelectEqual;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39cf;
    }

    public final Animation getAnimationBgIn() {
        return this.animationBgIn;
    }

    public final Animation getAnimationBgOut() {
        return this.animationBgOut;
    }

    public final Animation getAnimationIn() {
        return this.animationIn;
    }

    public final Animation getAnimationOut() {
        return this.animationOut;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog
    public void onBackPressed() {
        goOut();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    private final void goIn() {
        this.animationIn.setDuration(250L);
        Animation animation = this.animationIn;
        if (animation != null) {
            findViewById(R.id.xwv).startAnimation(animation);
        }
        Animation animation2 = this.animationBgIn;
        if (animation2 != null) {
            findViewById(R.id.ssz).startAnimation(animation2);
        }
        this.animationBgIn.setFillAfter(true);
    }

    public final void goOut() {
        this.animationOut.setDuration(250L);
        Animation animation = this.animationOut;
        if (animation != null) {
            findViewById(R.id.xwv).startAnimation(animation);
        }
        this.animationOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.0BT5
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation2) {
                this.a.dismiss();
            }
        });
        Animation animation2 = this.animationBgOut;
        if (animation2 != null) {
            findViewById(R.id.ssz).startAnimation(animation2);
        }
    }

    public final void updateResGuideImage() {
        String res1v6Pin;
        if (this.updateSelectEqual) {
            if (this.updateSelectDynamic) {
                res1v6Pin = C0Q6W.LJJLIIJ().getEqualDynamic();
            } else {
                res1v6Pin = C0Q6W.LJJLIIJ().getEqualPin();
            }
        } else if (this.updateSelectDynamic) {
            res1v6Pin = C0Q6W.LJJLIIJ().getRes1v6Dynamic();
        } else {
            res1v6Pin = C0Q6W.LJJLIIJ().getRes1v6Pin();
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        c1615680s2NLJIIJJI.LJII(res1v6Pin);
        c1615680s2NLJIIJJI.LJFF((ImageView) findViewById(R.id.m43));
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public final void enableDynamicWindow(boolean z) {
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            interfaceC309910BycLIZ.d0(z, null);
        }
        goOut();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        boolean zContains;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        super.onCreate(bundle);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIILZL("new_user_link_panel");
        goIn();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ssz), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 393)));
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
            if (c0c5mLJJIII2.LIZ == 8) {
                this.initSelectEqual = false;
                this.updateSelectEqual = false;
                findViewById(R.id.ntl).setBackgroundResource(R.drawable.__res_0x7f08728b);
                findViewById(R.id.mx9).setBackgroundColor(0);
            } else {
                this.initSelectEqual = true;
                this.updateSelectEqual = true;
                findViewById(R.id.mx9).setBackgroundResource(R.drawable.__res_0x7f08728b);
                findViewById(R.id.ntl).setBackgroundColor(0);
            }
        }
        if (C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab")) {
            ((TextView) findViewById(R.id._178_res_0x7f0ab71f)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b24));
        } else {
            ((TextView) findViewById(R.id._178_res_0x7f0ab71f)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b23));
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null) {
            Switch r6 = (Switch) findViewById(R.id.zos);
            if (C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab")) {
                if (!list.contains(4)) {
                    zContains = true;
                } else {
                    zContains = false;
                }
            } else {
                zContains = list.contains(4);
            }
            r6.setChecked(zContains);
            boolean zContains2 = list.contains(4);
            this.initSelectDynamic = zContains2;
            this.updateSelectDynamic = zContains2;
        }
        updateResGuideImage();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zos), new CompoundButton.OnCheckedChangeListener() { // from class: X.0BT4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VideoTalkIntegrationGuidDialog videoTalkIntegrationGuidDialog = this.a;
                if (C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab")) {
                    if (!z) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                videoTalkIntegrationGuidDialog.updateSelectDynamic = z;
                this.a.updateResGuideImage();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ntl), new ACListenerS40S0100000_2(this, 413));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.mx9), new ACListenerS40S0100000_2(this, 414));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cis), new ACListenerS43S0100000_6(this, 177));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_new_connection_panel_show", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkIntegrationGuidDialog(Context context, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.mCompositeDisposable = new CompositeDisposable();
        this.animationBgIn = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036a);
        this.animationBgOut = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036b);
        this.animationIn = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036c);
        this.animationOut = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01036d);
    }

    public final void switchScene(int i, boolean z) {
        String str;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(c0c5mLJJIII2.LIZ), null, map);
        }
        TalkRoomLogUtils.LJLZ(map);
        if (i == 12) {
            str = "party";
        } else {
            str = "radio";
        }
        map.put("selection", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, IRoom.class);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchScene current ");
            sb.append(c0c5mLJJIII);
            sb.append(" toScene:");
            sb.append(i);
            sb.append(" dynamicSeat:");
            sb.append(z);
            ALogger.d("VideoTalkIntegrationGuidDialog", StringBuilderCache.release(sb));
            if (c0c5mLJJIII.LIZ == i && LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ) == z) {
                return;
            }
        }
        this.dataCenter.lambda$put$1("data_room_video_talk_log_open_success_for_enter_from", "new_user_link_panel");
        this.dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "switch_link_type");
        int videoTalkLayout = LinkMicUILayout.getVideoTalkLayout(i, z);
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            interfaceC309910BycLIZ.LLIIZ(i, Integer.valueOf(videoTalkLayout), "VideoTalkIntegrationGuidDialog");
        }
        goOut();
    }
}
