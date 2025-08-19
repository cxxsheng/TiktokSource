package X;

import android.graphics.RectF;
import android.os.SystemClock;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.model.AbsDanmakuItem;
import com.bytedance.common.ultra.danmaku.render.IRenderStrategy;
import com.bytedance.common.ultra.danmaku.render.IRootRenderItem;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.TextLine;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPendantActivityAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceSkityOrNoAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuVelocityInterpolatorAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.IConLoader;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render.debug.DebugInfoRenderItem;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.RenderItemAdapter;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* renamed from: X.0XAQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAQ extends AbsDanmakuItem {
    public final int LIZ;
    public final boolean LIZIZ;
    public final DanmakuStruct LIZJ;
    public final boolean LIZLLL;
    public final List<Integer> LJ;
    public final String LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final Semaphore LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final Lazy LJIIL;
    public final boolean LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public final boolean LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public final Lazy LJIJI;
    public C0XBV LJIJJ;
    public DebugInfoRenderItem LJIJJLI;

    public C0XAQ() {
        throw null;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.AbsDanmakuItem, com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final void release() {
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final long getDanmakuShowDuration() {
        return this.LJII;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final String getId() {
        return this.LJFF;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final Semaphore getIdSemaphore() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final boolean getPosting() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final long getRealShowTime() {
        return this.LJI;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final long getRealShowUptimeMills() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final boolean getShowOnSpecialLineIfNeed() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final boolean getWillExpire() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ.isAd();
    }

    public final String LIZ() {
        String danmaKuId = this.LIZJ.getDanmaKuId();
        if (danmaKuId == null) {
            return "";
        }
        return danmaKuId;
    }

    public final boolean LIZLLL() {
        return Intrinsics.areEqual(this.LIZJ.getUserId(), AccountProxyService.userService().getCurUserId());
    }

    public final long LIZIZ() {
        long diggCount = this.LIZJ.getDiggCount();
        int i = 1;
        if (!this.LJIILJJIL || this.LIZJ.getDiggType() != 0) {
            if (!this.LJIILJJIL && this.LIZJ.getDiggType() == 1) {
                i = -1;
            } else {
                i = 0;
            }
        }
        return diggCount + i;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final float velocityInterpolatorValue() {
        Object next;
        List list = (List) DanmakuVelocityInterpolatorAB.LIZIZ.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (getMeasuredWidth() >= ((C677370Qaq) next).LIZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C677370Qaq c677370Qaq = (C677370Qaq) next;
            if (c677370Qaq != null) {
                return c677370Qaq.LIZIZ;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final void setPosting(boolean z) {
        this.LJIIJJI = z;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final void setShowOnSpecialLineIfNeed(boolean z) {
        this.LJIIJ = z;
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final void setDanmakuShowDuration(long j) {
        this.LJII = j;
        IRootRenderItem renderItem = getRenderItem();
        if (renderItem != null) {
            renderItem.setDanmakuShowDuration(j);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final void setRealShowTime(long j) {
        this.LJI = j;
        setRealShowUptimeMills(SystemClock.uptimeMillis());
    }

    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final void setRealShowUptimeMills(long j) {
        this.LJIIIIZZ = j;
        IRootRenderItem renderItem = getRenderItem();
        if (renderItem != null) {
            renderItem.setRealShowUptimeMills(j);
        }
    }

    public final void LJ(boolean z) {
        this.LJIILJJIL = z;
        String value = C830670WbW.LIZ(Long.valueOf(LIZIZ()));
        this.LJIILL = value;
        C0XBV c0xbv = this.LJIJJ;
        if (c0xbv != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            c0xbv.LIZJ.setValue(value);
        }
        C0XBV c0xbv2 = this.LJIJJ;
        if (c0xbv2 != null) {
            c0xbv2.LIZ.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.ultra.danmaku.model.AbsDanmakuItem
    public final IRootRenderItem createRenderItem(DanmakuContext context) {
        boolean z;
        boolean z2;
        RenderItemAdapter renderItemAdapter;
        boolean z3;
        DanmakuExtraStruct extra;
        Intrinsics.checkNotNullParameter(context, "context");
        List<Integer> list = this.LJ;
        DanmakuExtraStruct extra2 = this.LIZJ.getExtra();
        Integer stickerId = null;
        if (extra2 != null) {
            stickerId = extra2.getStickerId();
        }
        if (CollectionsKt___CollectionsKt.contains(list, stickerId) && (extra = this.LIZJ.getExtra()) != null && extra.getStickerMaterialId() != null && DanmakuPendantActivityAB.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(context.getCanvasType(), Reflection.getOrCreateKotlinClass(Canvas.class))) {
            MainCoroutineDispatcher driverCoroutineContext = context.getDriverCoroutineContext();
            DanmakuConfig config = context.getConfig();
            CharSequence text = getText();
            boolean hasEmoji = this.LIZJ.getHasEmoji();
            boolean z4 = this.LJIILJJIL;
            boolean showDigg = this.LIZJ.getShowDigg();
            String str = this.LJIILL;
            boolean zLIZLLL = LIZLLL();
            boolean z5 = this.LJIILLIIL;
            boolean z6 = this.LIZIZ;
            if (!z && !LIZJ()) {
                z3 = false;
            } else {
                z3 = true;
            }
            com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter renderItemAdapter2 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.RenderItemAdapter(context, driverCoroutineContext, config, text, hasEmoji, z4, showDigg, str, zLIZLLL, z5, z6, z3, this.LJIILIIL, IConLoader.LIZJ.LIZ(this, this.LJ), (InterfaceC532020Kmz) this.LJIIL.getValue(), this.LJIIIIZZ, this.LJII, this.LIZJ.getOffsetTime());
            this.LJIJJ = renderItemAdapter2.LJIIL;
            renderItemAdapter = renderItemAdapter2;
        } else {
            MainCoroutineDispatcher driverCoroutineContext2 = context.getDriverCoroutineContext();
            DanmakuConfig config2 = context.getConfig();
            CharSequence text2 = getText();
            boolean hasEmoji2 = this.LIZJ.getHasEmoji();
            boolean z7 = this.LJIILJJIL;
            boolean showDigg2 = this.LIZJ.getShowDigg();
            String str2 = this.LJIILL;
            boolean zLIZLLL2 = LIZLLL();
            boolean z8 = this.LJIILLIIL;
            boolean z9 = this.LIZIZ;
            if (!z && !LIZJ()) {
                z2 = false;
            } else {
                z2 = true;
            }
            RenderItemAdapter renderItemAdapter3 = new RenderItemAdapter(context, driverCoroutineContext2, config2, text2, hasEmoji2, z7, showDigg2, str2, zLIZLLL2, z8, z9, z2, this.LJIILIIL, IConLoader.LIZJ.LIZ(this, this.LJ), (InterfaceC532020Kmz) this.LJIIL.getValue(), this.LJIIIIZZ, this.LJII, this.LIZJ.getOffsetTime());
            this.LJIJJ = renderItemAdapter3.LJIIL;
            renderItemAdapter = renderItemAdapter3;
        }
        Object service = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        if (((IDanmakuTestService) service).needDanmakuDebugPanel()) {
            this.LJIJJLI = new DebugInfoRenderItem(renderItemAdapter);
        }
        return renderItemAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.ultra.danmaku.model.IDanmakuItem
    public final <C> void onDraw(C canvas, DanmakuContext context, IDanmakuTheme.Mode themeMode) {
        IRenderStrategy iRenderStrategy;
        Paint value;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        IRootRenderItem renderItem = getRenderItem();
        if ((renderItem instanceof IRenderStrategy) && (iRenderStrategy = (IRenderStrategy) renderItem) != null) {
            if (!((Boolean) DanmakuSurfaceSkityOrNoAB.LIZ.getValue()).booleanValue() || context.getCanvasType().isInstance(canvas)) {
                iRenderStrategy.draw(canvas, context, themeMode, getStartPointF().x, getStartPointF().y);
            } else {
                Throwable th = new Throwable("danmakuCanvasTypeError");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canvas ");
                sb.append(canvas.getClass().getSimpleName());
                sb.append("  context ");
                sb.append(context.getCanvasType().getSimpleName());
                sb.append(" item ");
                sb.append(iRenderStrategy.getClass().getSimpleName());
                EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
            }
            DebugInfoRenderItem debugInfoRenderItem = this.LJIJJLI;
            if (debugInfoRenderItem != null) {
                float f = getStartPointF().x;
                float f2 = getStartPointF().y;
                if (canvas instanceof android.graphics.Canvas) {
                    android.graphics.Canvas canvas2 = (android.graphics.Canvas) canvas;
                    int iSave = canvas2.save();
                    canvas2.translate(f, f2);
                    try {
                        debugInfoRenderItem.LIZJ((android.graphics.Canvas) canvas);
                        return;
                    } finally {
                        canvas2.restoreToCount(iSave);
                    }
                }
                if (canvas instanceof Canvas) {
                    Canvas canvas3 = (Canvas) canvas;
                    int iSave2 = canvas3.save();
                    canvas3.translate(f, f2);
                    Object service = ServiceManager.get().getService(IDanmakuTestService.class);
                    Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
                    boolean zIsDanmakuShowBounds = ((IDanmakuTestService) service).isDanmakuShowBounds();
                    RectF rectF = DebugInfoRenderItem.LIZIZ;
                    if (zIsDanmakuShowBounds) {
                        IRootRenderItem iRootRenderItem = debugInfoRenderItem.LIZ;
                        RectF rectF2 = DebugInfoRenderItem.LIZIZ;
                        iRootRenderItem.capture(rectF2, 2);
                        Paint value2 = DebugInfoRenderItem.LIZLLL.getValue();
                        Lazy<Paint> lazy = DebugInfoRenderItem.LJII;
                        DebugInfoRenderItem.LIZIZ(canvas3, rectF2, value2, lazy.getValue());
                        if (debugInfoRenderItem.LIZ.getShowDiggCount()) {
                            debugInfoRenderItem.LIZ.capture(rectF2, 1);
                            DebugInfoRenderItem.LIZIZ(canvas3, rectF2, DebugInfoRenderItem.LJFF.getValue(), lazy.getValue());
                        }
                    }
                    Object service2 = ServiceManager.get().getService(IDanmakuTestService.class);
                    Intrinsics.checkNotNullExpressionValue(service2, "getService(...)");
                    if (((IDanmakuTestService) service2).isDanmakuShowSpeed()) {
                        IRootRenderItem iRootRenderItem2 = debugInfoRenderItem.LIZ;
                        RectF rectF3 = DebugInfoRenderItem.LIZIZ;
                        iRootRenderItem2.capture(rectF3, 2);
                        String strValueOf = String.valueOf(debugInfoRenderItem.LIZ.getDanmakuShowDuration());
                        C0XBO c0xbo = TextLine.Companion;
                        Lazy<Paint> lazy2 = DebugInfoRenderItem.LJIIIZ;
                        Paint value3 = lazy2.getValue();
                        c0xbo.getClass();
                        TextLine textLineLIZ = C0XBO.LIZ(strValueOf, value3, null);
                        if (textLineLIZ != null) {
                            textLineLIZ.draw(canvas3, rectF3.left, ((rectF3.top + textLineLIZ.getBaseline()) + rectF3.height()) - textLineLIZ.getHeight(), lazy2.getValue(), false);
                        }
                        if (debugInfoRenderItem.LIZ.getShowDiggCount()) {
                            debugInfoRenderItem.LIZ.capture(rectF3, 1);
                        }
                        long danmakuShowDuration = debugInfoRenderItem.LIZ.getDanmakuShowDuration() - (SystemClock.uptimeMillis() - debugInfoRenderItem.LIZ.getRealShowUptimeMills());
                        TextLine textLineLIZ2 = C0XBO.LIZ(String.valueOf(danmakuShowDuration), lazy2.getValue(), null);
                        if (textLineLIZ2 != null) {
                            float fWidth = rectF3.width() + rectF3.left;
                            float baseline = ((rectF3.top + textLineLIZ2.getBaseline()) + rectF3.height()) - textLineLIZ2.getHeight();
                            if (Math.abs(danmakuShowDuration) < 1000) {
                                value = lazy2.getValue();
                            } else {
                                value = DebugInfoRenderItem.LIZLLL.getValue();
                            }
                            textLineLIZ2.draw(canvas3, fWidth, baseline, value, false);
                        }
                    }
                    canvas3.restoreToCount(iSave2);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("An operation is not implemented: ");
                sb2.append("Unsupported canvas type");
                throw new NotImplementedError(StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XAQ(int i, boolean z, DanmakuStruct struct, CharSequence text, long j, int i2, double d, boolean z2, List validStickerIds, int i3) {
        int i4;
        super(text, j, i2, d);
        boolean z3 = z2;
        i = (i3 & 1) != 0 ? 0 : i;
        z = (i3 & 4) != 0 ? false : z;
        z3 = (i3 & 256) != 0 ? true : z3;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(validStickerIds, "validStickerIds");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = struct;
        this.LIZLLL = z3;
        this.LJ = validStickerIds;
        String danmaKuId = struct.getDanmaKuId();
        this.LJFF = danmaKuId == null ? "" : danmaKuId;
        this.LJI = struct.getOffsetTime();
        if (LIZ().length() == 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        this.LJIIIZ = SemaphoreKt.Semaphore(1, i4);
        this.LJIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS843S0100000_12(this, 92));
        this.LJIILIIL = C0XA1.LIZIZ(struct.getDanmakuTypeBits());
        this.LJIILJJIL = struct.getDiggType() == 1;
        this.LJIILL = C830670WbW.LIZ(Long.valueOf(LIZIZ()));
        this.LJIILLIIL = C0XA1.LIZ(struct.getDanmakuTypeBits());
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 367));
    }
}
