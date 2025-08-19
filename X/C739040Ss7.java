package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Ss7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739040Ss7 extends LogicComponent<InterfaceC737840SqB> implements InterfaceC737840SqB, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C739030Ss6 b;
    public final C739040Ss7 c;
    public final String d;
    public final int e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final Lazy i;
    public final C680150QfK j;
    public final Lazy k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC737840SqB
    public final int getType() {
        return this.e;
    }

    @Override // X.InterfaceC737840SqB
    public final boolean Ex() {
        return s0().LJJII(this.e);
    }

    @Override // X.InterfaceC737840SqB
    public final C734710Sl8 LJJIIZI() {
        return s0().LJJIIZI();
    }

    public final InterfaceC733950Sju s0() {
        return this.b.LIZ.invoke("");
    }

    @Override // X.InterfaceC737840SqB
    public final HashTagSticker aT() {
        List<BaseSticker> listLJJIIJZLJL = s0().LJJIIJZLJL(this.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof HashTagSticker) {
                arrayList.add(obj);
            }
        }
        return (HashTagSticker) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C739040Ss7.class, "hashtagStickerEditApi", "getHashtagStickerEditApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/hashtagv2/edit/HashtagStickerEditComponentV2Api;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C739040Ss7.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C739040Ss7.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C739040Ss7.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C739040Ss7(ObjectContainer diContainer) {
        C739030Ss6 c739030Ss6 = new C739030Ss6(new ALambdaS848S0100000_17(diContainer, 1207), new ALambdaS848S0100000_17(diContainer, 1208), new ALambdaS848S0100000_17(diContainer, 1209), new ALambdaS901S0100000_17(diContainer, 920));
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = c739030Ss6;
        this.c = this;
        this.d = "HashtagStickerComponentV2";
        this.e = 30;
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC739120SsF.class);
        this.g = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.h = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1211));
        this.j = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1210));
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<BaseSticker> listLJJIIJZLJL = s0().LJJIIJZLJL(this.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof HashTagSticker) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C739010Ss4.LIZJ((HashTagSticker) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.h.getValue(this, l[2])));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC737840SqB
    public final HashTagSticker V3(HashTagSticker sticker, HashtagStruct hashTagStruct) {
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(hashTagStruct, "hashTagStruct");
        sticker.M.LIZIZ.setContent(hashTagStruct);
        sticker.LJJJJJL().LJJIIJ();
        String hashtagName = hashTagStruct.getHashtagName();
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.j.getValue(this, l[3]);
        if (editStickerAdaptApi != null) {
            editStickerAdaptApi.onStickerEvent(sticker, "project", EditStickerAdaptApi.StickerEventType.TEXT_CHANGE);
        }
        View coreView = sticker.N.LJ.getCoreView();
        if ((coreView instanceof HashTagInteractStickerViewNew) && (hashTagInteractStickerViewNew = (HashTagInteractStickerViewNew) coreView) != null) {
            Intrinsics.checkNotNull(hashtagName);
            hashTagInteractStickerViewNew.Q1(hashtagName);
        }
        return sticker;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<BaseSticker> listLJJIIJZLJL = s0().LJJIIJZLJL(this.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof HashTagSticker) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C739010Ss4.LIZJ((HashTagSticker) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.h.getValue(this, l[2])));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC737840SqB
    public final HashTagSticker Q61(Context context, Boolean bool, HashtagStruct hashTagStruct, StickerMobParams stickerMobParams, Function1 config) {
        KeyEvent.Callback coreView;
        C739060Ss9 c739060Ss9;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hashTagStruct, "hashTagStruct");
        Intrinsics.checkNotNullParameter(config, "config");
        C739080SsB c739080SsBLIZ = C739010Ss4.LIZ(hashTagStruct, this.b.LIZLLL.invoke().intValue());
        C739080SsB c739080SsB = new C739080SsB((C733290Siq) config.invoke(C733290Siq.LIZ(c739080SsBLIZ.LIZ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), false, false, false, -16777217, 2046)), c739080SsBLIZ.LIZIZ);
        c739080SsB.LIZIZ.getContent().hashtagNewStyle = true;
        HashTagSticker hashTagSticker = new HashTagSticker(context, this.e, c739080SsB, (C739050Ss8) this.k.getValue(), LJJIIZI());
        hashTagSticker.i = stickerMobParams;
        C739070SsA c739070SsA = hashTagSticker.N;
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew = null;
        if (c739070SsA != null && (c739060Ss9 = c739070SsA.LJ) != null) {
            coreView = c739060Ss9.getCoreView();
        } else {
            coreView = null;
        }
        if (coreView instanceof HashTagInteractStickerViewNew) {
            hashTagInteractStickerViewNew = (HashTagInteractStickerViewNew) coreView;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && hashTagInteractStickerViewNew != null) {
            hashTagInteractStickerViewNew.setStickerAlpha(0.7f);
        }
        s0().LJIJ(hashTagSticker);
        hashTagSticker.g = s0().LJJIIZI();
        return hashTagSticker;
    }
}
