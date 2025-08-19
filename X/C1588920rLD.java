package X;

import android.text.style.ClickableSpan;
import android.view.View;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0rLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588920rLD implements InterfaceC1588860rL7<AbstractC1586930rI0> {
    public final InterfaceC1588880rL9 LIZ;
    public final String LIZIZ;
    public final List<C1586620rHV> LIZJ;

    @Override // X.InterfaceC1588860rL7
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1588860rL7
    public final void LIZIZ(AbstractC1586930rI0 abstractC1586930rI0) {
        AbstractC1586930rI0 message = abstractC1586930rI0;
        Intrinsics.checkNotNullParameter(message, "message");
        message.LJIIIZ = null;
    }

    @Override // X.InterfaceC1588860rL7
    public final View.OnClickListener LIZJ(final InterfaceC1589290rLo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new AbstractViewOnClickListenerC1594540rUH() { // from class: X.0rLX
            @Override // X.AbstractViewOnClickListenerC1594540rUH
            public final void LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                listener.onViewClick(view);
            }

            @Override // X.AbstractViewOnClickListenerC1594540rUH
            public final boolean LIZ(View view, InterfaceC1586960rI3 action, ClickableSpan span) {
                C1587950rJe c1587950rJe;
                InterfaceC1581150r8g interfaceC1581150r8g;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(span, "span");
                if ((action instanceof C1587950rJe) && (c1587950rJe = (C1587950rJe) action) != null && (interfaceC1581150r8g = c1587950rJe.LIZ) != null) {
                    return listener.LIZ(view, interfaceC1581150r8g, span);
                }
                return false;
            }
        };
    }

    public C1588920rLD(InterfaceC1588880rL9 textMessageConfig) {
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        this.LIZ = textMessageConfig;
        this.LIZIZ = "PluginMessageRenderTextProcessorV2";
        this.LIZJ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1586610rHU() { // from class: X.0rHV
            @Override // X.InterfaceC1586610rHU
            public final void LIZ(AbstractC1587520rIx absTextMessage, C1586890rHw text) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
            }
        });
    }

    @Override // X.InterfaceC1588860rL7
    public final void LIZLLL(AbstractC1586930rI0 abstractC1586930rI0) {
        AbstractC1586930rI0 message = abstractC1586930rI0;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.LJIIIZ == null) {
            message.LJIIIZ = LJ(message, new C1594220rTl(true, true, (int) (C1587840rJT.LIZIZ * C1588470rKU.LIZIZ(this.LIZ))));
        }
    }

    public final C1589090rLU LJ(AbstractC1586930rI0 abstractC1586930rI0, C1594220rTl c1594220rTl) {
        for (Object obj : this.LIZJ) {
            C1586890rHw text = abstractC1586930rI0.LJIIJJI().LIZ;
            obj.getClass();
            Intrinsics.checkNotNullParameter(text, "text");
            if (abstractC1586930rI0.LJFF() == PublicScreenConfig$MessageModelType.AI_AUTO_REPLY) {
                for (RenderPiece renderPiece : text.LIZ) {
                    if (renderPiece.getType() == PieceType.IMAGE.getPieceType() && Intrinsics.areEqual("ai_reply_pic", renderPiece.getSchemaKey())) {
                        ITextPieceImage imageValue = renderPiece.getImageValue();
                        if (imageValue != null) {
                            imageValue.setHeight((int) UtilityKotlinExtentionsKt.LJIIIZ(14.0f));
                        }
                        ITextPieceImage imageValue2 = renderPiece.getImageValue();
                        if (imageValue2 != null) {
                            imageValue2.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                        }
                    }
                }
            }
        }
        int i = C1596040rWh.LIZ;
        return new C1589090rLU(LiveRichContentEngine.LIZ().LIZ().LJ(C1596040rWh.LIZJ(abstractC1586930rI0.LJIIJJI().LIZ, C1588470rKU.LIZIZ(this.LIZ), "public_screen"), c1594220rTl), new C1586990rI6(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, X.0rLU] */
    @Override // X.InterfaceC1588860rL7
    public final C1589280rLn LIZ(AbstractC1586930rI0 abstractC1586930rI0, C1589400rLz config, final InterfaceC1589170rLc<AbstractC1586930rI0> interfaceC1589170rLc) {
        final AbstractC1586930rI0 message = abstractC1586930rI0;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(config, "config");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC1586940rI1 interfaceC1586940rI1 = message.LJIIIZ;
        boolean z = interfaceC1586940rI1 instanceof C1589090rLU;
        T t2 = interfaceC1586940rI1;
        if (!z) {
            t2 = 0;
        }
        objectRef.element = t2;
        if (t2 == 0) {
            objectRef.element = LJ(message, new C1594220rTl(true, config.LIZ, (int) (C1587840rJT.LIZIZ * C1588470rKU.LIZIZ(this.LIZ))));
        }
        if (!((C1589090rLU) objectRef.element).LIZ.LIZIZ) {
            LiveRichContentEngine.LIZ().LIZ().LIZLLL(((C1589090rLU) objectRef.element).LIZ, new C1594220rTl(true, config.LIZ, (int) (C1587840rJT.LIZIZ * C1588470rKU.LIZIZ(this.LIZ))), new InterfaceC1595970rWa() { // from class: X.0rLM
                @Override // X.InterfaceC1595970rWa
                public final void LIZIZ(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                }

                @Override // X.InterfaceC1595970rWa
                public final void LIZLLL(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    InterfaceC1589170rLc<AbstractC1586930rI0> interfaceC1589170rLc2 = interfaceC1589170rLc;
                    if (interfaceC1589170rLc2 != null) {
                        interfaceC1589170rLc2.LIZ(message, new C1589280rLn(rendResult.LIZ, objectRef.element.LIZIZ));
                    }
                }
            });
        }
        C1586990rI6 c1586990rI6 = ((C1589090rLU) objectRef.element).LIZIZ;
        if (c1586990rI6 != null) {
            c1586990rI6.LIZ = message.LJIIJJI().LIZJ;
        }
        C1589090rLU c1589090rLU = (C1589090rLU) objectRef.element;
        return new C1589280rLn(c1589090rLU.LIZ.LIZ, c1589090rLU.LIZIZ);
    }
}
