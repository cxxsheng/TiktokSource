package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniVESticker;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718720S1b extends LogicComponent<InterfaceC732920SiF> implements InterfaceC680210QfQ, InterfaceC732920SiF, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final String b;

    @Override // X.InterfaceC732920SiF
    public final void Ai(int i, int i2, String stickerId, String str) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
    }

    @Override // X.InterfaceC732920SiF
    public final void Cz(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 D30(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void Ee(StickerItemModel model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC732920SiF
    public final void Fh0(InfiniVESticker sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final void Fj1() {
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 Fp(C0S1A lyricInfo, StickerMobParams stickerMobParams, String str) {
        Intrinsics.checkNotNullParameter(lyricInfo, "lyricInfo");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 GT(Context context, String stickerId, String path, int i, int i2, StickerMobParams stickerMobParams, String curPackUuid, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void HI(String str, float f) {
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 HZ0(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid, C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void Ht0(StickerItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC732920SiF
    public final void Je1(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final void Jy0(C733480Sj9 sticker, int i) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC732920SiF
    public final void Kd0(C733480Sj9 sticker, float f, float f2, String str) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC732920SiF
    public final boolean Ko(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return false;
    }

    @Override // X.InterfaceC732920SiF
    public final void Qg0(String str, C0S4N c0s4n) {
    }

    @Override // X.InterfaceC732920SiF
    public final StickerItemModel RV0(String str, UtteranceWithWords word, float f, float f2, C0S4N style) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(style, "style");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void SQ(C733480Sj9 sticker, boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC732920SiF
    public final void Sd0(StickerItemModel sticker, String str) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC732920SiF
    public final void TK(int i, int i2, String str, String uuid, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732920SiF
    public final void TZ0(C733480Sj9 infoSticker, int i, int i2) {
        Intrinsics.checkNotNullParameter(infoSticker, "infoSticker");
    }

    @Override // X.InterfaceC732920SiF
    public final void U01(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final void Vc0(boolean z, String str, float f, float f2) {
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 W00(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void X5(StickerItemModel sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final void Yo0(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 aD0(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid, C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void b80(String str, float f) {
    }

    @Override // X.InterfaceC732920SiF
    public final void bl() {
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 eX(Context context, String stickerId, String path, int i, int i2, StickerMobParams stickerMobParams, String curPackUuid, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 iu0(Context context, String stickerId, String path, int i, int i2, StickerMobParams stickerMobParams, String curPackUuid, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void iw(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
    }

    @Override // X.InterfaceC732920SiF
    public final boolean kQ(C733480Sj9 sticker, int i) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return false;
    }

    @Override // X.InterfaceC732920SiF
    public final void kW(String stickerId, String str) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
    }

    @Override // X.InterfaceC732920SiF
    public final void kf(int i, String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final void oW0(StickerItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 pG0(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 po(Effect effect, String str, FragmentActivity context, StickerMobParams stickerMobParams, String curPackUuid) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void rH(String str) {
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 wG0(C733480Sj9 infoSticker) {
        Intrinsics.checkNotNullParameter(infoSticker, "infoSticker");
        return null;
    }

    @Override // X.InterfaceC732920SiF
    public final void yp(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732920SiF
    public final C733480Sj9 ze0(Context context, C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return null;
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

    public C718720S1b(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "DefaultInfoStickerEditComponent";
    }

    @Override // X.InterfaceC732920SiF
    public final float[] jK0(C733480Sj9 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
    }

    @Override // X.InterfaceC732920SiF
    public final List Jt(float f, String str, List utterance) {
        Intrinsics.checkNotNullParameter(utterance, "utterance");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
