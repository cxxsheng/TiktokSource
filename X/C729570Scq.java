package X;

import Y.AComparatorS473S0200000_17;
import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarPromptManager;
import com.ss.android.ugc.gamora.editor.prompt.EditPromptConfigHelper;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Scq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729570Scq extends AbsToolbarPromptManager {
    public final List<InterfaceC729590Scs> a;
    public final List<Pair<C0RDW, Integer>> b;
    public final C0RE3 c;
    public InterfaceC729590Scs d;

    @Override // X.InterfaceC691220QxB
    public final AbsToolbarItemConfiguration LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC691220QxB
    public final boolean isShowing() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC691220QxB
    public final void LJ(final AbsToolbarItemConfiguration absToolbarItemConfiguration) {
        this.d = new InterfaceC729590Scs() { // from class: X.0Scu
            public final EditPromptConfigHelper.EditPromptConfig LIZ = EditPromptConfigHelper.EditPromptConfig.DELEGATE;

            @Override // X.InterfaceC729590Scs
            public final void LIZ(View view, Function0<Unit> onShow) {
                Intrinsics.checkNotNullParameter(onShow, "onShow");
            }

            @Override // X.InterfaceC729590Scs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC729590Scs
            public final boolean shouldShow() {
                return false;
            }

            @Override // X.InterfaceC729590Scs
            public final EditPromptConfigHelper.EditPromptConfig getConfig() {
                return this.LIZ;
            }

            @Override // X.InterfaceC729590Scs
            public final void hide() {
                AbsToolbarItemConfiguration absToolbarItemConfiguration2 = absToolbarItemConfiguration;
                if (absToolbarItemConfiguration2 != null) {
                    absToolbarItemConfiguration2.LJIIJJI(5);
                }
            }
        };
    }

    public final boolean LIZ(InterfaceC729590Scs interfaceC729590Scs) {
        boolean zLIZIZ;
        if (interfaceC729590Scs.shouldShow()) {
            EditPromptConfigHelper.EditPromptConfig config = interfaceC729590Scs.getConfig();
            if (config.getMaxCount() == 1) {
                zLIZIZ = C729620Scv.LIZ.LIZ(config.getTag());
            } else {
                zLIZIZ = C729620Scv.LIZ.LIZIZ(config.getMaxCount(), config.getTag());
            }
            if (!zLIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC691220QxB
    public final void LIZJ(int i) {
        String strName;
        EditPromptConfigHelper.EditPromptConfig config;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPromptManager hideAllPrompt curr:");
        InterfaceC729590Scs interfaceC729590Scs = this.d;
        if (interfaceC729590Scs != null && (config = interfaceC729590Scs.getConfig()) != null) {
            strName = config.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        StringBuilderCache.release(sb);
        InterfaceC729590Scs interfaceC729590Scs2 = this.d;
        if (interfaceC729590Scs2 != null) {
            interfaceC729590Scs2.hide();
        }
    }

    @Override // X.InterfaceC691220QxB
    public final List<AbsToolbarItemConfiguration> LIZLLL(List<? extends AbsToolbarItemConfiguration> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(this.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return CollectionsKt___CollectionsKt.sortedWith(configList, new AComparatorS473S0200000_17(this, linkedHashMap, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC691220QxB
    public final boolean LJI(AbsToolbarItemConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIILL()) {
            this.d = null;
        }
        if (!C729620Scv.LIZIZ || this.a.isEmpty() || this.d != null) {
            return false;
        }
        Integer num = (Integer) config.b.getValue();
        if (num != null && num.intValue() == 0) {
            return false;
        }
        List<Integer> listLJII = LJII(config.LJJIJIL());
        for (InterfaceC729590Scs interfaceC729590Scs : this.a) {
            Intrinsics.checkNotNullExpressionValue(interfaceC729590Scs, "next(...)");
            InterfaceC729590Scs interfaceC729590Scs2 = interfaceC729590Scs;
            if (((ArrayList) listLJII).contains(Integer.valueOf(interfaceC729590Scs2.getConfig().getAnchor())) && LIZ(interfaceC729590Scs2) && config.LJFF()) {
                return true;
            }
        }
        return false;
    }

    public final List<Integer> LJII(C0RDW c0rdw) {
        List<Pair<C0RDW, Integer>> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((C0RDW) ((Pair) obj).getFirst()).getConfName(), c0rdw.getConfName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) ((Pair) it.next()).getSecond()).intValue()));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC691220QxB
    public final void LJFF(SmartImageView itemView, AbsToolbarItemConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C1395270mIs.LIZJ(200L, new ALambdaS291S0300000_17(config, this, itemView, 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C729570Scq(List<InterfaceC729590Scs> list, List<? extends Pair<? extends C0RDW, Integer>> anchorIdMap, ObjectContainer objectContainer, C0RE3 componentConf) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(anchorIdMap, "anchorIdMap");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        this.a = list;
        this.b = anchorIdMap;
        this.c = componentConf;
        Object objLJII = objectContainer.LJII(null, EditToolbarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        EditToolbarViewModel editToolbarViewModel = (EditToolbarViewModel) objLJII;
        Object objLJII2 = objectContainer.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        ComponentActivity componentActivity = (ComponentActivity) objLJII2;
        ((LiveData) editToolbarViewModel.H.getValue()).observe(C0R66.LJIIIIZZ(objectContainer, componentActivity), new AObjectS155S0100000_17(this, 180));
        ((LiveData) editToolbarViewModel.G.getValue()).observe(C0R66.LJIIIIZZ(objectContainer, componentActivity), new AObjectS155S0100000_17(this, 181));
    }
}
