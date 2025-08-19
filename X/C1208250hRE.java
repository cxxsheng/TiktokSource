package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import java.util.List;

/* renamed from: X.0hRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208250hRE extends QViewModel {
    public InterfaceC1205450hMi a;
    public C1207210hPY b;
    public final C1184770gpM<AiTextCardState> c = new C1184770gpM<>();
    public final C1184770gpM<List<C1205890hNQ>> d = new C1184770gpM<>();

    public final String Yk1() {
        C1207330hPk c1207330hPkLJ;
        AiCardClientDataHolder aiCardClientDataHolder;
        String str;
        C1207210hPY c1207210hPY = this.b;
        if (c1207210hPY == null || (c1207330hPkLJ = c1207210hPY.LJ()) == null || (aiCardClientDataHolder = c1207330hPkLJ.LIZ) == null || (str = aiCardClientDataHolder.c) == null) {
            return "";
        }
        return str;
    }

    public final boolean Zk1() {
        if (this.c.getValue() != AiTextCardState.END && this.c.getValue() != AiTextCardState.INTERRUPTED && this.c.getValue() != AiTextCardState.TIMEOUT) {
            return false;
        }
        return true;
    }

    public final void al1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateVM: onInterrupted ");
        sb.append(Yk1());
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        this.c.setValue(AiTextCardState.INTERRUPTED);
    }

    public final void bl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateVM: onRenderEnd ");
        sb.append(Yk1());
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        this.c.setValue(AiTextCardState.END);
    }

    public final void cl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateVM: onTextCardCreate ");
        sb.append(Yk1());
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        this.c.setValue(AiTextCardState.INIT);
    }

    public final void dl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateVM: onTextCardStreaming ");
        sb.append(Yk1());
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        this.c.setValue(AiTextCardState.STREAMING);
    }

    public final void el1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateVM: onTextCardTimeout ");
        sb.append(Yk1());
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        this.c.setValue(AiTextCardState.TIMEOUT);
    }
}
