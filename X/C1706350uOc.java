package X;

import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0uOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706350uOc extends AbstractC1706290uOW {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public View k;
    public LottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3692m;
    public final Lazy n;

    public final ListLogicApi LJI() {
        return (ListLogicApi) this.i.getValue(this, o[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1706350uOc.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1706350uOc.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.AbstractC1706290uOW
    public final void LJ() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.f3692m.getValue(), null);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.j.getValue(this, o[1]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI((Observer) this.n.getValue());
        }
        View view = this.k;
        if (view != null) {
            view.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.l;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // X.AbstractC1706290uOW
    public final boolean LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1708980uSr.LJIIZILJ(msg, LJI());
    }

    @Override // X.AbstractC1706290uOW
    public final void LIZJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.j.getValue(this, o[1]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL((Observer) this.n.getValue());
        }
        View view = this.k;
        if (view != null) {
            view.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.l;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
        if (!LJI().longClickWindowsIsShowing()) {
            if (IMFormatFpsOptExp.LIZIZ()) {
                TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0uOe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJI().scrollToBottom("FormatAiSugLoadingComponent", true, null, -1);
                    }
                });
            } else {
                LJI().startSmoothScrollToBottom("FormatAiSugLoadingComponent");
            }
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.f3692m.getValue(), null);
        ((Handler) this.f3692m.getValue()).postDelayed(new Runnable() { // from class: X.0uOf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        }, 5000L);
    }

    @Override // X.AbstractC1706290uOW
    public final void LIZLLL(View componentRoot) {
        String str;
        Intrinsics.checkNotNullParameter(componentRoot, "componentRoot");
        this.k = componentRoot;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.abu);
        this.l = lottieAnimationView;
        if (lottieAnimationView != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                str = "ai_response_loading_night.json";
            } else {
                str = "ai_response_loading.json";
            }
            lottieAnimationView.setAnimation(str);
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            componentRoot.setBackground(componentRoot.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
        } else {
            componentRoot.setBackground(componentRoot.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706350uOc(View itemView, InjectionAware injectionAware) {
        super(R.id._4q9_res_0x7f0ac75d, itemView, injectionAware);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.i = this.c.LJIIIZ(this, ListLogicApi.class, null);
        this.j = this.c.LJI(this, ChatRoomStateServiceLogic.class, null);
        this.f3692m = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(267));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 777));
    }
}
