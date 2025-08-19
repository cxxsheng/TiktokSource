package com.bytedance.android.livesdk.announcement.highlight;

import X.C04YG;
import X.C060O;
import X.C0Q3R;
import X.C0Q9S;
import X.C1263404qD;
import X.C1430760nE7;
import X.C1449190nhq;
import X.C1487900oiH;
import X.C1558305wg;
import X.C1580720r7z;
import X.C1593480rSZ;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1872707Fa;
import X.C2359291HGy;
import X.C2423809Uz;
import X.C2453209cd;
import X.C264100AGn;
import X.C945080aal;
import X.C950560ajb;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1593920rTH;
import X.InterfaceC1702406ep;
import X.InterfaceC1818706xa;
import X.InterfaceC672040QHn;
import X.ViewOnClickListenerC1274604s1;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS139S0100000_52;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.interactivity.api.DragContainer;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.message.model.AnnouncementAppointmentInfoMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class AnnouncementHighlightAnchorWidgetOpt extends AbsAnnouncementHighlightWidgetOpt implements InterfaceC672040QHn, OnMessageListener {
    public static final /* synthetic */ int D = 0;
    public boolean A;
    public Disposable C;
    public View w;
    public View x;
    public View y;
    public C0Q9S z;
    public final int v = 7;
    public int B = C0Q3R.LJ;

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final int th() {
        return this.B;
    }

    @Override // X.InterfaceC672040QHn
    public final void LIZ() {
        RxBus.LIZJ().LIZ(new C060O(true));
    }

    public final void Fh() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtV50;
        DragContainer dragContainer = this.g;
        int y = 0;
        if (dragContainer != null && this.c) {
            y = (int) (dragContainer.getY() + dragContainer.getHeight());
        }
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (!interfaceC1593920rTHLIZ.oR0()) && (interfaceC1162204ZtV50 = interfaceC1593920rTHLIZ.v50()) != null) {
            interfaceC1162204ZtV50.setValue(Integer.valueOf(y));
        }
        Ch("announcement bottom change");
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("data_blink_is_playing", this);
            dataCenter.removeObserver("data_effect_or_wgame_is_playing", this);
            dataCenter.removeObserver("data_guess_game_show", this);
        }
        Ch("AnnouncementWidget unload");
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final void xh() {
        super.xh();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Map<String, Boolean> map = AbsAnnouncementHighlightWidgetOpt.s;
            Boolean bool = Boolean.FALSE;
            map.put("game_blink", dataCenter.get("data_blink_is_playing", (String) bool));
            map.put("game_effect", dataCenter.get("data_effect_or_wgame_is_playing", (String) bool));
            map.put("game_drawer_guess", dataCenter.get("data_guess_game_show", (String) bool));
        }
    }

    public final void Ih() {
        C264100AGn c264100AGn;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        zh("anchor_cancel");
        HighlightItem highlightItem = this.j;
        if (highlightItem != null && (c264100AGn = highlightItem.appointmentData) != null) {
            long j = c264100AGn.LJI;
            if (j != 0) {
                this.d = 2;
                CompositeDisposable compositeDisposable = this.a;
                AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                Observable<C1430760nE7<Object, Extra>> observableUnPublishAnnouncementOpt = announcementApi.unPublishAnnouncementOpt(currentUserIdStr, j);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                compositeDisposable.add(observableUnPublishAnnouncementOpt.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 31), 5), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 32), 5)));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final void Kg() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0Q9S c0q9s;
        C1558305wg c1558305wg;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.containerView.getContext()), R.layout.__res_0x7f0d3c47, this.containerView, false);
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1558305wg c1558305wg2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fl3);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = new View(this.containerView.getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        this.y = view;
        ViewParent viewParent = this.containerView;
        if (viewParent instanceof C0Q9S) {
            c0q9s = (C0Q9S) viewParent;
        } else {
            c0q9s = null;
        }
        this.z = c0q9s;
        if (c0q9s != null) {
            View view2 = this.w;
            if (view2 != null) {
                c0q9s.LJFF(C0Q3R.LIZLLL, view2);
            }
            int i = AbsAnnouncementHighlightWidgetOpt.f6230t;
            c0q9s.LJII(i, AbsAnnouncementHighlightWidgetOpt.u, i);
            DragContainer dragContainer = this.g;
            if (dragContainer != null) {
                dragContainer.setDragParentView(c0q9s);
                c0q9s.LIZ(dragContainer);
            }
            if (PublicScreenStyleHelper.LJIILJJIL) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    c1558305wg = (C1558305wg) dataCenter.get("cmd_data_interact_public_screen_height_change");
                } else {
                    c1558305wg = null;
                }
                if (c1558305wg instanceof C1558305wg) {
                    c1558305wg2 = c1558305wg;
                }
                Kh(c1558305wg2);
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    dataCenter2.observe("cmd_data_interact_public_screen_height_change", this);
                }
            } else {
                View view3 = this.y;
                if (view3 != null) {
                    c0q9s.LIZLLL(C0Q3R.LJ, view3);
                }
            }
            c0q9s.setDragCallback(this);
        }
        ConstraintLayout constraintLayout = this.q;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS59S0100000_22(this, 14));
        }
        DragContainer dragContainer2 = this.g;
        if (dragContainer2 != null) {
            dragContainer2.setEnableDrag(true);
        }
        ConstraintLayout constraintLayout2 = this.q;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086089));
        }
        View view4 = this.i;
        if (view4 != null) {
            view4.setVisibility(4);
        }
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.l;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = this.k;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0842dd);
        }
        ImageView imageView2 = this.k;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ViewOnClickListenerC1274604s1(new AnnouncementHighlightAnchorWidgetOpt$customDragView$2(this), 500L));
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061c8f));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        long j;
        TextView textView;
        if (iMessage instanceof AnnouncementAppointmentInfoMessage) {
            C2423809Uz c2423809Uz = ((AnnouncementAppointmentInfoMessage) iMessage).a;
            if (c2423809Uz != null) {
                j = c2423809Uz.b;
            } else {
                j = 0;
            }
            if (this.c && (textView = this.f6231m) != null) {
                textView.setText(Eh(j));
            }
        }
    }

    @Override // X.InterfaceC672040QHn
    public final void g6(boolean z) {
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        View view = this.x;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.scaleX(f).setDuration(200L).start();
            ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.scaleY(f).setDuration(200L);
            if (duration != null) {
                duration.start();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final void zh(String reason) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUn1;
        Intrinsics.checkNotNullParameter(reason, "reason");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtUn1 = roomContextLIZLLL.Un1()) != null) {
            interfaceC1162204ZtUn1.setValue(Boolean.FALSE);
        }
        if (!this.A) {
            DragContainer dragContainer = this.g;
            if (dragContainer != null) {
                dragContainer.setVisibility(4);
                dragContainer.setTranslationX(dragContainer.c);
                dragContainer.setTranslationY(dragContainer.d);
            }
            C1449190nhq.LIZIZ(reason, "", true);
        } else {
            this.A = false;
        }
        Fh();
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final void Ah(HighlightItem item) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUn1;
        Intrinsics.checkNotNullParameter(item, "item");
        this.j = item;
        long j = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtUn1 = roomContextLIZLLL.Un1()) != null) {
            interfaceC1162204ZtUn1.setValue(Boolean.TRUE);
        }
        Hh(item);
        C264100AGn c264100AGn = item.appointmentData;
        if (c264100AGn != null) {
            j = c264100AGn.LJ;
        }
        TextView textView = this.f6231m;
        if (textView != null) {
            textView.setText(Eh(j));
        }
        Ig(item);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        DragContainer dragContainer = this.g;
        if (dragContainer != null) {
            dragContainer.setVisibility(0);
        }
        DragContainer dragContainer2 = this.g;
        if (dragContainer2 != null) {
            TimonTransmit.android_view_View_post(dragContainer2, new Runnable() { // from class: X.1IDM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Fh();
                }
            });
        }
        C1487900oiH.LJIIIIZZ(true, item.appointmentData, true, false);
        C1449190nhq.LIZLLL("highlight", true);
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final void Bh(HighlightItem item) {
        long j;
        Intrinsics.checkNotNullParameter(item, "item");
        this.j = item;
        if (C950560ajb.LIZ.getValue().booleanValue()) {
            Hh(item);
            C264100AGn c264100AGn = item.appointmentData;
            if (c264100AGn != null) {
                j = c264100AGn.LJ;
            } else {
                j = 0;
            }
            TextView textView = this.f6231m;
            if (textView != null) {
                textView.setText(Eh(j));
            }
            Ig(item);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            DragContainer dragContainer = this.g;
            if (dragContainer != null) {
                dragContainer.setVisibility(0);
            }
            DragContainer dragContainer2 = this.g;
            if (dragContainer2 != null) {
                TimonTransmit.android_view_View_post(dragContainer2, new Runnable() { // from class: X.1IDN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Fh();
                    }
                });
            }
            C1487900oiH.LJIIIIZZ(true, item.appointmentData, true, false);
            C1449190nhq.LIZLLL("highlight", true);
        }
    }

    public final String Eh(long j) {
        if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            long j2 = 10000;
            if (j % j2 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j / j2);
                sb.append((char) 19975);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb2.append(str);
            sb2.append((char) 19975);
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(j);
    }

    public final void Hh(HighlightItem highlightItem) {
        long j;
        String str;
        String str2;
        TextView textView;
        C264100AGn c264100AGn = highlightItem.appointmentData;
        if (c264100AGn != null) {
            j = c264100AGn.LIZ;
        } else {
            j = 0;
        }
        long j2 = j * 1000;
        if (c264100AGn == null || (str = c264100AGn.LJIIL) == null) {
            str = new SimpleDateFormat("HH:mm").format(Long.valueOf(j2));
        }
        C264100AGn c264100AGn2 = highlightItem.appointmentData;
        if (c264100AGn2 != null && (str2 = c264100AGn2.LJIIJJI) != null && (textView = this.h) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            textView.setText(StringBuilderCache.release(sb));
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061c8f));
        }
    }

    public final void Kh(C1558305wg c1558305wg) {
        DragContainer dragContainer;
        int measuredHeight;
        if (this.d != 1) {
            ALogger.i("anchor_highlight", "announcement is not visible");
            return;
        }
        View view = this.y;
        if (view != null) {
            int i = C0Q3R.LJ;
            if (c1558305wg != null && (dragContainer = this.g) != null) {
                i = c1558305wg.LIZIZ + c1558305wg.LIZ + C1593480rSZ.LIZ;
                Integer numValueOf = Integer.valueOf(dragContainer.getHeight());
                if (numValueOf.intValue() > 0) {
                    measuredHeight = numValueOf.intValue();
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    dragContainer.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    measuredHeight = dragContainer.getMeasuredHeight();
                }
                int height = (this.containerView.getHeight() - C0Q3R.LIZLLL) - measuredHeight;
                if (i > height) {
                    i = height;
                }
            }
            this.B = i;
            C0Q9S c0q9s = this.z;
            if (c0q9s != null) {
                c0q9s.LIZLLL(i, view);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update forbidden area. height=");
            sb.append(i);
            ALogger.i("anchor_highlight", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onLoad(objArr);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS935S0100000_51(this, 14));
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_effect_or_wgame_is_playing", this);
            dataCenter.observe("data_guess_game_show", this);
            dataCenter.observe("data_blink_is_playing", this);
        }
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        this.C = RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS906S0100000_22(this, 141), 5));
    }

    public final void Dh(final View view) {
        C264100AGn c264100AGn;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUn1;
        HighlightItem highlightItem = this.j;
        C264100AGn c264100AGn2 = null;
        if (highlightItem != null) {
            c264100AGn = highlightItem.appointmentData;
        } else {
            c264100AGn = null;
        }
        C1487900oiH.LJII(c264100AGn, true);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtUn1 = roomContextLIZLLL.Un1()) != null) {
            interfaceC1162204ZtUn1.setValue(Boolean.FALSE);
        }
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        int iLJFF = sharedPrefHelperLIZIZ.LJFF("live.pref.PREF_ANNOUNCE_HIGHLIGHT_CLOSE_TIME", 0);
        if (iLJFF > 3) {
            Ih();
            new LinkedHashMap();
            C1263404qD c1263404qD = new C1263404qD();
            c1263404qD.LIZIZ = "取消";
            c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.1IDJ
                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    C264100AGn c264100AGn3;
                    HighlightItem highlightItem2 = this.LIZIZ.j;
                    if (highlightItem2 != null) {
                        c264100AGn3 = highlightItem2.appointmentData;
                    } else {
                        c264100AGn3 = null;
                    }
                    HashMap mapLJ = C1487900oiH.LJ(c264100AGn3, true, true);
                    mapLJ.put("click_area", "cancel");
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_cancel_popup_click", mapLJ, new Object[0]);
                }
            };
            C1263404qD c1263404qD2 = new C1263404qD();
            c1263404qD2.LIZIZ = "关闭";
            c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAnchorWidgetOpt$showDialog$sureAction$1$1
                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    C264100AGn c264100AGn3;
                    C264100AGn c264100AGn4;
                    SharedPrefHelper sharedPrefHelperLIZIZ2 = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
                    sharedPrefHelperLIZIZ2.LJIIIZ(0, "live.pref.PREF_ANNOUNCE_HIGHLIGHT_CLOSE_TIME");
                    sharedPrefHelperLIZIZ2.LIZ();
                    HighlightItem highlightItem2 = this.LIZIZ.j;
                    if (highlightItem2 != null) {
                        c264100AGn3 = highlightItem2.appointmentData;
                    } else {
                        c264100AGn3 = null;
                    }
                    HashMap mapLJ = C1487900oiH.LJ(c264100AGn3, true, true);
                    mapLJ.put("click_area", "close");
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_cancel_popup_click", mapLJ, new Object[0]);
                    AnnouncementHighlightAnchorWidgetOpt announcementHighlightAnchorWidgetOpt = this.LIZIZ;
                    HighlightItem highlightItem3 = announcementHighlightAnchorWidgetOpt.j;
                    if (highlightItem3 != null && (c264100AGn4 = highlightItem3.appointmentData) != null) {
                        long j = c264100AGn4.LJI;
                        CompositeDisposable compositeDisposable = announcementHighlightAnchorWidgetOpt.a;
                        Observable observableSubmitAnnouncementOpt$default = AnnouncementApi.CC.submitAnnouncementOpt$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, "", "", false, "", 0L, 0, true, "", announcementHighlightAnchorWidgetOpt.v, j, 0L, null, MessageConstant.CommandId.COMMAND_BASE, null);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        compositeDisposable.add(observableSubmitAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) AFLambdaS402S0000000_43.get$arr$(85), 5), new AConsumerS139S0100000_52((Function1) AFLambdaS355S0000000_3.get$arr$(72), 5)));
                        announcementHighlightAnchorWidgetOpt.Ih();
                    }
                }
            };
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1872707Fa c1872707Fa = new C1872707Fa(context);
            c1872707Fa.LIZIZ = "提示";
            c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f118f8b);
            c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
            c1872707Fa.LJIIJ = false;
            c1872707Fa.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f085fbb);
            c1872707Fa.LIZ();
            HighlightItem highlightItem2 = this.j;
            if (highlightItem2 != null) {
                c264100AGn2 = highlightItem2.appointmentData;
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_cancel_popup_show", C1487900oiH.LJ(c264100AGn2, true, true), new Object[0]);
            return;
        }
        sharedPrefHelperLIZIZ.LJIIIZ(Integer.valueOf(iLJFF + 1), "live.pref.PREF_ANNOUNCE_HIGHLIGHT_CLOSE_TIME");
        sharedPrefHelperLIZIZ.LIZ();
        Ih();
    }

    @Override // X.InterfaceC672040QHn
    public final void onDragFinish(boolean z) {
        C0Q9S c0q9s;
        Pair pairLJIIIZ;
        long roomId;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (z) {
            Dh(this.containerView);
        } else {
            DragContainer dragContainer = this.g;
            if (dragContainer != null && (c0q9s = this.z) != null && (pairLJIIIZ = c0q9s.LJIIIZ(dragContainer)) != null) {
                if (this.g != null) {
                    HighlightApi highlightApi = (HighlightApi) LiveClient.get().getService(HighlightApi.class);
                    long j = 0;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                        roomId = value.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    double dFloatValue = ((Number) pairLJIIIZ.getFirst()).floatValue();
                    double dFloatValue2 = ((Number) pairLJIIIZ.getSecond()).floatValue();
                    long j2 = this.f;
                    HighlightItem highlightItem = this.e;
                    if (highlightItem != null) {
                        j = highlightItem.itemId;
                    }
                    RxUtilKt.LIZIZ(highlightApi.updateHighlightContainerPosition(roomId, dFloatValue, dFloatValue2, j2, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS139S0100000_52((Function1) AFLambdaS377S0000000_19.get$arr$(58), 5), new AConsumerS139S0100000_52((Function1) AFLambdaS401S0000000_42.get$arr$(5), 5)), this.a);
                }
                HighlightItem highlightItem2 = this.e;
                if (highlightItem2 != null) {
                    C2453209cd c2453209cd = new C2453209cd();
                    c2453209cd.LIZ = ((Number) pairLJIIIZ.getFirst()).floatValue();
                    c2453209cd.LIZIZ = ((Number) pairLJIIIZ.getSecond()).floatValue();
                    highlightItem2.position = c2453209cd;
                }
                Fh();
            }
        }
        RxBus.LIZJ().LIZ(new C060O(false));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidgetOpt
    public final void vh(KVData kvData) {
        HighlightItem highlightItem;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        String key = kvData.getKey();
        switch (key.hashCode()) {
            case -1477684366:
                if (key.equals("cmd_data_interact_public_screen_height_change")) {
                    Object data = kvData.getData();
                    if (!(data instanceof C1558305wg)) {
                        data = null;
                    }
                    int i = this.B;
                    Kh((C1558305wg) data);
                    if (i != this.B && (highlightItem = this.e) != null) {
                        Ig(highlightItem);
                        break;
                    }
                }
                break;
            case -1126599662:
                if (key.equals("data_effect_or_wgame_is_playing")) {
                    Jh((Boolean) kvData.getData(), "game_effect");
                    break;
                }
                break;
            case 1650649809:
                if (key.equals("data_blink_is_playing")) {
                    Jh((Boolean) kvData.getData(), "game_blink");
                    break;
                }
                break;
            case 1982638125:
                if (key.equals("data_guess_game_show")) {
                    Jh((Boolean) kvData.getData(), "game_drawer_guess");
                    break;
                }
                break;
        }
    }

    public final void Jh(Boolean bool, String str) {
        AbsAnnouncementHighlightWidgetOpt.s.put(str, Boolean.valueOf(Intrinsics.areEqual(bool, Boolean.TRUE)));
        uh();
    }
}
