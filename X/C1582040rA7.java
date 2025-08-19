package X;

import android.widget.FrameLayout;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582040rA7 implements InterfaceC1582320rAZ {
    public final /* synthetic */ DanmakuSectionProvider LIZ;

    @Override // X.InterfaceC1582320rAZ
    public final void LJIJ() {
        C1582030rA6 c1582030rA6 = this.LIZ.LIZJ;
        if (c1582030rA6 != null) {
            c1582030rA6.LJII();
        }
    }

    @Override // X.InterfaceC1582320rAZ
    public final int LJIL() {
        FrameLayout frameLayout;
        C1582030rA6 c1582030rA6 = this.LIZ.LIZJ;
        if (c1582030rA6 == null || (frameLayout = c1582030rA6.h) == null || frameLayout.getVisibility() != 0) {
            return 0;
        }
        return (int) c1582030rA6.i.LJIIIZ;
    }

    public C1582040rA7(DanmakuSectionProvider danmakuSectionProvider) {
        this.LIZ = danmakuSectionProvider;
    }

    @Override // X.InterfaceC1582320rAZ
    public final void LJIILL(InterfaceC1582060rA9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJI.add(listener);
    }

    public final void LIZ(ITabItem tabItem) {
        C1575360qzL c1575360qzL;
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        DanmakuSectionProvider danmakuSectionProvider = this.LIZ;
        AbstractC1582200rAN abstractC1582200rAN = danmakuSectionProvider.LIZIZ;
        if (abstractC1582200rAN != null) {
            C1575450qzU c1575450qzULJJJI = abstractC1582200rAN.LJJJI();
            if (c1575450qzULJJJI != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
                c1575360qzL.LIZJ = tabItem;
            }
            DanmakuSectionProvider.LJIIJJI(tabItem);
            abstractC1582200rAN.LJJLIIIJ(tabItem);
            Iterator<InterfaceC1582060rA9> it = danmakuSectionProvider.LJI.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().onUpdate();
            }
        }
    }
}
