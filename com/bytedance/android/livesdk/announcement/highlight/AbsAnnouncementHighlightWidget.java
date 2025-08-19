package com.bytedance.android.livesdk.announcement.highlight;

import X.AnonymousClass1898;
import X.C04YG;
import X.C0Q3R;
import X.C1449190nhq;
import X.C1461740o25;
import X.C1579260r5d;
import X.C1580720r7z;
import X.C1592160rQR;
import X.C1674706aM;
import X.C1869107Dq;
import X.C2453209cd;
import X.C270180Abd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1593920rTH;
import Y.AConsumerS139S0100000_52;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_FIX_ANNOUNCEMENT_HIGHLIGHT_AUDIENCE_FAIL_TO_CLOSE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.DragContainer;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public abstract class AbsAnnouncementHighlightWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public static final Map<String, Boolean> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public static final int f6228t = UtilityKotlinExtentionsKt.LJIIJ(12);
    public static final int u = UtilityKotlinExtentionsKt.LJIIJ(6);
    public final CompositeDisposable a = new CompositeDisposable();
    public C1592160rQR b;
    public boolean c;
    public int d;
    public HighlightItem e;
    public long f;
    public DragContainer g;
    public TextView h;
    public ImageView i;
    public TextView j;
    public RelativeLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f6229m;
    public TextView n;
    public ImageView o;
    public ConstraintLayout p;
    public final boolean q;
    public boolean r;

    public abstract void Ah(HighlightItem highlightItem);

    public abstract void Bh(HighlightItem highlightItem);

    public boolean Jg() {
        return true;
    }

    public abstract void Kg();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract int th();

    public abstract void vh(KVData kVData);

    public abstract void zh(String str);

    public AbsAnnouncementHighlightWidget() {
        boolean zBooleanValue;
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Or6
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.q = zBooleanValue;
    }

    public static boolean wh() {
        Map<String, Boolean> map = s;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtO60;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (!interfaceC1593920rTHLIZ.oR0()) && (interfaceC1162204ZtO60 = interfaceC1593920rTHLIZ.o60()) != null) {
            interfaceC1162204ZtO60.setValue(Boolean.FALSE);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a.clear();
        ((LinkedHashMap) s).clear();
        this.c = false;
        this.d = 0;
        this.e = null;
    }

    public static String Lg() {
        StringBuilder sb = new StringBuilder();
        Map<String, Boolean> map = s;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('_');
                sb2.append((String) entry.getKey());
                sb.append(StringBuilderCache.release(sb2));
            }
            arrayList.add(Unit.INSTANCE);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void uh() {
        int visibility = this.containerView.getVisibility();
        int i = 8;
        if (LIVE_ANCHOR_FIX_ANNOUNCEMENT_HIGHLIGHT_AUDIENCE_FAIL_TO_CLOSE.INSTANCE.getValue().booleanValue()) {
            if (wh()) {
                if (this.containerView.getVisibility() == 0 && this.c) {
                    C1449190nhq.LIZIZ("conflict", Lg(), this instanceof AnnouncementHighlightAnchorWidget);
                }
                this.containerView.setVisibility(8);
            } else if (Jg()) {
                if (this.containerView.getVisibility() != 0 && this.c) {
                    C1449190nhq.LIZLLL("no_conflict", this instanceof AnnouncementHighlightAnchorWidget);
                }
                this.containerView.setVisibility(0);
            }
        } else {
            ViewGroup viewGroup = this.containerView;
            if (wh()) {
                if (this.containerView.getVisibility() == 0 && this.c) {
                    C1449190nhq.LIZIZ("conflict", Lg(), this instanceof AnnouncementHighlightAnchorWidget);
                }
            } else {
                if (this.containerView.getVisibility() != 0 && this.c) {
                    C1449190nhq.LIZLLL("no_conflict", this instanceof AnnouncementHighlightAnchorWidget);
                }
                i = 0;
            }
            viewGroup.setVisibility(i);
        }
        if (visibility != this.containerView.getVisibility()) {
            Ch("AnnouncementWidget visibility change");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void xh() {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWN;
        DataCenter dataCenter = this.dataCenter;
        boolean z2 = true;
        if (dataCenter != null) {
            Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
            Map<String, Boolean> map = s;
            Intrinsics.checkNotNull(num);
            if (!C270180Abd.LIZ(num.intValue(), 4) && !C270180Abd.LIZ(num.intValue(), 64)) {
                z = false;
            } else {
                z = true;
            }
            map.put("interaction", Boolean.valueOf(z));
            map.put("keyboard", dataCenter.get("data_keyboard_status_douyin", (String) Boolean.FALSE));
            InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
            if (interfaceC1583400rCJLIZ != null && (interfaceC1162204ZtWN = interfaceC1583400rCJLIZ.wN()) != null) {
                map.put("answer", Boolean.valueOf(interfaceC1162204ZtWN.getValue().booleanValue()));
            }
        }
        if (!AnonymousClass1898.LIZ.getValue().booleanValue()) {
            Map<String, Boolean> map2 = s;
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService == null || !iKtvService.isInKtvState(1)) {
                z2 = false;
            }
            map2.put("ksong", Boolean.valueOf(z2));
        }
    }

    public final void Ch(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (PublicScreenStyleHelper.LJIILJJIL || C1869107Dq.LIZ().LIZ) {
            PublicScreenStyleHelper.LJII(reason);
        }
    }

    public final void Ig(HighlightItem item) {
        double d;
        double d2;
        Intrinsics.checkNotNullParameter(item, "item");
        DragContainer dragContainer = this.g;
        if (dragContainer != null) {
            int height = (this.containerView.getHeight() - C0Q3R.LIZLLL) - th();
            int[] iArr = {this.containerView.getWidth(), height};
            double d3 = iArr[0];
            C2453209cd c2453209cd = item.position;
            if (c2453209cd != null) {
                d = c2453209cd.LIZ;
            } else {
                d = 0.0d;
            }
            int i = f6228t;
            double d4 = i;
            double width = (d3 * d) - d4;
            double d5 = height;
            if (c2453209cd != null) {
                d2 = c2453209cd.LIZIZ;
            } else {
                d2 = 0.0d;
            }
            int i2 = u;
            double d6 = i2;
            double d7 = (d5 * d2) - d6;
            if (width < 0.0d) {
                width = 0.0d;
            } else {
                double width2 = dragContainer.getWidth() + width + d4;
                int i3 = iArr[0];
                if (width2 > i3) {
                    width = (i3 - dragContainer.getWidth()) - i;
                }
            }
            int height2 = dragContainer.getHeight();
            double d8 = 0.0d;
            if (d7 >= 0.0d) {
                double d9 = height2 + d7 + d6;
                int i4 = iArr[1];
                if (d9 > i4) {
                    d8 = (i4 - height2) - i2;
                } else {
                    d8 = d7;
                }
            }
            dragContainer.setTranslationX((float) width);
            dragContainer.setTranslationY((float) d8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r5) {
        /*
            r4 = this;
            com.bytedance.ies.sdk.widgets.KVData r5 = (com.bytedance.ies.sdk.widgets.KVData) r5
            if (r5 == 0) goto L63
            java.lang.Object r0 = r5.getData()
            if (r0 == 0) goto L63
            java.lang.String r2 = r5.getKey()
            int r1 = r2.hashCode()
            r0 = 294674590(0x1190609e, float:2.277874E-28)
            r3 = 0
            if (r1 == r0) goto L68
            r0 = 872172481(0x33fc4bc1, float:1.1748444E-7)
            if (r1 != r0) goto L8b
            java.lang.String r0 = "data_link_state"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L8b
            java.util.Map<java.lang.String, java.lang.Boolean> r2 = com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget.s
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r5.getData(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L66
            int r1 = r0.intValue()
        L37:
            r0 = 4
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            if (r0 != 0) goto L56
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r5.getData(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L64
            int r1 = r0.intValue()
        L4e:
            r0 = 64
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            if (r0 == 0) goto L57
        L56:
            r3 = 1
        L57:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            java.lang.String r0 = "interaction"
            r2.put(r0, r1)
            r4.uh()
        L63:
            return
        L64:
            r1 = 0
            goto L4e
        L66:
            r1 = 0
            goto L37
        L68:
            java.lang.String r0 = "data_keyboard_status_douyin"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L8b
            java.util.Map<java.lang.String, java.lang.Boolean> r2 = com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget.s
            java.lang.Object r0 = r5.getData()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L7e
            boolean r3 = r0.booleanValue()
        L7e:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            java.lang.String r0 = "keyboard"
            r2.put(r0, r1)
            r4.uh()
            return
        L8b:
            r4.vh(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget.onChanged(java.lang.Object):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        Observable<Integer> ktvAllStateObservable;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWN;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtO60;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (interfaceC1162204ZtO60 = interfaceC1593920rTHLIZ.o60()) != null) {
            interfaceC1162204ZtO60.setValue(Boolean.TRUE);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            C1592160rQR value = roomContextLIZLLL.jo1().getValue();
            if (value == null) {
                value = (C1592160rQR) C1579260r5d.LIZ(C1461740o25.LJFF(roomContextLIZLLL.getRoom().getValue().getRoomId(), roomContextLIZLLL), AFLambdaS330S0000000_32.get$arr$(52));
                roomContextLIZLLL.jo1().LIZLLL(value);
            }
            this.b = value;
        }
        xh();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_link_state", this);
            dataCenter.observe("data_keyboard_status_douyin", this);
            InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
            if (interfaceC1583400rCJLIZ != null && (interfaceC1162204ZtWN = interfaceC1583400rCJLIZ.wN()) != null && (observableOnValueChanged = interfaceC1162204ZtWN.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 21), 3))) != null) {
                this.a.add(disposableSubscribe);
            }
        }
        C1592160rQR c1592160rQR = this.b;
        if (c1592160rQR != null) {
            this.a.add(c1592160rQR.al1().LJFF.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 22), 3), new AConsumerS139S0100000_52((Function1) AFLambdaS388S0000000_30.get$arr$(263), 3)));
        }
        if (!AnonymousClass1898.LIZ.getValue().booleanValue() && (ktvAllStateObservable = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvAllStateObservable()) != null) {
            this.a.add(ktvAllStateObservable.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS914S0100000_30(this, 1038), 3)));
        }
    }
}
