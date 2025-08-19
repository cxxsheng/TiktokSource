package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.drag.RegionId;
import com.bytedance.android.live.componentsmarket.api.draggable.DraggableComponentState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0oUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479240oUJ {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final C1459520nyV LIZJ;
    public final ConstraintLayout LIZLLL;
    public final Space LJ;
    public final Space LJFF;
    public final HashMap<String, C1479390oUY> LJI;
    public final HashMap<String, C1479250oUK> LJII;
    public final HashMap<String, DraggableComponentState.Style> LJIIIIZZ;
    public final HashMap<String, Pair<Integer, Integer>> LJIIIZ;
    public final SparseArray<String> LJIIJ;
    public final HashSet<String> LJIIJJI;
    public final HashMap<C1479390oUY, Disposable> LJIIL;
    public final LinkedList<C1479390oUY> LJIILIIL;

    public final C1479250oUK LIZIZ(C1479390oUY c1479390oUY, DraggableComponentState.Style style) {
        float y;
        int height;
        if (c1479390oUY.getWidth() != 0 && c1479390oUY.getHeight() != 0 && c1479390oUY.getVisibility() == 0) {
            float width = c1479390oUY.getWidth();
            float height2 = c1479390oUY.getHeight() / width;
            float fCoerceAtMost = width / RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
            float f = height2 * fCoerceAtMost * 0.46182266f;
            if (style == DraggableComponentState.Style.HORIZONTAL) {
                y = c1479390oUY.getY();
                height = this.LIZLLL.getHeight();
            } else {
                y = c1479390oUY.getY();
                height = this.LIZLLL.getHeight();
            }
            float x = c1479390oUY.getX() / this.LIZLLL.getWidth();
            float y2 = (c1479390oUY.getY() + c1479390oUY.getHeight()) / this.LIZLLL.getHeight();
            float x2 = (c1479390oUY.getX() + c1479390oUY.getWidth()) / this.LIZLLL.getWidth();
            C1479250oUK c1479250oUK = new C1479250oUK(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f);
            c1479250oUK.LJIIJ(C1479300oUP.LIZ(y / height, 4));
            c1479250oUK.LJIIIIZZ(C1479300oUP.LIZ(x, 4));
            c1479250oUK.LJIIIZ(C1479300oUP.LIZ(x2, 4));
            c1479250oUK.LJI(C1479300oUP.LIZ(y2, 4));
            c1479250oUK.LJIIJJI(C1479300oUP.LIZ(fCoerceAtMost, 4));
            c1479250oUK.LJII(C1479300oUP.LIZ(f, 4));
            return c1479250oUK;
        }
        return null;
    }

    public final void LIZLLL(String str, C1479250oUK c1479250oUK) {
        FrameLayout.LayoutParams layoutParams;
        int width;
        int height;
        int i;
        ViewGroup.LayoutParams layoutParams2 = this.LIZLLL.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            if (C638160Otn.LIZJ()) {
                Rect rectLIZ = C638160Otn.LIZ();
                i = 0;
                if (rectLIZ != null) {
                    width = rectLIZ.width();
                    height = rectLIZ.height();
                } else {
                    width = 1;
                    height = 1;
                }
            } else {
                ViewGroup viewGroup = this.LIZIZ;
                width = viewGroup.getWidth();
                height = viewGroup.getHeight();
                i = layoutParams.topMargin;
            }
            float f = width;
            float fLIZJ = ((layoutParams.width * c1479250oUK.LIZJ()) + layoutParams.leftMargin) / f;
            float fLIZLLL = ((layoutParams.width * c1479250oUK.LIZLLL()) + layoutParams.leftMargin) / f;
            float f2 = i;
            float f3 = height;
            float fLJ = ((layoutParams.height * c1479250oUK.LJ()) + f2) / f3;
            float fLIZ = ((layoutParams.height * c1479250oUK.LIZ()) + f2) / f3;
            int iLIZLLL = (int) (layoutParams.width * (c1479250oUK.LIZLLL() - c1479250oUK.LIZJ()));
            int iLIZ = (int) (layoutParams.height * (c1479250oUK.LIZ() - c1479250oUK.LJ()));
            IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iMiddlewareBroadcastService != null) {
                iMiddlewareBroadcastService.updateCastSize(str, fLIZJ, fLJ, fLIZLLL, fLIZ, iLIZLLL, iLIZ);
            }
        }
    }

    public C1479240oUJ(Context context, ViewGroup parentView, C1459520nyV lynxPluginManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(lynxPluginManager, "lynxPluginManager");
        this.LIZ = context;
        this.LIZIZ = parentView;
        this.LIZJ = lynxPluginManager;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4027, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.LIZLLL = constraintLayout;
        this.LJ = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.vuo);
        this.LJFF = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.vun);
        this.LJI = new HashMap<>();
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new SparseArray<>();
        this.LJIIJJI = new HashSet<>();
        this.LJIIL = new HashMap<>();
        this.LJIILIIL = new LinkedList<>();
    }

    public final void LIZ(C1479390oUY c1479390oUY, C1479250oUK c1479250oUK, DraggableComponentState.Style style) {
        String str;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculate layout: ");
        sb.append(c1479250oUK);
        ALogger.d("DraggableComponentView", StringBuilderCache.release(sb));
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.LIZLLL);
        constraintSet.LJIILL(c1479390oUY.getId());
        if (style == DraggableComponentState.Style.DEFAULT || (c1479250oUK.LIZJ() == 1.0f && c1479250oUK.LJ() == 0.0f)) {
            C1479250oUK c1479250oUKLIZIZ = LIZIZ(c1479390oUY, style);
            if (c1479250oUKLIZIZ != null && (str = this.LJIIJ.get(c1479390oUY.getId())) != null) {
                this.LJII.put(str, c1479250oUKLIZIZ);
                LIZLLL(str, c1479250oUKLIZIZ);
                return;
            }
            return;
        }
        float fLJFF = c1479250oUK.LJFF() * RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
        float fLIZIZ = (c1479250oUK.LIZIZ() / c1479250oUK.LJFF()) * 2.1653333f * fLJFF;
        HashMap<String, Pair<Integer, Integer>> map = this.LJIIIZ;
        String str2 = this.LJIIJ.get(c1479390oUY.getId());
        if (str2 == null) {
            str2 = "";
        }
        Pair<Integer, Integer> pair = map.get(str2);
        if (pair != null && pair.getFirst().intValue() != 0 && pair.getSecond().intValue() != 0) {
            fLJFF = pair.getFirst().intValue();
            fLIZIZ = pair.getSecond().intValue();
        }
        Rect rect = new Rect();
        rect.left = this.LJ.getLeft();
        rect.top = this.LJ.getTop();
        rect.bottom = this.LIZLLL.getHeight();
        rect.right = this.LJ.getRight();
        if (style == DraggableComponentState.Style.HORIZONTAL) {
            float height = this.LIZLLL.getHeight() * c1479250oUK.LJ();
            float width = this.LIZLLL.getWidth() * c1479250oUK.LIZJ();
            RectF rectF = new RectF(width, height, width + fLJFF, height + fLIZIZ);
            if (rectF.left < this.LJ.getLeft()) {
                float left = this.LJ.getLeft();
                rectF.left = left;
                rectF.right = left + fLJFF;
            }
            if (rectF.right > this.LJ.getRight()) {
                float right = this.LJ.getRight();
                rectF.right = right;
                rectF.left = right - fLJFF;
            }
            if (rectF.left < this.LJ.getLeft()) {
                rectF.left = this.LJ.getLeft();
            }
            if (rectF.right > this.LJ.getRight()) {
                rectF.right = this.LJ.getRight();
            }
            float f = rectF.top;
            float f2 = rect.top;
            if (f < f2) {
                rectF.top = f2;
                rectF.bottom = f2 + fLIZIZ;
            }
            float f3 = rectF.bottom;
            float f4 = rect.bottom;
            if (f3 > f4) {
                rectF.bottom = f4;
                rectF.top = f4 - fLIZIZ;
            }
            if (rectF.top < f2) {
                rectF.top = f2;
            }
            if (rectF.bottom > f4) {
                rectF.bottom = f4;
            }
            constraintSet.clear(c1479390oUY.getId(), 3);
            constraintSet.clear(c1479390oUY.getId(), 6);
            constraintSet.clear(c1479390oUY.getId(), 4);
            constraintSet.clear(c1479390oUY.getId(), 7);
            i = 3;
            constraintSet.connect(c1479390oUY.getId(), 6, R.id.j_5, 6, (int) rectF.left);
            constraintSet.connect(c1479390oUY.getId(), 3, R.id.j_5, 3, (int) rectF.top);
            constraintSet.applyTo(this.LIZLLL);
        } else {
            i = 3;
        }
        if (style == DraggableComponentState.Style.VERTICAL) {
            float height2 = this.LIZLLL.getHeight() * c1479250oUK.LJ();
            float width2 = this.LIZLLL.getWidth() * c1479250oUK.LIZJ();
            RectF rectF2 = new RectF(width2, height2, width2 + fLJFF, height2 + fLIZIZ);
            if (rectF2.left < this.LJ.getLeft()) {
                rectF2.left = this.LJ.getLeft();
                rectF2.right = this.LJ.getLeft() + fLJFF;
            }
            if (rectF2.right > this.LJFF.getRight()) {
                rectF2.right = this.LJFF.getRight();
                rectF2.left = this.LJFF.getRight() - fLJFF;
            }
            if (rectF2.left < this.LJFF.getLeft() && rectF2.right > this.LJFF.getLeft() && rectF2.bottom > rect.bottom) {
                rectF2.right = this.LJFF.getRight();
                rectF2.left = this.LJFF.getRight() - fLJFF;
            }
            if (rectF2.left < this.LJ.getLeft()) {
                rectF2.left = this.LJ.getLeft();
            }
            if (rectF2.right > this.LJFF.getRight()) {
                rectF2.right = this.LJFF.getRight();
            }
            if (rectF2.right > this.LJFF.getLeft() && rectF2.left >= this.LJFF.getLeft()) {
                if (rectF2.top < this.LJFF.getTop()) {
                    rectF2.top = this.LJFF.getTop();
                    rectF2.bottom = this.LJFF.getTop() + fLIZIZ;
                }
                if (rectF2.bottom > this.LJFF.getBottom()) {
                    rectF2.bottom = this.LJFF.getBottom();
                    rectF2.top = this.LJFF.getBottom() - fLIZIZ;
                }
                if (rectF2.top < this.LJFF.getTop()) {
                    rectF2.top = this.LJFF.getTop();
                }
                if (rectF2.bottom > this.LJFF.getBottom()) {
                    rectF2.bottom = this.LJFF.getBottom();
                }
                if (rectF2.bottom > rect.bottom) {
                    constraintSet.clear(c1479390oUY.getId(), i);
                    constraintSet.clear(c1479390oUY.getId(), 6);
                    constraintSet.clear(c1479390oUY.getId(), 4);
                    constraintSet.clear(c1479390oUY.getId(), 7);
                    constraintSet.connect(c1479390oUY.getId(), 6, R.id.j_5, 6, (int) rectF2.left);
                    constraintSet.connect(c1479390oUY.getId(), i, R.id.j_5, i, (int) rectF2.top);
                    constraintSet.applyTo(this.LIZLLL);
                    return;
                }
                constraintSet.clear(c1479390oUY.getId(), i);
                constraintSet.clear(c1479390oUY.getId(), 6);
                constraintSet.clear(c1479390oUY.getId(), 4);
                constraintSet.clear(c1479390oUY.getId(), 7);
                constraintSet.connect(c1479390oUY.getId(), 6, R.id.j_5, 6, (int) rectF2.left);
                constraintSet.connect(c1479390oUY.getId(), i, R.id.j_5, i, (int) rectF2.top);
                constraintSet.applyTo(this.LIZLLL);
                return;
            }
            float f5 = rectF2.top;
            float f6 = rect.top;
            if (f5 < f6) {
                rectF2.top = f6;
                rectF2.bottom = f6 + fLIZIZ;
            }
            float f7 = rectF2.bottom;
            float f8 = rect.bottom;
            if (f7 > f8) {
                rectF2.bottom = f8;
                rectF2.top = f8 - fLIZIZ;
            }
            if (rectF2.top < f6) {
                rectF2.top = f6;
            }
            if (rectF2.bottom > f8) {
                rectF2.bottom = f8;
            }
            constraintSet.clear(c1479390oUY.getId(), i);
            constraintSet.clear(c1479390oUY.getId(), 6);
            constraintSet.clear(c1479390oUY.getId(), 4);
            constraintSet.clear(c1479390oUY.getId(), 7);
            constraintSet.connect(c1479390oUY.getId(), 6, R.id.j_5, 6, (int) rectF2.left);
            constraintSet.connect(c1479390oUY.getId(), i, R.id.j_5, i, (int) rectF2.top);
            constraintSet.applyTo(this.LIZLLL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0oUL] */
    public final boolean LIZJ(final String pluginId, HybridCard pluginView, final DraggableComponentState.Style style, C1459630nyg position) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(pluginView, "pluginView");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(position, "position");
        final C1479250oUK c1479250oUKLIZ = position.LIZ();
        if (c1479250oUKLIZ == null) {
            return false;
        }
        final C1479390oUY c1479390oUYPollFirst = this.LJIILIIL.pollFirst();
        if (c1479390oUYPollFirst == null) {
            c1479390oUYPollFirst = new C1479390oUY(this.LIZ);
            c1479390oUYPollFirst.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(c1479390oUYPollFirst, "com.bytedance.android.live.broadcast.drag.DraggableComponentManager.startNewPlugin()");
        }
        int id = c1479390oUYPollFirst.getId();
        this.LIZLLL.addView(c1479390oUYPollFirst, new ViewGroup.LayoutParams(-2, -2));
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.LIZLLL);
        constraintSet.clear(id, 3);
        constraintSet.clear(id, 6);
        constraintSet.clear(id, 4);
        constraintSet.clear(id, 7);
        constraintSet.connect(id, 3, R.id.j_5, 3);
        constraintSet.connect(id, 7, R.id.j_5, 7);
        constraintSet.applyTo(this.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1479390oUYPollFirst);
        c1479390oUYPollFirst.addView(pluginView);
        this.LJIIJ.put(id, pluginId);
        this.LJI.put(pluginId, c1479390oUYPollFirst);
        this.LJII.put(pluginId, c1479250oUKLIZ);
        this.LJIIIIZZ.put(pluginId, style);
        if (style != DraggableComponentState.Style.DEFAULT) {
            C1479270oUM c1479270oUM = new C1479270oUM();
            RegionId regionId = RegionId.A;
            Space reginA = this.LJ;
            Intrinsics.checkNotNullExpressionValue(reginA, "reginA");
            c1479270oUM.LIZ.add(new C1479370oUW(regionId, reginA));
            c1479390oUYPollFirst.setDragCallback(new C1479360oUV(c1479390oUYPollFirst, c1479270oUM, new InterfaceC1479280oUN() { // from class: X.0oUL
                public Pair<? extends RegionId, C1479400oUZ> LIZ;
                public Pair<? extends RegionId, C1479400oUZ> LIZIZ;

                @Override // X.InterfaceC1479280oUN
                public final void LIZJ(RegionId currentRegion) {
                    Intrinsics.checkNotNullParameter(currentRegion, "currentRegion");
                }

                @Override // X.InterfaceC1479280oUN
                public final void LIZIZ(Pair<? extends RegionId, C1479400oUZ> pair) {
                    this.LIZ = pair;
                }

                @Override // X.InterfaceC1479280oUN
                public final void LIZ(Pair<? extends RegionId, C1479400oUZ> pair) {
                    RegionId first;
                    RegionId first2;
                    C1479400oUZ second;
                    this.LIZIZ = pair;
                    Pair<? extends RegionId, C1479400oUZ> pair2 = this.LIZ;
                    C1479400oUZ second2 = null;
                    if (pair2 != null) {
                        first = pair2.getFirst();
                    } else {
                        first = null;
                    }
                    Pair<? extends RegionId, C1479400oUZ> pair3 = this.LIZIZ;
                    if (pair3 != null) {
                        first2 = pair3.getFirst();
                    } else {
                        first2 = null;
                    }
                    if (first == first2) {
                        Pair<? extends RegionId, C1479400oUZ> pair4 = this.LIZ;
                        if (pair4 != null) {
                            second = pair4.getSecond();
                        } else {
                            second = null;
                        }
                        Pair<? extends RegionId, C1479400oUZ> pair5 = this.LIZIZ;
                        if (pair5 != null) {
                            second2 = pair5.getSecond();
                        }
                        if (Intrinsics.areEqual(second, second2)) {
                            return;
                        }
                    }
                    C1479240oUJ c1479240oUJ = this.LIZJ;
                    C1479390oUY c1479390oUY = c1479390oUYPollFirst;
                    DraggableComponentState.Style style2 = style;
                    c1479240oUJ.getClass();
                    C1479250oUK c1479250oUKLIZIZ = c1479240oUJ.LIZIZ(c1479390oUY, style2);
                    if (c1479250oUKLIZIZ == null) {
                        return;
                    }
                    this.LIZJ.LJII.put(pluginId, c1479250oUKLIZIZ);
                    C1479240oUJ c1479240oUJ2 = this.LIZJ;
                    C1479390oUY c1479390oUY2 = c1479390oUYPollFirst;
                    DraggableComponentState.Style style3 = style;
                    c1479240oUJ2.getClass();
                    c1479240oUJ2.LIZ(c1479390oUY2, c1479250oUKLIZIZ, style3);
                    this.LIZJ.LIZLLL(pluginId, c1479250oUKLIZIZ);
                }
            }));
        } else {
            c1479390oUYPollFirst.setDragCallback(null);
        }
        this.LJIIL.put(c1479390oUYPollFirst, RxUtilKt.getOnGlobalLayoutObservable(c1479390oUYPollFirst, true).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(c1479390oUYPollFirst, this, 8), 85)));
        if (this.LIZLLL.getWidth() != 0 && this.LIZLLL.getHeight() != 0) {
            LIZ(c1479390oUYPollFirst, c1479250oUKLIZ, style);
            return true;
        }
        TimonTransmit.android_view_View_post(this.LIZLLL, new Runnable() { // from class: X.0oUO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1479240oUJ c1479240oUJ = this.a;
                C1479390oUY c1479390oUY = c1479390oUYPollFirst;
                C1479250oUK c1479250oUK = c1479250oUKLIZ;
                DraggableComponentState.Style style2 = style;
                c1479240oUJ.getClass();
                c1479240oUJ.LIZ(c1479390oUY, c1479250oUK, style2);
            }
        });
        return true;
    }
}
