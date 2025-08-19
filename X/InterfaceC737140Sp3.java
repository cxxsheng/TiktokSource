package X;

import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Sp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC737140Sp3 {
    ADVEditorTextStickerAbilityApi getAdvEditorTextStickerAbilityApi();

    ADVEditorTextStickerEditorApi getAdvEditorTextStickerEditorApi();

    <T> T getApiInstance(Class<T> cls);

    InterfaceC718610S0q getCutoutTemplateResourceSlotApi();

    EditStickerGestureInterceptorApi getEditStickerGestureInterceptorApi();

    InterfaceC732660Shp getEditStickerServiceApi();

    InterfaceC739530Ssu getFlashMobCommonLogicApi();

    FlashMobDefaultRecListApi getFlashMobRecListDataApi();

    InterfaceC739320SsZ getFlashMobStickerApi();

    InterfaceC739180SsL getFlashMobStickerEditApi();

    InterfaceC726790SWc getGestureService();

    C0SZ4 getInfoStickerApi();

    InterfaceC732920SiF getInfoStickerEditApi();

    InterfaceC722080SDz getInteractCompileApi();

    C0SH6 getLyricStickerApi();

    C0RMJ getMusicStickerApi();

    InterfaceC731370Sfk getPixelTemplateResourceSlotApi();

    InterfaceC718580S0n getPixelTemplateResourceSlotRestoreApi();

    InterfaceC737800Sq7 getPoiStickerEditApi();

    InterfaceC737250SpE getReadTextEffectApi();

    InterfaceC731620Sg9 getStickerRestoreApi();

    InterfaceC738620SrR getTagStickerApi();

    InterfaceC734140SkD getTextStickerApi();

    InterfaceC727360SYh getTextStickerEditApi();

    <T extends InterfaceC383470Ety> Object waitWhenReady(Class<T> cls, Continuation<? super T> continuation);

    <T extends InterfaceC383470Ety> void waitWhenReady(Class<T> cls, Function1<? super T, Unit> function1);
}
