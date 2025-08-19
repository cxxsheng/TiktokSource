package com.bytedance.android.live.profile.standard.tag;

import O.O;
import X.AbstractViewOnClickListenerC955610ark;
import X.C946100acP;
import X.C946140acT;
import X.C953280anz;
import X.C953430aoE;
import X.C953450aoG;
import X.C953460aoH;
import X.C953470aoI;
import X.C953520aoN;
import X.C954090apI;
import X.C954170apQ;
import X.C954220apV;
import X.C954840aqV;
import X.InterfaceC946160acV;
import X.InterfaceC953360ao7;
import X.InterfaceC954200apT;
import X.InterfaceC954280apb;
import X.InterfaceC954850aqW;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileStandardTagListComponent extends DataAssembler<C946140acT> {
    public final InterfaceC953360ao7 LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Map<Long, C954170apQ> LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.StandardTagList.INSTANCE;
    }

    public final void LJJII(View view) {
        if (((Boolean) this.LJIIJ.getValue()).booleanValue()) {
            view.setOnHoverListener(new View.OnHoverListener() { // from class: X.0apc
                @Override // android.view.View.OnHoverListener
                public final boolean onHover(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
            view.setFocusable(true);
            view.setImportantForAccessibility(1);
        }
    }

    public final InterfaceC954200apT LJJ(long j) {
        InterfaceC954200apT interfaceC954200apTCreateTagItem = C953520aoN.LIZ().createTagItem(this.LJI, j);
        if (interfaceC954200apTCreateTagItem == null) {
            InterfaceC954200apT interfaceC954200apT = (InterfaceC954200apT) ((Map) this.LJII.getValue()).get(Long.valueOf(j));
            if (interfaceC954200apT == null) {
                return new C954220apV();
            }
            return interfaceC954200apT;
        }
        return interfaceC954200apTCreateTagItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LIZLLL(final NewProfileUser user) {
        C954840aqV c954840aqVLIZIZ;
        Intrinsics.checkNotNullParameter(user, "user");
        ALogger.i("ProfileStandardTag", "ProfileStandardTagListComponent bindUserData");
        List<ProfileTagContent> listLJJIFFI = LJJIFFI(user, user.profileTagContents);
        if (listLJJIFFI == null) {
            return;
        }
        for (final ProfileTagContent profileTagContent : listLJJIFFI) {
            if (profileTagContent != null) {
                final InterfaceC954200apT interfaceC954200apTLJJ = LJJ(profileTagContent.tagType);
                Context context = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZJ = interfaceC954200apTLJJ.LIZJ(context);
                if (viewLIZJ != 0) {
                    this.LJIIIZ.put(Long.valueOf(profileTagContent.tagType), new C954170apQ(profileTagContent.tagType, interfaceC954200apTLJJ, viewLIZJ, profileTagContent));
                    ViewGroup.LayoutParams layoutParamsLIZ = interfaceC954200apTLJJ.LIZ();
                    if (layoutParamsLIZ == null) {
                        LJIIZILJ().addView(viewLIZJ);
                    } else {
                        LJIIZILJ().addView(viewLIZJ, layoutParamsLIZ);
                    }
                    if ((viewLIZJ instanceof InterfaceC946160acV) && (c954840aqVLIZIZ = LJIJ().LIZIZ()) != null) {
                        ((InterfaceC946160acV) viewLIZJ).LIZLLL(user, profileTagContent, interfaceC954200apTLJJ, c954840aqVLIZIZ);
                    }
                    if (interfaceC954200apTLJJ.LJI(profileTagContent, user, LJIJ().LIZIZ())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ, new AbstractViewOnClickListenerC955610ark() { // from class: X.0apU
                            @Override // X.AbstractViewOnClickListenerC955610ark
                            public final void LIZ(View view) {
                                this.d.LJJI(view, profileTagContent, interfaceC954200apTLJJ, user);
                            }
                        });
                    } else {
                        LJIIZILJ().getContext();
                        LJJII(viewLIZJ);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Map<String, String> map;
        String value;
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJFF(user);
        Map<Long, C954170apQ> map2 = this.LJIIIZ;
        ArrayList arrayList = new ArrayList(map2.size());
        Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((C954170apQ) ((Map.Entry) it.next()).getValue()).LIZLLL);
        }
        LJIJ().LIZ().y.LJIJJLI(arrayList);
        Iterator it2 = ((LinkedHashMap) this.LJIIIZ).entrySet().iterator();
        while (it2.hasNext()) {
            C954170apQ c954170apQ = (C954170apQ) ((Map.Entry) it2.next()).getValue();
            c954170apQ.LIZIZ.LJ(c954170apQ.LIZLLL, user, LJIJ().LIZIZ());
            ProfileTagContent profileTagContent = c954170apQ.LIZLLL;
            InterfaceC954200apT interfaceC954200apT = c954170apQ.LIZIZ;
            C954840aqV c954840aqVLIZIZ = LJIJ().LIZIZ();
            if (c954840aqVLIZIZ != null) {
                try {
                    interfaceC954200apT.LJII(user, c954840aqVLIZIZ);
                    LJIJ().LIZ().y.LJIJJ(profileTagContent, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.pro77", "otags", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("ProfileStandardTag", O.C("log show error: ", e.getMessage()));
                }
            }
            String str = c954170apQ.LIZLLL.tagName;
            if (str != null) {
                LJIJ().LIZIZ().bi(TrackArea.TagArea, str);
            }
            if (C954090apI.LIZ.getValue().LJIIIIZZ() && (map = c954170apQ.LIZLLL.showBuriedPointParams) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && key.length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (linkedHashMap != null) {
                        linkedHashMap2.putAll(linkedHashMap);
                    }
                    LJIJ().LIZIZ().z10(linkedHashMap2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(final NewProfileUser newUser) {
        List listEmptyList;
        int i;
        InterfaceC946160acV interfaceC946160acV;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileStandardTagListComponent update");
        List listLJJIFFI = LJJIFFI(newUser, newUser.profileTagContents);
        if (listLJJIFFI == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(listLJJIFFI)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C953470aoI c953470aoILIZ = C953450aoG.LIZ(listEmptyList, this.LJIIIZ, AFLambdaS380S0000000_22.get$arr$(47));
        Collection<C953460aoH> collection = c953470aoILIZ.LIZ;
        Object obj = c953470aoILIZ.LIZIZ;
        C954840aqV c954840aqVLIZIZ = LJIJ().LIZIZ();
        if (c954840aqVLIZIZ == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("TagList preload: ");
        Map<Long, C954170apQ> map = this.LJIIIZ;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            arrayList.add(TuplesKt.to(String.valueOf(((Number) entry.getKey()).longValue()), ((C954170apQ) entry.getValue()).LIZIZ.getClass().getSimpleName()));
        }
        sb.append(arrayList);
        ALogger.e("NewUserProfile_ProfilePre", sb.toString());
        StringBuilder sb2 = new StringBuilder("TagList update: willLoad=");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        for (C953460aoH c953460aoH : collection) {
            arrayList2.add(TuplesKt.to(c953460aoH.LIZ, c953460aoH.LIZJ.getDesc()));
        }
        sb2.append(arrayList2);
        ALogger.e("NewUserProfile_ProfilePre", sb2.toString());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("TagList update: remove=");
        sb3.append(obj);
        ALogger.e("NewUserProfile_ProfilePre", StringBuilderCache.release(sb3));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIZILJ());
        for (final C953460aoH c953460aoH2 : collection) {
            int i2 = C953430aoE.LIZ[c953460aoH2.LIZJ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    final C954170apQ c954170apQ = (C954170apQ) ((LinkedHashMap) this.LJIIIZ).get(c953460aoH2.LIZ);
                    if (c954170apQ != null) {
                        linkedHashMap.put(c953460aoH2.LIZ, c954170apQ);
                        LJIIZILJ().addView(c954170apQ.LIZJ);
                        KeyEvent.Callback callback = c954170apQ.LIZJ;
                        if ((callback instanceof InterfaceC946160acV) && (interfaceC946160acV = (InterfaceC946160acV) callback) != null) {
                            interfaceC946160acV.LJ(newUser, (ProfileTagContent) c953460aoH2.LIZIZ, c954170apQ.LIZIZ, c954840aqVLIZIZ);
                        }
                        if (c954170apQ.LIZIZ.LJI((ProfileTagContent) c953460aoH2.LIZIZ, newUser, LJIJ().LIZIZ())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c954170apQ.LIZJ, new AbstractViewOnClickListenerC955610ark() { // from class: X.0apR
                                @Override // X.AbstractViewOnClickListenerC955610ark
                                public final void LIZ(View view) {
                                    this.d.LJJI(view, c953460aoH2.LIZIZ, c954170apQ.LIZIZ, newUser);
                                }
                            });
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c954170apQ.LIZJ, null);
                            View view = c954170apQ.LIZJ;
                            LJIIZILJ().getContext();
                            LJJII(view);
                        }
                    }
                }
            } else {
                final InterfaceC954200apT interfaceC954200apTLJJ = LJJ(((Number) c953460aoH2.LIZ).longValue());
                Context context = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZJ = interfaceC954200apTLJJ.LIZJ(context);
                if (viewLIZJ != 0) {
                    TYPE type = c953460aoH2.LIZ;
                    linkedHashMap.put(type, new C954170apQ(((Number) type).longValue(), interfaceC954200apTLJJ, viewLIZJ, (ProfileTagContent) c953460aoH2.LIZIZ));
                    ViewGroup.LayoutParams layoutParamsLIZ = interfaceC954200apTLJJ.LIZ();
                    if (layoutParamsLIZ == null) {
                        LJIIZILJ().addView(viewLIZJ);
                    } else {
                        LJIIZILJ().addView(viewLIZJ, layoutParamsLIZ);
                    }
                    if (viewLIZJ instanceof InterfaceC946160acV) {
                        ((InterfaceC946160acV) viewLIZJ).LIZLLL(newUser, (ProfileTagContent) c953460aoH2.LIZIZ, interfaceC954200apTLJJ, c954840aqVLIZIZ);
                    }
                    if (interfaceC954200apTLJJ.LJI((ProfileTagContent) c953460aoH2.LIZIZ, newUser, LJIJ().LIZIZ())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ, new AbstractViewOnClickListenerC955610ark() { // from class: X.0apS
                            @Override // X.AbstractViewOnClickListenerC955610ark
                            public final void LIZ(View view2) {
                                this.d.LJJI(view2, c953460aoH2.LIZIZ, interfaceC954200apTLJJ, newUser);
                            }
                        });
                    } else {
                        LJIIZILJ().getContext();
                        LJJII(viewLIZJ);
                    }
                }
            }
        }
        ((LinkedHashMap) this.LJIIIZ).clear();
        this.LJIIIZ.putAll(linkedHashMap);
        ViewGroup viewGroupLJIIZILJ = LJIIZILJ();
        if (!collection.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroupLJIIZILJ.setVisibility(i);
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    public final View LJIILJJIL(C946100acP data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileStandardTagListComponent(InterfaceC953360ao7 hostBehavior, ViewGroup container) {
        super(hostBehavior, container);
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJI = hostBehavior;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(406));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(407));
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 303));
    }

    public final List LJJIFFI(NewProfileUser newProfileUser, List list) {
        for (InterfaceC954280apb interfaceC954280apb : (List) this.LJIIIIZZ.getValue()) {
            list = interfaceC954280apb.LIZIZ(newProfileUser, list);
            interfaceC954280apb.LIZ();
        }
        return list;
    }

    public final void LJJI(View view, ProfileTagContent profileTagContent, InterfaceC954200apT interfaceC954200apT, NewProfileUser newProfileUser) {
        Map<String, String> map;
        InterfaceC954850aqW interfaceC954850aqWLIZIZ = LJIJ().LIZIZ();
        if (interfaceC954850aqWLIZIZ != null && interfaceC954200apT.LJI(profileTagContent, newProfileUser, interfaceC954850aqWLIZIZ)) {
            interfaceC954200apT.LJFF(LJIJ().LIZLLL(), view, profileTagContent, interfaceC954850aqWLIZIZ, newProfileUser);
            interfaceC954200apT.LIZLLL(profileTagContent, newProfileUser, interfaceC954850aqWLIZIZ);
            LinkedHashMap linkedHashMap = null;
            try {
                LJIJ().LIZ().y.LJIJI(profileTagContent, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.pro77", "otagcl", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("log click error: ");
                sb.append(e.getMessage());
                ALogger.e("ProfileStandardTag", StringBuilderCache.release(sb));
            }
            String str = profileTagContent.tagName;
            if (str != null) {
                if (C954090apI.LIZ.getValue().LJII() && (map = profileTagContent.clickBuriedPointParams) != null && !map.isEmpty()) {
                    linkedHashMap = new LinkedHashMap();
                    if (map != null) {
                        linkedHashMap.putAll(map);
                    }
                }
                interfaceC954850aqWLIZIZ.jb1(str, linkedHashMap);
            }
            if (interfaceC954200apT.LIZIZ(profileTagContent, interfaceC954850aqWLIZIZ)) {
                if (!C953280anz.LIZ.getValue().booleanValue() || CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(ProfileTagContent.TAG_TYPE_POI)).contains(Long.valueOf(interfaceC954200apT.getType()))) {
                    interfaceC954850aqWLIZIZ.dismiss();
                }
            }
        }
    }
}
