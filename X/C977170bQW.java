package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0bQW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977170bQW extends AbstractC977160bQV {
    public static final /* synthetic */ int LJFF = 0;
    public final C962100b2D LIZIZ;
    public RunnableC977180bQX LIZJ;
    public final ConcurrentHashMap<C960090ayy, C977210bQa> LIZLLL;
    public volatile boolean LJ;

    @Override // X.AbstractC977160bQV
    public final void LIZIZ() {
        GuessLikeLynxCard guessLikeLynxCard;
        RunnableC977180bQX runnableC977180bQX = this.LIZJ;
        if (runnableC977180bQX != null) {
            runnableC977180bQX.e = true;
        }
        this.LIZJ = null;
        for (Map.Entry<C960090ayy, C977210bQa> entry : this.LIZLLL.entrySet()) {
            entry.getKey();
            InterfaceC973870bLC interfaceC973870bLC = entry.getValue().LIZLLL;
            if ((interfaceC973870bLC instanceof GuessLikeLynxCard) && (guessLikeLynxCard = (GuessLikeLynxCard) interfaceC973870bLC) != null) {
                guessLikeLynxCard.LIZIZ();
            }
        }
        this.LIZLLL.clear();
        C1009660cGv.LIZJ(this);
    }

    @Subscribe
    public final void onGuessLikeSaasPreRenderFeedEvent(C975490bNo event) {
        C975320bNX c975320bNX;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, this.LIZ.LIZIZ)) {
            return;
        }
        int i = event.LIZIZ;
        if ((this.LIZIZ.LIZLLL() == 2 || this.LIZIZ.LIZLLL() == i) && (c975320bNX = event.LIZJ) != null) {
            LJ(C975310bNW.LIZIZ(c975320bNX));
        }
    }

    public final void LJ(List<GuessLikeNode> list) {
        if (this.LIZJ != null || this.LIZIZ.LIZ() <= 0) {
            return;
        }
        int i = 0;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : CollectionsKt___CollectionsKt.take(list, this.LIZIZ.LIZ())) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new C977230bQc(i, (GuessLikeNode) obj));
                i = i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始预渲染，配置的最大数量：");
            sb.append(this.LIZIZ.LIZ());
            sb.append("，本次渲染数量：");
            sb.append(arrayList.size());
            C977300bQj.LIZ(StringBuilderCache.release(sb));
            RunnableC977180bQX runnableC977180bQX = new RunnableC977180bQX(this.LIZ, arrayList);
            ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 167);
            synchronized (runnableC977180bQX.b) {
                if (true ^ runnableC977180bQX.b.isEmpty()) {
                    runnableC977180bQX.f = aLambdaS907S0100000_23;
                    runnableC977180bQX.d.schedule(runnableC977180bQX, 0L, TimeUnit.SECONDS);
                }
            }
            this.LIZJ = runnableC977180bQX;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C977170bQW(C977220bQb pagePerfContext, C962100b2D config) {
        super(pagePerfContext);
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        this.LIZLLL = new ConcurrentHashMap<>();
        C1009660cGv.LIZIZ(this);
    }
}
