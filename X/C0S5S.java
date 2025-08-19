package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.core.image.ImageEditStickerScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelViewModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS2S0311000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5S, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S5S implements C0S5V {
    public static final C0S5S LIZ = new C0S5S();

    @Override // X.C0S5V
    public final void LIZIZ(AbstractC2274651Dts groupScene, final C0S5B c0s5b, final C0S5Q previewApi) {
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        final ImageEditStickerScene imageEditStickerScene = (ImageEditStickerScene) groupScene.findSceneByTag("ImageEditStickerScene");
        if (imageEditStickerScene != null && c0s5b != null) {
            c0s5b.fc();
            c0s5b.Nb(new InterfaceC1375510ln0() { // from class: X.0S63
                @Override // X.InterfaceC1375510ln0
                public final void LLZILL() {
                    imageEditStickerScene.LLZILL();
                }

                @Override // X.InterfaceC1375510ln0
                public final void a2() {
                    imageEditStickerScene.a2();
                }

                @Override // X.InterfaceC1375510ln0
                public final void b2(Effect effect, String str, StickerMobParams stickerMobParams) throws NumberFormatException {
                    Intrinsics.checkNotNullParameter(effect, "effect");
                    imageEditStickerScene.b2(effect, str, stickerMobParams);
                    if (C739500Ssr.LIZLLL(effect)) {
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        ConcurrentHashMap<String, Object> concurrentHashMapLIZ = C01ZR.LIZ(str);
                        if (concurrentHashMapLIZ != null) {
                            C0S5Q c0s5q = previewApi;
                            C0S5B c0s5b2 = c0s5b;
                            PreviewImageItemScene currentScene = c0s5q.getCurrentScene();
                            if (currentScene != null) {
                                String effectId = effect.getEffectId();
                                Object obj = concurrentHashMapLIZ.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                Object obj2 = concurrentHashMapLIZ.get("width");
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                int i = Integer.parseInt((String) obj2);
                                Object obj3 = concurrentHashMapLIZ.get("height");
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                currentScene.LLJJIJIL(effectId, (String) obj, i, Integer.parseInt((String) obj3), stickerMobParams);
                            }
                            if (c0s5b2 != null) {
                                c0s5b2.we(true);
                                c0s5b2.lH0();
                            }
                        }
                    } else {
                        PreviewImageItemScene currentScene2 = previewApi.getCurrentScene();
                        if (currentScene2 != null) {
                            currentScene2.LLJJJ(effect, str);
                        }
                    }
                    previewApi.be0();
                }

                @Override // X.InterfaceC1375510ln0
                public final void l2(Context context, CustomSticker customSticker, String str, StickerMobParams stickerMobParams) {
                    String id;
                    int width;
                    CustomStickerImageModel sticker;
                    PreviewImageItemScene currentScene = previewApi.getCurrentScene();
                    if (currentScene != null) {
                        String str2 = "";
                        if (customSticker == null || (id = customSticker.getId()) == null) {
                            id = "";
                        }
                        if (str != null) {
                            str2 = str;
                        }
                        int height = 0;
                        if (customSticker != null && (sticker = customSticker.getSticker()) != null) {
                            width = sticker.getWidth();
                        } else {
                            width = 0;
                            if (customSticker != null) {
                            }
                            currentScene.LLJJIJIL(id, str2, width, height, stickerMobParams);
                        }
                        CustomStickerImageModel sticker2 = customSticker.getSticker();
                        if (sticker2 != null) {
                            height = sticker2.getHeight();
                        }
                        currentScene.LLJJIJIL(id, str2, width, height, stickerMobParams);
                    }
                }
            });
        }
    }

    @Override // X.C0S5V
    public final void LIZ(AlsComponentBuilder builder, TestRootScene parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C1368860lcH.class.getName());
        sb.append(" api ");
        sb.append(EditStickerPanelViewModel.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, EditStickerPanelViewModel.class, C1368860lcH.class, new ALambdaS2S0311000_17(new C0GW1(), builder, parentScene, R.id.ojy, z, 1));
    }
}
