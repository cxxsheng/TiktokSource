package X;

import android.content.res.Resources;
import android.widget.ImageView;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742580Sxp extends LogicComponent<InterfaceC742370SxU> implements InterfaceC742370SxU, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public ReadTextEffectScene d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final C742580Sxp i;
    public final String j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC742370SxU
    public final boolean aa() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC742370SxU
    public final void Mf() throws Resources.NotFoundException {
        List<Scene> sceneList = this.b.getSceneList();
        if (sceneList != null) {
            for (Scene scene : sceneList) {
                if (scene instanceof ReadTextEffectScene) {
                    final ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) scene;
                    this.d = readTextEffectScene;
                    readTextEffectScene.i = "flash_mob_mode";
                    readTextEffectScene.p1 = new InterfaceC2308161FGh() { // from class: X.0Sxo
                        @Override // X.InterfaceC2308161FGh
                        public final void O7() {
                            ((IEditPageEventsDelegate) this.LIZ.g.getValue()).LJIIJJI().tc(true, false, true);
                            C1G59.LIZJ(C1776250wDM.LIZIZ, "[ReadText] FlashMobReadComponent.kt: showFlashMobEditLayout");
                        }

                        @Override // X.InterfaceC2308161FGh
                        public final void P7() {
                            BaseSticker baseSticker;
                            Object obj = readTextEffectScene.k;
                            if ((obj instanceof BaseSticker) && (baseSticker = (BaseSticker) obj) != null) {
                                String str = baseSticker.j;
                                if (str == null) {
                                    str = "";
                                }
                                EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.LIZ.h.getValue();
                                if (editStickerAdaptApi != null) {
                                    editStickerAdaptApi.onStickerEvent(baseSticker, str, EditStickerAdaptApi.StickerEventType.READ_TEXT);
                                }
                            }
                        }

                        @Override // X.InterfaceC2308161FGh
                        public final void N7(boolean z) {
                            InterfaceC739180SsL interfaceC739180SsL = (InterfaceC739180SsL) this.LIZ.f.getValue();
                            if (interfaceC739180SsL != null) {
                                interfaceC739180SsL.N7(z);
                            }
                            C1G59.LIZJ(C1776250wDM.LIZIZ, "[ReadText] FlashMobReadComponent.kt: updateReadTextIcon");
                        }
                    };
                    return;
                }
            }
        }
        final ReadTextEffectScene readTextEffectScene2 = new ReadTextEffectScene((IEditPageEventsDelegate) this.g.getValue(), (EditStickerAdaptApi) this.h.getValue(), null, ((IEditPageEventsDelegate) this.g.getValue()).LJI());
        this.b.add(this.c, readTextEffectScene2, "ReadTextEffectScene");
        readTextEffectScene2.i = "flash_mob_mode";
        readTextEffectScene2.p1 = new InterfaceC2308161FGh() { // from class: X.0Sxo
            @Override // X.InterfaceC2308161FGh
            public final void O7() {
                ((IEditPageEventsDelegate) this.LIZ.g.getValue()).LJIIJJI().tc(true, false, true);
                C1G59.LIZJ(C1776250wDM.LIZIZ, "[ReadText] FlashMobReadComponent.kt: showFlashMobEditLayout");
            }

            @Override // X.InterfaceC2308161FGh
            public final void P7() {
                BaseSticker baseSticker;
                Object obj = readTextEffectScene2.k;
                if ((obj instanceof BaseSticker) && (baseSticker = (BaseSticker) obj) != null) {
                    String str = baseSticker.j;
                    if (str == null) {
                        str = "";
                    }
                    EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.LIZ.h.getValue();
                    if (editStickerAdaptApi != null) {
                        editStickerAdaptApi.onStickerEvent(baseSticker, str, EditStickerAdaptApi.StickerEventType.READ_TEXT);
                    }
                }
            }

            @Override // X.InterfaceC2308161FGh
            public final void N7(boolean z) {
                InterfaceC739180SsL interfaceC739180SsL = (InterfaceC739180SsL) this.LIZ.f.getValue();
                if (interfaceC739180SsL != null) {
                    interfaceC739180SsL.N7(z);
                }
                C1G59.LIZJ(C1776250wDM.LIZIZ, "[ReadText] FlashMobReadComponent.kt: updateReadTextIcon");
            }
        };
        this.d = readTextEffectScene2;
    }

    @Override // X.InterfaceC742370SxU
    public final void u8(ImageView imageView) {
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null && imageView != null) {
            readTextEffectScene.H1 = imageView;
        }
    }

    @Override // X.InterfaceC742370SxU
    public final void xL0(InterfaceC734580Skv interfaceC734580Skv) throws Resources.NotFoundException {
        if (this.d == null) {
            Mf();
        }
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null && interfaceC734580Skv != null && ((C738780Srh) interfaceC734580Skv).a.getHasReadTextAudio()) {
            readTextEffectScene.S = ReadTextEffectScene.LLLFF(readTextEffectScene, false, 3);
            readTextEffectScene.LLLLZI(interfaceC734580Skv);
            readTextEffectScene.LLJJIJIIJIL(interfaceC734580Skv, false, true, null);
        }
    }

    @Override // X.InterfaceC742370SxU
    public final void Rf(boolean z, InterfaceC734580Skv sticker, String text) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(text, "text");
        ReadTextEffectScene readTextEffectScene = this.d;
        if (readTextEffectScene != null) {
            readTextEffectScene.Rf(true, sticker, text);
        }
    }

    public C742580Sxp(int i, ObjectContainer diContainer, AbstractC2274651Dts pScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pScene, "pScene");
        this.a = diContainer;
        this.b = pScene;
        this.c = i;
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC742370SxU.class);
        this.f = GamoraAlsExtKt.LIZIZ(this, InterfaceC739180SsL.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1190));
        this.h = GamoraAlsExtKt.LIZIZ(this, EditStickerAdaptApi.class);
        this.i = this;
        this.j = "FlashMobReadComponent";
    }
}
