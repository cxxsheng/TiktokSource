package X;

import android.content.Context;
import android.graphics.RectF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.StickerCheckExpand;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.vesdk.VESize;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFU extends LogicComponent<C0S7L> implements C0S7L, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Context b;
    public final C0SFU c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C0SFU(FragmentActivity context, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = diContainer;
        this.b = context;
        this.c = this;
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC730710Seg.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1165));
        this.g = GamoraAlsExtKt.LIZIZ(this, InterfaceC717540RyX.class);
    }

    @Override // X.C0S7L
    public final boolean Fj0(boolean z, C0SFV sizeProvider) {
        boolean zS0;
        Intrinsics.checkNotNullParameter(sizeProvider, "sizeProvider");
        if (z) {
            Pair<Integer, Integer> pairLIZLLL = C751360TSp.LIZLLL(this.b, (VideoPublishEditModel) this.f.getValue());
            zS0 = s0(sizeProvider, pairLIZLLL.getFirst().intValue(), pairLIZLLL.getSecond().intValue());
        } else {
            zS0 = s0(sizeProvider, sizeProvider.getSourceVideoWidth(true), sizeProvider.getSourceVideoHeight(true));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CheckExpandVideoComponent:isExpandVideo] ");
        sb.append(zS0);
        sb.append(", isCanvasPhoto: ");
        sb.append(z);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return zS0;
    }

    public final boolean s0(C0SFV c0sfv, int i, int i2) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        int canvasVideoWidth = c0sfv.getCanvasVideoWidth();
        int canvasVideoHeight = c0sfv.getCanvasVideoHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CheckExpandVideoComponent:checkExpandVideo] videoSize: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", canvasVideoSize: ");
        sb.append(canvasVideoWidth);
        sb.append(", ");
        sb.append(canvasVideoHeight);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (canvasVideoWidth == i && canvasVideoHeight == i2) {
            return false;
        }
        if (C679530QeK.LIZ() && ((VideoPublishEditModel) this.f.getValue()).hasAddEditPageEffect()) {
            return true;
        }
        C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.d.getValue()).Ll().getValue();
        if (c0s1h == null) {
            return false;
        }
        VESize vESizeLJJ = c0s1h.LJJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[CheckExpandVideoComponent:checkExpandVideo] initSize: ");
        sb2.append(vESizeLJJ.width);
        sb2.append(", ");
        sb2.append(vESizeLJJ.height);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        float f = (vESizeLJJ.height - ((i2 / i) * vESizeLJJ.width)) / 2.0f;
        RectF rectF = new RectF();
        rectF.set(0.0f, f, vESizeLJJ.width, vESizeLJJ.height - f);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[CheckExpandVideoComponent:checkExpandVideo] videoRect: ");
        sb3.append(rectF);
        C737430SpW.LIZ(StringBuilderCache.release(sb3));
        Function0<InterfaceC733950Sju> value = ((InterfaceC730710Seg) this.e.getValue()).ce().getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            for (BaseSticker baseSticker : listLJLLI) {
                if ((baseSticker instanceof C733480Sj9) && C732820Si5.LIZIZ((C733480Sj9) baseSticker) && !C751360TSp.LJIIIIZZ((VideoPublishEditModel) this.f.getValue(), false)) {
                    return true;
                }
                StickerUtils stickerUtils = StickerUtils.INSTANCE;
                if (stickerUtils.isProjectSticker(baseSticker.LJJLI()) && (StickerCheckExpand.get() == 2 || (StickerCheckExpand.get() == 1 && !stickerUtils.isFlashMobSticker(baseSticker.LJJLI())))) {
                    ToolsLogUtil.i(C418520GMl.LIZIZ, "InfiniProject.kt checkUseCanvasForProject, sticker position, 命中实验，不因外挂贴纸扩容");
                } else {
                    RectF rectFLIZ = C726540SVd.LIZ(baseSticker.LJJJJJ());
                    if (rectFLIZ.top < rectF.top || rectFLIZ.bottom > rectF.bottom) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[CheckExpandVideoComponent:checkExpandVideo] expandVideo true: ");
                        sb4.append(baseSticker);
                        C737430SpW.LIZ(StringBuilderCache.release(sb4));
                        return true;
                    }
                }
            }
        }
        InterfaceC717540RyX interfaceC717540RyX = (InterfaceC717540RyX) this.g.getValue();
        if (interfaceC717540RyX == null) {
            return false;
        }
        return interfaceC717540RyX.UM0();
    }
}
