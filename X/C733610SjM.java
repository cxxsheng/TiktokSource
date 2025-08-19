package X;

import android.content.Context;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.sticker.text2.helper.TextTemplateStickerCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0SjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733610SjM extends C733600SjL {
    public static final /* synthetic */ int u1 = 0;
    public final int P0;
    public final List<C732290ShE> V0;
    public String b1;
    public final boolean g1;
    public final int p1;

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLI(int i) {
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIILZ(int i) {
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJIIZILJ() {
        return this.p1;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIJJ() {
        return this.g1;
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.P0;
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        super.LJLJJLL();
        return true;
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJIIZI() {
        Object next;
        TextTemplateStickerModel textTemplateStickerModel;
        Iterator<T> it = this.V0.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int endTime = ((C732290ShE) next).LIZIZ.getEndTime();
                do {
                    Object next2 = it.next();
                    int endTime2 = ((C732290ShE) next2).LIZIZ.getEndTime();
                    if (endTime < endTime2) {
                        next = next2;
                        endTime = endTime2;
                    }
                } while (it.hasNext());
            }
        }
        C732290ShE c732290ShE = (C732290ShE) next;
        if (c732290ShE != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            return textTemplateStickerModel.getEndTime();
        }
        return super.LJJIIZI();
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJLZIJ() {
        Object next;
        TextTemplateStickerModel textTemplateStickerModel;
        Iterator<T> it = this.V0.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int startTime = ((C732290ShE) next).LIZIZ.getStartTime();
                do {
                    Object next2 = it.next();
                    int startTime2 = ((C732290ShE) next2).LIZIZ.getStartTime();
                    if (startTime > startTime2) {
                        next = next2;
                        startTime = startTime2;
                    }
                } while (it.hasNext());
            }
        }
        C732290ShE c732290ShE = (C732290ShE) next;
        if (c732290ShE != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            return textTemplateStickerModel.getStartTime();
        }
        return this.f2234Y;
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLZ() {
        if (this.M == null) {
            return;
        }
        for (C732290ShE c732290ShE : this.V0) {
            if (c732290ShE.LIZIZ.getRestoreFromPublishPreview() || c732290ShE.LIZIZ.getRestoreFromDraft()) {
                return;
            } else {
                this.M.LJIIIIZZ().invoke(Integer.valueOf(c732290ShE.LIZIZ.getIndex()), c732290ShE.LIZIZ, Integer.valueOf(LJJJJZ()), this.j);
            }
        }
    }

    @Override // X.C733600SjL, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final RectF LJJJJ() {
        Object next;
        TextTemplateParam textTemplateParamLIZIZ;
        String str;
        float fLJIILJJIL;
        float fLJIIL;
        float f;
        boolean z;
        InterfaceC733660SjR interfaceC733660SjR = this.M;
        if (interfaceC733660SjR == null) {
            return super.LJJJJ();
        }
        if (this.g == null) {
            return super.LJJJJ();
        }
        int iLJ = interfaceC733660SjR.LJ();
        Iterator<T> it = this.V0.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C732290ShE c732290ShE = (C732290ShE) next;
                if (c732290ShE.LIZIZ.getStartTime() <= iLJ && c732290ShE.LIZIZ.getEndTime() >= iLJ) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C732290ShE c732290ShE2 = (C732290ShE) next;
        if (c732290ShE2 != null) {
            TextTemplateStickerModel textTemplateStickerModel = c732290ShE2.LIZIZ;
            if (textTemplateStickerModel.isUseNewTextTemplate()) {
                Map<String, String> mapLIZLLL = this.M.LIZLLL(textTemplateStickerModel.getUuid(), this.j);
                if (mapLIZLLL != null && (str = mapLIZLLL.get("rootWidget")) != null) {
                    try {
                        JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
                        if (jsonObject != null) {
                            JsonArray asJsonArray = jsonObject.getAsJsonArray("bounding_box");
                            float fFloatValue = 0.5f;
                            if (asJsonArray != null) {
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                                Iterator<JsonElement> it2 = asJsonArray.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(Float.valueOf(it2.next().getAsFloat()));
                                }
                                C734710Sl8 c734710Sl8 = this.g;
                                if (c734710Sl8 != null) {
                                    fLJIILJJIL = c734710Sl8.LJIILJJIL(((Number) arrayList.get(2)).floatValue() - ((Number) arrayList.get(0)).floatValue());
                                } else {
                                    fLJIILJJIL = 0.5f;
                                }
                                C734710Sl8 c734710Sl82 = this.g;
                                if (c734710Sl82 != null) {
                                    fLJIIL = c734710Sl82.LJIIL(((Number) arrayList.get(3)).floatValue() - ((Number) arrayList.get(1)).floatValue());
                                } else {
                                    fLJIIL = 0.5f;
                                }
                            } else {
                                fLJIILJJIL = 0.5f;
                                fLJIIL = 0.5f;
                            }
                            JsonArray asJsonArray2 = jsonObject.getAsJsonArray("position");
                            if (asJsonArray2 != null) {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                                Iterator<JsonElement> it3 = asJsonArray2.iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(Float.valueOf(it3.next().getAsFloat()));
                                }
                                float f2 = 1;
                                fFloatValue = (((Number) arrayList2.get(0)).floatValue() + f2) / 2.0f;
                                f = ((-((Number) arrayList2.get(1)).floatValue()) + f2) / 2.0f;
                            } else {
                                f = 0.5f;
                            }
                            float f3 = fLJIILJJIL / 2.0f;
                            float f4 = fLJIIL / 2.0f;
                            return new RectF(fFloatValue - f3, f - f4, fFloatValue + f3, f + f4);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.tem.TextTemplateStickerGroup", "getNormalizedRectF", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } else {
                String strLIZJ = this.M.LIZJ(textTemplateStickerModel.getUuid());
                if (strLIZJ != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLIZJ)) != null) {
                    float f5 = 1;
                    return new RectF((textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue() + f5) / 2.0f, ((-textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue()) + f5) / 2.0f, (textTemplateParamLIZIZ.getBoundingBox().get(2).floatValue() + f5) / 2.0f, ((-textTemplateParamLIZIZ.getBoundingBox().get(1).floatValue()) + f5) / 2.0f);
                }
            }
        }
        return super.LJJJJ();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJI(int i) {
        for (C732290ShE c732290ShE : this.V0) {
            if (c732290ShE.LIZIZ.getStartTime() <= i && c732290ShE.LIZIZ.getEndTime() >= i) {
                return false;
            }
        }
        return true;
    }

    public final C732290ShE LLILIL(int i) {
        Object next;
        Iterator<T> it = this.V0.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C732290ShE c732290ShE = (C732290ShE) next;
                if (c732290ShE.LIZIZ.getStartTime() <= i && i <= c732290ShE.LIZIZ.getEndTime()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C732290ShE) next;
    }

    public final C732290ShE LLILL(String stickerUuid) {
        Object next;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        Iterator<T> it = this.V0.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C732290ShE) next).LIZIZ.getUuid(), stickerUuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C732290ShE) next;
    }

    public final void LLILLIZIL(TextTemplateStickerModel model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.F = true;
        this.L0.LJJIII().LJIJJLI(model, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C733610SjM(Context context, int i, List models, InterfaceC733660SjR editor, TextTemplateStickerCallback textTemplateStickerCallback, C734710Sl8 coordinateTransformer) {
        super(context, i, (C732290ShE) models.get(0), editor, textTemplateStickerCallback, coordinateTransformer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.P0 = i;
        this.V0 = models;
        this.g1 = true;
        this.p1 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
