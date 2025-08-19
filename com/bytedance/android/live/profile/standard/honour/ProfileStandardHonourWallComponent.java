package com.bytedance.android.live.profile.standard.honour;

import X.AbstractViewOnClickListenerC955610ark;
import X.C946100acP;
import X.C951210ake;
import X.C953420aoD;
import X.C953450aoG;
import X.C953460aoH;
import X.C953470aoI;
import X.C953950ap4;
import X.C954040apD;
import X.C954090apI;
import X.C954110apK;
import X.C954840aqV;
import X.InterfaceC953360ao7;
import X.InterfaceC953990ap8;
import X.InterfaceC954050apE;
import X.InterfaceC954060apF;
import X.InterfaceC954120apL;
import X.InterfaceC954130apM;
import X.InterfaceC954850aqW;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.ExtraInfo;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileStandardHonourWallComponent extends DataAssembler<C951210ake> {
    public static final /* synthetic */ int LJIJJ = 0;
    public final InterfaceC953360ao7 LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Map<Integer, C954040apD> LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public Disposable LJIJI;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.StandardHonourWall.INSTANCE;
    }

    public final InterfaceC954850aqW LJJI() {
        return (InterfaceC954850aqW) this.LJII.getValue();
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LIZJ() {
        super.LIZJ();
        Iterator it = ((LinkedHashMap) this.LJIILL).entrySet().iterator();
        while (it.hasNext()) {
            ((C954040apD) ((Map.Entry) it.next()).getValue()).LIZJ.onViewDestroy();
        }
        ((LinkedHashMap) this.LJIILL).clear();
        UtilityKotlinExtentionsKt.removeFromParent(LJIIZILJ());
    }

    public final void LJJIII(NewProfileUser newProfileUser) {
        FlowLayout flowLayout;
        ViewGroup viewGroupLJIIZILJ = LJIIZILJ();
        if ((viewGroupLJIIZILJ instanceof FlowLayout) && (flowLayout = (FlowLayout) viewGroupLJIIZILJ) != null) {
            if (newProfileUser.useStandardHonorWallV3()) {
                flowLayout.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(6));
                flowLayout.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(6));
            } else {
                flowLayout.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(8));
                flowLayout.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(8));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f9, code lost:
    
        if (r1 < 2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0160, code lost:
    
        if (r1 < 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0162, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017c, code lost:
    
        if (r1 < 6) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018c A[PHI: r1
      0x018c: PHI (r1v16 int) = (r1v12 int), (r1v20 int) binds: [B:83:0x0183, B:86:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0194 A[PHI: r1
      0x0194: PHI (r1v13 int) = (r1v12 int), (r1v20 int) binds: [B:83:0x0183, B:86:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final com.bytedance.android.live.base.model.user.NewProfileUser r24) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent.LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        ExtraInfo extraInfo;
        Map<String, String> showEventParams;
        String value;
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJFF(user);
        for (Map.Entry entry : ((LinkedHashMap) this.LJIILL).entrySet()) {
            InterfaceC954050apE interfaceC954050apE = ((C954040apD) entry.getValue()).LIZIZ;
            Map<String, String> globalShowEventParams = null;
            if (interfaceC954050apE instanceof C953950ap4) {
                C953950ap4 c953950ap4 = (C953950ap4) interfaceC954050apE;
                HonorWallElement elementInfo = ((C954040apD) entry.getValue()).LIZLLL;
                c953950ap4.getClass();
                Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
                ExtraInfo extraInfo2 = elementInfo.getExtraInfo();
                if (extraInfo2 != null) {
                    globalShowEventParams = extraInfo2.getGlobalShowEventParams();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (globalShowEventParams != null) {
                    linkedHashMap.putAll(globalShowEventParams);
                }
                linkedHashMap.put("id", String.valueOf(elementInfo.getId()));
                InterfaceC954850aqW interfaceC954850aqW = c953950ap4.a;
                if (interfaceC954850aqW != null) {
                    interfaceC954850aqW.sendLog("livesdk_usercard_honor_wall_show", linkedHashMap, new Object[0]);
                }
                c953950ap4.LJIIL(elementInfo);
            } else {
                interfaceC954050apE.LJIIL(((C954040apD) entry.getValue()).LIZLLL);
            }
            ((C954040apD) entry.getValue()).LIZJ.onViewShow();
            String name = ((C954040apD) entry.getValue()).LIZLLL.getName();
            if (name != null) {
                this.LJI.LIZIZ().bi(TrackArea.BottomOperatingArea, name);
            }
            ((C954040apD) entry.getValue()).LIZIZ.LJII(((C954040apD) entry.getValue()).LIZLLL);
            if (C954090apI.LIZ.getValue().LJI() && (extraInfo = ((C954040apD) entry.getValue()).LIZLLL.getExtraInfo()) != null && (showEventParams = extraInfo.getShowEventParams()) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry2 : showEventParams.entrySet()) {
                    String key = entry2.getKey();
                    if (key != null && key.length() != 0 && (value = entry2.getValue()) != null && value.length() != 0) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                if (!linkedHashMap2.isEmpty()) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    if (linkedHashMap2 != null) {
                        linkedHashMap3.putAll(linkedHashMap2);
                    }
                    this.LJI.LIZIZ().z10(linkedHashMap3);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(final NewProfileUser newUser) {
        List listEmptyList;
        InterfaceC954130apM interfaceC954130apM;
        InterfaceC954060apF interfaceC954060apF;
        View view;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileStandardHonourWallComponent update");
        final C954840aqV c954840aqVLIZIZ = this.LJI.LIZIZ();
        if (c954840aqVLIZIZ == null) {
            return;
        }
        if (ProfileContextKt.LJ(c954840aqVLIZIZ) && C954090apI.LIZ.getValue().LJ()) {
            ALogger.i("NewUserProfile_ProfilePre", "honour wall version change");
            StringBuilder sb = new StringBuilder("honour wall preload: ");
            Map<Integer, C954040apD> map = this.LJIILL;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                arrayList.add(TuplesKt.to(String.valueOf(((Number) entry.getKey()).intValue()), ((C954040apD) entry.getValue()).LIZIZ.getClass().getSimpleName()));
            }
            sb.append(arrayList);
            ALogger.i("NewUserProfile_ProfilePre", sb.toString());
            Iterator it = ((LinkedHashMap) this.LJIILL).entrySet().iterator();
            while (it.hasNext()) {
                ((C954040apD) ((Map.Entry) it.next()).getValue()).LIZJ.onViewDestroy();
            }
            ((LinkedHashMap) this.LJIILL).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIZILJ());
            LIZLLL(newUser);
            StringBuilder sb2 = new StringBuilder("honour wall loaded: ");
            Map<Integer, C954040apD> map2 = this.LJIILL;
            ArrayList arrayList2 = new ArrayList(map2.size());
            for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
                arrayList2.add(TuplesKt.to(String.valueOf(((Number) entry2.getKey()).intValue()), ((C954040apD) entry2.getValue()).LIZIZ.getClass().getSimpleName()));
            }
            sb2.append(arrayList2);
            ALogger.i("NewUserProfile_ProfilePre", sb2.toString());
            return;
        }
        ALogger.i("NewUserProfile_ProfilePre", "honour wall update normal");
        List<HonorWallElement> listLJJII = LJJII(newUser.getHonourWallData(), newUser, c954840aqVLIZIZ);
        if (listLJJII == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(listLJJII)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C953470aoI c953470aoILIZ = C953450aoG.LIZ(listEmptyList, this.LJIILL, AFLambdaS380S0000000_22.get$arr$(46));
        List<C953460aoH<TYPE, BEAN>> list = c953470aoILIZ.LIZ;
        Collection collection = c953470aoILIZ.LIZIZ;
        StringBuilder sb3 = new StringBuilder("HonourWall preload: ");
        Map<Integer, C954040apD> map3 = this.LJIILL;
        ArrayList arrayList3 = new ArrayList(map3.size());
        for (Map.Entry entry3 : ((LinkedHashMap) map3).entrySet()) {
            arrayList3.add(TuplesKt.to(String.valueOf(((Number) entry3.getKey()).intValue()), ((C954040apD) entry3.getValue()).LIZIZ.getClass().getSimpleName()));
        }
        sb3.append(arrayList3);
        ALogger.e("NewUserProfile_ProfilePre", sb3.toString());
        StringBuilder sb4 = new StringBuilder("HonourWall update: willLoad=");
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C953460aoH c953460aoH = (C953460aoH) it2.next();
            arrayList4.add(TuplesKt.to(c953460aoH.LIZ, c953460aoH.LIZJ.getDesc()));
        }
        sb4.append(arrayList4);
        ALogger.e("NewUserProfile_ProfilePre", sb4.toString());
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("HonourWall update: remove=");
        sb5.append(collection);
        ALogger.e("NewUserProfile_ProfilePre", StringBuilderCache.release(sb5));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIZILJ());
        LJJIII(newUser);
        int size = list.size();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C953460aoH c953460aoH2 = (C953460aoH) obj;
            int i3 = C953420aoD.LIZ[c953460aoH2.LIZJ.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    final C954040apD c954040apD = (C954040apD) ((LinkedHashMap) this.LJIILL).get(c953460aoH2.LIZ);
                    if (c954040apD != null) {
                        linkedHashMap.put(c953460aoH2.LIZ, c954040apD);
                        Object obj2 = c954040apD.LIZJ;
                        if ((obj2 instanceof View) && (view = (View) obj2) != null) {
                            LJIIZILJ().addView(view, LJJ(i, c954840aqVLIZIZ, size));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC955610ark() { // from class: X.0apB
                                @Override // X.AbstractViewOnClickListenerC955610ark
                                public final void LIZ(View view2) {
                                    if (view2 == null) {
                                        return;
                                    }
                                    this.d.LJJIFFI(view2, c954040apD.LIZIZ, c953460aoH2.LIZIZ, newUser, c954840aqVLIZIZ);
                                }
                            });
                        }
                        c954040apD.LIZJ.LJIIIZ(c954040apD.LIZIZ, (HonorWallElement) c953460aoH2.LIZIZ, newUser, c954840aqVLIZIZ);
                    }
                }
            } else {
                InterfaceC954050apE c953950ap4 = (InterfaceC954050apE) ((Map) this.LJIILIIL.getValue()).get(Integer.valueOf(((Number) c953460aoH2.LIZ).intValue()));
                if (c953950ap4 == null) {
                    c953950ap4 = new C953950ap4();
                }
                C954110apK.LIZ(c954840aqVLIZIZ, c953950ap4);
                Context context = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZJ = c953950ap4.LIZJ(c954840aqVLIZIZ, context);
                C954110apK.LIZ(c954840aqVLIZIZ, viewLIZJ);
                boolean z = viewLIZJ instanceof InterfaceC954060apF;
                if (z && (interfaceC954060apF = (InterfaceC954060apF) viewLIZJ) != null) {
                    TYPE type = c953460aoH2.LIZ;
                    linkedHashMap.put(type, new C954040apD(((Number) type).intValue(), c953950ap4, interfaceC954060apF, (HonorWallElement) c953460aoH2.LIZIZ, null));
                }
                LJIIZILJ().addView(viewLIZJ, LJJ(i, c954840aqVLIZIZ, size));
                if (z) {
                    if ((viewLIZJ instanceof InterfaceC954130apM) && (interfaceC954130apM = (InterfaceC954130apM) viewLIZJ) != null) {
                        c953950ap4.LJ();
                        C954110apK.LIZ(c954840aqVLIZIZ, null);
                        InterfaceC953990ap8 interfaceC953990ap8LIZLLL = c953950ap4.LIZLLL();
                        C954110apK.LIZ(c954840aqVLIZIZ, interfaceC953990ap8LIZLLL);
                        interfaceC954130apM.LJIIJ(null, interfaceC953990ap8LIZLLL);
                    }
                    InterfaceC954060apF interfaceC954060apF2 = (InterfaceC954060apF) viewLIZJ;
                    interfaceC954060apF2.initView();
                    interfaceC954060apF2.LJIILLIIL(c953950ap4, (HonorWallElement) c953460aoH2.LIZIZ, newUser, c954840aqVLIZIZ);
                    interfaceC954060apF2.LIZIZ();
                }
                final InterfaceC954050apE interfaceC954050apE = c953950ap4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ, new AbstractViewOnClickListenerC955610ark() { // from class: X.0apA
                    @Override // X.AbstractViewOnClickListenerC955610ark
                    public final void LIZ(View view2) {
                        if (view2 == null) {
                            return;
                        }
                        this.d.LJJIFFI(view2, interfaceC954050apE, c953460aoH2.LIZIZ, newUser, c954840aqVLIZIZ);
                    }
                });
            }
            i = i2;
        }
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            C954040apD c954040apD2 = (C954040apD) ((LinkedHashMap) this.LJIILL).get(Integer.valueOf(((Number) it3.next()).intValue()));
            if (c954040apD2 != null) {
                c954040apD2.LIZJ.onViewDestroy();
            }
        }
        ((LinkedHashMap) this.LJIILL).clear();
        this.LJIILL.putAll(linkedHashMap);
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    public final View LJIILJJIL(C946100acP data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileStandardHonourWallComponent(InterfaceC953360ao7 hostBehavior, ViewGroup container) {
        super(hostBehavior, container);
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJI = hostBehavior;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 301));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 299));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 300));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(405));
        this.LJIIJJI = UtilityKotlinExtentionsKt.LJIIJ(109);
        this.LJIIL = UtilityKotlinExtentionsKt.LJIIJ(48);
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(404));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(35));
        this.LJIILL = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List<? extends com.bytedance.android.live.base.model.user.HonorWallElement>] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List<com.bytedance.android.live.base.model.user.HonorWallElement>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public final List<HonorWallElement> LJJII(List<? extends HonorWallElement> list, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW) {
        for (Object obj : (List) this.LJIILJJIL.getValue()) {
            C954110apK.LIZ(interfaceC954850aqW, obj);
            InterfaceC954120apL interfaceC954120apL = (InterfaceC954120apL) obj;
            list = interfaceC954120apL.process();
            if (interfaceC954120apL.LIZ()) {
                break;
            }
        }
        return list;
    }

    public final ViewGroup.LayoutParams LJJ(int i, InterfaceC954850aqW interfaceC954850aqW, int i2) {
        int iLJIIJ;
        int iIntValue;
        if (interfaceC954850aqW.I().useStandardHonorWallV3()) {
            if (interfaceC954850aqW.LLIIIL() && i2 != 1 && i2 != 2 && i2 != 4) {
                iIntValue = ((Number) this.LJIIIZ.getValue()).intValue();
            } else {
                iIntValue = ((Number) this.LJIIIIZZ.getValue()).intValue();
            }
            return new ViewGroup.LayoutParams(iIntValue, this.LJIIL);
        }
        if (interfaceC954850aqW.LLIIIL()) {
            return new ViewGroup.LayoutParams(((Number) this.LJIIJ.getValue()).intValue(), this.LJIIL);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.LJIIJJI, this.LJIIL);
        if (i == 0) {
            iLJIIJ = 0;
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(8);
        }
        layoutParams.leftMargin = iLJIIJ;
        return layoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(android.view.View r18, X.InterfaceC954050apE r19, com.bytedance.android.live.base.model.user.HonorWallElement r20, com.bytedance.android.live.base.model.user.NewProfileUser r21, X.InterfaceC954850aqW r22) {
        /*
            r17 = this;
            r10 = r22
            r9 = r21
            r8 = r20
            r11 = r19
            boolean r0 = r11.LJIILJJIL(r8, r9, r10)
            if (r0 == 0) goto Lf2
            java.lang.String r5 = r8.getName()
            r1 = 0
            r4 = 0
            if (r5 == 0) goto L87
            r11.LJIILIIL(r8)
            X.0apI r0 = X.C954090apI.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0apJ r0 = (X.C954100apJ) r0
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L104
            com.bytedance.android.live.base.model.user.ExtraInfo r0 = r8.getExtraInfo()
            if (r0 == 0) goto L104
            java.util.Map r0 = r0.getClickEventParams()
            if (r0 == 0) goto L104
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r7 = r0.iterator()
        L40:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r6 = r7.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r0 = r6.getKey()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L40
            int r0 = r0.length()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r6.getValue()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L40
            int r0 = r0.length()
            if (r0 == 0) goto L40
            java.lang.Object r2 = r6.getKey()
            java.lang.Object r0 = r6.getValue()
            r3.put(r2, r0)
            goto L40
        L74:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L104
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            if (r3 == 0) goto L84
            r0.putAll(r3)
        L84:
            r10.jb1(r5, r0)
        L87:
            boolean r0 = r11 instanceof X.C953950ap4
            r7 = r18
            if (r0 == 0) goto Lf3
            r5 = r11
            X.0ap4 r5 = (X.C953950ap4) r5
            X.0ao7 r0 = r17.LJIJ()
            androidx.fragment.app.Fragment r6 = r0.LIZLLL()
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "honourCardView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "profileContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.live.base.model.user.ExtraInfo r0 = r8.getExtraInfo()
            if (r0 == 0) goto Lb6
            java.util.Map r1 = r0.getGlobalClickEventParams()
        Lb6:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            if (r1 == 0) goto Lc0
            r3.putAll(r1)
        Lc0:
            int r0 = r8.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "id"
            r3.put(r0, r1)
            X.0aqW r2 = r5.a
            if (r2 == 0) goto Ld8
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "livesdk_usercard_honor_wall_click"
            r2.sendLog(r0, r3, r1)
        Ld8:
            r5.LJIIIIZZ(r6, r7, r8, r9, r10)
        Ldb:
            boolean r0 = r11.LJIILL(r8, r10)
            if (r0 == 0) goto Lf2
            X.0anz r0 = X.C953280anz.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lf2
            r10.dismiss()
        Lf2:
            return
        Lf3:
            X.0ao7 r0 = r17.LJIJ()
            androidx.fragment.app.Fragment r12 = r0.LIZLLL()
            r13 = r7
            r14 = r8
            r15 = r9
            r16 = r10
            r11.LJIIIIZZ(r12, r13, r14, r15, r16)
            goto Ldb
        L104:
            r0 = r1
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent.LJJIFFI(android.view.View, X.0apE, com.bytedance.android.live.base.model.user.HonorWallElement, com.bytedance.android.live.base.model.user.NewProfileUser, X.0aqW):void");
    }
}
