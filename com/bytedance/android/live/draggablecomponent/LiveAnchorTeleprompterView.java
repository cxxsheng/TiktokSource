package com.bytedance.android.live.draggablecomponent;

import X.C04YG;
import X.C052F;
import X.C052G;
import X.C052I;
import X.C052M;
import X.C06O4;
import X.C06O6;
import X.C06OB;
import X.C0XNL;
import X.C1261504pu;
import X.C1281304t6;
import X.C1621630sBy;
import X.C1623650sFE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.InfoBoxBackGround;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveAnchorTeleprompterView extends FrameLayout implements C06O6 {
    public C06O4 a;
    public final LiveAnchorTeleprompterView b;
    public final ViewGroup c;
    public final ConstraintLayout d;
    public final ConstraintLayout e;
    public final NestedScrollView f;
    public Disposable g;
    public final Lazy h;
    public final HSImageView i;
    public final HSImageView j;

    @Override // X.C06O6
    public final void LIZ() {
    }

    @Override // X.C06O6
    public long getIdentity() {
        return 0L;
    }

    @Override // X.C06O6
    public C06O4 getDraggableConfig() {
        return this.a;
    }

    @Override // X.C06O6
    public View getMView() {
        return this.b;
    }

    @Override // X.C06O6
    public final void onDestroy() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final C06OB getTeleprompterVm() {
        return (C06OB) this.h.getValue();
    }

    public void setDraggableConfig(C06O4 c06o4) {
        Intrinsics.checkNotNullParameter(c06o4, "<set-?>");
        this.a = c06o4;
    }

    public static void LIZJ(boolean z) {
        C052G c052gMonitor;
        String str;
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ != null && (c052gMonitor = c052mLIZ.monitor()) != null) {
            C052I c052i = new C052I("livesdk_telepromoter_components_show");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c052i.LIZIZ(str, "status");
            c052gMonitor.LIZ(c052i.LIZ());
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.draggablecomponent.LiveAnchorTeleprompterView", "com_bytedance_android_live_draggablecomponent_LiveAnchorTeleprompterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) {
        C052G c052gMonitor;
        Long l;
        C052F c052f;
        C052F c052f2;
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ != null && (c052gMonitor = c052mLIZ.monitor()) != null) {
            C052I c052i = new C052I("livesdk_draggable_close_dialog_click");
            Object tag = getTag();
            String str2 = null;
            if ((tag instanceof C052F) && (c052f2 = (C052F) tag) != null) {
                l = c052f2.LIZ;
            } else {
                l = null;
            }
            c052i.LIZIZ(l, "type");
            Object tag2 = getTag();
            if ((tag2 instanceof C052F) && (c052f = (C052F) tag2) != null) {
                str2 = c052f.LIZIZ;
            }
            c052i.LIZIZ(str2, Scene.SCENE_SERVICE);
            c052i.LIZIZ(str, "button_type");
            c052gMonitor.LIZ(c052i.LIZ());
        }
    }

    public final void LJ(InfoBoxBackGround infoBoxBackGround) {
        if (infoBoxBackGround != null) {
            String str = infoBoxBackGround.backgroundColor;
            if (str != null && (!TextUtils.isEmpty(str))) {
                ConstraintLayout constraintLayout = this.d;
                if (constraintLayout != null) {
                    constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                ConstraintLayout constraintLayout2 = this.e;
                if (constraintLayout2 != null) {
                    constraintLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
            }
            Long l = infoBoxBackGround.backgroundAlpha;
            if (l != null) {
                long jLongValue = l.longValue();
                ConstraintLayout constraintLayout3 = this.d;
                if (constraintLayout3 != null) {
                    constraintLayout3.setAlpha(jLongValue / 100.0f);
                }
                ConstraintLayout constraintLayout4 = this.e;
                if (constraintLayout4 != null) {
                    constraintLayout4.setAlpha(jLongValue / 100.0f);
                }
            }
            ImageModel imageModel = infoBoxBackGround.backgroundImage;
            if (imageModel != null) {
                ImageLoader.LJFF(this.i, imageModel);
                ImageLoader.LJFF(this.j, imageModel);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C052G c052gMonitor;
        Long l;
        C052F c052f;
        C052F c052f2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        if (z) {
            C06OB teleprompterVm = getTeleprompterVm();
            if (teleprompterVm != null && (interfaceC1162204ZtZk12 = teleprompterVm.Zk1()) != null) {
                interfaceC1162204ZtZk12.setValue(Boolean.FALSE);
            }
            ConstraintLayout constraintLayout = this.d;
            if (constraintLayout != null) {
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout);
            }
            ConstraintLayout constraintLayout2 = this.e;
            if (constraintLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout2);
            }
        } else {
            C06OB teleprompterVm2 = getTeleprompterVm();
            if (teleprompterVm2 != null && (interfaceC1162204ZtZk1 = teleprompterVm2.Zk1()) != null) {
                interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
            }
            ConstraintLayout constraintLayout3 = this.e;
            if (constraintLayout3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout3);
            }
            ConstraintLayout constraintLayout4 = this.d;
            if (constraintLayout4 != null) {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout4);
            }
        }
        LIZJ(z);
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ != null && (c052gMonitor = c052mLIZ.monitor()) != null) {
            C052I c052i = new C052I("livesdk_draggable_component_click");
            Object tag = getTag();
            String str = null;
            if ((tag instanceof C052F) && (c052f2 = (C052F) tag) != null) {
                l = c052f2.LIZ;
            } else {
                l = null;
            }
            c052i.LIZIZ(l, "type");
            Object tag2 = getTag();
            if ((tag2 instanceof C052F) && (c052f = (C052F) tag2) != null) {
                str = c052f.LIZIZ;
            }
            c052i.LIZIZ(str, Scene.SCENE_SERVICE);
            c052gMonitor.LIZ(c052i.LIZ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnchorTeleprompterView(final Context context) {
        boolean z;
        int iLJIL;
        int iLJIIJ;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z2;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        C06OB teleprompterVm;
        InterfaceC1162704Zy interfaceC1162704Zy2;
        Observable observableOnValueChanged2;
        C06OB teleprompterVm2;
        InterfaceC1162704Zy interfaceC1162704Zy3;
        Observable observableOnValueChanged3;
        C06OB teleprompterVm3;
        InterfaceC1162704Zy interfaceC1162704Zy4;
        Observable observableOnValueChanged4;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InfoBoxBackGround infoBoxBackGround;
        CharSequence charSequence;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        CharSequence charSequence2;
        InterfaceC1162304Zu interfaceC1162304Zu3;
        CharSequence charSequence3;
        InterfaceC1162304Zu interfaceC1162304Zu4;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (DigHoleScreenUtil.LIZIZ(context, true, z)) {
            iLJIL = C1621630sBy.LJIL() - UtilityKotlinExtentionsKt.LJIIJ(52);
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(128);
        } else {
            iLJIL = (C1621630sBy.LJIL() - C1621630sBy.LJJII()) - UtilityKotlinExtentionsKt.LJIIJ(52);
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(128);
        }
        this.a = new C06O4(5, iLJIL - iLJIIJ, 46);
        this.b = this;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(32));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f0f, this);
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        } else {
            viewGroup = null;
        }
        this.c = viewGroup;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0u);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0x);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0s);
        this.d = constraintLayout;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o01);
        this.e = constraintLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0w);
        this.f = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0r);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0q);
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o0t);
        this.j = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o02);
        if (constraintLayout2 != null) {
            layoutParams = constraintLayout2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int screenWidth = ScreenUtils.getScreenWidth();
        if (marginLayoutParams != null) {
            marginLayoutParams.width = (screenWidth - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
        }
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams);
        }
        C06OB teleprompterVm4 = getTeleprompterVm();
        if (teleprompterVm4 != null && (interfaceC1162204ZtZk12 = teleprompterVm4.Zk1()) != null && interfaceC1162204ZtZk12.getValue().booleanValue()) {
            if (constraintLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout2);
            }
            if (constraintLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout);
            }
        } else {
            if (constraintLayout != null) {
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout);
            }
            if (constraintLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIL(constraintLayout2);
            }
        }
        C06OB teleprompterVm5 = getTeleprompterVm();
        if (teleprompterVm5 != null && (interfaceC1162204ZtZk1 = teleprompterVm5.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ(!z2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 313));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 314));
        }
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup, new View.OnLongClickListener() { // from class: com.bytedance.android.live.draggablecomponent.LiveAnchorTeleprompterView.4
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, AnonymousClass4.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(AnonymousClass4 anonymousClass4, View view) {
                    C052G c052gMonitor;
                    Long l;
                    C052F c052f;
                    C052F c052f2;
                    String simpleName;
                    String str = null;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(anonymousClass4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.draggablecomponent.LiveAnchorTeleprompterView$4", "com_bytedance_android_live_draggablecomponent_LiveAnchorTeleprompterView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    anonymousClass4.getClass();
                    C052M c052mLIZ = C1623650sFE.LIZ();
                    if (c052mLIZ != null && (c052gMonitor = c052mLIZ.monitor()) != null) {
                        LiveAnchorTeleprompterView liveAnchorTeleprompterView = this;
                        C052I c052i = new C052I("livesdk_draggable_close_dialog_show");
                        Object tag = liveAnchorTeleprompterView.getTag();
                        if ((tag instanceof C052F) && (c052f2 = (C052F) tag) != null) {
                            l = c052f2.LIZ;
                        } else {
                            l = null;
                        }
                        c052i.LIZIZ(l, "type");
                        Object tag2 = liveAnchorTeleprompterView.getTag();
                        if ((tag2 instanceof C052F) && (c052f = (C052F) tag2) != null) {
                            str = c052f.LIZIZ;
                        }
                        c052i.LIZIZ(str, Scene.SCENE_SERVICE);
                        c052gMonitor.LIZ(c052i.LIZ());
                    }
                    C1281304t6 c1281304t6 = new C1281304t6(context);
                    c1281304t6.LIZ(R.string.__res_0x7f1193b3, new ALambdaS939S0100000_2(this, 5));
                    c1281304t6.LIZ(R.string.__res_0x7f1193a6, new ALambdaS939S0100000_2(this, 6));
                    c1281304t6.LIZIZ.LIZJ = new C1261504pu(new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11921e)), new ALambdaS939S0100000_2(this, 7));
                    c1281304t6.LIZIZ.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonBottomDialog(c1281304t6.LIZ, c1281304t6.LIZIZ));
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        if (textView2 != null) {
            C06OB teleprompterVm6 = getTeleprompterVm();
            if (teleprompterVm6 != null && (interfaceC1162304Zu4 = (InterfaceC1162304Zu) teleprompterVm6.c.LIZ(teleprompterVm6, C06OB.h[1])) != null) {
                charSequence3 = (CharSequence) interfaceC1162304Zu4.getValue();
            } else {
                charSequence3 = null;
            }
            textView2.setText(charSequence3);
        }
        if (textView != null) {
            C06OB teleprompterVm7 = getTeleprompterVm();
            if (teleprompterVm7 != null && (interfaceC1162304Zu3 = (InterfaceC1162304Zu) teleprompterVm7.b.LIZ(teleprompterVm7, C06OB.h[0])) != null) {
                charSequence2 = (CharSequence) interfaceC1162304Zu3.getValue();
            } else {
                charSequence2 = null;
            }
            textView.setText(charSequence2);
        }
        if (textView3 != null) {
            C06OB teleprompterVm8 = getTeleprompterVm();
            if (teleprompterVm8 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) teleprompterVm8.d.LIZ(teleprompterVm8, C06OB.h[2])) != null) {
                charSequence = (CharSequence) interfaceC1162304Zu2.getValue();
            } else {
                charSequence = null;
            }
            textView3.setText(charSequence);
        }
        C06OB teleprompterVm9 = getTeleprompterVm();
        if (teleprompterVm9 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) teleprompterVm9.e.LIZ(teleprompterVm9, C06OB.h[3])) != null && (infoBoxBackGround = (InfoBoxBackGround) interfaceC1162304Zu.getValue()) != null) {
            LJ(infoBoxBackGround);
        }
        if (textView2 != null && (teleprompterVm3 = getTeleprompterVm()) != null && (interfaceC1162704Zy4 = (InterfaceC1162704Zy) teleprompterVm3.c.LIZ(teleprompterVm3, C06OB.h[1])) != null && (observableOnValueChanged4 = interfaceC1162704Zy4.onValueChanged()) != null) {
            observableOnValueChanged4.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(textView2, 34), 8));
        }
        if (textView != null && (teleprompterVm2 = getTeleprompterVm()) != null && (interfaceC1162704Zy3 = (InterfaceC1162704Zy) teleprompterVm2.b.LIZ(teleprompterVm2, C06OB.h[0])) != null && (observableOnValueChanged3 = interfaceC1162704Zy3.onValueChanged()) != null) {
            observableOnValueChanged3.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(textView, 35), 8));
        }
        if (textView3 != null && (teleprompterVm = getTeleprompterVm()) != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) teleprompterVm.d.LIZ(teleprompterVm, C06OB.h[2])) != null && (observableOnValueChanged2 = interfaceC1162704Zy2.onValueChanged()) != null) {
            observableOnValueChanged2.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(textView3, 36), 8));
        }
        C06OB teleprompterVm10 = getTeleprompterVm();
        if (teleprompterVm10 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) teleprompterVm10.e.LIZ(teleprompterVm10, C06OB.h[3])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 37), 8));
        }
    }
}
