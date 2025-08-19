package X;

import android.app.Application;
import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.anchor.CustomAnchorMonitor;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246540iQz {
    public static final C1246540iQz LIZIZ = new C1246540iQz();
    public static final HashMap<Integer, AbstractC1246530iQy> LIZ = new HashMap<>();

    static {
        C1248390iTy c1248390iTy = C1248390iTy.LIZIZ;
        c1248390iTy.LIZIZ(C1246790iRO.LIZIZ, false);
        c1248390iTy.LIZIZ(C1247080iRr.LIZIZ, false);
        c1248390iTy.LIZIZ(new EventHandler() { // from class: X.0iQg
            @Override // com.bytedance.helios.api.consumer.EventHandler
            public final int stage() {
                return 5;
            }

            @Override // com.bytedance.helios.api.consumer.EventHandler
            public final void LIZ(PrivacyEventLegacy privacyEventLegacy) {
                int iLIZ;
                HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                if (heliosEnvImpl.LJIIL.LJJ() && privacyEventLegacy.T1 == -3) {
                    C1246840iRT c1246840iRT = C1246840iRT.LJ;
                    int i = privacyEventLegacy.K;
                    c1246840iRT.getClass();
                    C1246360iQh c1246360iQhLIZ = C1246840iRT.LIZ(i);
                    HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
                    Application application = heliosEnvImpl2.LJIIJ;
                    if (c1246360iQhLIZ != null && application != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List<String> list = ArraysKt___ArraysKt.toList(c1246360iQhLIZ.LJ);
                        privacyEventLegacy.P1 = list;
                        if (list != null && !list.isEmpty()) {
                            if (c1246360iQhLIZ.LJFF == 1) {
                                for (String str : c1246360iQhLIZ.LJ) {
                                    if (C1244830iOE.LIZ(application, str) == 0) {
                                        iLIZ = 0;
                                        break;
                                    }
                                }
                                iLIZ = -1;
                            } else {
                                for (String str2 : c1246360iQhLIZ.LJ) {
                                    iLIZ = C1244830iOE.LIZ(application, str2);
                                    if (iLIZ != 0) {
                                        break;
                                    }
                                }
                                iLIZ = 0;
                                break;
                            }
                        } else {
                            iLIZ = -4;
                        }
                        privacyEventLegacy.T1 = iLIZ;
                        C1247660iSn.LIZ(jCurrentTimeMillis, "checkSelfPermissions", false);
                    }
                }
            }
        }, true);
        final C1245560iPP c1245560iPP = new C1245560iPP();
        c1248390iTy.LIZIZ(new EventHandler(c1245560iPP) { // from class: X.0iQ0
            public static final /* synthetic */ int LIZIZ = 0;
            public final C1245560iPP LIZ;

            @Override // com.bytedance.helios.api.consumer.EventHandler
            public final int stage() {
                return 5;
            }

            {
                this.LIZ = c1245560iPP;
            }

            @Override // com.bytedance.helios.api.consumer.EventHandler
            public final void LIZ(PrivacyEventLegacy privacyEventLegacy) {
                if (Intrinsics.areEqual(privacyEventLegacy.f7556X, "SensitiveApiException")) {
                    this.LIZ.LIZ(privacyEventLegacy);
                }
                C1247100iRt.LIZ(privacyEventLegacy);
                C1247100iRt.LIZIZ(privacyEventLegacy);
            }
        }, true);
        LIZJ(C1247200iS3.LIZJ);
        C1247230iS6 c1247230iS6 = C1247230iS6.LJ;
        LIZJ(c1247230iS6);
        C1247220iS5 c1247220iS5 = C1247220iS5.LJ;
        LIZJ(c1247220iS5);
        TransmitHandler transmitHandler = CustomAnchorMonitor.LIZ;
        c1247220iS5.LIZJ = new InterfaceC1247420iSP() { // from class: X.0iR0
            @Override // X.InterfaceC1247420iSP
            public final void LIZJ() {
                C1247770iSy.LJ("CustomAnchor", "Cam:onEventAllRemoved");
                Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                synchronized (map) {
                    List<PrivacyEventLegacy> list = map.get(1);
                    if (list != null) {
                        list.clear();
                    }
                }
            }

            @Override // X.InterfaceC1247420iSP
            public final void LIZIZ(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cam:onEventRemoved: ");
                sb.append(j);
                C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
                Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                synchronized (map) {
                    List<PrivacyEventLegacy> list = map.get(1);
                    if (list != null) {
                        Iterator<PrivacyEventLegacy> it = list.iterator();
                        while (it.hasNext()) {
                            if (it.next().f7557Y == j) {
                                it.remove();
                            }
                        }
                    }
                }
            }

            @Override // X.InterfaceC1247420iSP
            public final void LIZ(long j, PrivacyEventLegacy privacyEventLegacy) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cam:onEventAdded: ");
                sb.append(j);
                C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
                Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                synchronized (map) {
                    List<PrivacyEventLegacy> list = map.get(1);
                    if (list != null) {
                        list.add(privacyEventLegacy);
                    }
                }
            }
        };
        if (c1247230iS6 instanceof C1247220iS5) {
            c1247230iS6.LIZJ = new InterfaceC1247420iSP() { // from class: X.0iR0
                @Override // X.InterfaceC1247420iSP
                public final void LIZJ() {
                    C1247770iSy.LJ("CustomAnchor", "Cam:onEventAllRemoved");
                    Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                    synchronized (map) {
                        List<PrivacyEventLegacy> list = map.get(1);
                        if (list != null) {
                            list.clear();
                        }
                    }
                }

                @Override // X.InterfaceC1247420iSP
                public final void LIZIZ(long j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cam:onEventRemoved: ");
                    sb.append(j);
                    C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
                    Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                    synchronized (map) {
                        List<PrivacyEventLegacy> list = map.get(1);
                        if (list != null) {
                            Iterator<PrivacyEventLegacy> it = list.iterator();
                            while (it.hasNext()) {
                                if (it.next().f7557Y == j) {
                                    it.remove();
                                }
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1247420iSP
                public final void LIZ(long j, PrivacyEventLegacy privacyEventLegacy) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cam:onEventAdded: ");
                    sb.append(j);
                    C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
                    Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                    synchronized (map) {
                        List<PrivacyEventLegacy> list = map.get(1);
                        if (list != null) {
                            list.add(privacyEventLegacy);
                        }
                    }
                }
            };
        } else {
            c1247230iS6.LIZJ = new InterfaceC1247420iSP() { // from class: X.0iR1
                @Override // X.InterfaceC1247420iSP
                public final void LIZJ() {
                    C1247770iSy.LJ("CustomAnchor", "Mic:onEventAllRemoved");
                    Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                    synchronized (map) {
                        List<PrivacyEventLegacy> list = map.get(2);
                        if (list != null) {
                            list.clear();
                        }
                    }
                }

                @Override // X.InterfaceC1247420iSP
                public final void LIZIZ(long j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Mic:onEventRemoved: ");
                    sb.append(j);
                    C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
                    Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                    synchronized (map) {
                        List<PrivacyEventLegacy> list = map.get(2);
                        if (list != null) {
                            Iterator<PrivacyEventLegacy> it = list.iterator();
                            while (it.hasNext()) {
                                if (it.next().f7557Y == j) {
                                    it.remove();
                                }
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1247420iSP
                public final void LIZ(long j, PrivacyEventLegacy privacyEventLegacy) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Mic:onEventAdded: ");
                    sb.append(j);
                    C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
                    Map<Integer, List<PrivacyEventLegacy>> map = CustomAnchorMonitor.LIZJ;
                    synchronized (map) {
                        List<PrivacyEventLegacy> list = map.get(2);
                        if (list != null) {
                            list.add(privacyEventLegacy);
                        }
                    }
                }
            };
        }
    }

    public static ApiConfig LIZIZ(int i) {
        return LIZ(i).LIZLLL(i);
    }

    public static AbstractC1246530iQy LIZ(int i) {
        AbstractC1246530iQy abstractC1246530iQy = LIZ.get(Integer.valueOf(i));
        if (abstractC1246530iQy == null) {
            return new AbstractC1246530iQy() { // from class: X.0iQw
                @Override // X.AbstractC1246530iQy
                public final int[] LJ() {
                    return new int[0];
                }

                static {
                    try {
                        C1246840iRT.LJ.getClass();
                        for (C1246360iQh c1246360iQh : C1246840iRT.LIZIZ.values()) {
                            C1246510iQw c1246510iQw = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0010: RETURN (wrap:X.0iQw:0x000e: SGET  A[WRAPPED] (LINE:16973838) X.0iQw.LIZIZ X.0iQw) (LINE:16973838) in method: X.0iQz.LIZ(int):X.0iQy, file: classes21.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:338)
                                	... 5 more
                                Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0022: SGET (r5v1 'c1246510iQw' X.0iQw) =  A[Catch: all -> 0x0037, DECLARE_VAR] (LINE:327714) X.0iQw.LIZIZ X.0iQw in method: X.0iQw.<clinit>():void, file: classes21.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:317)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	... 5 more
                                Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: X.0iQw
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                                	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 27 more
                                */
                            /*
                                java.util.HashMap<java.lang.Integer, X.0iQy> r1 = X.C1246540iQz.LIZ
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                                java.lang.Object r0 = r1.get(r0)
                                X.0iQy r0 = (X.AbstractC1246530iQy) r0
                                if (r0 != 0) goto L10
                                X.0iQw r0 = X.C1246510iQw.LIZIZ
                            L10:
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1246540iQz.LIZ(int):X.0iQy");
                        }

                        public static void LIZJ(AbstractC1246530iQy abstractC1246530iQy) {
                            for (int i : abstractC1246530iQy.LJ()) {
                                LIZ.put(Integer.valueOf(i), abstractC1246530iQy);
                            }
                        }
                    }
