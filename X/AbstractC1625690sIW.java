package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.messagewindow.framework.process.card.CardPsId;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardAction;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1625690sIW implements InterfaceC1625880sIp<C1625800sIh> {
    public InterfaceC1625850sIm<C1625800sIh> LIZ;
    public final PropertyOwner<AbstractC1625770sIe> LIZIZ;
    public final PropertyOwner LIZJ;
    public Disposable LIZLLL;

    public abstract CardPsId LIZIZ();

    public abstract void LIZLLL(InterfaceC1625850sIm<C1625800sIh> interfaceC1625850sIm);

    public AbstractC1625690sIW() {
        PropertyOwner<AbstractC1625770sIe> propertyOwner = new PropertyOwner<>(new AbstractC1625770sIe() { // from class: X.0sIw
        });
        this.LIZIZ = propertyOwner;
        this.LIZJ = propertyOwner;
    }

    public final void LJ() {
        LIZJ(new AbstractC1625770sIe() { // from class: X.0sIu
        });
        InterfaceC1625850sIm<C1625800sIh> interfaceC1625850sIm = this.LIZ;
        if (interfaceC1625850sIm != null) {
            interfaceC1625850sIm.LIZ(interfaceC1625850sIm.LJJLIIIJILLIZJL());
        }
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LIZJ(AbstractC1625770sIe newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.LIZIZ.LIZJ(newState);
        if (newState.LIZ == 3) {
            this.LIZIZ.onComplete();
        }
    }

    public final void LJFF(Function1<? super C1625750sIc, Unit> function1) {
        AbstractC1625770sIe abstractC1625770sIe;
        if (function1 != null) {
            final C1625750sIc c1625750sIc = new C1625750sIc();
            function1.invoke(c1625750sIc);
            abstractC1625770sIe = new C1625830sIk(c1625750sIc) { // from class: X.0sIl
                public final C1625750sIc LIZJ;

                @Override // X.C1625830sIk
                public final C1625750sIc LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1625750sIc);
                    Intrinsics.checkNotNullParameter(c1625750sIc, "payload");
                    this.LIZJ = c1625750sIc;
                }
            };
        } else {
            abstractC1625770sIe = new AbstractC1625770sIe() { // from class: X.0sIv
            };
        }
        LIZJ(abstractC1625770sIe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1625880sIp
    public final void LIZ(C1625860sIn chain) {
        Object obj;
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain;
        C1625800sIh c1625800sIh = (C1625800sIh) chain.LIZ;
        LIZJ(new AbstractC1625770sIe() { // from class: X.0sIx
        });
        InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIh.LIZ.monitor();
        if (interfaceC1623900sFdMonitor != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前节点：");
            sb.append(LIZIZ().name());
            cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
            interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        CardAction cardAction = c1625800sIh.LIZJ;
        if (cardAction != null) {
            Intrinsics.checkNotNullParameter(3, "state");
            if (Intrinsics.areEqual((Object) 3, (Object) cardAction.c.c)) {
                String str = LIZIZ().name() + " process fail because the action is finish";
                if (interfaceC1623900sFdMonitor != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder2.LIZJ(str);
                    CardAction cardAction2 = c1625800sIh.LIZJ;
                    if (cardAction2 == null || (obj = cardAction2.a) == null) {
                        obj = "unknown";
                    }
                    cardAlogParamsBuilder2.LIZ(obj, "cmd");
                    interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder2.LIZIZ());
                }
                C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_processor_handle_fail");
                c07yyLIZIZ.LIZJ = 1000L;
                c07yyLIZIZ.LIZIZ(str);
                InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                if (interfaceC1623900sFdLIZ != null) {
                    interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                    return;
                }
                return;
            }
        }
        LIZLLL(chain);
    }
}
