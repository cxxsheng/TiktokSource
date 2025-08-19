package X;

import androidx.core.view.KeyEventDispatcher;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.model.QueryContentType;
import com.ss.android.ugc.aweme.search.module.OperationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185980grJ extends BaseModule implements InterfaceC1185990grK {
    public final C0ZHC d;

    public C1185980grJ(C0ZHC c0zhc) {
        this.d = c0zhc;
    }

    @Override // X.InterfaceC1185990grK
    public final boolean j(String searchId, OperationType operationType, Object obj) {
        C1186000grL c1186000grL;
        KeyEventDispatcher.Component component;
        InterfaceC1190580gyj interfaceC1190580gyj;
        InterfaceC1178870gfq interfaceC1178870gfq;
        String id;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        if (operationType == OperationType.SEARCH) {
            InterfaceC1190660gyr interfaceC1190660gyrDf = null;
            if ((obj instanceof C1186000grL) && (c1186000grL = (C1186000grL) obj) != null) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null) {
                    component = c0zhlB0.LIZJ;
                } else {
                    component = null;
                }
                if ((component instanceof InterfaceC1178870gfq) && (interfaceC1178870gfq = (InterfaceC1178870gfq) component) != null) {
                    C0ZHC c0zhc = this.d;
                    if (c0zhc == null || (id = c0zhc.LIZ) == null) {
                        id = AbilityId.SEARCH_ABILITY.getId();
                    }
                    interfaceC1190660gyrDf = interfaceC1178870gfq.df(id);
                }
                if ((interfaceC1190660gyrDf instanceof InterfaceC1190580gyj) && (interfaceC1190580gyj = (InterfaceC1190580gyj) interfaceC1190660gyrDf) != null) {
                    interfaceC1190580gyj.LJFF(new SearchData(c1186000grL.LIZ, null, new NextLiveData(Boolean.FALSE), new NextLiveData(Boolean.FALSE), 0, null, null, null, "ai_chat_click_select_words", System.currentTimeMillis(), System.currentTimeMillis(), null, QueryContentType.TEXT, false, false, false, false, null, false, 0, null, null, false, null, C867790XuI.LIZ(), null, null, null));
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
