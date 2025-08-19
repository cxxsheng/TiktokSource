package X;

import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.LokiControllerPriority;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1673700tXx extends BaseAdFeedLifecycleDispatcher implements InterfaceC1673640tXr {
    public final InterfaceC1673490tXc x;

    public String LJJJLZIJ() {
        return "";
    }

    public void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public boolean LJJLIIIIJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return false;
    }

    public void LJJLIIIJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
    }

    public void LJJLIIIJILLIZJL(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
    }

    public void LJJLIIIJJI(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
    }

    public boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return false;
    }

    public int LJJJZ() {
        return LokiControllerPriority.DEFAULT_PRIORITY.getValue();
    }

    public void LJJL(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1673700tXx(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.x = lokiProvider;
    }
}
