package X;

import X.C704740Rdt;
import X.InterfaceC704930ReC;
import com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserverFactory;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.builder.SessionContextStrategyImpl;
import com.bytedance.creativex.camerakit.camera.session.context.CaptureGlobalContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704630Rdi {
    public static final C704560Rdb LIZ(Function1 builder) {
        Object next;
        C0RA8 c0ra8;
        InterfaceC704660Rdl c704680Rdn;
        Intrinsics.checkNotNullParameter(builder, "builder");
        final C704620Rdh c704620Rdh = new C704620Rdh();
        builder.invoke(c704620Rdh);
        if (!c704620Rdh.LJ.isEmpty()) {
            Collection collectionValues = c704620Rdh.LJ.values();
            Intrinsics.checkNotNull(collectionValues);
            Iterator it = collectionValues.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C704640Rdj) next).LIZIZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C704640Rdj c704640Rdj = (C704640Rdj) next;
            if (c704640Rdj == null || (c0ra8 = c704640Rdj.LIZ) == null) {
                c0ra8 = ((C704640Rdj) CollectionsKt___CollectionsKt.first(collectionValues)).LIZ;
            }
            Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
            for (Map.Entry entry : c704620Rdh.LJ.entrySet()) {
                C0RA8 c0ra82 = (C0RA8) entry.getKey();
                final C704650Rdk c704650Rdk = new C704650Rdk(((C704640Rdj) entry.getValue()).LIZLLL);
                mapCreateMapBuilder.put(c0ra82, new C704770Rdw(new Function0<ICaptureSessionContext>() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.CaptureServiceBuilderImpl$createContextProvider$sessionContextStrategies$1$1$contextFactory$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ ICaptureSessionContext invoke() {
                        C704740Rdt<KEY> c704740RdtLIZ = c704650Rdk.LIZ();
                        c704620Rdh.getClass();
                        LinkedHashMap<InterfaceC704930ReC, Function1<ITransparentContextBuilder<KEY>, Unit>> linkedHashMap = c704740RdtLIZ.LJFF;
                        if (!linkedHashMap.isEmpty()) {
                            List list = CollectionsKt___CollectionsKt.toList(linkedHashMap.values());
                            if (!list.isEmpty()) {
                                ListIterator listIterator = list.listIterator(list.size());
                                while (listIterator.hasPrevious()) {
                                    ((Function1) listIterator.previous()).invoke(c704740RdtLIZ);
                                }
                            }
                        }
                        return c704740RdtLIZ.LIZLLL(null, null, null);
                    }
                }, new SessionContextStrategyImpl(c0ra82, c704650Rdk)));
            }
            Map mapBuild = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
            Function0<? extends InterfaceC704660Rdl<KEY>> function0 = c704620Rdh.LIZ;
            if (function0 == 0 || (c704680Rdn = (InterfaceC704660Rdl) function0.invoke()) == null) {
                c704680Rdn = new C704680Rdn(null);
            }
            InterfaceC704260Rd7 interfaceC704260Rd7LIZ = c704680Rdn.LIZ(mapBuild);
            CaptureGlobalContext captureGlobalContext = new CaptureGlobalContext();
            Function1<? super CaptureGlobalContext, Unit> function1 = c704620Rdh.LIZLLL;
            if (function1 != null) {
                function1.invoke(captureGlobalContext);
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CaptureLog globalContext: ");
            sb.append(captureGlobalContext);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            C704560Rdb c704560Rdb = new C704560Rdb(c0ra8, interfaceC704260Rd7LIZ, new ALambdaS847S0100000_16(captureGlobalContext, 23));
            c704560Rdb.LIZLLL = new ALambdaS847S0100000_16(c704620Rdh, (C704620Rdh<Enum<Object>>) 24);
            Function0<? extends IRecorderFactory> function02 = c704620Rdh.LIZJ;
            if (function02 != null) {
                c704560Rdb.LJ = function02;
            }
            Function0<? extends IPlatformLifecycleObserverFactory> function03 = c704620Rdh.LIZIZ;
            if (function03 != null) {
                c704560Rdb.LJFF = function03;
            }
            return c704560Rdb;
        }
        "no session registration found, make sure you at least call session(key) { } block once".toString();
        throw new IllegalArgumentException("no session registration found, make sure you at least call session(key) { } block once");
    }
}
