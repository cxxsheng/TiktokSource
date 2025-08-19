package X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1577305zk extends MiddlewareRoomWidget implements Observer<KVData> {
    public View a;
    public View b;
    public int c;
    public int d;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewAc0;
        View viewWY0;
        View view;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_pk_state_change", this);
        }
        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext());
        if (interfaceC1558805wlLJI != null) {
            viewAc0 = interfaceC1558805wlLJI.Ac0();
        } else {
            viewAc0 = null;
        }
        this.a = viewAc0;
        InterfaceC1558805wl interfaceC1558805wlLJI2 = C1572805z1.LJI(getComponentContext());
        if (interfaceC1558805wlLJI2 != null) {
            viewWY0 = interfaceC1558805wlLJI2.WY0();
        } else {
            viewWY0 = null;
        }
        this.b = viewWY0;
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            UIUtils.updateLayoutMargin(this.a, -3, -C1503405np.LIZ(getContext()), -3, -3);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && !roomContextLIZLLL.LLFZ()) {
            View view2 = this.a;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.b;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        if (C1578605zx.LIZ.getValue().booleanValue() && (view = this.a) != null && this.b != null) {
            Intrinsics.checkNotNull(view);
            View view4 = this.b;
            Intrinsics.checkNotNull(view4);
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
            } else {
                gradientDrawable = null;
            }
            if (gradientDrawable != null) {
                gradientDrawable.setColors(new int[]{Color.argb(MathKt__MathJVMKt.roundToInt(C1578405zv.LIZ.getValue().floatValue() * 255), 0, 0, 0), Color.argb(0, 0, 0, 0)});
            }
            Drawable background2 = view4.getBackground();
            if ((background2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background2) != null) {
                gradientDrawable2.setColors(new int[]{Color.argb(0, 0, 0, 0), Color.argb(MathKt__MathJVMKt.roundToInt(C1578505zw.LIZ.getValue().floatValue() * 255), 0, 0, 0)});
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        int visibility;
        int visibility2;
        int visibility3;
        int visibility4;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null && interfaceC1540405tnLIZIZ.Qj0() && kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1540323875) {
                if (iHashCode == -1091008631 && key.equals("cmd_multi_state_change")) {
                    LinkCrossRoomEvent linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData();
                    if (linkCrossRoomEvent != null && linkCrossRoomEvent.LIZ == 1) {
                        View view = this.a;
                        if (view != null) {
                            visibility3 = view.getVisibility();
                        } else {
                            visibility3 = 4;
                        }
                        this.c = visibility3;
                        View view2 = this.b;
                        if (view2 != null) {
                            visibility4 = view2.getVisibility();
                        } else {
                            visibility4 = 4;
                        }
                        this.d = visibility4;
                        if (C0ZL5.LIZ()) {
                            View view3 = this.a;
                            if (view3 != null) {
                                view3.setVisibility(4);
                            }
                            View view4 = this.b;
                            if (view4 != null) {
                                view4.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LinkCrossRoomEvent linkCrossRoomEvent2 = (LinkCrossRoomEvent) kVData.getData();
                    if (linkCrossRoomEvent2 == null || linkCrossRoomEvent2.LIZ != 2 || !C0ZL5.LIZ()) {
                        return;
                    }
                    View view5 = this.a;
                    if (view5 != null) {
                        view5.setVisibility(this.c);
                    }
                    View view6 = this.b;
                    if (view6 == null) {
                        return;
                    }
                    view6.setVisibility(this.d);
                    return;
                }
                return;
            }
            if (!key.equals("cmd_pk_state_change")) {
                return;
            }
            LinkCrossRoomEvent linkCrossRoomEvent3 = (LinkCrossRoomEvent) kVData.getData();
            if (linkCrossRoomEvent3 != null && linkCrossRoomEvent3.LIZ == 0) {
                View view7 = this.a;
                if (view7 != null) {
                    visibility = view7.getVisibility();
                } else {
                    visibility = 4;
                }
                this.c = visibility;
                View view8 = this.b;
                if (view8 != null) {
                    visibility2 = view8.getVisibility();
                } else {
                    visibility2 = 4;
                }
                this.d = visibility2;
                if (!C0ZL5.LIZ()) {
                    return;
                }
                View view9 = this.a;
                if (view9 != null) {
                    view9.setVisibility(4);
                }
                View view10 = this.b;
                if (view10 == null) {
                    return;
                }
                view10.setVisibility(4);
                return;
            }
            LinkCrossRoomEvent linkCrossRoomEvent4 = (LinkCrossRoomEvent) kVData.getData();
            if (linkCrossRoomEvent4 == null || linkCrossRoomEvent4.LIZ != 1 || !C0ZL5.LIZ()) {
                return;
            }
            View view11 = this.a;
            if (view11 != null) {
                view11.setVisibility(this.c);
            }
            View view12 = this.b;
            if (view12 == null) {
                return;
            }
            view12.setVisibility(this.d);
        }
    }
}
