package X;

import X.C1457440nv9;
import Y.ACListenerS59S0100000_22;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow.GameMsgRecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.GameMsgLinearLayoutManager;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0nv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457430nv8 extends LinearLayout {
    public static long z;
    public final Context a;
    public final InterfaceC1457480nvD b;
    public Map<Integer, View> c;
    public final int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public int i;
    public final CompositeDisposable j;
    public final int k;
    public final C1457440nv9 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3363m;
    public String n;
    public boolean o;
    public int p;
    public long q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public int f3364t;
    public final ArrayList<AbstractC1587520rIx<?>> u;
    public final ArrayList<Integer> v;
    public final ArrayList<String> w;
    public int x;
    public boolean y;

    public final Context getActivity() {
        return this.a;
    }

    public final InterfaceC1457480nvD getCallback() {
        return this.b;
    }

    public final boolean getDownloadContainerVisible() {
        return this.o;
    }

    public final int getDownloadCount() {
        return this.p;
    }

    public final int getPageIndex() {
        return this.i;
    }

    public final boolean getPlayTogetherContainerVisible() {
        return this.f3363m;
    }

    public final String getPlayTogetherStr() {
        return this.n;
    }

    public final String getRemindIconUrl() {
        return this.s;
    }

    public final int getState() {
        return this.r;
    }

    public final long getTicketCount() {
        return this.q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.j.dispose();
        super.onDetachedFromWindow();
    }

    public final long getDiggCount() {
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl1;
        InterfaceC1708806fr value;
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null && (interfaceC1162704ZyAl1 = c1709906g2LIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            return value.getDiggCount();
        }
        return 0L;
    }

    public final void LJFF() {
        Boolean boolLIZ = LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH.LIZ();
        Boolean boolLIZ2 = LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH.LIZ();
        Boolean boolLIZ3 = LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH.LIZ();
        if (Intrinsics.areEqual(boolLIZ, Boolean.valueOf(this.e)) && Intrinsics.areEqual(boolLIZ2, Boolean.valueOf(this.f)) && Intrinsics.areEqual(boolLIZ3, Boolean.valueOf(this.g))) {
            return;
        }
        Intrinsics.checkNotNull(boolLIZ);
        this.e = boolLIZ.booleanValue();
        Intrinsics.checkNotNull(boolLIZ2);
        this.f = boolLIZ2.booleanValue();
        Intrinsics.checkNotNull(boolLIZ3);
        this.g = boolLIZ3.booleanValue();
        LJII(true, LJ(this.u), false);
    }

    public final void setTicketCount(long j) {
        this.q = j;
    }

    private final void setCurrentRemindType(int i) {
        boolean z2;
        this.x = i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = this.l.bl1();
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        interfaceC1162204ZtBl1.setValue(Boolean.valueOf(z2));
    }

    public final void setDownloadContainerVisible(boolean z2) {
        int i;
        this.o = z2;
        View viewLIZ = LIZ(R.id.wbp);
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        viewLIZ.setVisibility(i);
    }

    public final void setDownloadCount(int i) {
        this.p = i;
        ((TextView) LIZ(R.id._16l_res_0x7f0ab6e0)).setText(CountDisplayUtil.getDisplayCount(this.p));
    }

    public final void setPlayTogetherContainerVisible(boolean z2) {
        int i;
        this.f3363m = z2;
        View viewLIZ = LIZ(R.id.ez6);
        if (z2) {
            i = 0;
        } else {
            i = 4;
        }
        viewLIZ.setVisibility(i);
    }

    public final void setPlayTogetherStr(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.n = value;
        ((TextView) LIZ(R.id._2bl_res_0x7f0ab84a)).setText(this.n);
    }

    public final void setRemindIconUrl(String str) {
        this.s = str;
        ImageUtil.loadImageWithRadius((ImageView) LIZ(R.id.nfv), new ImageModel(str, CollectionsKt__CollectionsJVMKt.listOf(str)), R.color.transparent, 4);
    }

    public final void setState(int i) {
        if (i == this.r) {
            return;
        }
        this.r = i;
        this.l.getState().setValue(Integer.valueOf(i));
        this.b.LIZJ(this.r);
    }

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.msg21.liv612", "com_bytedance_android_live_broadcast_bgbroadcast_game_window_msgwindow_LiveGameMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.List<X.AbstractC1587520rIx<?>>, java.util.List<X.AbstractC1587520rIx<?>>> LJ(java.util.List<? extends X.AbstractC1587520rIx<?>> r14) {
        /*
            r13 = this;
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH
            java.lang.Object r8 = r0.LIZ()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH
            java.lang.Object r7 = r0.LIZ()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH
            java.lang.Object r6 = r0.LIZ()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r12 = r14.iterator()
        L26:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r3 = r12.next()
            X.0rIx r3 = (X.AbstractC1587520rIx) r3
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r3.LIZIZ
            int r10 = r0.getIntType()
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r3.LIZIZ
            java.lang.String r9 = r0.getMessageMethod()
            com.bytedance.android.livesdkapi.depend.message.MessageType r0 = com.bytedance.android.livesdkapi.depend.message.MessageType.GIFT
            int r0 = r0.getIntType()
            r2 = 1
            if (r10 == r0) goto L67
            com.bytedance.android.livesdkapi.depend.message.MessageType r0 = com.bytedance.android.livesdkapi.depend.message.MessageType.DOODLE_GIFT
            int r0 = r0.getIntType()
            if (r10 == r0) goto L67
            java.lang.String r0 = "GiftGroupMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto L67
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r3.LIZIZ
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
            if (r0 == 0) goto Lc2
            com.bytedance.android.live.base.model.message.IRoomMessage r1 = (com.bytedance.android.live.base.model.message.IRoomMessage) r1
            if (r1 == 0) goto Lc2
            boolean r0 = r1.isGiftTypeMessage()
            if (r0 != r2) goto Lc2
        L67:
            r11 = 1
        L68:
            boolean r0 = r8.booleanValue()
            if (r0 != 0) goto L77
            com.bytedance.android.livesdkapi.depend.message.MessageType r0 = com.bytedance.android.livesdkapi.depend.message.MessageType.CHAT
            int r0 = r0.getIntType()
            if (r10 != r0) goto L77
            goto L26
        L77:
            boolean r0 = r7.booleanValue()
            if (r0 != 0) goto L80
            if (r11 == 0) goto L80
            goto L26
        L80:
            boolean r0 = r6.booleanValue()
            if (r0 != 0) goto L8f
            com.bytedance.android.livesdkapi.depend.message.MessageType r0 = com.bytedance.android.livesdkapi.depend.message.MessageType.MEMBER
            int r0 = r0.getIntType()
            if (r10 != r0) goto L8f
            goto L26
        L8f:
            java.util.ArrayList<java.lang.Integer> r1 = r13.v
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto La4
            java.util.ArrayList<java.lang.String> r0 = r13.w
            boolean r0 = r0.contains(r9)
            if (r0 != 0) goto La4
            goto L26
        La4:
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r3.LIZIZ
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
            if (r0 == 0) goto Lb8
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
            if (r0 == 0) goto L26
            com.bytedance.android.live.base.model.message.IRoomMessage r1 = (com.bytedance.android.live.base.model.message.IRoomMessage) r1
            if (r1 == 0) goto L26
            boolean r0 = r1.isGiftTypeMessage()
            if (r0 != r2) goto L26
        Lb8:
            if (r11 == 0) goto Lbd
            r4.add(r3)
        Lbd:
            r5.add(r3)
            goto L26
        Lc2:
            r11 = 0
            goto L68
        Lc4:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1457430nv8.LJ(java.util.List):kotlin.Pair");
    }

    public final void LIZLLL(Drawable bg, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bg, "bg");
        ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(text);
        LIZ(R.id._25m_res_0x7f0abd07).setBackground(bg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1457430nv8(final FragmentActivity activity, C1452280nmp callback) {
        final boolean z2;
        int i;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = activity;
        this.b = callback;
        this.c = new LinkedHashMap();
        C1457470nvC c1457470nvC = C1457470nvC.LIZ;
        this.d = c1457470nvC.getValue().LJFF();
        Boolean boolLIZ = LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        this.e = boolLIZ.booleanValue();
        Boolean boolLIZ2 = LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
        this.f = boolLIZ2.booleanValue();
        Boolean boolLIZ3 = LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ3, "getValue(...)");
        this.g = boolLIZ3.booleanValue();
        if (c1457470nvC.getValue().LJ() && this.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.h = z2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.j = compositeDisposable;
        if (z2) {
            i = 24;
        } else {
            i = 0;
        }
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(157 - i);
        this.k = iLJIIJ;
        final int i2 = 2;
        Pair pairLIZ = C183P.LIZ(new Function0<C1457440nv9>() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow.LiveGameMsgView$gameMsgCtx$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1457440nv9 invoke() {
                return new C1457440nv9(i2);
            }
        });
        final C1457440nv9 c1457440nv9 = (C1457440nv9) pairLIZ.getFirst();
        compositeDisposable.add((Disposable) pairLIZ.getSecond());
        c1457440nv9.Zk1().setValue(Integer.valueOf(iLJIIJ));
        this.l = c1457440nv9;
        this.n = "";
        this.r = 2;
        this.s = "";
        this.u = new ArrayList<>();
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(MessageType.GIFT.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.DOODLE_GIFT.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.CHAT.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.MEMBER.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.SCREEN.getIntType()));
        this.v = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add("GiftGroupMessage");
        if (PublicScreenABHelper.LJ()) {
            arrayList2.add("WebcastRoomMessage");
        }
        this.w = arrayList2;
        View.inflate(activity, R.layout.__res_0x7f0d4238, this);
        z = 0L;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.jb1), new ACListenerS59S0100000_22(this, 4));
        ((ViewPager2) LIZ(R.id._41w_res_0x7f0ac90b)).setAdapter(new RecyclerView.Adapter<C1487910oiI>(activity, c1457440nv9, z2) { // from class: X.0oiJ
            public final Context a;
            public final C1457440nv9 b;
            public final boolean c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                if (this.c) {
                    return 2;
                }
                return 1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1457440nv9 c1457440nv92 = this.b;
                boolean z3 = this.c;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d4239, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1487910oiI(c1457440nv92, z3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0nwQ] */
            /* JADX WARN: Type inference failed for: r2v4, types: [X.0oiN] */
            /* JADX WARN: Type inference failed for: r4v0, types: [X.0oiQ] */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                boolean z3;
                InterfaceC1162204Zt<List<AbstractC1587520rIx<?>>> interfaceC1162204ZtAl1;
                C1487910oiI holder = (C1487910oiI) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Context context = this.a;
                if (i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                holder.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                holder.f = new RecyclerView.Adapter<C1458240nwR>(context, holder.e) { // from class: X.0nwQ
                    public final List<AbstractC1587520rIx<?>> a;
                    public final LayoutInflater b;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.a.size();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        this.a = messageList;
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                        this.b = layoutInflaterFrom;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i4) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3cad, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new C1458240nwR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder2, int i4) {
                        C1458240nwR holder2 = (C1458240nwR) viewHolder2;
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        AbstractC1587520rIx<?> message = this.a.get(i4);
                        holder2.getClass();
                        Intrinsics.checkNotNullParameter(message, "message");
                        Spannable spannableLJIILJJIL = message.LJIILJJIL();
                        if (spannableLJIILJJIL != null) {
                            holder2.a.setVisibility(0);
                            holder2.a.setEllipsize(TextUtils.TruncateAt.END);
                            TextView textView = holder2.a;
                            T t2 = message.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(t2, "getMessage(...)");
                            GameMsgRecyclerView.Companion.LIZ(textView, spannableLJIILJJIL, t2);
                            return;
                        }
                        holder2.a.setVisibility(8);
                    }
                };
                holder.c.setMaxHeight(holder.a.Zk1().getValue().intValue());
                GameMsgRecyclerView gameMsgRecyclerView = holder.c;
                GameMsgLinearLayoutManager gameMsgLinearLayoutManager = new GameMsgLinearLayoutManager(context);
                gameMsgLinearLayoutManager.setStackFromEnd(true);
                gameMsgRecyclerView.setLayoutManager(gameMsgLinearLayoutManager);
                C1458230nwQ c1458230nwQ = null;
                holder.c.setItemAnimator(null);
                GameMsgRecyclerView gameMsgRecyclerView2 = holder.c;
                C1458230nwQ c1458230nwQ2 = holder.f;
                if (c1458230nwQ2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
                } else {
                    c1458230nwQ = c1458230nwQ2;
                }
                gameMsgRecyclerView2.setAdapter(c1458230nwQ);
                GameMsgRecyclerView rv = holder.c;
                Intrinsics.checkNotNullParameter(rv, "rv");
                final Paint paint = new Paint();
                final float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(12);
                final ?? r4 = new AbstractC1487970oiO(paint, fLJIIIZ) { // from class: X.0oiQ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(paint, fLJIIIZ);
                        Intrinsics.checkNotNullParameter(paint, "paint");
                    }
                };
                final ?? r2 = new AbstractC1487970oiO(paint, fLJIIIZ) { // from class: X.0oiN
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(paint, fLJIIIZ);
                        Intrinsics.checkNotNullParameter(paint, "paint");
                    }
                };
                final PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
                rv.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0oiL
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView, int i4, int i5) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        super.onScrolled(recyclerView, i4, i5);
                        if (!recyclerView.canScrollVertically(-1)) {
                            r4.LIZJ = false;
                        }
                        if (i5 > 0) {
                            r4.LIZJ = true;
                        }
                        if (!recyclerView.canScrollVertically(1)) {
                            r2.LIZJ = false;
                        }
                        if (i5 < 0) {
                            r2.LIZJ = true;
                        }
                    }
                });
                rv.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0oiP
                    public int a;

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.onDraw(canvas, parent, state);
                        this.a = canvas.saveLayer(0.0f, 0.0f, parent.getWidth(), parent.getHeight(), paint, 31);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.onDrawOver(canvas, parent, state);
                        paint.setXfermode(porterDuffXfermode);
                        Paint paint2 = paint;
                        C1487990oiQ c1487990oiQ = r4;
                        c1487990oiQ.getClass();
                        paint2.setShader(AbstractC1487970oiO.LIZ(0.0f, c1487990oiQ.LIZ, false));
                        C1487990oiQ c1487990oiQ2 = r4;
                        c1487990oiQ2.getClass();
                        if (c1487990oiQ2.LIZJ) {
                            canvas.drawRect(new RectF(0.0f, 0.0f, parent.getWidth(), c1487990oiQ2.LIZ), c1487990oiQ2.LIZIZ);
                        }
                        Paint paint3 = paint;
                        C1487960oiN c1487960oiN = r2;
                        c1487960oiN.getClass();
                        paint3.setShader(AbstractC1487970oiO.LIZ(parent.getHeight() - c1487960oiN.LIZ, parent.getHeight(), true));
                        C1487960oiN c1487960oiN2 = r2;
                        c1487960oiN2.getClass();
                        if (c1487960oiN2.LIZJ) {
                            canvas.drawRect(new RectF(0.0f, parent.getHeight() - c1487960oiN2.LIZ, parent.getWidth(), parent.getHeight()), c1487960oiN2.LIZIZ);
                        }
                        paint.setXfermode(null);
                        canvas.restoreToCount(this.a);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        int itemCount;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        if (adapter != null) {
                            itemCount = adapter.getItemCount();
                        } else {
                            itemCount = -1;
                        }
                        if (parent.getChildAdapterPosition(view) == itemCount - 1) {
                            outRect.bottom = UtilityKotlinExtentionsKt.LJIIJ(8);
                        }
                    }
                });
                C1457440nv9 c1457440nv92 = holder.a;
                if (z3) {
                    interfaceC1162204ZtAl1 = c1457440nv92.al1();
                } else {
                    interfaceC1162204ZtAl1 = (InterfaceC1162204Zt) c1457440nv92.c.LIZ(c1457440nv92, C1457440nv9.g[1]);
                }
                interfaceC1162204ZtAl1.onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(holder, z3, 0), 65), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(13), 65));
                holder.a.Zk1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(holder, 101), 65));
                holder.a.bl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(holder, 102), 65));
                holder.a.getState().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(holder, 103), 65));
            }

            {
                Intrinsics.checkNotNullParameter(activity, "context");
                Intrinsics.checkNotNullParameter(c1457440nv9, "msgCtx");
                this.a = activity;
                this.b = c1457440nv9;
                this.c = z2;
            }
        });
        ((ViewPager2) LIZ(R.id._41w_res_0x7f0ac90b)).setOffscreenPageLimit(1);
        ((ViewPager2) LIZ(R.id._41w_res_0x7f0ac90b)).setUserInputEnabled(false);
        if (z2) {
            TabLayout tabLayout = (TabLayout) LIZ(R.id._0rk_res_0x7f0aae28);
            TabLayout.Tab tabNewTab = tabLayout.newTab();
            tabNewTab.setText("消息");
            tabLayout.addTab(tabNewTab, 0, true);
            TabLayout.Tab tabNewTab2 = tabLayout.newTab();
            tabNewTab2.setText("收益");
            tabLayout.addTab(tabNewTab2);
            C1458290nwW c1458290nwW = new C1458290nwW((ViewPager2) LIZ(R.id._41w_res_0x7f0ac90b), (TabLayout) LIZ(R.id._0rk_res_0x7f0aae28), new ALambdaS914S0100000_30(this, 104));
            c1458290nwW.a.unregisterOnPageChangeCallback(c1458290nwW);
            c1458290nwW.a.registerOnPageChangeCallback(c1458290nwW);
            c1458290nwW.b.removeOnTabSelectedListener(c1458290nwW);
            c1458290nwW.b.addOnTabSelectedListener(c1458290nwW);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._25m_res_0x7f0abd07), new ACListenerS67S0100000_30(this, 4));
        ((TextView) LIZ(R.id._11e_res_0x7f0ab611)).setText(CountDisplayUtil.getDisplayCount(z));
        TextView textView = (TextView) LIZ(R.id._3ah_res_0x7f0abe6d);
        StringBuilder sb = new StringBuilder();
        sb.append(CountDisplayUtil.getDisplayCount(getDiggCount()));
        textView.setText(sb);
        c1457440nv9.bl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 105), 66));
        c1457440nv9.al1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 106), 66));
        c1457440nv9.getState().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 107), 66));
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C1456450ntY.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 108), 66), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(15), 66)));
    }

    public final void LJII(boolean z2, Pair<? extends List<? extends AbstractC1587520rIx<?>>, ? extends List<? extends AbstractC1587520rIx<?>>> pair, boolean z3) {
        try {
            ArrayList arrayList = new ArrayList(this.l.al1().getValue());
            C1457440nv9 c1457440nv9 = this.l;
            C951570alE c951570alE = c1457440nv9.c;
            KProperty<?>[] kPropertyArr = C1457440nv9.g;
            ArrayList arrayList2 = new ArrayList((Collection) ((InterfaceC1162204Zt) c951570alE.LIZ(c1457440nv9, kPropertyArr[1])).getValue());
            if (z2) {
                arrayList.clear();
                arrayList2.clear();
            }
            arrayList.addAll(pair.getFirst());
            arrayList2.addAll(pair.getSecond());
            this.l.al1().setValue(arrayList);
            C1457440nv9 c1457440nv92 = this.l;
            ((InterfaceC1162204Zt) c1457440nv92.c.LIZ(c1457440nv92, kPropertyArr[1])).setValue(arrayList2);
            int i = this.f3364t;
            int size = arrayList.size();
            this.f3364t = size;
            if (this.r == 1 && i < size && ((ViewPager2) LIZ(R.id._41w_res_0x7f0ac90b)).getMeasuredHeight() < this.l.Zk1().getValue().intValue()) {
                this.b.LIZLLL();
            }
            if (z3) {
                this.b.LIZ(false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bg.gam.wi.msg21.liv612", "usms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJI(int i, String str, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRemindShow:");
        sb.append(z2);
        sb.append(", type:");
        sb.append(i);
        sb.append(", content:");
        sb.append(str);
        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
        if (z2) {
            setCurrentRemindType(i);
            this.b.LIZ(true);
            ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setText(str);
            ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d62));
            LIZ(R.id._25m_res_0x7f0abd07).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086123));
            ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
            ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id.nfv));
            FloatWindowTrace.LJII(this.x, "game_float_window_show_float_msg", "");
            int i2 = this.x;
            if (i2 != 3) {
                if (i2 != 1004) {
                    if (i2 != 1000) {
                        if (i2 != 1001) {
                            switch (i2) {
                                case 1006:
                                    ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11942f));
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                                    C1451130nky.LIZIZ(i, 10);
                                    C1451120nkx.LIZIZ(i, 10);
                                    break;
                                case 1007:
                                    ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119809));
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(-1);
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.nfv));
                                    break;
                                case 1008:
                                    ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11afd6));
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(-1);
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id.nfv));
                                    break;
                                case 1009:
                                    ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1197c2));
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(-1);
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
                                    break;
                                case 1010:
                                    ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119902));
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
                                    break;
                                default:
                                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                                    C1451130nky.LIZIZ(i, 10);
                                    C1451120nkx.LIZIZ(i, 10);
                                    break;
                            }
                            return;
                        }
                        ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1197c4));
                        UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                        ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(-1);
                        ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
                        return;
                    }
                    ((TextView) LIZ(R.id._25m_res_0x7f0abd07)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1197c1));
                    UtilityKotlinExtentionsKt.LJIL(LIZ(R.id._25m_res_0x7f0abd07));
                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextColor(-1);
                    ((TextView) LIZ(R.id._25n_res_0x7f0abd08)).setTextSize(1, 10.0f);
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id._25m_res_0x7f0abd07));
                C1451130nky.LIZIZ(i, 10);
                C1451120nkx.LIZIZ(i, 10);
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(LIZ(R.id._25m_res_0x7f0abd07));
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0nnX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1457430nv8 c1457430nv8 = this.a;
                    if (c1457430nv8.x == 3) {
                        c1457430nv8.LJI(3, null, false);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
            return;
        }
        if (this.x != i) {
            return;
        }
        setCurrentRemindType(0);
        if (this.r != 4) {
            return;
        }
        this.b.LIZIZ(i);
    }

    public static void LIZIZ(C1457430nv8 c1457430nv8, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = c1457430nv8.l.al1().getValue().size();
        }
        if ((i3 & 4) != 0) {
            i2 = c1457430nv8.r;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(c1457430nv8.LIZ(R.id.bpf));
                UtilityKotlinExtentionsKt.LJIJJ(c1457430nv8.LIZ(R.id.jb1));
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(c1457430nv8.LIZ(R.id.bpf));
            ((ImageView) c1457430nv8.LIZ(R.id.jb1)).setImageResource(R.drawable.__res_0x7f08699c);
            if (i > 1) {
                UtilityKotlinExtentionsKt.LJIL(c1457430nv8.LIZ(R.id.jb1));
                return;
            } else {
                UtilityKotlinExtentionsKt.LJIJJ(c1457430nv8.LIZ(R.id.jb1));
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIL(c1457430nv8.LIZ(R.id.bpf));
        UtilityKotlinExtentionsKt.LJIL(c1457430nv8.LIZ(R.id.jb1));
        ((ImageView) c1457430nv8.LIZ(R.id.jb1)).setImageResource(R.drawable.__res_0x7f08699d);
    }

    public static void LIZJ(final C1457430nv8 c1457430nv8, boolean z2, int i, int i2) {
        if ((i2 & 2) != 0) {
            if (c1457430nv8.x != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if ((i2 & 4) != 0) {
            i = c1457430nv8.r;
        }
        final RelativeLayout relativeLayout = (RelativeLayout) c1457430nv8.LIZ(R.id.wdd);
        if (z2) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 || i == 4) {
                        relativeLayout.setPadding(UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(8), UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(8));
                    }
                } else {
                    relativeLayout.setPadding(UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(8));
                }
            } else {
                relativeLayout.setPadding(UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(4));
            }
            UtilityKotlinExtentionsKt.LJIL(relativeLayout);
            TimonTransmit.android_view_View_post(relativeLayout, new Runnable() { // from class: X.0nvA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.l.Zk1().setValue(Integer.valueOf(this.a.k - relativeLayout.getMeasuredHeight()));
                }
            });
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(relativeLayout);
        TimonTransmit.android_view_View_post(relativeLayout, new Runnable() { // from class: X.0nvB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l.Zk1().setValue(Integer.valueOf(this.a.k));
            }
        });
    }
}
