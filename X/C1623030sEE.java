package X;

import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.livesdk.arch.data.TbRoomDataPsContext;
import com.bytedance.android.livesdk.arch.state.source.PsType;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623030sEE extends AbstractC1623410sEq<AbstractC1622840sDv> {
    @Override // X.AbstractC1623410sEq
    public final AbstractC1622840sDv LIZ(AbstractC1622840sDv context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof TbRoomDataPsContext) {
            TbRoomDataPsContext context2 = (TbRoomDataPsContext) context;
            Intrinsics.checkNotNullParameter(context2, "context");
            boolean zLIZLLL = context2.LIZLLL();
            DataCenter dataCenter = context2.LIZLLL;
            if (dataCenter != null && DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
                z = true;
            } else {
                z = false;
            }
            List<C1888507Lc> list = context2.LJIIIIZZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C1888507Lc newToolbarModel = (C1888507Lc) next;
                Intrinsics.checkNotNullParameter(newToolbarModel, "newToolbarModel");
                if (zLIZLLL) {
                    int i = newToolbarModel.LJI;
                    if (i != 3 && i != 1) {
                        int i2 = newToolbarModel.LIZ;
                        if (!OrientationUtils.LJIIL() || i2 != 38) {
                        }
                    }
                    arrayList.add(next);
                } else {
                    int i3 = newToolbarModel.LJI;
                    if (i3 == 3 || i3 == 2) {
                        arrayList.add(next);
                    }
                }
            }
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (!C460701k2.LIZ.getValue().contains(Integer.valueOf(((C1888507Lc) next2).LIZ))) {
                        arrayList2.add(next2);
                    }
                }
                arrayList = arrayList2;
            }
            context2.LJ(arrayList);
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("pipe_type", context2.LJI.name()), TuplesKt.to("buttons", CollectionsKt___CollectionsKt.joinToString$default(context2.LJIIIIZZ, null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(82), 31, null)));
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("进房-CommonFilter过滤后的数据");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("进房-CommonFilter过滤后的数据");
                if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
            C1606520rnb<C969290bDo> c1606520rnbLIZJ = context.LIZJ();
            if (c1606520rnbLIZJ != null) {
                PsType type = PsType.EnterRoomDataFilter;
                Intrinsics.checkNotNullParameter(type, "type");
                C969290bDo c969290bDo = new C969290bDo();
                for (Map.Entry entry3 : mapMapOf.entrySet()) {
                    C969280bDn.LIZ(c969290bDo, (String) entry3.getKey(), entry3.getValue());
                }
                c1606520rnbLIZJ.LIZJ(c969290bDo);
                return context;
            }
        } else if (context instanceof C1622850sDw) {
            C1622850sDw context3 = (C1622850sDw) context;
            Intrinsics.checkNotNullParameter(context3, "context");
            C1888507Lc c1888507Lc = context3.LJI;
            if (c1888507Lc != null && C07LX.LIZ(c1888507Lc)) {
                String string = c1888507Lc.toString();
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ();
                if (interfaceC1621890sCOLIZ2 != null) {
                    Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msg", string));
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder2.LIZJ("消息-CommonFilter，消息被业务方逻辑过滤");
                    if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                        for (Map.Entry entry4 : mapMapOf2.entrySet()) {
                            simpleAlogArgsBuilder2.LIZ(String.valueOf(entry4.getValue()), (String) entry4.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                    C1622230sCw c1622230sCw2 = new C1622230sCw("消息-CommonFilter，消息被业务方逻辑过滤");
                    if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                        for (Map.Entry entry5 : mapMapOf2.entrySet()) {
                            c1622230sCw2.LIZ(String.valueOf(entry5.getValue()), (String) entry5.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(c1622230sCw2));
                }
                context3.LJII = true;
            }
        }
        return context;
    }
}
