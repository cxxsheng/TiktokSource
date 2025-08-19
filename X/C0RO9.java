package X;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.panel.guide.DefaultStickerGuideFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RO9, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RO9 implements C0RO8 {
    public final /* synthetic */ ShortVideoContext LIZ;
    public final /* synthetic */ C0RBT LIZIZ;
    public final /* synthetic */ Function1<String, Unit> LIZJ;
    public final /* synthetic */ Function1<Boolean, Unit> LIZLLL;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0RVE] */
    @Override // X.C0RO8
    public final C0RVE LIZ(final FrameLayout root) {
        Intrinsics.checkNotNullParameter(root, "root");
        final DefaultStickerGuideFactory defaultStickerGuideFactoryLIZIZ = C702280RZv.LIZIZ(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
        return new InterfaceC700230RRy(defaultStickerGuideFactoryLIZIZ, root) { // from class: X.0RVE
            public final FrameLayout a;
            public C0RVH b;
            public final C0RVI c;
            public C0RVH d;
            public final C0RVI e;
            public Effect f;

            @Override // X.InterfaceC700230RRy
            public final void PU0() {
                this.f = null;
            }

            @Override // X.InterfaceC700230RRy
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void hide() {
                C0RVH c0rvh = this.b;
                if (c0rvh != null) {
                    c0rvh.hide(true);
                }
            }

            @Override // X.InterfaceC700230RRy
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void hideNotice() {
                C0RVH c0rvh = this.d;
                if (c0rvh != null) {
                    c0rvh.hide(true);
                }
            }

            @Override // X.InterfaceC700230RRy
            public final boolean isShowingGuide() {
                C0RVH c0rvh = this.b;
                if (c0rvh == null || !c0rvh.isShowing()) {
                    C0RVH c0rvh2 = this.d;
                    if (c0rvh2 != null && c0rvh2.isShowing()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC700230RRy
            public final void Ro(Effect effect) {
                C0RVH c0rvh;
                if (effect != null && effect.equals(this.f) && (c0rvh = this.b) != null && c0rvh.isShowing()) {
                    return;
                }
                C0RVH c0rvh2 = this.b;
                if (c0rvh2 != null) {
                    c0rvh2.hide(false);
                }
                if (effect == null || (!C0RS1.LIZ(effect) && effect.equals(this.f))) {
                    this.f = effect;
                    return;
                }
                this.f = effect;
                C0RVH c0rvhLIZ = this.c.LIZ(effect);
                this.b = c0rvhLIZ;
                if (c0rvhLIZ != null) {
                    c0rvhLIZ.LIZ(this.a);
                }
            }

            {
                C0RVI c0rvi = new C0RVI() { // from class: X.0RVF
                    @Override // X.C0RVI
                    public final C0RVH LIZ(Effect effect) {
                        return LIZIZ(effect, null, null);
                    }

                    @Override // X.C0RVI
                    public final C0RVH LIZIZ(Effect effect, C700240RRz c700240RRz, C0RS2 c0rs2) {
                        if (C0RQX.LJJIIZ(effect)) {
                            return new C701130RVk(new ALambdaS900S0100000_16(c700240RRz, 844), effect);
                        }
                        return new C0RVG(c0rs2);
                    }
                };
                this.a = root;
                this.c = defaultStickerGuideFactoryLIZIZ;
                this.e = c0rvi;
            }

            @Override // X.InterfaceC700230RRy
            public final void go(Effect effect, C700240RRz c700240RRz, C0RS2 c0rs2) {
                C0RVH c0rvh = this.d;
                if (c0rvh != null) {
                    c0rvh.hide(false);
                }
                this.f = effect;
                C0RVH c0rvhLIZIZ = this.e.LIZIZ(effect, c700240RRz, c0rs2);
                this.d = c0rvhLIZIZ;
                c0rvhLIZIZ.LIZ(this.a);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RO9(ShortVideoContext shortVideoContext, C0RBT c0rbt, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.LIZ = shortVideoContext;
        this.LIZIZ = c0rbt;
        this.LIZJ = function1;
        this.LIZLLL = function12;
    }
}
