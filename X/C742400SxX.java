package X;

import android.app.Application;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742400SxX implements InterfaceC2325308x6 {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ FlashMobStickerEditScene LIZIZ;

    @Override // X.InterfaceC2325308x6
    public final void LIZ(Throwable e) {
        HashMap<String, String> params;
        Intrinsics.checkNotNullParameter(e, "e");
        FlashMobStickerEditScene flashMobStickerEditScene = this.LIZIZ;
        flashMobStickerEditScene.v = 0;
        InteractStickerStruct flashMobStruct = flashMobStickerEditScene.LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
            params.put("flash_report_delay", String.valueOf(this.LIZIZ.v));
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobStickerEditScene.kt: gatherSameTitle请求失败: ");
        sb.append(e.getMessage());
        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2325308x6
    public final void LIZIZ(InteractStickerStruct interactStickerStruct) {
        long j;
        HashMap<String, String> params;
        C739400Ssh c739400Ssh;
        C739360Ssd c739360Ssd;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        String string;
        FlashMobStickerModel flashMobStickerModel;
        FlashMobInfoStruct bizModel;
        FlashMobStickerModel flashMobStickerModel2;
        String str;
        View coreView = null;
        if (interactStickerStruct != null) {
            FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct3 != null) {
                str = flashMobInfoStruct3.text;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, this.LIZ)) {
                return;
            }
        }
        C739020Ss5 value = this.LIZIZ.LLLIILIL().a.getValue();
        if (interactStickerStruct == null) {
            if (value != null && (flashMobStickerModel2 = value.M) != null) {
                flashMobStickerModel2.setBizModel(new FlashMobInfoStruct());
            }
            this.LIZIZ.LLJLLL().LJZ().LJI(null);
            if (value != null && (flashMobStickerModel = value.M) != null && (bizModel = flashMobStickerModel.getBizModel()) != null) {
                bizModel.isJoinMode = false;
            }
            Editable text = this.LIZIZ.LLLIIL().getTitleEt().getText();
            if (text != null && (string = text.toString()) != null) {
                this.LIZIZ.LLLLIILLL(string, null);
            }
            InteractStickerStruct interactStickerStructLJ = this.LIZIZ.LLJLLL().LJZ().LJ();
            if (interactStickerStructLJ != null && (flashMobInfoStruct2 = interactStickerStructLJ.flashMobInfo) != null) {
                flashMobInfoStruct2.isJoinMode = false;
            }
            this.LIZIZ.getClass();
            C742490Sxg.LIZ(this.LIZIZ.LLJLLL(), this.LIZIZ.LLLII(null), this.LIZIZ.LLLFF(), false);
        } else {
            FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct4 != null) {
                FlashMobStickerEditScene flashMobStickerEditScene = this.LIZIZ;
                flashMobStickerEditScene.LLL().VS0(interactStickerStruct);
                TextUtils.equals(flashMobInfoStruct4.text, flashMobStickerEditScene.LLLIIL().getTitleEt().getText());
                C742490Sxg.LIZ(flashMobStickerEditScene.LLJLLL(), flashMobStickerEditScene.LLLII(null), flashMobStickerEditScene.LLLFF(), true);
            }
        }
        FlashMobStickerEditScene flashMobStickerEditScene2 = this.LIZIZ;
        InteractStickerStruct interactStickerStructLJ2 = flashMobStickerEditScene2.LLJLLL().LJZ().LJ();
        if (interactStickerStructLJ2 != null && (flashMobInfoStruct = interactStickerStructLJ2.flashMobInfo) != null) {
            j = flashMobInfoStruct.count;
        } else {
            j = 0;
        }
        FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        String strGenerateTipsSafely = flashMobUtils.generateTipsSafely(applicationLIZIZ, j);
        C739020Ss5 value2 = this.LIZIZ.LLLIILIL().a.getValue();
        if (value2 != null && (c739400Ssh = value2.N) != null && (c739360Ssd = c739400Ssh.LJ) != null) {
            coreView = c739360Ssd.getCoreView();
        }
        flashMobStickerEditScene2.LLLL(coreView, strGenerateTipsSafely);
        FlashMobStickerEditScene flashMobStickerEditScene3 = this.LIZIZ;
        flashMobStickerEditScene3.v = 0;
        InteractStickerStruct flashMobStruct = flashMobStickerEditScene3.LLJLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
            params.put("flash_report_delay", String.valueOf(this.LIZIZ.v));
        }
    }

    public C742400SxX(FlashMobStickerEditScene flashMobStickerEditScene, String str) {
        this.LIZ = str;
        this.LIZIZ = flashMobStickerEditScene;
    }
}
