package X;

import android.content.Context;
import android.graphics.Point;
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
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.sticker.text2.helper.TextTemplateStickerCallback;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.gesture.StickerGestureHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0SjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C733600SjL extends BaseSticker implements InterfaceC738050SqW {
    public int H0;
    public final int K;
    public final C732290ShE L;
    public final TextTemplateStickerRenderV2 L0;
    public final InterfaceC733660SjR M;
    public final InterfaceC733730SjY<C733600SjL> N;

    /* renamed from: O, reason: collision with root package name */
    public final C734710Sl8 f2232O;
    public final boolean P;
    public int Q;
    public final Lazy R;
    public final C733430Sj4 S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final int W;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f2233X;

    /* renamed from: Y, reason: collision with root package name */
    public int f2234Y;
    public int Z;

    @Override // X.InterfaceC738050SqW
    public final void LIZIZ() {
        this.G = false;
    }

    @Override // X.InterfaceC738050SqW
    public final void LJFF() {
        this.G = true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIJJLI() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJZZI() {
    }

    public final void LLIIZ() {
        this.U = false;
    }

    @Override // X.InterfaceC734580Skv
    public final C1FGX LIZJ() {
        return this.S;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public int LJIIZILJ() {
        return this.W;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIIZ() {
        return this.f2233X;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJIIJIL() {
        return this.T;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJJL() {
        return this.P;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public int LJJJLZIJ() {
        return this.f2234Y;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public int LJJLI() {
        return this.K;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLIIIIJ() {
        return this.H0;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLIIIJ() {
        return this.Z;
    }

    public final C732290ShE LLIIL() {
        return this.L;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final float LJJJJLL() {
        return -LJJJJLI();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public int LJJIIZI() {
        return this.L.LIZIZ.getEndTime();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final StickerGestureHelper LJJIJIL() {
        return (StickerGestureHelper) this.R.getValue();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLILLLLZI() {
        return this.L.LIZIZ.isDynamicSticker();
    }

    public final void LLILII() {
        this.F = true;
        this.L0.LJJIII().LJIJJ();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJLJLI() {
        this.L0.hideBubble();
        if (!this.a.LJJIJLIJ) {
            LJLIIL();
        }
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJJ(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLIIL() {
        if (this.a.LJJIJLIJ && this.G) {
            return;
        }
        this.L0.LJJIII().LJIILJJIL();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public boolean LJLJJLL() {
        if (LLIILII(null, true, !this.a.LJJIJLIJ)) {
            return true;
        }
        super.LJLJJLL();
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public void LJLZ() {
        if (this.M == null) {
            return;
        }
        if (this.L.LIZIZ.getInPixelTemplate() && this.V) {
            this.V = false;
        } else {
            if (this.L.LIZIZ.getRestoreFromPublishPreview() || this.L.LIZIZ.getRestoreFromDraft()) {
                return;
            }
            this.M.LJIIIIZZ().invoke(Integer.valueOf(this.L.LIZIZ.getIndex()), this.L.LIZIZ, Integer.valueOf(LJJJJZ()), this.j);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public RectF LJJJJ() {
        TextTemplateParam textTemplateParamLIZIZ;
        String str;
        float fLJIILJJIL;
        float fLJIIL;
        float f;
        if (this.M == null) {
            return super.LJJJJ();
        }
        TextTemplateStickerModel textTemplateStickerModel = this.L.LIZIZ;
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
                            Iterator<JsonElement> it = asJsonArray.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Float.valueOf(it.next().getAsFloat()));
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
                            Iterator<JsonElement> it2 = asJsonArray2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(Float.valueOf(it2.next().getAsFloat()));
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.tem.v2.TextTemplateStickerV2", "getNormalizedRectF", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else {
            String strLIZJ = this.M.LIZJ(textTemplateStickerModel.getUuid());
            if (strLIZJ != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLIZJ)) != null) {
                float f5 = 1;
                return new RectF((textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue() + f5) / 2.0f, ((-textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue()) + f5) / 2.0f, (textTemplateParamLIZIZ.getBoundingBox().get(2).floatValue() + f5) / 2.0f, ((-textTemplateParamLIZIZ.getBoundingBox().get(1).floatValue()) + f5) / 2.0f);
            }
        }
        return super.LJJJJ();
    }

    public final void LLIL(int i) {
        this.Q = i;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIILIIL(bubbleItem, this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public void LLI(int i) {
        this.C = i;
        this.L.LIZIZ.setEndTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public void LLIIIILZ(int i) {
        this.f2234Y = i;
        this.L.LIZIZ.setStartTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIJ(int i) {
        this.H0 = i;
        this.L.LIZIZ.setUiEndTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIL(int i) {
        this.Z = i;
        this.L.LIZIZ.setUiStartTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJLLLLLLLZ(BoundingBoxScene boundingBoxScene) {
        this.U = true;
        this.L0.hideBubble();
        LJLIIL();
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIIIZZ(this, boundingBoxScene);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIJI(boolean z) {
        if (C0S4R.LIZ()) {
            return;
        }
        this.L0.LJJIII().LJIJ(z, this.G);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIJ(BoundingBoxScene boundingBoxScene) {
        C733290Siq c733290Siq = this.a;
        if (!c733290Siq.LJIJJLI) {
            return;
        }
        this.F = true;
        this.U = true;
        if (c733290Siq.LJJIJIL) {
            this.L0.hideBubble();
            if (!this.a.LJJIJLIJ) {
                LJLIIL();
            }
        }
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJ(this, boundingBoxScene);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJL(RectF rectF) {
        if ((C0S4R.LIZ() && C208500kS.LIZ()) || LLIILII(rectF, true, false)) {
            return true;
        }
        LLFF(true);
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        if (C0S4R.LIZ() && C208500kS.LIZ()) {
            InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJ(this, boundingBoxScene);
                return;
            }
            return;
        }
        if (LLIILII(null, false, true)) {
            return;
        }
        super.LJLJLJ(boundingBoxScene);
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY2 = this.N;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLLL(RectF rectF) {
        if (C0S4R.LIZ() && C208500kS.LIZ()) {
            InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJ(this, null);
                return;
            }
            return;
        }
        if (LLIILII(rectF, false, true)) {
            return;
        }
        super.LJLJLLL(rectF);
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY2 = this.N;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJII(float f, float f2) {
        if (this.L0.LJIIIIZZ() && this.L0.LJJIII().LJIIJJI(f, f2) >= 0) {
            return true;
        }
        return super.LJII(f, f2);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIIIZZ(float f, float f2) {
        if (this.L0.LJIIIIZZ() && this.L0.LJIIJJI(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIIZ(float f, float f2) {
        if (this.L0.LJIIIIZZ() && this.L0.LJIIL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIJJI(float f, float f2) {
        if (this.L0.LJIIIIZZ() && this.L0.LJIILIIL(f, f2) && this.a.LJIJJLI) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIILL(float f, float f2) {
        if (this.L0.LJIIIIZZ() && this.L0.LJIILL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLL(float f, float f2) {
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2 = this.L0;
        if (!textTemplateStickerRenderV2.LIZJ.v) {
            textTemplateStickerRenderV2.LJI(false);
        }
        super.LJLL(f, f2);
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJL(BoundingBoxAction action, BoundingBoxScene boundingBoxScene) {
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY;
        Intrinsics.checkNotNullParameter(action, "action");
        int i = C733220Sij.LIZ[action.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && (interfaceC733730SjY = this.N) != null) {
                        interfaceC733730SjY.LJIJJ(this);
                        return;
                    }
                    return;
                }
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY2 = this.N;
                if (interfaceC733730SjY2 == null) {
                    return;
                }
                interfaceC733730SjY2.LJIILLIIL(this);
                return;
            }
            LJJLIIJ(boundingBoxScene);
            return;
        }
        LJJLIIIJLLLLLLLZ(boundingBoxScene);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJZI(float f, float f2) {
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2 = this.L0;
        if (textTemplateStickerRenderV2.LIZIZ != null) {
            ((Point) textTemplateStickerRenderV2.LJJII().LJIIJ.getValue()).set(((int) f) - C736350Snm.LJIIIZ(C736350Snm.LIZ), (int) f2);
            textTemplateStickerRenderV2.LIZIZ.LJIIJJI().invoke(Integer.valueOf(textTemplateStickerRenderV2.LIZ.LIZIZ.getIndex()), textTemplateStickerRenderV2.LIZ.LIZIZ, Boolean.TRUE, textTemplateStickerRenderV2.LIZJ.j, Boolean.valueOf(!r1.LIZ.LJJIJLIJ));
        }
        super.LJZI(f, f2);
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIJ(this);
        }
    }

    public final boolean LLIILII(RectF rectF, boolean z, boolean z2) {
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY;
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY2;
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY3;
        if (this.U) {
            this.U = false;
            if (z && (interfaceC733730SjY3 = this.N) != null) {
                interfaceC733730SjY3.LJIJI(this, true);
            }
            return true;
        }
        if (this.G) {
            if (z && (interfaceC733730SjY2 = this.N) != null) {
                interfaceC733730SjY2.LJIJI(this, false);
            }
            return true;
        }
        C733290Siq c733290Siq = this.a;
        if (!c733290Siq.LJJIJLIJ && !c733290Siq.LJJII) {
            return false;
        }
        if (C0S4R.LIZ()) {
            LLFF(true);
            InterfaceC733730SjY<C733600SjL> interfaceC733730SjY4 = this.N;
            if (interfaceC733730SjY4 != null) {
                interfaceC733730SjY4.LJIJI(this, false);
            }
        } else {
            if (this.L0.LJIIIIZZ() && this.a.LJIJJLI) {
                LJJLIIJ(null);
                return true;
            }
            LLFF(true);
            if (!this.a.LJJIJLIJ) {
                if (z2) {
                    this.L0.LIZJ(rectF);
                }
            } else {
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY5 = this.N;
                if (interfaceC733730SjY5 != null) {
                    interfaceC733730SjY5.LJIILL(this);
                }
            }
            LLIIJI(false);
            if (z && (interfaceC733730SjY = this.N) != null) {
                interfaceC733730SjY.LJIJI(this, false);
                return true;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJLJ(float f, float f2, float f3, float f4, InterfaceC734430Skg manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (this.L0.LJIIIIZZ() && this.L0.LJJIII().LJIIJJI(f, f2) >= 0) {
            return true;
        }
        return super.LJJLJ(f, f2, f3, f4, manager);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C733600SjL(Context context, int i, C732290ShE model, InterfaceC733660SjR interfaceC733660SjR, TextTemplateStickerCallback textTemplateStickerCallback, C734710Sl8 _coordinateTransformer) {
        int i2;
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(_coordinateTransformer, "_coordinateTransformer");
        this.K = i;
        this.L = model;
        this.M = interfaceC733660SjR;
        this.N = textTemplateStickerCallback;
        this.f2232O = _coordinateTransformer;
        this.P = true;
        if (!model.LIZIZ.getInPixelTemplate() && !model.LIZIZ.isFromTextPanel()) {
            i2 = C733620SjN.LIZ;
        } else {
            i2 = model.LIZ.LJIIZILJ;
        }
        this.Q = i2;
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 78));
        TextTemplateStickerModel textTemplateStickerModel = model.LIZIZ;
        Intrinsics.checkNotNullParameter(textTemplateStickerModel, "<this>");
        this.S = new C733430Sj4(textTemplateStickerModel);
        this.T = model.LIZIZ.getInPixelTemplate();
        this.V = true;
        this.W = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f2233X = true;
        this.g = _coordinateTransformer;
        C733290Siq c733290Siq = this.a;
        this.f2234Y = c733290Siq.LJIILIIL;
        this.Z = c733290Siq.LJIILL;
        this.H0 = c733290Siq.LJIILLIIL;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2 = new TextTemplateStickerRenderV2(context, model, interfaceC733660SjR, this);
        this.L0 = textTemplateStickerRenderV2;
        textTemplateStickerRenderV2.LJIIIIZZ = new InterfaceC733730SjY<C733600SjL>() { // from class: X.0SjZ
            @Override // X.InterfaceC733730SjY
            public final boolean LIZ(int i3) {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean L9() {
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.a.N;
                if (interfaceC733730SjY == null || !interfaceC733730SjY.L9()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZIZ() {
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.a.N;
                if (interfaceC733730SjY == null || !interfaceC733730SjY.LIZIZ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LIZLLL(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIZ(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C733600SjL c733600SjL) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(C733600SjL c733600SjL) {
                C733600SjL c733600SjL2 = this.a;
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = c733600SjL2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILL(c733600SjL2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(C733600SjL c733600SjL) {
                C733600SjL c733600SjL2 = this.a;
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = c733600SjL2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIJ(c733600SjL2);
                }
            }

            @Override // X.InterfaceC733730SjY
            /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
            public final void LJIILJJIL(C733600SjL c733600SjL) {
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.a.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILJJIL(c733600SjL);
                }
            }

            @Override // X.InterfaceC733730SjY
            /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
            public final void LJFF(C733600SjL c733600SjL) {
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.a.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJFF(c733600SjL);
                }
            }

            public final void LJIL(BubbleItemType itemType) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C733600SjL c733600SjL = this.a;
                c733600SjL.F = true;
                c733600SjL.L0.hideBubble();
                C733600SjL c733600SjL2 = this.a;
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = c733600SjL2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILIIL(itemType, c733600SjL2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILIIL(BubbleItemType bubbleItemType, C733600SjL c733600SjL) {
                LJIL(bubbleItemType);
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C733600SjL c733600SjL, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C733600SjL c733600SjL, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C733600SjL c733600SjL, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIL(C733600SjL c733600SjL, Float f) {
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.a.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIL(c733600SjL, f);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C733600SjL c733600SjL) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C733600SjL c733600SjL2 = this.a;
                InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = c733600SjL2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIZILJ(itemType, c733600SjL2);
                }
            }
        };
    }
}
