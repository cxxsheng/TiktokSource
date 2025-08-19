package X;

import X.C0R50;
import X.InterfaceC685010QnA;
import X.InterfaceC688550Qss;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.inteceptor.GameUsageInterceptor;
import com.ss.android.ugc.aweme.sticker.type.game.GameStickerLogicComponent;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692330Qyy {
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.sticker.type.game.GameStickerDependenciesKt$changeRecordSceneViewVisibility$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.sticker.type.game.GameStickerDependenciesKt$gameUsageInterceptor$1] */
    public static final GameStickerLogicComponent LIZ(ObjectContainer diContainer, Function0 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        ?? r2 = new Function0<GameUsageInterceptor>() { // from class: com.ss.android.ugc.aweme.sticker.type.game.GameStickerDependenciesKt$gameUsageInterceptor$1
            public final Lazy a;
            public final ShortVideoContext b;

            @Override // kotlin.jvm.functions.Function0
            public final GameUsageInterceptor invoke() {
                return new GameUsageInterceptor((FragmentActivity) this.a.getValue(), this.b, new ALambdaS900S0100000_16(this.c, 874));
            }

            {
                this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this.c, 883));
                this.b = (ShortVideoContext) this.c.LJII(null, ShortVideoContext.class);
            }
        };
        ObjectContainer diContainer2 = (ObjectContainer) diContainer.LJII(null, ObjectContainer.class);
        Intrinsics.checkNotNullParameter(diContainer2, "diContainer");
        return new GameStickerLogicComponent(diContainer, parentScene, r2, new Function1<Boolean, Unit>(diContainer2) { // from class: com.ss.android.ugc.aweme.sticker.type.game.GameStickerDependenciesKt$changeRecordSceneViewVisibility$1
            public final Lazy a;
            public final Lazy b;
            public final Lazy c;

            {
                this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer2, 880));
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer2, 881));
                this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer2, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Boolean bool) {
                InterfaceC685010QnA interfaceC685010QnACl0;
                FrameLayout frameLayoutSJ;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int i;
                boolean zBooleanValue = bool.booleanValue();
                InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.c.getValue();
                if (interfaceC688550Qss != null && (frameLayoutSJ = interfaceC688550Qss.sJ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutSJ, R.id.vo4)) != null) {
                    if (zBooleanValue) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
                }
                if (!zBooleanValue && ((Boolean) ((InterfaceC692890Qzs) this.a.getValue()).isRecording().getValue()).booleanValue()) {
                    C0R50 c0r50 = new C0R50("on game enter");
                    c0r50.LIZ = 1;
                    InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) this.a.getValue();
                    Intrinsics.checkNotNull(c0r50);
                    interfaceC692890Qzs.a81(c0r50);
                    ((InterfaceC692890Qzs) this.a.getValue()).uO(true, false);
                    InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.b.getValue();
                    if (interfaceC690730QwO != null && (interfaceC685010QnACl0 = interfaceC690730QwO.Cl0()) != null) {
                        interfaceC685010QnACl0.Da(false);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
