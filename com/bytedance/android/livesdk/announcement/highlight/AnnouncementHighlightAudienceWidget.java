package com.bytedance.android.livesdk.announcement.highlight;

import X.AbstractC1816306xC;
import X.C04YG;
import X.C0Q3R;
import X.C1408790meg;
import X.C1414450mno;
import X.C1430760nE7;
import X.C1449190nhq;
import X.C1487900oiH;
import X.C1580720r7z;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C18B0;
import X.C2359291HGy;
import X.C264100AGn;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C635240Op5;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1593920rTH;
import X.InterfaceC918970Zue;
import Y.AConsumerS139S0100000_52;
import Y.AObjectS187S0100000_52;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.DragContainer;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS109S0110000_43;
import kotlin.jvm.internal.ALambdaS116S0110000_52;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class AnnouncementHighlightAudienceWidget extends AbsAnnouncementHighlightWidget {
    public boolean v;
    public C264100AGn w;
    public boolean x;
    public boolean y;
    public final Boolean z = C1414450mno.LIZ.getValue();
    public final CompositeDisposable A = new CompositeDisposable();
    public final AObjectS187S0100000_52 B = new AObjectS187S0100000_52(this, 7);

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    public final int th() {
        return C0Q3R.LJ;
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    public final boolean Jg() {
        return !this.x;
    }

    public final void Dh() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtV50;
        DragContainer dragContainer = this.g;
        int y = 0;
        if (dragContainer != null && dragContainer.getVisibility() == 0) {
            y = (int) (dragContainer.getY() + dragContainer.getHeight());
        }
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (!interfaceC1593920rTHLIZ.oR0()) && (interfaceC1162204ZtV50 = interfaceC1593920rTHLIZ.v50()) != null) {
            interfaceC1162204ZtV50.setValue(Integer.valueOf(y));
        }
        Ch("audience announcement bottom change");
    }

    public final void Hh() {
        if (this.y && this.z.booleanValue()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118ff1));
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118ff6));
        }
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        this.v = false;
        this.y = false;
        this.x = false;
        this.a.clear();
        this.A.clear();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("cmd_portrait_row_3_load", this.B);
        }
        Ch("audience announcement unload");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kg() {
        /*
            r6 = this;
            com.bytedance.android.livesdk.interactivity.api.DragContainer r0 = r6.g
            r5 = 0
            if (r0 == 0) goto L8
            r0.setEnableDrag(r5)
        L8:
            android.widget.TextView r1 = r6.h
            if (r1 == 0) goto L16
            r0 = 2131106963(0x7f061c93, float:1.7826492E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r1.setTextColor(r0)
        L16:
            android.widget.ImageView r2 = r6.i
            r3 = 500(0x1f4, double:2.47E-321)
            if (r2 == 0) goto L29
            X.04s1 r1 = new X.04s1
            com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget$customDragView$1 r0 = new com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget$customDragView$1
            r0.<init>(r6)
            r1.<init>(r0, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L29:
            android.widget.TextView r1 = r6.j
            if (r1 == 0) goto L37
            r0 = 2131106961(0x7f061c91, float:1.7826488E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r1.setTextColor(r0)
        L37:
            android.view.ViewGroup r2 = r6.f6229m
            if (r2 == 0) goto L48
            X.04s1 r1 = new X.04s1
            com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget$customDragView$2 r0 = new com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget$customDragView$2
            r0.<init>(r6)
            r1.<init>(r0, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L48:
            android.widget.RelativeLayout r1 = r6.k
            if (r1 == 0) goto L51
            r0 = 8
            r1.setVisibility(r0)
        L51:
            android.view.ViewGroup r0 = r6.f6229m
            if (r0 == 0) goto L58
            r0.setVisibility(r5)
        L58:
            com.bytedance.android.livesdk.interactivity.api.DragContainer r3 = r6.g
            if (r3 == 0) goto L8e
            android.view.ViewGroup r0 = r6.containerView
            if (r0 == 0) goto L63
            r0.addView(r3)
        L63:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.dataCenter
            r1 = 0
            if (r2 == 0) goto L92
            java.lang.String r0 = "cmd_portrait_row_3_load"
            java.lang.Object r2 = r2.get(r0, r1)
            X.06EP r2 = (X.C06EP) r2
            if (r2 == 0) goto L92
            java.lang.Boolean r1 = r2.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L92
            if (r2 == 0) goto L8f
            int r1 = r2.LIZIZ
        L80:
            int r0 = X.C0Q3R.LIZLLL
            if (r1 <= r0) goto L92
            int r0 = r2.LIZIZ
        L86:
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIILJJIL(r0, r3)
            int r0 = com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget.f6228t
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIIL(r3, r0)
        L8e:
            return
        L8f:
            int r1 = X.C0Q3R.LIZLLL
            goto L80
        L92:
            int r0 = X.C0Q3R.LIZLLL
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget.Kg():void");
    }

    /* renamed from: com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget$onLoad$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C18B0, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, AnnouncementHighlightAudienceWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/announcement/highlight/SubscribeAnchorPlayNotifyEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C18B0 c18b0) {
            invoke2(c18b0);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C18B0 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((AnnouncementHighlightAudienceWidget) this.receiver).onEvent(p0);
        }
    }

    public final void onEvent(C18B0 c18b0) {
        Ih(c18b0.LIZ);
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    public final void Ah(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Eh(item);
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    public final void Bh(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (C635240Op5.LIZ.getValue().booleanValue()) {
            Eh(item);
            C264100AGn c264100AGn = this.w;
            boolean z = this.v;
            C1487900oiH.LJIIIIZZ(false, c264100AGn, !z, z);
            C1449190nhq.LIZLLL("highlight", false);
            return;
        }
        Ig(item);
        DragContainer dragContainer = this.g;
        if (dragContainer == null) {
            return;
        }
        TimonTransmit.android_view_View_post(dragContainer, new Runnable() { // from class: X.1IDC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Dh();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C18B0.class).as(autoDispose())).LIZ(new AConsumerS139S0100000_52((Function1) new AnonymousClass1(this), 6));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_portrait_row_3_load", this.B, true);
        }
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    public final void vh(KVData kvData) {
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        String key = kvData.getKey();
        if (key.hashCode() == -1973635064 && key.equals("cmd_update_mini_game_conflict")) {
            AbsAnnouncementHighlightWidget.s.put("game", Boolean.valueOf(Intrinsics.areEqual(kvData.getData(), Boolean.TRUE)));
            uh();
        }
    }

    @Override // com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget
    public final void zh(String reason) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtO60;
        Intrinsics.checkNotNullParameter(reason, "reason");
        DragContainer dragContainer = this.g;
        if (dragContainer != null) {
            dragContainer.setVisibility(4);
        }
        this.v = false;
        C1449190nhq.LIZIZ(reason, "", false);
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (!interfaceC1593920rTHLIZ.oR0()) && (interfaceC1162204ZtO60 = interfaceC1593920rTHLIZ.o60()) != null) {
            interfaceC1162204ZtO60.setValue(Boolean.FALSE);
        }
        Dh();
    }

    public final void Ih(boolean z) {
        int i;
        String strLJJIII;
        if (z != this.v) {
            this.v = z;
            if (z) {
                TextView textView = this.n;
                if (textView != null) {
                    if (this.q) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11901c);
                    } else {
                        strLJJIII = "";
                    }
                    textView.setText(strLJJIII);
                }
                ViewGroup viewGroup = this.f6229m;
                if (viewGroup != null) {
                    viewGroup.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f118ff7));
                }
                if (this.q) {
                    ImageView imageView = this.o;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f086c55);
                        return;
                    }
                    return;
                }
                ImageView imageView2 = this.o;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setVisibility(0);
                return;
            }
            TextView textView2 = this.n;
            if (textView2 != null) {
                Context context = this.context;
                if (this.q) {
                    i = R.string.__res_0x7f11b069;
                } else {
                    i = R.string.__res_0x7f118ff2;
                }
                textView2.setText(context.getText(i));
            }
            ViewGroup viewGroup2 = this.f6229m;
            if (viewGroup2 != null) {
                viewGroup2.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f118ff4));
            }
            if (this.q) {
                if (this.y && this.z.booleanValue()) {
                    ImageView imageView3 = this.o;
                    if (imageView3 == null) {
                        return;
                    }
                    imageView3.setImageResource(R.drawable.__res_0x7f080485);
                    return;
                }
                ImageView imageView4 = this.o;
                if (imageView4 == null) {
                    return;
                }
                imageView4.setImageResource(R.drawable.__res_0x7f086c4f);
                return;
            }
            ImageView imageView5 = this.o;
            if (imageView5 == null) {
                return;
            }
            imageView5.setVisibility(4);
        }
    }

    public final void Jh(boolean z) {
        String nickName;
        String idString;
        Boolean boolValueOf;
        AbstractC1816306xC abstractC1816306xC;
        String str;
        Long lValueOf;
        Map<String, String> map;
        Ih(!this.v);
        if (this.v) {
            IUser iUserAuthor = ((Room) this.dataCenter.get("data_room", (String) new Room())).author();
            if (iUserAuthor == null || (nickName = iUserAuthor.getNickName()) == null) {
                nickName = "用户";
            }
            IUser iUserAuthor2 = ((Room) this.dataCenter.get("data_room", (String) new Room())).author();
            if (iUserAuthor2 == null || (idString = iUserAuthor2.getIdString()) == null) {
                idString = "0";
            }
            C264100AGn c264100AGn = this.w;
            if (c264100AGn != null) {
                long j = c264100AGn.LIZ;
                IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
                boolValueOf = null;
                List<Integer> list = null;
                if (iAnnouncementService != null) {
                    Context context = this.context;
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("enter_from_merge", "audience_live_sticker");
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter instanceof C274770Aj2) {
                        abstractC1816306xC = (AbstractC1816306xC) filter;
                    } else {
                        abstractC1816306xC = null;
                    }
                    if (abstractC1816306xC == null || (map = abstractC1816306xC.LIZ) == null || (str = map.get("enter_method")) == null) {
                        str = "";
                    }
                    pairArr[1] = TuplesKt.to("enter_method", str);
                    C264100AGn c264100AGn2 = this.w;
                    if (c264100AGn2 != null) {
                        lValueOf = Long.valueOf(c264100AGn2.LJI);
                    } else {
                        lValueOf = null;
                    }
                    pairArr[2] = TuplesKt.to("appointment_id", String.valueOf(lValueOf));
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    C264100AGn c264100AGn3 = this.w;
                    if (c264100AGn3 != null) {
                        list = c264100AGn3.LJIIIZ;
                    }
                    boolValueOf = Boolean.valueOf(iAnnouncementService.addAudienceAnnounceCalendar(context, j, idString, nickName, 100, mapMutableMapOf, list));
                }
            } else {
                boolValueOf = Boolean.FALSE;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                if (z) {
                    TimonTransmit.android_view_View_postDelayed(this.containerView, new Runnable() { // from class: X.1IDE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.Hh();
                        }
                    }, 5000L);
                } else {
                    Hh();
                }
            }
            C1487900oiH.LJIIIZ(this.w);
        }
    }

    public final void Eh(HighlightItem highlightItem) {
        String str;
        int i;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        String secUid;
        long j;
        String str2;
        TextView textView;
        String str3;
        String str4;
        DragContainer dragContainer = this.g;
        String str5 = "";
        if (dragContainer != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f118e25));
            C264100AGn c264100AGn = highlightItem.appointmentData;
            if (c264100AGn == null || (str4 = c264100AGn.LJFF) == null) {
                str4 = "";
            }
            sb.append(str4);
            dragContainer.setContentDescription(StringBuilderCache.release(sb));
        }
        C264100AGn c264100AGn2 = highlightItem.appointmentData;
        this.w = c264100AGn2;
        if (this.q) {
            if (c264100AGn2 != null) {
                j = c264100AGn2.LIZ;
            } else {
                j = 0;
            }
            long j2 = j * 1000;
            TextView textView2 = this.j;
            if (textView2 != null) {
                if (c264100AGn2 == null || (str3 = c264100AGn2.LJIIL) == null) {
                    str3 = new SimpleDateFormat("HH:mm").format(Long.valueOf(j2));
                }
                textView2.setText(str3);
            }
            C264100AGn c264100AGn3 = this.w;
            if (c264100AGn3 != null && (str2 = c264100AGn3.LJIIJJI) != null && (textView = this.h) != null) {
                textView.setText(str2);
            }
        } else {
            TextView textView3 = this.j;
            if (textView3 != null) {
                if (c264100AGn2 == null || (str = c264100AGn2.LJFF) == null) {
                    str = "";
                }
                textView3.setText(str);
            }
        }
        C264100AGn c264100AGn4 = highlightItem.appointmentData;
        if (c264100AGn4 != null && !c264100AGn4.LIZIZ) {
            Long lValueOf = null;
            if (C635240Op5.LIZ.getValue().booleanValue()) {
                CompositeDisposable compositeDisposable = this.a;
                AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                C264100AGn c264100AGn5 = highlightItem.appointmentData;
                if (c264100AGn5 != null) {
                    lValueOf = Long.valueOf(c264100AGn5.LJI);
                }
                Intrinsics.checkNotNull(lValueOf);
                Observable observableQueryAnnouncementInfoOpt$default = AnnouncementApi.CC.queryAnnouncementInfoOpt$default(announcementApi, lValueOf.longValue(), false, this.r, 2, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                compositeDisposable.add(observableQueryAnnouncementInfoOpt$default.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 33), 6), new AConsumerS139S0100000_52((Function1) AFLambdaS402S0000000_43.get$arr$(86), 6)));
            } else {
                CompositeDisposable compositeDisposable2 = this.a;
                AnnouncementApi announcementApi2 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null && (secUid = owner.getSecUid()) != null) {
                    str5 = secUid;
                }
                Observable observableQueryAnnouncementInfo$default = AnnouncementApi.CC.queryAnnouncementInfo$default(announcementApi2, str5, 0, 2, null);
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                compositeDisposable2.add(observableQueryAnnouncementInfo$default.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS927S0100000_43(this, 275), 6), new AConsumerS139S0100000_52((Function1) AFLambdaS402S0000000_43.get$arr$(87), 6)));
            }
        }
        Ig(highlightItem);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        DragContainer dragContainer2 = this.g;
        if (dragContainer2 != null) {
            dragContainer2.setVisibility(0);
        }
        C264100AGn c264100AGn6 = this.w;
        if (c264100AGn6 != null) {
            i = c264100AGn6.LJIIJ;
        } else {
            i = 0;
        }
        if (C1408790meg.LIZ.getValue().booleanValue() && i > 0) {
            this.a.add(Observable.timer(i, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 34), 6)));
        }
        DragContainer dragContainer3 = this.g;
        if (dragContainer3 != null) {
            TimonTransmit.android_view_View_post(dragContainer3, new Runnable() { // from class: X.1IDD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Dh();
                }
            });
        }
        C264100AGn c264100AGn7 = highlightItem.appointmentData;
        if (c264100AGn7 != null && Intrinsics.areEqual(c264100AGn7.LJIILIIL, Boolean.TRUE) && this.z.booleanValue()) {
            this.y = true;
            ImageView imageView = this.o;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f080485);
            }
            this.A.add(Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 36), 6)));
        }
    }

    public final void Fh(boolean z) {
        String secUid;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        Long lValueOf;
        String str;
        AbstractC1816306xC abstractC1816306xC;
        Map<String, String> map;
        AbstractC1816306xC abstractC1816306xC2;
        Map<String, String> map2;
        Long lValueOf2;
        String str2;
        AbstractC1816306xC abstractC1816306xC3;
        Map<String, String> map3;
        AbstractC1816306xC abstractC1816306xC4;
        Map<String, String> map4;
        String str3 = null;
        if (C635240Op5.LIZ.getValue().booleanValue()) {
            if (!this.v) {
                if (C2359291HGy.LIZLLL().getFilter(C274780Aj3.class) instanceof C274770Aj2) {
                    this.A.clear();
                    CompositeDisposable compositeDisposable = this.a;
                    AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                    C264100AGn c264100AGn = this.w;
                    if (c264100AGn != null) {
                        lValueOf2 = Long.valueOf(c264100AGn.LJI);
                    } else {
                        lValueOf2 = null;
                    }
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if ((filter instanceof C274770Aj2) && (abstractC1816306xC4 = (AbstractC1816306xC) filter) != null && (map4 = abstractC1816306xC4.LIZ) != null) {
                        str2 = map4.get("enter_from_merge");
                    } else {
                        str2 = null;
                    }
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if ((filter2 instanceof C274770Aj2) && (abstractC1816306xC3 = (AbstractC1816306xC) filter2) != null && (map3 = abstractC1816306xC3.LIZ) != null) {
                        str3 = map3.get("enter_method");
                    }
                    Observable observableSubscribeAnnouncementOpt$default = AnnouncementApi.CC.subscribeAnnouncementOpt$default(announcementApi, lValueOf2, str2, str3, null, 8, null);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    compositeDisposable.add(observableSubscribeAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS109S0110000_43(this, z, 0), 6), new AConsumerS139S0100000_52((Function1) AFLambdaS402S0000000_43.get$arr$(89), 6)));
                    return;
                }
                return;
            }
            if (!(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class) instanceof C274770Aj2)) {
                return;
            }
            this.A.clear();
            CompositeDisposable compositeDisposable2 = this.a;
            AnnouncementApi announcementApi2 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            C264100AGn c264100AGn2 = this.w;
            if (c264100AGn2 != null) {
                lValueOf = Long.valueOf(c264100AGn2.LJI);
            } else {
                lValueOf = null;
            }
            ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if ((filter3 instanceof C274770Aj2) && (abstractC1816306xC2 = (AbstractC1816306xC) filter3) != null && (map2 = abstractC1816306xC2.LIZ) != null) {
                str = map2.get("enter_from_merge");
            } else {
                str = null;
            }
            ILiveLogFilter filter4 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if ((filter4 instanceof C274770Aj2) && (abstractC1816306xC = (AbstractC1816306xC) filter4) != null && (map = abstractC1816306xC.LIZ) != null) {
                str3 = map.get("enter_method");
            }
            Observable observableUnSubscribeAnnouncementOpt$default = AnnouncementApi.CC.unSubscribeAnnouncementOpt$default(announcementApi2, lValueOf, str, str3, null, 8, null);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            compositeDisposable2.add(observableUnSubscribeAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS116S0110000_52(this, z, 1), 6), new AConsumerS139S0100000_52((Function1) AFLambdaS402S0000000_43.get$arr$(90), 6)));
            return;
        }
        CompositeDisposable compositeDisposable3 = this.a;
        AnnouncementApi announcementApi3 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (owner = value.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        Observable<C1430760nE7<Object, Extra>> observableSubscribeAnnouncement = announcementApi3.subscribeAnnouncement(secUid, !this.v);
        C1637570sbg c1637570sbg3 = RxUtil.LIZ;
        compositeDisposable3.add(observableSubscribeAnnouncement.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS116S0110000_52(this, z, 0), 6), new AConsumerS139S0100000_52((Function1) AFLambdaS402S0000000_43.get$arr$(88), 6)));
    }
}
