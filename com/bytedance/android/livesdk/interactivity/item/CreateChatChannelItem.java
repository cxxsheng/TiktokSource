package com.bytedance.android.livesdk.interactivity.item;

import X.C06R7;
import X.C0BVX;
import X.C1578470r4M;
import X.C1799406uT;
import X.C1917407Wf;
import X.C1917507Wg;
import X.C289910BHu;
import X.C652102Zo;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CreateChatChannelItem extends C0BVX {
    public final RoomContext LJ;
    public final Context LJFF;
    public ImageView LJI;
    public TextView LJII;
    public final PluginProperty<Boolean> LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final long LJIIJJI;
    public CompositeDisposable LJIIL;

    @Override // X.C0BVX
    public final int LJ() {
        return R.layout.__res_0x7f0d407b;
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void onDestroyView() {
        this.LIZIZ = null;
        CompositeDisposable compositeDisposable = this.LJIIL;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LJIIL = null;
    }

    @Override // X.InterfaceC300900Bk5
    public final boolean LIZJ(C1578470r4M event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1917507Wg c1917507Wg = C1917407Wf.LIZ;
        return C1917407Wf.LIZ(this.LJ);
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void onClick(View view) {
        String strLIZ;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        super.onClick(view);
        TextView textView = this.LJII;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        String str = this.LJIIIZ;
        if (str != null && (strLIZ = C652102Zo.LIZ(str, "public_screen_panel")) != null && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)) != null) {
            iBaseLiveActionHandler.handle(this.LJFF, strLIZ);
        }
        C06R7 c06r7 = this.LIZLLL;
        if (c06r7 != null) {
            c06r7.dismissDialog();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateChatChannelItem(RoomContext roomContext, Context context) {
        super(PanelItemSymbol.CREATE_CHAT_CHANNEL);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LJ = roomContext;
        this.LJFF = context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_channel_bubble_");
        sb.append(roomContext.getUser().getValue().getIdString());
        this.LJIIIIZZ = new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
        C1799406uT c1799406uT = C1799406uT.LIZ;
        this.LJIIIZ = c1799406uT.getValue().LJFF();
        this.LJIIJ = c1799406uT.getValue().LJI();
        this.LJIIJJI = 5000L;
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void LIZIZ(C1578470r4M event, C06R7 bridge) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        super.LIZIZ(event, bridge);
        this.LJIIL = new CompositeDisposable();
        View view = getView(event.LIZIZ);
        TextView textView = null;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fd__res_0x7f0a275b);
        } else {
            imageView = null;
        }
        this.LJI = imageView;
        View view2 = getView(event.LIZIZ);
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0k0_res_0x7f0aad20);
        }
        this.LJII = textView;
        Boolean boolLIZ = this.LJIIIIZZ.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool)) {
            TextView textView2 = this.LJII;
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView2);
            }
            Observable<Long> observableTimer = Observable.timer(this.LJIIJJI, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 790), 519)), this.LJIIL);
            PluginProperty<Boolean> pluginProperty = this.LJIIIIZZ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        } else {
            TextView textView3 = this.LJII;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView3);
            }
        }
        ImageView imageView2 = this.LJI;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS41S0100000_3(this, 197));
        }
    }
}
