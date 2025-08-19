package X;

import O.O;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLTetrisProvider;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.core.tetris.TetrisWidgetCenter;
import com.bytedance.android.live.core.tetris.template.config.IElementConfig;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy;
import com.bytedance.android.livesdk.dsl.util.DSLLog;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06MR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06MR implements InterfaceC1636306Mc {
    public static final C06MR LIZ = new C06MR();

    public static DSLContainerDynamicProxy LIZIZ(MiddlewareBaseLayerContext layerContext, C06MX data, final Tetris provider) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(provider, "provider");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1631806Kj<C1631906Kk>(provider) { // from class: X.06Kh
            public final IDSLTetrisProvider LIZ;

            {
                Intrinsics.checkNotNullParameter(provider, "tetrisProvider");
                this.LIZ = provider;
            }

            @Override // X.InterfaceC1631806Kj
            public final boolean LIZIZ(C1631906Kk data2) {
                String str;
                Intrinsics.checkNotNullParameter(data2, "data");
                if (!Intrinsics.areEqual(data2.LIZ, "native_widget") || (str = data2.LIZJ) == null || str.length() <= 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1631806Kj
            public final boolean LIZ(C1631906Kk data2, C06MU container) {
                Class<? extends LiveWidget> clsFindWidgetByName;
                Intrinsics.checkNotNullParameter(data2, "data");
                Intrinsics.checkNotNullParameter(container, "container");
                Lazy lazy = DSLLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try load widget: ");
                sb.append(data2.LIZJ);
                DSLLog.LIZ(StringBuilderCache.release(sb));
                String str = data2.LIZJ;
                if (str == null) {
                    clsFindWidgetByName = null;
                } else {
                    clsFindWidgetByName = TetrisWidgetCenter.INSTANCE.findWidgetByName(str);
                }
                if (clsFindWidgetByName != null) {
                    ViewGroup viewGroupLIZIZ = container.LIZIZ();
                    if (viewGroupLIZIZ != null) {
                        IDSLTetrisProvider.CC.loadWidget$default(this.LIZ, clsFindWidgetByName, viewGroupLIZIZ, false, null, false, 24, null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("WidgetLoader: load ");
                        sb2.append(data2.LIZJ);
                        sb2.append(" success.");
                        DSLLog.LIZ(StringBuilderCache.release(sb2));
                        return true;
                    }
                    return true;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("WidgetLoader: load ");
                sb3.append(data2.LIZJ);
                sb3.append(" error.");
                DSLLog.LIZ(StringBuilderCache.release(sb3));
                return false;
            }
        });
        if (layerContext instanceof C1567305y8) {
            final C1567305y8 c1567305y8 = (C1567305y8) layerContext;
            arrayList.add(new InterfaceC1631806Kj<C1631906Kk>(c1567305y8, provider) { // from class: X.06Ki
                public final C1567305y8 LIZ;
                public final IDSLTetrisProvider LIZIZ;

                @Override // X.InterfaceC1631806Kj
                public final boolean LIZIZ(C1631906Kk data2) {
                    String str;
                    Intrinsics.checkNotNullParameter(data2, "data");
                    if (!Intrinsics.areEqual(data2.LIZ, "native_function") || (str = data2.LIZJ) == null || str.length() <= 0) {
                        return false;
                    }
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(c1567305y8, "layerContext");
                    Intrinsics.checkNotNullParameter(provider, "tetrisProvider");
                    this.LIZ = c1567305y8;
                    this.LIZIZ = provider;
                }

                @Override // X.InterfaceC1631806Kj
                public final boolean LIZ(C1631906Kk data2, C06MU container) {
                    Function0 function0;
                    IElementConfig<LayerContext> iElementConfig;
                    HashMap mapLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(data2, "data");
                    Intrinsics.checkNotNullParameter(container, "container");
                    Map map = (Map) this.LIZ.LJIIL.getValue();
                    if (map != null && (function0 = (Function0) map.get(data2.LIZJ)) != null && (iElementConfig = (IElementConfig) function0.invoke()) != null) {
                        Lazy lazy = DSLLog.LIZ;
                        DSLLog.LIZ(O.C("FuncIdLoader: start load ", data2.LIZJ));
                        try {
                            HashMap map2 = new HashMap();
                            Map<String, String> tetrisExtraInfo = this.LIZIZ.getTetrisExtraInfo();
                            if (tetrisExtraInfo != null) {
                                map2.putAll(tetrisExtraInfo);
                            }
                            String str = data2.LIZLLL;
                            if (str != null && (mapLJIIIIZZ = C950980akH.LJIIIIZZ(str)) != null) {
                                map2.putAll(mapLJIIIIZZ);
                            }
                            iElementConfig.setExtraInfo(map2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.tet.dsl.fun7", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        ViewGroup viewGroupLIZIZ = container.LIZIZ();
                        if (viewGroupLIZIZ != null) {
                            this.LIZIZ.attachElement(iElementConfig, viewGroupLIZIZ);
                            return true;
                        }
                        return true;
                    }
                    Lazy lazy2 = DSLLog.LIZ;
                    DSLLog.LIZ(O.C("FuncIdLoader: can't find ", data2.LIZJ));
                    return false;
                }
            });
            arrayList.add(new InterfaceC1631806Kj<C1631906Kk>(c1567305y8, provider) { // from class: X.06Kg
                public final C1567305y8 LIZ;
                public final IDSLTetrisProvider LIZIZ;
                public final DescriptorList LIZJ;
                public final ArrayList<Function1<DescriptorList, LayerDescriptorList>> LIZLLL;

                @Override // X.InterfaceC1631806Kj
                public final boolean LIZIZ(C1631906Kk data2) {
                    String str;
                    Intrinsics.checkNotNullParameter(data2, "data");
                    if (!Intrinsics.areEqual(data2.LIZ, "native_tetris_desc") || (str = data2.LIZJ) == null || str.length() <= 0) {
                        return false;
                    }
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(c1567305y8, "layerContext");
                    Intrinsics.checkNotNullParameter(provider, "tetrisProvider");
                    this.LIZ = c1567305y8;
                    this.LIZIZ = provider;
                    this.LIZJ = new DescriptorList();
                    ArrayList<Function1<DescriptorList, LayerDescriptorList>> arrayList2 = new ArrayList<>();
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(223));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(224));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(225));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(226));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(227));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(228));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(229));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(230));
                    arrayList2.add(AFLambdaS355S0000000_3.get$arr$(231));
                    this.LIZLLL = arrayList2;
                }

                @Override // X.InterfaceC1631806Kj
                public final boolean LIZ(C1631906Kk data2, C06MU container) {
                    Object tag;
                    ElementType elementTypeLJIILLIIL;
                    Intrinsics.checkNotNullParameter(data2, "data");
                    Intrinsics.checkNotNullParameter(container, "container");
                    String str = data2.LIZJ;
                    Lazy lazy = DSLLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("try load tetris desc: ");
                    sb.append(str);
                    DSLLog.LIZ(StringBuilderCache.release(sb));
                    Iterator<Function1<DescriptorList, LayerDescriptorList>> it = this.LIZLLL.iterator();
                    while (it.hasNext()) {
                        Iterator<LayerDescriptor<? extends LayerContext>> it2 = it.next().invoke(this.LIZJ).iterator();
                        while (true) {
                            tag = null;
                            if (!it2.hasNext()) {
                                break;
                            }
                            LayerDescriptor<? extends LayerContext> next = it2.next();
                            LayerDescriptor<? extends LayerContext> layerDescriptor = next;
                            if ((layerDescriptor instanceof LayerDescriptor) && layerDescriptor != null && (elementTypeLJIILLIIL = layerDescriptor.LJIILLIIL(this.LIZ)) != null) {
                                tag = elementTypeLJIILLIIL.getTag();
                            }
                            if (Intrinsics.areEqual(tag, str)) {
                                tag = next;
                                break;
                            }
                        }
                        Descriptor<LayerContext> descriptor = (Descriptor) tag;
                        if (descriptor != null) {
                            Lazy lazy2 = DSLLog.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("TetrisDescLoader: load ");
                            sb2.append(str);
                            sb2.append(" success.");
                            DSLLog.LIZ(StringBuilderCache.release(sb2));
                            ViewGroup viewGroupLIZIZ = container.LIZIZ();
                            if (viewGroupLIZIZ != null) {
                                this.LIZIZ.attachDescriptor(descriptor, viewGroupLIZIZ);
                                return true;
                            }
                        }
                    }
                    Lazy lazy3 = DSLLog.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("TetrisDescLoader: load ");
                    sb3.append(data2.LIZJ);
                    sb3.append(" error.");
                    DSLLog.LIZ(StringBuilderCache.release(sb3));
                    return false;
                }
            });
        }
        return new DSLContainerDynamicProxy(layerContext.getDataCenter(), layerContext.LIZ, data, arrayList, provider);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    @Override // X.InterfaceC1636306Mc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy LIZ(com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r6, java.lang.String r7, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris r8) {
        /*
            r5 = this;
            java.lang.String r0 = "layerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r6.getDataCenter()
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r4, r1, r0)
            r2 = 0
            if (r0 == 0) goto L93
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L93
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            if (r1 == 0) goto L93
            if (r4 == 0) goto L8a
            r0 = 1
            boolean r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.isPortrait(r4, r0)
            if (r0 != 0) goto L8a
            com.bytedance.android.livesdkapi.depend.model.live.ClientComponent r0 = r1.clientComponentData
            if (r0 == 0) goto L93
            java.util.Map r0 = r0.getLandscapeComponentMap()
        L3e:
            if (r0 == 0) goto L93
            java.lang.Object r1 = r0.get(r7)
            com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo r1 = (com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo) r1
            if (r1 == 0) goto L93
            java.lang.String r0 = r1.getDslTarget()
            if (r0 == 0) goto L93
            int r0 = r0.length()
            if (r0 == 0) goto L93
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r0 = r1.getDslModel()
            if (r0 == 0) goto L93
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L93
            int r0 = r0.length()
            if (r0 == 0) goto L93
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r0 = r1.getDslModel()
            if (r0 == 0) goto L93
            X.0ask r4 = X.C956320ast.LIZIZ(r0)
            X.06MX r3 = new X.06MX
            java.lang.String r2 = r1.getDslTarget()
            java.lang.String r1 = ""
            if (r2 != 0) goto L7b
            r2 = r1
        L7b:
            java.lang.String r0 = r0.getDslData()
            if (r0 == 0) goto L82
            r1 = r0
        L82:
            r3.<init>(r4, r2, r1)
            com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy r0 = LIZIZ(r6, r3, r8)
            return r0
        L8a:
            com.bytedance.android.livesdkapi.depend.model.live.ClientComponent r0 = r1.clientComponentData
            if (r0 == 0) goto L93
            java.util.Map r0 = r0.getPortraitComponentMap()
            goto L3e
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06MR.LIZ(com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext, java.lang.String, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris):com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy");
    }
}
