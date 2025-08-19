package com.bytedance.android.live.broadcastgame.behavior;

import X.AbstractC1128204Mr;
import X.AbstractC1799506uU;
import X.C04YG;
import X.C078A;
import X.C1430680nDz;
import X.C1438100nPx;
import X.C1462300o2z;
import X.C1462330o32;
import X.C1462970o44;
import X.C1621630sBy;
import X.C1929407aL;
import X.C1FXX;
import X.C968270bCA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702406ep;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.InteractGameItemIntensifyConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseToolbarInteractBehavior extends AbstractC1799506uU implements Observer<KVData> {
    public final /* synthetic */ C1462330o32 b;
    public final Context c;
    public DataCenter d;
    public C1438100nPx e;
    public View f;
    public View g;
    public ImageView h;
    public ImageView i;
    public final LiveMode j;
    public final CompositeDisposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f5713m;
    public final Type n;
    public long o;
    public boolean p;

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id._4p__res_0x7f0ac739;
    }

    public abstract void LJFF(Object obj);

    public final void LJI(String str) {
        TextView textView;
        View view = this.f;
        if (view != null && str != null) {
            this.f5713m = Boolean.FALSE;
            C1438100nPx c1438100nPx = this.e;
            if (c1438100nPx != null) {
                c1438100nPx.LIZLLL();
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.c);
            View viewInflate = null;
            if (layoutInflaterFrom != null && (viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d42c5, (ViewGroup) null)) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content)) != null) {
                textView.setText(str);
            }
            C1438100nPx c1438100nPx2 = new C1438100nPx(this.c);
            c1438100nPx2.d = viewInflate;
            c1438100nPx2.e = 0;
            c1438100nPx2.f6901m = 5L;
            c1438100nPx2.l = true;
            final ToolbarOpenPlatformBehavior toolbarOpenPlatformBehavior = (ToolbarOpenPlatformBehavior) this;
            c1438100nPx2.b = new C1FXX() { // from class: X.0o2t
                @Override // X.C1FXX
                public final void LIZ() {
                }

                @Override // X.C1FXX
                public final void LIZJ() {
                }

                @Override // X.C1FXX
                public final void LIZIZ() {
                    toolbarOpenPlatformBehavior.f5713m = Boolean.FALSE;
                }
            };
            c1438100nPx2.LIZ();
            this.e = c1438100nPx2;
            c1438100nPx2.LJIIIIZZ(view, 1, 0, 0, C1621630sBy.LIZJ(-10.0f));
        }
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public void qd(AbstractC1128204Mr command) {
        InterfaceC1473450oKy<IconBubbleCommand> value;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof IconBubbleCommand) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.d, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1702406epBn1 = roomContextLIZLLL.bn1()) != null) {
                value = interfaceC1702406epBn1.getValue();
            } else {
                value = null;
            }
            Context context = this.c;
            View view = this.f;
            if (value != null && context != null && view != null) {
                value.cf0(command, ((IconBubbleCommand) command).LJIIIZ, new ToolbarBubble(context, view), new ALambdaS555S0200000_30(this, view, 25));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0135  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r22) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.behavior.BaseToolbarInteractBehavior.onClick(android.view.View):void");
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.d = dataCenter;
        this.f = view;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jrp);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l3x);
        dataCenter.observe("cmd_update_income_dot", this);
        dataCenter.observe("cmd_hide_other_toolbar", this);
        dataCenter.observe("cmd_income_more_pop", this);
        dataCenter.observe("data_link_state", this);
        dataCenter.observe("data_join_channel_finished", this);
        CompositeDisposable compositeDisposable = this.k;
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C1430680nDz.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 230)));
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C968270bCA.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 512), 230)));
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C1462300o2z.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), 230)));
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c1462970o44LIZ.w.LIZ(c1462970o44LIZ, C1462970o44.Q[6])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(98), 230))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.k);
        }
    }

    public BaseToolbarInteractBehavior(Context context, DataCenter dataCenter, C078A createFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(createFactory, "createFactory");
        this.b = new C1462330o32();
        this.c = context;
        this.d = dataCenter;
        Object obj = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.j = (LiveMode) obj;
        this.k = new CompositeDisposable();
        this.f5713m = Boolean.FALSE;
        this.n = new TypeToken<HashMap<String, InteractGameItemIntensifyConfig>>() { // from class: X.089A
        }.getType();
    }
}
