package com.bytedance.android.livesdk.chatroom.widget;

import X.C0A7J;
import X.C0XNL;
import X.C1487670ohu;
import X.C1487680ohv;
import X.C1487690ohw;
import X.C1487710ohy;
import X.C1596160rWt;
import X.C2359291HGy;
import X.C2361391HPa;
import X.C2361401HPb;
import X.C2471609fb;
import X.InterfaceC1487730oi0;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.viewmodel.CommonGuideViewModel;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class CommonGuideDialog extends BaseLiveDialog implements View.OnClickListener {
    public HSImageView guideButtonIv;
    public TextView guideButtonTv;
    public HSImageView guideIcon;
    public LinearLayout guideSubTitleContainer;
    public TextView guideTitle;
    public C0A7J message;
    public final CommonGuideViewModel viewModel;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final CommonGuideViewModel getViewModel() {
        return this.viewModel;
    }

    private final void bindData() {
        String idStr;
        User owner;
        String idStr2;
        Long lValueOf;
        User owner2;
        C0A7J c0a7j = this.message;
        if (c0a7j != null) {
            updateGuideIcon(c0a7j.d, c0a7j.i);
            updateGuideTitle(c0a7j.b);
            updateSubTitle(c0a7j.c);
            updateButton(c0a7j.e, c0a7j.g);
            String buttonActionSchema = c0a7j.f;
            Intrinsics.checkNotNullExpressionValue(buttonActionSchema, "buttonActionSchema");
            Long lValueOf2 = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) buttonActionSchema, (CharSequence) "webcast_audiotalk_invite", false, 2, (Object) null)) {
                HashMap map = new HashMap();
                Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                map.put("live_type", "voice_live");
                if (currentRoom != null && (owner2 = currentRoom.getOwner()) != null) {
                    idStr2 = owner2.getIdStr();
                } else {
                    idStr2 = null;
                }
                map.put("anchor_id", String.valueOf(idStr2));
                if (currentRoom != null) {
                    lValueOf = Long.valueOf(currentRoom.getId());
                } else {
                    lValueOf = null;
                }
                map.put("room_id", String.valueOf(lValueOf));
                map.put("request_page", "popup");
                C2359291HGy.LIZLLL().sendLog("livesdk_guest_apply_guide_show", map, new Object[0]);
            }
            String buttonActionSchema2 = c0a7j.f;
            Intrinsics.checkNotNullExpressionValue(buttonActionSchema2, "buttonActionSchema");
            if (StringsKt__StringsKt.contains$default((CharSequence) buttonActionSchema2, (CharSequence) "webcast_inroom_bigparty", false, 2, (Object) null)) {
                HashMap map2 = new HashMap();
                Room currentRoom2 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                map2.put("live_type", "video_live");
                if (currentRoom2 != null && (owner = currentRoom2.getOwner()) != null) {
                    idStr = owner.getIdStr();
                } else {
                    idStr = null;
                }
                map2.put("anchor_id", String.valueOf(idStr));
                if (currentRoom2 != null) {
                    lValueOf2 = Long.valueOf(currentRoom2.getId());
                }
                map2.put("room_id", String.valueOf(lValueOf2));
                map2.put("request_page", "popup");
                C2359291HGy.LIZLLL().sendLog("livesdk_guest_apply_guide_show", map2, new Object[0]);
            }
        }
    }

    private final void updateGuideTitle(Text text) {
        TextView textView;
        Spannable text2 = parseText(text);
        if (text2 != null && (textView = this.guideTitle) != null) {
            textView.setText(text2);
        }
    }

    private final Spannable parseText(Text text) {
        if (text == null) {
            return null;
        }
        String defaultPattern = text.getDefaultPattern();
        if (text.getKey() != null) {
            String strLIZ = C2361391HPa.LIZIZ().LIZ(text.getKey());
            if (TextUtils.isEmpty(defaultPattern) && !TextUtils.isEmpty(strLIZ)) {
                C2361401HPb.LIZ().LIZIZ(text.getKey(), strLIZ, "guidDialog");
            }
            if (strLIZ != null) {
                defaultPattern = strLIZ;
            }
        }
        return C1596160rWt.LJIIIIZZ(defaultPattern, text);
    }

    public void com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        CommonGuideViewModel commonGuideViewModel = this.viewModel;
        if (commonGuideViewModel != null) {
            String str = null;
            if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
                if (numValueOf.intValue() == R.id.kc5) {
                    commonGuideViewModel.a.LIZ(new C1487710ohy());
                    return;
                }
                if (numValueOf.intValue() != R.id.kcm) {
                    return;
                }
                C1487670ohu c1487670ohu = commonGuideViewModel.a;
                C0A7J c0a7j = this.message;
                if (c0a7j != null) {
                    str = c0a7j.f;
                }
                c1487670ohu.LIZ(new C1487690ohw(str));
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d38e7);
        this.guideIcon = (HSImageView) findViewById(R.id.hm4);
        this.guideTitle = (TextView) findViewById(R.id.hor);
        this.guideSubTitleContainer = (LinearLayout) findViewById(R.id.ke__res_0x7f0a46e9);
        this.guideButtonTv = (TextView) findViewById(R.id.kcm);
        this.guideButtonIv = (HSImageView) findViewById(R.id.kci);
        View viewFindViewById = findViewById(R.id.kc5);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
        TextView textView = this.guideButtonTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        CommonGuideViewModel commonGuideViewModel = this.viewModel;
        if (commonGuideViewModel != null) {
            InterfaceC1487730oi0 interfaceC1487730oi0 = commonGuideViewModel.a.LIZ;
            if (interfaceC1487730oi0 instanceof C1487680ohv) {
                this.message = ((C1487680ohv) interfaceC1487730oi0).LIZ;
                bindData();
            } else {
                dismiss();
            }
        }
    }

    private final void updateSubTitle(List<? extends C2471609fb> list) {
        if (list != null) {
            for (C2471609fb c2471609fb : list) {
                String str = c2471609fb.LIZ;
                if (Intrinsics.areEqual(str, "img")) {
                    ImageModel imageModel = c2471609fb.LJFF;
                    final ImageView imageView = new ImageView(getContext());
                    LiveImageUtils.LJIILIIL(imageView, imageModel, new ImageLoadListenerAdapter() { // from class: X.04vT
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                        public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b32);
                            if (layoutParams != null) {
                                layoutParams.height = iLJIIIIZZ;
                                layoutParams.width = (i / i2) * iLJIIIIZZ;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        }
                    });
                    LinearLayout linearLayout = this.guideSubTitleContainer;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView, linearLayout.getChildCount());
                    }
                } else if (Intrinsics.areEqual(str, "rich_text")) {
                    String str2 = c2471609fb.LIZJ;
                    int i = c2471609fb.LIZLLL;
                    String str3 = c2471609fb.LIZIZ;
                    TextView textView = new TextView(getContext());
                    textView.setText(str3);
                    try {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.com297", "usubtit", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    textView.setTextSize(1, i);
                    textView.setMaxLines(1);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout linearLayout2 = this.guideSubTitleContainer;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(textView, linearLayout2.getChildCount(), new LinearLayout.LayoutParams(-2, -2));
                    }
                }
            }
        }
    }

    public CommonGuideDialog(Context context, CommonGuideViewModel commonGuideViewModel) {
        super(context, true);
        this.viewModel = commonGuideViewModel;
    }

    private final void updateGuideIcon(ImageModel imageModel, boolean z) {
        if (z) {
            ImageUtil.LJIIL(this.guideIcon, imageModel);
        } else {
            ImageLoader.LJFF(this.guideIcon, imageModel);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CommonGuideDialog commonGuideDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(commonGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, commonGuideDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(commonGuideDialog, view);
        }
    }

    private final void updateButton(Text text, ImageModel imageModel) {
        TextView textView = this.guideButtonTv;
        if (textView != null) {
            textView.setText(parseText(text));
        }
        ImageLoader.LJFF(this.guideButtonIv, imageModel);
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CommonGuideDialog commonGuideDialog, View view) {
        String simpleName;
        commonGuideDialog.com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(commonGuideDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.com297", "com_bytedance_android_livesdk_chatroom_widget_CommonGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
