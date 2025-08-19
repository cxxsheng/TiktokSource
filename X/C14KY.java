package X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggModule;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.bottom_area.VisualSpeechDiggModule$Companion$buildDiggModule$4;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14KY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KY {
    public static DiggModule LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C14KU c14kuLIZ = new C20288914Ke("visual_speech", R.id._4x__res_0x7f0ac87b).LIZ();
        c14kuLIZ.LIZJ = "ai_to_text";
        c14kuLIZ.LJFF = new ALambdaS898S0100000_14(context, 575);
        c14kuLIZ.LJ = new ALambdaS898S0100000_14(context, 576);
        c14kuLIZ.LJI = new ALambdaS896S0100000_12(context, 346);
        c14kuLIZ.LJIIJJI = (VisualSpeechDiggModule$Companion$buildDiggModule$4) new Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.quick.bottom_area.VisualSpeechDiggModule$Companion$buildDiggModule$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, ImageView imageView, DuxTextView duxTextView) {
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                Intrinsics.checkNotNullParameter(constraintLayout, "<unused var>");
                Intrinsics.checkNotNullParameter(imageView, "<unused var>");
                Intrinsics.checkNotNullParameter(duxTextView2, "duxTextView");
                duxTextView2.setTypeface(Typeface.create("sans-serif-medium", 0));
                return Unit.INSTANCE;
            }
        };
        c14kuLIZ.LIZ(new C20289014Kf());
        c14kuLIZ.LIZ(new C20265814Bh() { // from class: X.14CF
            public final C14CE d = new InterfaceC20267514By() { // from class: X.14CE
                @Override // X.InterfaceC20267514By
                public final void LIZIZ(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LJII(DiggAction action) {
                    C19VI c19vi;
                    Intrinsics.checkNotNullParameter(action, "action");
                    QModel qModel = this.LIZ.b;
                    Fragment fragment = null;
                    if (qModel instanceof C19VI) {
                        c19vi = (C19VI) qModel;
                    } else {
                        c19vi = null;
                    }
                    if (c19vi != null) {
                        fragment = c19vi.a;
                    }
                    C19VF c19vfLIZ = C1344180kyT.LIZ(fragment);
                    if (c19vfLIZ != null) {
                        c19vfLIZ.f4513m.setValue(Boolean.TRUE);
                        c19vfLIZ.o.setValue("like");
                    }
                }

                @Override // X.InterfaceC20267514By
                public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJI(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJFF(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJFF(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
                    C14A5.LIZIZ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LJ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LIZ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
                    C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
                }

                @Override // X.InterfaceC20267514By
                public final void LJI(Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2) {
                    C14A5.LIZJ(aweme, diggAction, likeVideoEvent, str, str2);
                }
            };

            @Override // X.C20265814Bh
            public final InterfaceC20267514By T() {
                return this.d;
            }
        });
        return c14kuLIZ.LIZIZ();
    }
}
