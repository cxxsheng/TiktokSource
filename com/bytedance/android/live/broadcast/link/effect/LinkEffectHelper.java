package com.bytedance.android.live.broadcast.link.effect;

import X.AbstractC659440Pn1;
import X.C04YG;
import X.C1431860nFt;
import X.C1433220nI5;
import X.C1433350nII;
import X.C1433580nIf;
import X.C1435040nL1;
import X.C1435400nLb;
import X.C637810OtE;
import X.C637820OtF;
import X.C638680Oud;
import X.InterfaceC1162204Zt;
import X.InterfaceC1425160n55;
import X.InterfaceC1427840n9P;
import X.InterfaceC1436400nND;
import X.InterfaceC670560QBv;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LinkEffectHelper implements InterfaceC670560QBv {
    public static final Lazy<LinkEffectHelper> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS328S0000000_30.get$arr$(136));
    public final Lazy LIZ;
    public final C1433220nI5 LIZIZ;

    @Override // X.C0C7A
    public final void LIZ() {
    }

    public static final LinkEffectHelper LJ() {
        return LIZJ.getValue();
    }

    @Override // X.InterfaceC670560QBv
    public final LiveEffectContext LIZJ() {
        List<String> list = LiveEffectContext.LJII;
        return C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.LINK);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nI5] */
    public LinkEffectHelper() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(11));
        this.LIZ = lazy;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.LINK).LJIIIIZZ((C638680Oud) lazy.getValue());
        this.LIZIZ = new InterfaceC1425160n55() { // from class: X.0nI5
            @Override // X.InterfaceC1425160n55
            public final void LIZIZ(Sticker sticker, String str, HashMap map, boolean z) {
            }

            @Override // X.InterfaceC1435890nMO
            public final void onChange(boolean z, String str, Sticker sticker) {
            }

            @Override // X.InterfaceC1435890nMO
            public final void beforeAdd(String str, Sticker sticker) {
                LIZJ(str, sticker, null);
            }

            @Override // X.InterfaceC1425150n54
            public final void LIZ(List<C1435700nM5> sortList, Map<String, ? extends List<Sticker>> allStickerList) {
                Intrinsics.checkNotNullParameter(sortList, "sortList");
                Intrinsics.checkNotNullParameter(allStickerList, "allStickerList");
            }

            @Override // X.InterfaceC1425160n55
            public final void LIZJ(String str, Sticker sticker, HashMap<String, String> map) {
                if (str != null && map != null && map.containsKey("add_sticker_use")) {
                    InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = this.a.LIZJ().LIZIZ().LJIIJJI();
                    String str2 = map.get("add_sticker_event_page");
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC1434040nJPLJIIJJI.LJII(sticker, str, str2);
                }
            }
        };
    }

    public final void LJFF() {
        ALogger.d("LinkEffectHelper", "COMPOSER INIT : initializing config");
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = LIZJ().LIZ();
        C1433350nII c1433350nII = new C1433350nII();
        c1433350nII.LIZJ = (LinkComposerHandler) ((LinkEffectHostLiveService) this.LIZ.getValue()).LIZLLL.getValue();
        c1433350nII.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C1431860nFt.LJIIIIZZ, C1431860nFt.LIZIZ, "beauty", C1431860nFt.LIZJ, C1431860nFt.LJIIJ, C1431860nFt.LIZ});
        c1433350nII.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("effect_gift");
        iLiveEffectComposerManagerLIZ.LLLLZIL(new C1433580nIf(c1433350nII));
    }

    public final void LJI(final List<? extends Effect> list) {
        LIZJ().LIZIZ().LJIIJ().LJIILL(C1431860nFt.LJFF, "guestactivity", 0, 0, "0", null, new InterfaceC1427840n9P() { // from class: X.0nI6
            @Override // X.InterfaceC1427840n9P
            public final void LIZ() {
                LinkEffectHelper linkEffectHelper = this;
                linkEffectHelper.LIZJ().LIZ().LLLLJI(C1431860nFt.LJ, list, new ALambdaS914S0100000_30(linkEffectHelper, 151));
            }

            @Override // X.InterfaceC1427840n9P
            public final void LIZIZ(List<Effect> effectList) {
                Intrinsics.checkNotNullParameter(effectList, "effectList");
                ArrayList arrayList = new ArrayList();
                Iterator<Effect> it = effectList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Effect(it.next()));
                }
                arrayList.addAll(list);
                LinkEffectHelper linkEffectHelper = this;
                linkEffectHelper.LIZJ().LIZ().LLLLJI(C1431860nFt.LJ, arrayList, new ALambdaS914S0100000_30(linkEffectHelper, 151));
            }
        });
    }

    @Override // X.C0C7A
    public final LiveBeautifyFragmentNew LIZIZ(String eventPage) {
        long roomId;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        if (!LIZJ().LIZ().LLZILL()) {
            LJFF();
        }
        Map<BeautifyTemplate.BeautifyContentType, Integer> map = LiveBeautifyFragmentNew.x;
        BeautifyTemplate beautifyTemplate = new BeautifyTemplate(CollectionsKt__CollectionsKt.listOf((Object[]) new BeautifyTemplate.BeautifyContentType[]{BeautifyTemplate.BeautifyContentType.BEAUTY, BeautifyTemplate.BeautifyContentType.MAKEUPS, BeautifyTemplate.BeautifyContentType.FILTER, BeautifyTemplate.BeautifyContentType.STICKER}));
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.LINK;
        Integer numValueOf = Integer.valueOf(R.color.transparent);
        String str = C1431860nFt.LJ;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        return C1435040nL1.LIZIZ(beautifyTemplate, eventPage, liveEffectContextFactoryDelegate$Type, numValueOf, str, roomId, false);
    }

    public final void LIZLLL(AbstractC659440Pn1 camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        LinkEffectHostLiveService linkEffectHostLiveService = (LinkEffectHostLiveService) this.LIZ.getValue();
        linkEffectHostLiveService.getClass();
        ((C637810OtE) camera).LIZLLL((C637820OtF) linkEffectHostLiveService.LIZLLL.getValue());
        LJFF();
        LIZJ().LIZ().LLZLI(this.LIZIZ);
        LIZJ().LIZIZ().getLiveComposerPresenter().G4(C1431860nFt.LJIIIIZZ, null, true, true);
        LIZJ().LIZIZ().LJIIIZ().LIZIZ();
        LIZJ().LIZIZ().LJIIJJI().LJI(null);
        LIZJ().LIZIZ().LJI().LJFF(null, "link");
        LIZJ().LIZIZ().LJIIJ().LIZIZ(C1431860nFt.LJ, new InterfaceC1436400nND() { // from class: X.0nIg
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                this.LIZ.LJI(CollectionsKt__CollectionsKt.emptyList());
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> listEmptyList;
                LinkEffectHelper linkEffectHelper = this.LIZ;
                if (effectChannelResponse == null || (listEmptyList = effectChannelResponse.getAllCategoryEffects()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                linkEffectHelper.LJI(listEmptyList);
            }
        }, false, false, false, false);
    }
}
