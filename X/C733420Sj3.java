package X;

import android.text.TextUtils;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733420Sj3 extends LogicComponent<InterfaceC735400SmF> implements InterfaceC735400SmF, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final String b;
    public final Lazy c;
    public final C680150QfK d;
    public final Lazy e;
    public final List<C733410Sj2> f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC732900SiD s0() {
        return (InterfaceC732900SiD) this.d.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C733420Sj3.class, "editor", "getEditor()Lcom/ss/android/ugc/aweme/sticker/delegate/IASVEEditorDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC735400SmF
    public final void Y41() {
        ((ArrayList) this.f).clear();
        List<C733410Sj2> list = this.f;
        List<BaseSticker> listLJLLI = ((InterfaceC732660Shp) this.c.getValue()).Xw0().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if ((obj instanceof C733480Sj9) || (obj instanceof TextStickerV2) || (obj instanceof C733600SjL)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((BaseSticker) it.next()).LLD());
        }
        ((ArrayList) list).addAll(arrayList2);
    }

    @Override // X.InterfaceC735400SmF
    public final void fY() {
        Object next;
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            C733410Sj2 c733410Sj2 = (C733410Sj2) it.next();
            Iterator<T> it2 = ((InterfaceC732660Shp) this.c.getValue()).Xw0().LJLLI().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((BaseSticker) next).k, c733410Sj2.a)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BaseSticker baseSticker = (BaseSticker) next;
            if (baseSticker != null) {
                if (baseSticker instanceof C733480Sj9) {
                    C733480Sj9 c733480Sj9 = (C733480Sj9) baseSticker;
                    s0().LJJIJIIJI(c733410Sj2.f, c733410Sj2.g, c733480Sj9.L.LIZIZ.getStickerUuid(), c733480Sj9.j);
                    c733480Sj9.LL(C733410Sj2.LIZ(c733410Sj2, c733410Sj2.e / c733480Sj9.LJJJJZI()));
                    c733480Sj9.LLF(1.0f);
                    c733480Sj9.h = false;
                    c733480Sj9.D = c733410Sj2.k;
                } else if (baseSticker instanceof TextStickerV2) {
                    TextStickerV2 textStickerV2 = (TextStickerV2) baseSticker;
                    textStickerV2.LL(C733410Sj2.LIZ(c733410Sj2, c733410Sj2.e));
                    textStickerV2.LLF(1.0f);
                    TextStickerModel textStickerModel = textStickerV2.R;
                    if (textStickerV2.h && textStickerModel.getHasReadTextAudio() && !TextUtils.isEmpty(textStickerModel.getAudioTrackFilePath())) {
                        InterfaceC732810Si4 interfaceC732810Si4LJIILL = s0().LJIILL();
                        String audioTrackFilePath = textStickerModel.getAudioTrackFilePath();
                        Intrinsics.checkNotNull(audioTrackFilePath);
                        String strLJIIIZ = interfaceC732810Si4LJIILL.LJIIIZ(audioTrackFilePath, textStickerModel.getAudioTrackDuration(), textStickerV2.V, -2L, C234200ob.LIZ * 1.0f, textStickerV2.j, textStickerModel.getTemplateOriginalSlotId());
                        if (strLJIIIZ != null) {
                            textStickerModel.setNleAudioTrackUuid(strLJIIIZ);
                        }
                    }
                    textStickerV2.h = false;
                    textStickerV2.D = c733410Sj2.k;
                } else if (baseSticker instanceof C733600SjL) {
                    C733600SjL c733600SjL = (C733600SjL) baseSticker;
                    s0().LJJIJIIJI(c733410Sj2.f, c733410Sj2.g, c733600SjL.L.LIZIZ.getUuid(), c733600SjL.j);
                    c733600SjL.LL(C733410Sj2.LIZ(c733410Sj2, c733410Sj2.e / c733600SjL.LJJJJZI()));
                    c733600SjL.LLF(1.0f);
                    C733430Sj4 c733430Sj4 = c733600SjL.S;
                    if (c733600SjL.h && c733430Sj4.getHasReadTextAudio() && !TextUtils.isEmpty(c733430Sj4.getAudioTrackFilePath())) {
                        InterfaceC732810Si4 interfaceC732810Si4LJIILL2 = s0().LJIILL();
                        String audioTrackFilePath2 = c733430Sj4.getAudioTrackFilePath();
                        Intrinsics.checkNotNull(audioTrackFilePath2);
                        String strLJIIIZ2 = interfaceC732810Si4LJIILL2.LJIIIZ(audioTrackFilePath2, c733430Sj4.getAudioTrackDuration(), c733600SjL.LJJJLZIJ(), -2L, C234200ob.LIZ * 1.0f, c733600SjL.j, c733430Sj4.getTemplateOriginalSlotId());
                        if (strLJIIIZ2 != null) {
                            c733430Sj4.setNleAudioTrackUuid(strLJIIIZ2);
                        }
                    }
                    c733600SjL.h = false;
                    c733600SjL.D = c733410Sj2.k;
                }
            }
        }
    }

    public C733420Sj3(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "DumpStickerDataComponent";
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC732900SiD.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC734300SkT.class);
        this.f = new ArrayList();
    }

    @Override // X.InterfaceC735400SmF
    public final void uP(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        s0().LJJIJIIJI(0L, s0().LJJLIIIJ(sticker.j), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
    }

    @Override // X.InterfaceC735400SmF
    public final void Xh1(C733480Sj9 sticker) {
        Object next;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Iterator it = ((ArrayList) this.f).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C733410Sj2) next).a, sticker.k)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (((C733410Sj2) next) != null) {
            s0().LJJIJIIJI(r2.f, r2.g, sticker.L.LIZIZ.getStickerUuid(), sticker.j);
        }
    }
}
