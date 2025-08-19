package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.RevenueUtils;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.Mp4EnhancedEnterPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.OpenAssetVideoPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.view.UserEnterLevelView;
import com.bytedance.android.livesdk.interactivity.enteranim.view.UserEnterRankView;
import com.bytedance.android.livesdk.interactivity.enteranim.view.UserSpecialEntryView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603820rjF {
    public final HashMap<AnimPlayer.PlayerType, AnimPlayer<?>> LIZ = new HashMap<>();
    public boolean LIZIZ = false;

    public static AnimPlayer.PlayerType LIZ(BaseEnterUserMessage baseEnterUserMessage) {
        IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
        if (baseEnterUserMessage instanceof C1599860rcr) {
            return AnimPlayer.PlayerType.WindScreen;
        }
        if (baseEnterUserMessage instanceof C1593160rS3) {
            return AnimPlayer.PlayerType.Ecom;
        }
        if (baseEnterUserMessage instanceof C1593130rS0) {
            return AnimPlayer.PlayerType.GameDownLoad;
        }
        if (baseEnterUserMessage instanceof C1604630rkY) {
            return AnimPlayer.PlayerType.OpenAssetVideo;
        }
        if (iEffectConfigBean != null) {
            if (iEffectConfigBean.getType() == 4) {
                return AnimPlayer.PlayerType.Vigo;
            }
            if (iEffectConfigBean.getType() == 5) {
                return AnimPlayer.PlayerType.WebpEnter;
            }
            if (iEffectConfigBean.getType() == 3) {
                return AnimPlayer.PlayerType.SpecialEnterAnim;
            }
            if (iEffectConfigBean.getType() == 2) {
                return AnimPlayer.PlayerType.BigEnterAnim;
            }
            if (iEffectConfigBean.getType() == 1) {
                return AnimPlayer.PlayerType.SmallEnterAnim;
            }
            if (iEffectConfigBean.getType() == 6) {
                return AnimPlayer.PlayerType.HotsoonDriveEnter;
            }
            if (iEffectConfigBean.getType() == 7) {
                return AnimPlayer.PlayerType.HotsoonDriveWebp;
            }
            if (iEffectConfigBean.getType() == 8) {
                return AnimPlayer.PlayerType.CustomEnter;
            }
            if (iEffectConfigBean.getType() == 9) {
                return AnimPlayer.PlayerType.Mp4EnhancedEnter;
            }
            return AnimPlayer.PlayerType.UnKnownEffect;
        }
        return AnimPlayer.PlayerType.DouyinDefault;
    }

    public final void LIZIZ(final InteractivityPlatformContext interactivityPlatformContext, final DataCenter dataCenter) {
        if (interactivityPlatformContext != null && dataCenter != null) {
            int i = 0;
            AnimPlayer<?>[] animPlayerArr = {new AnimPlayer<C1593160rS3>(interactivityPlatformContext, dataCenter) { // from class: X.0rjA
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.Ecom;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.0rZl, android.view.View] */
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    C1593160rS3 c1593160rS3 = (C1593160rS3) baseEnterUserMessage;
                    final ?? r2 = new LinearLayout(viewGroup.getContext()) { // from class: X.0rZl
                        public TextView a;
                        public HSImageView b;

                        public final void LIZ(C1593160rS3 c1593160rS32) {
                            if (c1593160rS32 == null) {
                                return;
                            }
                            setTextContent(c1593160rS32);
                            setEcomIcon(c1593160rS32);
                            setBackgroundResource(R.drawable.__res_0x7f0861a0);
                        }

                        private void setEcomIcon(C1593160rS3 c1593160rS32) {
                            if (TextUtils.isEmpty(c1593160rS32.LJIJI)) {
                                this.b.setImageResource(R.drawable.__res_0x7f086c6f);
                            } else {
                                ImageLoader.LJIIJ(this.b, c1593160rS32.LJIJI);
                            }
                        }

                        {
                            LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d3aeb, this);
                            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._18a_res_0x7f0ab725);
                            this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mw7);
                            setGravity(16);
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.EcomEnterTrayView", "com_bytedance_android_livesdk_interactivity_enteranim_view_EcomEnterTrayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        private void setTextContent(C1593160rS3 c1593160rS32) {
                            String string;
                            String string2;
                            if (TextUtils.isEmpty(c1593160rS32.LJFF)) {
                                string = getContext().getString(R.string.__res_0x7f1195b3);
                            } else {
                                string = c1593160rS32.LJFF;
                            }
                            long j = c1593160rS32.LJIJ;
                            if (j == 1) {
                                string2 = getContext().getString(R.string.__res_0x7f1195b5, c1593160rS32.LIZIZ, string);
                            } else {
                                string2 = getContext().getString(R.string.__res_0x7f1195b4, c1593160rS32.LIZIZ, LiveCountDisplayUtil.getDisplayCount(j), string);
                            }
                            this.a.setText(string2);
                        }
                    };
                    r2.LIZ(c1593160rS3);
                    r2.setX(viewGroup.getWidth());
                    r2.setY(0.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView((View) r2, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r2.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, marginLayoutParams);
                    Animator animatorLIZJ = C1604290rk0.LIZJ(r2, new C1604270rjy() { // from class: X.0rja
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() {
                            interfaceC1604510rkM.getClass();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, r2);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                    RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_SALE));
                    RevenueUtils.LIZ("EcomBarrage", viewGroup, c1593160rS3, c1604150rjm.LIZIZ);
                    MiddlewareLiveLogger.inst().sendLog("buying_comment_show", IRoom.class);
                }
            }, new AnimPlayer<C1593130rS0>(interactivityPlatformContext, dataCenter) { // from class: X.0rjB
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.GameDownLoad;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    String showMsg;
                    InterfaceC1162204Zt<IRoom> room;
                    String currentUserIdStr;
                    Long lValueOf;
                    String anchorId;
                    InterfaceC1591810rPs roomDataContext;
                    InterfaceC1162204Zt<IRoom> room2;
                    IRoom value;
                    IRoom value2;
                    IRoom value3;
                    IMiddlewareUserCenter iMiddlewareUserCenterUser;
                    InterfaceC1591810rPs roomDataContext2;
                    C1593130rS0 gameDownloadData = (C1593130rS0) baseEnterUserMessage;
                    final C1049703wq c1049703wq = new C1049703wq(viewGroup.getContext());
                    c1049703wq.setX(viewGroup.getWidth());
                    c1049703wq.setY(0.0f);
                    Intrinsics.checkNotNullParameter(gameDownloadData, "gameDownloadData");
                    long j = gameDownloadData.LJIJI;
                    if (((int) j) == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(gameDownloadData.LJIJ);
                        sb.append(' ');
                        sb.append(gameDownloadData.LJIJJ);
                        sb.append(gameDownloadData.LJIJJLI);
                        showMsg = StringBuilderCache.release(sb);
                    } else {
                        showMsg = c1049703wq.getContext().getString(R.string.__res_0x7f1197b6, gameDownloadData.LJIJ, LiveCountDisplayUtil.getDisplayCount(j), gameDownloadData.LJIJJ, gameDownloadData.LJIJJLI);
                        Intrinsics.checkNotNull(showMsg);
                    }
                    TextView textView = c1049703wq.a;
                    if (textView != null) {
                        textView.setText(showMsg);
                    }
                    if (gameDownloadData.LJIL == 1) {
                        String gameName = gameDownloadData.LJIJJLI;
                        Intrinsics.checkNotNullExpressionValue(gameName, "gameName");
                        Intrinsics.checkNotNullParameter(showMsg, "showMsg");
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        LiveMode streamType = null;
                        if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
                            room = roomDataContext2.getRoom();
                        } else {
                            room = null;
                        }
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                        } else {
                            currentUserIdStr = null;
                        }
                        Pair[] pairArr = new Pair[6];
                        if (room != null && (value3 = room.getValue()) != null) {
                            lValueOf = Long.valueOf(value3.getRoomId());
                        } else {
                            lValueOf = null;
                        }
                        pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
                        if (room != null && (value2 = room.getValue()) != null) {
                            anchorId = value2.getAnchorId();
                        } else {
                            anchorId = null;
                        }
                        pairArr[1] = TuplesKt.to("anchor_id", String.valueOf(anchorId));
                        pairArr[2] = TuplesKt.to("user_id", String.valueOf(currentUserIdStr));
                        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        if (iRoomContextService2 != null && (roomDataContext = iRoomContextService2.getRoomDataContext(null, 0L)) != null && (room2 = roomDataContext.getRoom()) != null && (value = room2.getValue()) != null) {
                            streamType = value.getStreamType();
                        }
                        pairArr[3] = TuplesKt.to("live_type", C0C7G.LIZ(streamType));
                        pairArr[4] = TuplesKt.to("game_name", gameName);
                        pairArr[5] = TuplesKt.to("message_detail", showMsg);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_game_promote_user_book_message_show", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, IRoom.class);
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView(c1049703wq, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c1049703wq.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1049703wq, marginLayoutParams);
                    Animator animatorLIZJ = C1604290rk0.LIZJ(c1049703wq, new C1604270rjy() { // from class: X.0rjb
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1049703wq);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                    RevenueUtils.LIZ("GameDownload", viewGroup, gameDownloadData, c1604150rjm.LIZIZ);
                }
            }, new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjL
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.SpecialEnterAnim;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
                    if (iEffectConfigBean == null) {
                        return;
                    }
                    final UserSpecialEntryView userSpecialEntryView = (UserSpecialEntryView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4322, viewGroup, false);
                    userSpecialEntryView.LIZ(baseEnterUserMessage, C1588260rK9.LIZ(this.LIZIZ));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userSpecialEntryView, R.id.dv4);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1604150rjm.LIZJ);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) userSpecialEntryView.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(userSpecialEntryView, marginLayoutParams);
                    userSpecialEntryView.setX(viewGroup.getWidth());
                    userSpecialEntryView.setY(0.0f);
                    viewGroup.addView(userSpecialEntryView);
                    Animator animatorLIZIZ = C1604290rk0.LIZIZ(userSpecialEntryView, new C1604270rjy() { // from class: X.0rjN
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() {
                            View view;
                            int width;
                            UserSpecialEntryView userSpecialEntryView2 = (UserSpecialEntryView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userSpecialEntryView, R.id._4tm_res_0x7f0ac7c0);
                            if (userSpecialEntryView2 != null && (view = userSpecialEntryView2.d) != null && userSpecialEntryView2.c != null && (width = view.getWidth() - userSpecialEntryView2.c.getWidth()) > 0) {
                                ObjectAnimator.ofInt(userSpecialEntryView2.c, "scrollX", 0, width).setDuration(userSpecialEntryView2.f).start();
                            }
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, userSpecialEntryView);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, -1, -1, iEffectConfigBean.getStayTime(), LIZLLL(), false);
                    animatorLIZIZ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZIZ;
                }
            }, new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjG
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.BigEnterAnim;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
                    if (iEffectConfigBean == null) {
                        return;
                    }
                    final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d431a, viewGroup, false);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pux);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.jin);
                    viewGroup2.setX(viewGroup.getWidth());
                    viewGroup2.setY(0.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView(viewGroup2, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.mo__res_0x7f0a5593);
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.mpc);
                    final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1vd_res_0x7f0ab520);
                    if (iEffectConfigBean.getAvatarPos() == 1) {
                        hSImageView.setVisibility(0);
                        ImageLoader.LJIIJ(hSImageView, baseEnterUserMessage.LIZJ);
                    } else {
                        hSImageView.setVisibility(8);
                    }
                    if (iEffectConfigBean.getIcon() != null && !Lists.isEmpty(iEffectConfigBean.getIcon().getUrls())) {
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(iEffectConfigBean.getIcon().getUrls().get(0)));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    C1588260rK9.LIZIZ(textView, iEffectConfigBean, this.LIZIZ);
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0rjt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            textView.setSelected(true);
                        }
                    });
                    Animator animatorLIZIZ = C1604290rk0.LIZIZ(viewGroup2, new C1604270rjy() { // from class: X.0rjc
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, 40, -40, -1, LIZLLL(), false);
                    animatorLIZIZ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZIZ;
                }
            }, new C1603910rjO(interactivityPlatformContext, dataCenter), new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjH
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.WebpEnter;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) throws Throwable {
                    String strLIZ;
                    if (baseEnterUserMessage.LJIIJ == null) {
                        return;
                    }
                    final C1603090ri4 c1603090ri4 = new C1603090ri4(context);
                    c1603090ri4.D1(baseEnterUserMessage, C1588260rK9.LIZ(this.LIZIZ));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1603090ri4, c1604150rjm.LIZJ);
                    c1603090ri4.setX(0.0f);
                    c1603090ri4.setY(0.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView(c1603090ri4, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c1603090ri4.getLayoutParams();
                    marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(175.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1603090ri4, marginLayoutParams);
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d431b, viewGroup, false);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.gravity = 80;
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    marginLayoutParams2.bottomMargin = C1621630sBy.LIZJ(79.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams2);
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_m_res_0x7f0aca73);
                    C1603950rjS c1603950rjS = baseEnterUserMessage.LJIIJJI;
                    if (c1603950rjS != null) {
                        strLIZ = c1603950rjS.LIZ(context);
                    } else {
                        strLIZ = null;
                    }
                    if (!TextUtils.isEmpty(strLIZ)) {
                        Uri uriBuild = new Uri.Builder().scheme("file").path(strLIZ).build();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriBuild);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    Animator animatorLIZJ = C1604290rk0.LIZJ(c1603090ri4, new C1604270rjy() { // from class: X.0rjY
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() throws Resources.NotFoundException {
                            c1603090ri4.E1();
                            c1603090ri4.H1();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1603090ri4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                }
            }, new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjE
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.Vigo;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    if (baseEnterUserMessage.LJIIJ == null) {
                        return;
                    }
                    final C1603090ri4 c1603090ri4 = new C1603090ri4(context);
                    c1603090ri4.D1(baseEnterUserMessage, C1588260rK9.LIZ(this.LIZIZ));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1603090ri4, c1604150rjm.LIZJ);
                    c1603090ri4.setX(0.0f);
                    c1603090ri4.setY(0.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView(c1603090ri4, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c1603090ri4.getLayoutParams();
                    marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(175.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1603090ri4, marginLayoutParams);
                    Animator animatorLIZJ = C1604290rk0.LIZJ(c1603090ri4, new C1604270rjy() { // from class: X.0rjD
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() throws Resources.NotFoundException {
                            C1603090ri4 c1603090ri42 = c1603090ri4;
                            c1603090ri42.d.setVisibility(0);
                            ObjectAnimator.ofFloat(c1603090ri42.d, "alpha", 0.0f, 1.0f).setDuration(334L).start();
                            c1603090ri4.E1();
                            c1603090ri4.H1();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1603090ri4);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                }
            }, new C1603760rj9(interactivityPlatformContext, dataCenter), new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjM
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.LevelEnter;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4317, viewGroup, false);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                    UserEnterLevelView userEnterLevelView = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
                    userEnterLevelView.setUI(baseEnterUserMessage);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(userEnterLevelView, c1604150rjm.LIZJ);
                    UserEnterRankView userEnterRankView = (UserEnterRankView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ofh);
                    userEnterRankView.setupUI(baseEnterUserMessage);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(userEnterRankView, c1604150rjm.LIZJ);
                    viewGroup2.setX(viewGroup.getWidth());
                    viewGroup2.setY(0.0f);
                    viewGroup.addView(viewGroup2);
                    Animator animatorLIZJ = C1604290rk0.LIZJ(viewGroup2, new C1604270rjy() { // from class: X.0rjW
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() throws Resources.NotFoundException {
                            UserEnterLevelView userEnterLevelView2 = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
                            if (userEnterLevelView2 != null) {
                                userEnterLevelView2.LIZJ();
                            }
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                    RevenueUtils.LIZ("HotsoonLevelEnter", viewGroup, baseEnterUserMessage, c1604150rjm.LIZIZ);
                }
            }, new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjK
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.HotsoonDriveEnter;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    baseEnterUserMessage.getClass();
                    final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4316, viewGroup, false);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                    UserEnterLevelView userEnterLevelView = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
                    userEnterLevelView.LIZLLL(baseEnterUserMessage, C1621630sBy.LIZJ(22.0f), C1621630sBy.LJJIII(R.string.__res_0x7f119647));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(userEnterLevelView, c1604150rjm.LIZJ);
                    HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.awk);
                    if (baseEnterUserMessage.LJIIJ.getIcon() != null) {
                        hSImageView.setVisibility(0);
                        ImageLoader.LJFF(hSImageView, baseEnterUserMessage.LJIIJ.getIcon());
                    }
                    viewGroup2.setX(viewGroup.getWidth());
                    viewGroup2.setY(0.0f);
                    viewGroup.addView(viewGroup2);
                    Animator animatorLIZJ = C1604290rk0.LIZJ(viewGroup2, new C1604270rjy() { // from class: X.0rjU
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() throws Resources.NotFoundException {
                            UserEnterLevelView userEnterLevelView2 = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
                            if (userEnterLevelView2 != null) {
                                userEnterLevelView2.LIZJ();
                            }
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                }
            }, new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjI
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.HotsoonDriveWebp;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) throws Throwable {
                    String strLIZ;
                    if (baseEnterUserMessage.LJIIJ == null) {
                        return;
                    }
                    final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4316, viewGroup, false);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                    UserEnterLevelView userEnterLevelView = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
                    userEnterLevelView.LIZLLL(baseEnterUserMessage, C1621630sBy.LIZJ(22.0f), C1621630sBy.LJJIII(R.string.__res_0x7f119647));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(userEnterLevelView, c1604150rjm.LIZJ);
                    viewGroup2.setX(viewGroup.getWidth());
                    viewGroup2.setY(0.0f);
                    viewGroup.addView(viewGroup2);
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d431b, viewGroup, false);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    marginLayoutParams2.bottomMargin = c1604150rjm.LIZ - (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cd6) - C1621630sBy.LIZJ(78.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams2);
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_m_res_0x7f0aca73);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) draweeView.getLayoutParams();
                    layoutParams2.height = C1621630sBy.LIZJ(255.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(draweeView, layoutParams2);
                    C1603950rjS c1603950rjS = baseEnterUserMessage.LJIIJJI;
                    if (c1603950rjS != null) {
                        strLIZ = c1603950rjS.LIZ(context);
                    } else {
                        strLIZ = null;
                    }
                    if (!TextUtils.isEmpty(strLIZ)) {
                        Uri uriBuild = new Uri.Builder().scheme("file").path(strLIZ).build();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriBuild);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    Animator animatorLIZJ = C1604290rk0.LIZJ(viewGroup2, new C1604270rjy() { // from class: X.0rjV
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy
                        public final void LIZ() throws Resources.NotFoundException {
                            UserEnterLevelView userEnterLevelView2 = (UserEnterLevelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4tj_res_0x7f0ac7bd);
                            if (userEnterLevelView2 != null) {
                                userEnterLevelView2.LIZJ();
                            }
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                }
            }, new AnimPlayer<BaseEnterUserMessage>(interactivityPlatformContext, dataCenter) { // from class: X.0rjJ
                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final AnimPlayer.PlayerType LIZIZ() {
                    return AnimPlayer.PlayerType.SmallEnterAnim;
                }

                @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
                public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, Context context, C1604150rjm c1604150rjm, final ViewGroup viewGroup, final InterfaceC1604510rkM interfaceC1604510rkM) {
                    IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
                    if (iEffectConfigBean == null) {
                        return;
                    }
                    final ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d431a, viewGroup, false);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pux);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.jin);
                    viewGroup2.setX(viewGroup.getWidth());
                    viewGroup2.setY(0.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    viewGroup.addView(viewGroup2, layoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                    marginLayoutParams.bottomMargin = c1604150rjm.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.nj1);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._2_h_res_0x7f0abe45);
                    if (iEffectConfigBean.getTextIcon() != null && !Lists.isEmpty(iEffectConfigBean.getTextIcon().getUrls())) {
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(iEffectConfigBean.getTextIcon().getUrls().get(0)));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    C1588260rK9.LIZIZ(textView, iEffectConfigBean, this.LIZIZ);
                    textView.setSelected(true);
                    Animator animatorLIZJ = C1604290rk0.LIZJ(viewGroup2, new C1604270rjy() { // from class: X.0rjd
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                            ((C1603750rj8) interfaceC1604510rkM).LIZ();
                        }

                        @Override // X.C1604270rjy, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC1604510rkM interfaceC1604510rkM2 = interfaceC1604510rkM;
                            if (interfaceC1604510rkM2 != null) {
                                ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                            }
                        }
                    }, LIZLLL());
                    animatorLIZJ.start();
                    ((C1603750rj8) interfaceC1604510rkM).LIZ.i = animatorLIZJ;
                }
            }, new OpenAssetVideoPlayer(interactivityPlatformContext, dataCenter), new Mp4EnhancedEnterPlayer(interactivityPlatformContext, dataCenter)};
            do {
                AnimPlayer<?> animPlayer = animPlayerArr[i];
                this.LIZ.put(animPlayer.LIZIZ(), animPlayer);
                i++;
            } while (i < 14);
            this.LIZIZ = true;
        }
    }
}
