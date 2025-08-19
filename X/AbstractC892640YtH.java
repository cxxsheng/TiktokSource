package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.dynamic.ab.DynamicAbilityMemoryLeakOpt;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC892640YtH implements ISearchDynamicAbility {
    public SearchAbilityDispatcher a;
    public C893960YvP b;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void LJIIIZ(AnnieXLynxView annieXLynxView) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onDataUpdated(AnnieXLynxView annieXLynxView) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onFirstScreen(AnnieXLynxView annieXLynxView) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onViewRecycled() {
    }

    public final InterfaceC889820Yoj LJIIJ() {
        SearchAbilityDispatcher searchAbilityDispatcher = this.a;
        if (searchAbilityDispatcher != null) {
            return searchAbilityDispatcher.b;
        }
        return null;
    }

    public final DynamicCardContext LJIIJJI() {
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            return interfaceC889820YojLJIIJ.LJIIJJI();
        }
        return null;
    }

    public void LJIILIIL() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        Lazy lazy = DynamicAbilityMemoryLeakOpt.LIZ;
        if (((Boolean) DynamicAbilityMemoryLeakOpt.LIZ.getValue()).booleanValue()) {
            this.a = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void LJFF(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        this.a = owner;
    }

    @Override // X.InterfaceC894050YvY
    @Deprecated(message = "不拓展使用")
    public JSONObject LIZJ(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        return null;
    }

    @Override // X.InterfaceC894050YvY
    public void LIZLLL(String eventType, JSONObject value) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // X.InterfaceC894050YvY
    @Deprecated(message = "不拓展使用")
    public void LJIIIIZZ(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
