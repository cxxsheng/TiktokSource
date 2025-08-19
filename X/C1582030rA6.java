package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582030rA6 extends AbstractC1581920r9v {
    public RecyclerView c;
    public C1581730r9c d;
    public final boolean e;
    public final C1575450qzU f;
    public final C1575360qzL g;
    public final FrameLayout h;
    public final /* synthetic */ DanmakuSectionProvider i;

    public final void LJII() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
        C1575450qzU c1575450qzULJJJI;
        C1575360qzL c1575360qzL;
        C1575360qzL c1575360qzL2;
        C1575450qzU c1575450qzU = this.f;
        if (c1575450qzU != null && (c1575360qzL2 = c1575450qzU.LJI) != null) {
            c1575360qzL2.LIZJ = null;
        }
        if (C1414530mnw.LIZ.getValue().booleanValue()) {
            AbstractC1582200rAN abstractC1582200rAN = this.i.LIZIZ;
            if (abstractC1582200rAN != null && (c1575450qzULJJJI = abstractC1582200rAN.LJJJI()) != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
                c1575360qzL.LIZIZ = false;
            }
            InterfaceC1635730sYi interfaceC1635730sYi = this.i.LJFF;
            if (interfaceC1635730sYi != null && (interfaceC1162204ZtCZ0 = interfaceC1635730sYi.CZ0()) != null) {
                interfaceC1162204ZtCZ0.setValue(Boolean.FALSE);
            }
        }
        this.i.getClass();
        DanmakuSectionProvider.LJIIJJI(null);
        Iterator<InterfaceC1582060rA9> it = this.i.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onUpdate();
        }
        AbstractC1582200rAN abstractC1582200rAN2 = this.i.LIZIZ;
        if (abstractC1582200rAN2 != null) {
            ITabItem iTabItem = (ITabItem) ((FlexModel) C21248617yr.LIZLLL(ITabItem.class));
            iTabItem.setStatus(0);
            iTabItem.setStyle(21);
            abstractC1582200rAN2.LJJLIIIJ(iTabItem);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582030rA6(DanmakuSectionProvider danmakuSectionProvider, View view, AbstractC1582200rAN panelBridge) {
        C1575360qzL c1575360qzL;
        super(view, panelBridge);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.i = danmakuSectionProvider;
        this.e = panelBridge.LJJLI();
        this.f = panelBridge.LJJJI();
        C1575450qzU c1575450qzULJJJI = panelBridge.LJJJI();
        if (c1575450qzULJJJI != null) {
            c1575360qzL = c1575450qzULJJJI.LJI;
        } else {
            c1575360qzL = null;
        }
        this.g = c1575360qzL;
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wx6);
    }
}
