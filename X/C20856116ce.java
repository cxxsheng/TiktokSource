package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import com.ss.android.ugc.aweme.framework.pop.mix.GeneralSearchTrigger;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopTriggerEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS116S1000000_21;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20856116ce {
    public static final Map<String, SearchPopInfo> LIZ = new HashMap();
    public static final Map<String, InterfaceC20856916cm> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("location_pop", new InterfaceC20856916cm() { // from class: X.16ch
        @Override // X.InterfaceC20856916cm
        public final String LIZIZ() {
            return "location_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final String getId() {
            return "location_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final C11EK getBarrierCondition() {
            return Avoid.INSTANCE;
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC19823412aT getCondition() {
            return C11ED.LIZJ;
        }

        @Override // X.InterfaceC19821612aB
        public final Trigger getTrigger() {
            return GeneralSearchTrigger.LIZ;
        }

        @Override // X.InterfaceC19821612aB
        public final int getPriority() {
            return C20856216cf.LIZ(this);
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC856610XcG getTask() {
            return new C20855116cU(GeneralSearchTrigger.LIZ);
        }
    }), TuplesKt.to("poi_pop_coupon", new InterfaceC20856916cm() { // from class: X.16ci
        @Override // X.InterfaceC20856916cm
        public final String LIZIZ() {
            return "poi_pop_coupon";
        }

        @Override // X.InterfaceC19821612aB
        public final String getId() {
            return "poi_pop_coupon";
        }

        @Override // X.InterfaceC19821612aB
        public final C11EK getBarrierCondition() {
            return Avoid.INSTANCE;
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC19823412aT getCondition() {
            return C11ED.LIZJ;
        }

        @Override // X.InterfaceC19821612aB
        public final Trigger getTrigger() {
            return GeneralSearchTrigger.LIZ;
        }

        @Override // X.InterfaceC19821612aB
        public final int getPriority() {
            return C20856216cf.LIZ(this);
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC856610XcG getTask() {
            return new C20854516cO(GeneralSearchTrigger.LIZ);
        }
    }), TuplesKt.to("common_lynx_pop", new InterfaceC20856916cm() { // from class: X.16cg
        @Override // X.InterfaceC20856916cm
        public final String LIZIZ() {
            return "common_lynx_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final String getId() {
            return "common_lynx_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final C11EK getBarrierCondition() {
            return Avoid.INSTANCE;
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC19823412aT getCondition() {
            return C11ED.LIZJ;
        }

        @Override // X.InterfaceC19821612aB
        public final Trigger getTrigger() {
            return GeneralSearchTrigger.LIZ;
        }

        @Override // X.InterfaceC19821612aB
        public final int getPriority() {
            return C20856216cf.LIZ(this);
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC856610XcG getTask() {
            return new C20855316cW(GeneralSearchTrigger.LIZ);
        }
    }), TuplesKt.to("search_widget_pop", new InterfaceC20856916cm() { // from class: X.16cl
        @Override // X.InterfaceC20856916cm
        public final String LIZIZ() {
            return "search_widget_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final String getId() {
            return "search_widget_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final C11EK getBarrierCondition() {
            return Avoid.INSTANCE;
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC19823412aT getCondition() {
            return C11ED.LIZJ;
        }

        @Override // X.InterfaceC19821612aB
        public final Trigger getTrigger() {
            return GeneralSearchTrigger.LIZ;
        }

        @Override // X.InterfaceC19821612aB
        public final int getPriority() {
            return C20856216cf.LIZ(this);
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC856610XcG getTask() {
            return new C20855216cV(GeneralSearchTrigger.LIZ, "search_widget_pop");
        }
    }), TuplesKt.to("search_lite_widget_pop", new InterfaceC20856916cm() { // from class: X.16ck
        @Override // X.InterfaceC20856916cm
        public final String LIZIZ() {
            return "search_lite_widget_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final String getId() {
            return "search_lite_widget_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final C11EK getBarrierCondition() {
            return Avoid.INSTANCE;
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC19823412aT getCondition() {
            return C11ED.LIZJ;
        }

        @Override // X.InterfaceC19821612aB
        public final Trigger getTrigger() {
            return GeneralSearchTrigger.LIZ;
        }

        @Override // X.InterfaceC19821612aB
        public final int getPriority() {
            return C20856216cf.LIZ(this);
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC856610XcG getTask() {
            return new C20855216cV(GeneralSearchTrigger.LIZ, "search_lite_widget_pop");
        }
    }), TuplesKt.to("search_huoshan_widget_pop", new InterfaceC20856916cm() { // from class: X.16cj
        @Override // X.InterfaceC20856916cm
        public final String LIZIZ() {
            return "search_huoshan_widget_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final String getId() {
            return "search_huoshan_widget_pop";
        }

        @Override // X.InterfaceC19821612aB
        public final C11EK getBarrierCondition() {
            return Avoid.INSTANCE;
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC19823412aT getCondition() {
            return C11ED.LIZJ;
        }

        @Override // X.InterfaceC19821612aB
        public final Trigger getTrigger() {
            return GeneralSearchTrigger.LIZ;
        }

        @Override // X.InterfaceC19821612aB
        public final int getPriority() {
            return C20856216cf.LIZ(this);
        }

        @Override // X.InterfaceC19821612aB
        public final AbstractC856610XcG getTask() {
            return new C20855216cV(GeneralSearchTrigger.LIZ, "search_huoshan_widget_pop");
        }
    }));

    public static void LIZ(FragmentActivity context, Fragment owner, List list, Function1 function1) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        HashMap map = (HashMap) LIZ;
        if (!map.isEmpty()) {
            map.clear();
        }
        int i = 0;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SearchPopInfo searchPopInfo = (SearchPopInfo) it.next();
                String popName = searchPopInfo.getPopName();
                String type = searchPopInfo.getType();
                if (popName != null && popName.length() != 0 && type != null && type.length() != 0) {
                    if (Intrinsics.areEqual("common_lynx_pop", searchPopInfo.getType())) {
                        popName = type;
                    }
                    ((HashMap) LIZ).put(popName, searchPopInfo);
                    PopViewManager.LJIIIIZZ(owner, new String[]{popName}, new ALambdaS116S1000000_21(popName, 1));
                    Object objInvoke = function1.invoke(popName);
                    if (objInvoke != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(popName);
                        sb.append("extra_context");
                        PopViewManager.LJIIIIZZ(owner, new String[]{StringBuilderCache.release(sb)}, new ALambdaS873S0100000_42(objInvoke, 211));
                    }
                    InterfaceC20856916cm interfaceC20856916cm = LIZIZ.get(popName);
                    if (interfaceC20856916cm != null) {
                        PopViewManager.LJIIJ(interfaceC20856916cm);
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trigger: ");
            GeneralSearchTrigger.LIZ.getClass();
            sb2.append("general_search_trigger");
            C1181120gjT.LIZ("SearchPopupManager", StringBuilderCache.release(sb2));
            SearchPopTriggerEvent searchPopTriggerEvent = new SearchPopTriggerEvent();
            searchPopTriggerEvent.LJJI("trigger", "general_search_trigger");
            if (list.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb3 = new StringBuilder();
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SearchPopInfo searchPopInfo2 = (SearchPopInfo) obj;
                    if (i == 0) {
                        sb3.append(searchPopInfo2.getPopName());
                    } else {
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb3.append(searchPopInfo2.getPopName());
                    }
                    i = i2;
                }
                string = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            searchPopTriggerEvent.LJJI("pop_name_list", string);
            searchPopTriggerEvent.post();
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, owner), GeneralSearchTrigger.LIZ);
        }
    }
}
