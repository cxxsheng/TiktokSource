package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.AbstractC2383861IDl;
import X.C04YG;
import X.C1625406Hx;
import X.C1I89;
import X.C1I8D;
import X.C1I8F;
import X.C909600ZfX;
import X.InterfaceC1702506eq;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LandscapeClearStatusViewModel extends ViewModel implements Observer<KVData> {
    public static final /* synthetic */ int f = 0;
    public final DataCenter a;
    public Disposable b;
    public C1I8D c;
    public C1I8D d;
    public StateMachine<AbstractC2383861IDl, C1I8F, C1I89> e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public LandscapeClearStatusViewModel(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    public final void Yk1(C1I8D toolbarView) {
        Intrinsics.checkNotNullParameter(toolbarView, "toolbarView");
        this.e = C909600ZfX.LIZ(new ALambdaS936S0100000_52(this, 68));
        this.c = toolbarView;
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.observe("data_is_hiding_landscape_buttons", this, false);
        }
    }

    /* loaded from: classes34.dex */
    public static final class Companion {
        public static LandscapeClearStatusViewModel LIZ(DataCenter dataCenter) {
            ViewModel viewModel;
            InterfaceC1702506eq interfaceC1702506eq;
            C04YG c04yg;
            RoomContext roomContextLIZLLL;
            RoomContext roomContextLIZLLL2;
            InterfaceC1702506eq interfaceC1702506eq2;
            InterfaceC1702506eq interfaceC1702506eq3;
            if (dataCenter == null) {
                return null;
            }
            if (C1625406Hx.LIZ(dataCenter) && (((roomContextLIZLLL = C04YG.LIZLLL((c04yg = RoomContext.R9), dataCenter, 0L, 2)) == null || (interfaceC1702506eq3 = (InterfaceC1702506eq) roomContextLIZLLL.P1.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[55])) == null || interfaceC1702506eq3.getValue() == null) && (roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2)) != null && (interfaceC1702506eq2 = (InterfaceC1702506eq) roomContextLIZLLL2.P1.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[55])) != null)) {
                interfaceC1702506eq2.LIZJ(new ALambdaS834S0100000_3(dataCenter, 317));
            }
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL3 != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL3.P1.LIZ(roomContextLIZLLL3, MiddlewareRoomContext.z8[55])) != null) {
                viewModel = (ViewModel) interfaceC1702506eq.getValue();
            } else {
                viewModel = null;
            }
            if (!(viewModel instanceof LandscapeClearStatusViewModel)) {
                return null;
            }
            return (LandscapeClearStatusViewModel) viewModel;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zBooleanValue;
        C1I8F c1i8f;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1883240861 && key.equals("data_is_hiding_landscape_buttons")) {
                Object data = kVData.getData();
                if (!(data instanceof Boolean)) {
                    data = null;
                }
                Boolean bool = (Boolean) data;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isHide ");
                sb.append(zBooleanValue);
                ALogger.i("LandscapeClearStatus", StringBuilderCache.release(sb));
                StateMachine<AbstractC2383861IDl, C1I8F, C1I89> stateMachine = this.e;
                if (stateMachine != null) {
                    if (zBooleanValue) {
                        c1i8f = new C1I8F() { // from class: X.1I8G
                        };
                    } else {
                        c1i8f = new C1I8F() { // from class: X.1I8H
                        };
                    }
                    stateMachine.transition(c1i8f, null);
                }
            }
        }
    }
}
