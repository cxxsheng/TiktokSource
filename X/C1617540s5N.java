package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617540s5N extends RoomRecyclableWidget implements InterfaceC1939807c1 {
    public C1617550s5O a;
    public Disposable b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1617550s5O c1617550s5O = this.a;
        if (c1617550s5O != null) {
            Iterator<Map.Entry<AbsPublicScreenBottomWidget, C1617590s5S>> it = c1617550s5O.LIZJ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().onUnload();
            }
            c1617550s5O.LJI = false;
            AbstractC1617570s5Q abstractC1617570s5Q = c1617550s5O.LIZLLL;
            if (abstractC1617570s5Q != null) {
                abstractC1617570s5Q.LIZJ();
            }
            c1617550s5O.LIZLLL = null;
        }
        this.a = null;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        ALogger.i("PSBottomWidget", "PublicScreenBottomPlaceHolder onUnload");
    }

    public final boolean Ig(InterfaceC1721506hu interfaceC1721506hu) {
        if (isAlive() && isInitialized() && this.containerView != null && this.a != null && (interfaceC1721506hu instanceof AbsPublicScreenBottomWidget)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        if (isAlive()) {
            runWithRoomEntered(new C04YE() { // from class: X.0s5M
                /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
                @Override // X.C04YE, io.reactivex.functions.Consumer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void accept(java.lang.Object r7) {
                    /*
                        r6 = this;
                        com.bytedance.android.livesdkapi.depend.model.live.Room r7 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r7
                        if (r7 == 0) goto L5c
                        com.bytedance.android.livesdkapi.depend.model.live.PublicScreenBottomInfo r0 = r7.publicScreenBottomInfo
                        if (r0 == 0) goto L63
                        java.util.List<X.0ADX> r5 = r0.b
                        if (r5 == 0) goto L64
                        boolean r0 = r5.isEmpty()
                        r1 = 1
                        r0 = r0 ^ 1
                        if (r0 != r1) goto L64
                    L15:
                        java.lang.String r4 = "PSBottomWidget"
                        if (r1 == 0) goto L5d
                        X.0s5N r3 = r6.a
                        X.0s5O r2 = new X.0s5O
                        android.view.ViewGroup r1 = r3.containerView
                        java.lang.String r0 = "containerView"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r2.<init>(r5, r1)
                        X.0s5R r0 = new X.0s5R
                        r0.<init>()
                        r2.LIZLLL = r0
                        r3.a = r2
                        X.0s5N r0 = r6.a
                        com.bytedance.android.livesdk.chatroom.RoomContext r0 = r0.getRoomContext()
                        if (r0 == 0) goto L4a
                        X.06ep r3 = r0.Sl1()
                        if (r3 == 0) goto L4a
                        kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
                        X.0s5N r1 = r6.a
                        r0 = 476(0x1dc, float:6.67E-43)
                        r2.<init>(r1, r0)
                        r3.LIZ(r2)
                    L4a:
                        X.0s5N r0 = r6.a
                        com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.dataCenter
                        if (r2 == 0) goto L57
                        java.lang.String r1 = "cmd_specific_widget_loaded"
                        java.lang.String r0 = "2"
                        r2.lambda$put$1(r1, r0)
                    L57:
                        java.lang.String r0 = "PublicScreenBottomPlaceHolder onLoad"
                        com.bytedance.android.live.core.log.ALogger.i(r4, r0)
                    L5c:
                        return
                    L5d:
                        java.lang.String r0 = "bottom card list is null"
                        com.bytedance.android.live.core.log.ALogger.i(r4, r0)
                        goto L4a
                    L63:
                        r5 = 0
                    L64:
                        r1 = 0
                        goto L15
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1617530s5M.accept(java.lang.Object):void");
                }
            });
        } else {
            ALogger.e("PSBottomWidget", "PublicScreenBottomPlaceHolder is not alive");
        }
    }

    @Override // X.InterfaceC1939807c1
    public final void requestDismiss(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (Ig(widget)) {
            ALogger.i("PSBottomWidget", "outer request dismiss");
            C1617550s5O c1617550s5O = this.a;
            if (c1617550s5O != null) {
                c1617550s5O.LIZIZ(widget);
            }
        }
    }

    @Override // X.InterfaceC1939807c1
    public final void detachWidget(InterfaceC1721506hu widget) {
        C1617550s5O c1617550s5O;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (Ig(widget) && (c1617550s5O = this.a) != null && (widget instanceof AbsPublicScreenBottomWidget)) {
            C1617590s5S c1617590s5S = c1617550s5O.LIZJ.get(widget);
            if (c1617590s5S != null) {
                c1617590s5S.onViewWillDetach();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1617550s5O.LIZIZ);
                c1617590s5S.onViewDetached();
                c1617590s5S.onUnload();
                AbstractC1617570s5Q abstractC1617570s5Q = c1617550s5O.LIZLLL;
                if (abstractC1617570s5Q != null) {
                    abstractC1617570s5Q.LIZIZ(c1617590s5S);
                }
            }
            c1617550s5O.LIZJ.remove(widget);
        }
    }

    @Override // X.InterfaceC1939807c1
    public final void requestShow(InterfaceC1721506hu widget) {
        C1617550s5O c1617550s5O;
        AbsPublicScreenBottomWidget absPublicScreenBottomWidget;
        C1617590s5S c1617590s5S;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (Ig(widget) && (c1617550s5O = this.a) != null && (widget instanceof AbsPublicScreenBottomWidget) && (absPublicScreenBottomWidget = (AbsPublicScreenBottomWidget) widget) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((AbsPublicScreenBottomWidget) widget).getBusinessName());
            sb.append(" request show");
            ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
            String[] allowList = c1617550s5O.LJ;
            Intrinsics.checkNotNullExpressionValue(allowList, "allowList");
            if (ArraysKt___ArraysKt.contains(allowList, absPublicScreenBottomWidget.getBusinessName()) && c1617550s5O.LJFF.contains(absPublicScreenBottomWidget.getBusinessName()) && (c1617590s5S = c1617550s5O.LIZJ.get(absPublicScreenBottomWidget)) != null) {
                AFLambdaS445S0000000_32 aFLambdaS445S0000000_32 = AFLambdaS445S0000000_32.get$arr$(16);
                ALambdaS608S0200000_32 aLambdaS608S0200000_32 = new ALambdaS608S0200000_32(c1617550s5O, c1617590s5S, 60);
                AbstractC1617570s5Q abstractC1617570s5Q = c1617550s5O.LIZLLL;
                if (abstractC1617570s5Q != null) {
                    abstractC1617570s5Q.LIZLLL(c1617590s5S, c1617550s5O.LIZIZ, aFLambdaS445S0000000_32, aLambdaS608S0200000_32);
                }
            }
        }
    }

    @Override // X.InterfaceC1939807c1
    public final void attachWidget(InterfaceC1721506hu widget) {
        C1617550s5O c1617550s5O;
        AbsPublicScreenBottomWidget absPublicScreenBottomWidget;
        long jLongValue;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (Ig(widget) && (c1617550s5O = this.a) != null && (widget instanceof AbsPublicScreenBottomWidget) && (absPublicScreenBottomWidget = (AbsPublicScreenBottomWidget) widget) != null) {
            String[] allowList = c1617550s5O.LJ;
            Intrinsics.checkNotNullExpressionValue(allowList, "allowList");
            if (ArraysKt___ArraysKt.contains(allowList, absPublicScreenBottomWidget.getBusinessName()) && c1617550s5O.LJFF.contains(absPublicScreenBottomWidget.getBusinessName())) {
                for (C0ADX c0adx : c1617550s5O.LIZ) {
                    String str = c0adx.b;
                    if (str != null && str.equals(((AbsPublicScreenBottomWidget) widget).getBusinessName())) {
                        Long l = c0adx.c;
                        long jLongValue2 = 0;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long l2 = c0adx.d;
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        }
                        HashMap<AbsPublicScreenBottomWidget, C1617590s5S> map = c1617550s5O.LIZJ;
                        C1617590s5S c1617590s5S = map.get(widget);
                        if (c1617590s5S == null) {
                            c1617590s5S = new C1617590s5S(absPublicScreenBottomWidget, jLongValue, jLongValue2);
                            map.put(widget, c1617590s5S);
                        }
                        C1617590s5S c1617590s5S2 = c1617590s5S;
                        AbstractC1617570s5Q abstractC1617570s5Q = c1617550s5O.LIZLLL;
                        if (abstractC1617570s5Q != null) {
                            abstractC1617570s5Q.LIZ(c1617590s5S2);
                        }
                        if (c1617550s5O.LJI) {
                            c1617550s5O.LIZ();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
