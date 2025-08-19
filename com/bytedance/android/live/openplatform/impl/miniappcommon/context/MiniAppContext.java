package com.bytedance.android.live.openplatform.impl.miniappcommon.context;

import X.AbstractC1468760oDP;
import X.C1468710oDK;
import X.C1468890oDc;
import X.C1468900oDd;
import X.C1468910oDe;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.InterfaceC1459970nzE;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class MiniAppContext extends OpenPlatformContext {
    public InterfaceC1459970nzE i;
    public boolean j;
    public boolean k;
    public final List<OnMiniAppLifecycleChangeListener> l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StopType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StopType[] $VALUES;
        public static final StopType ON_APP_EXIT;
        public static final StopType ON_MINI_APP_STOP;

        public static EnumEntries<StopType> getEntries() {
            return $ENTRIES;
        }

        public static StopType[] values() {
            return (StopType[]) $VALUES.clone();
        }

        static {
            StopType stopType = new StopType("ON_APP_EXIT", 0);
            ON_APP_EXIT = stopType;
            StopType stopType2 = new StopType("ON_MINI_APP_STOP", 1);
            ON_MINI_APP_STOP = stopType2;
            StopType[] stopTypeArr = {stopType, stopType2};
            $VALUES = stopTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stopTypeArr);
        }

        public static StopType valueOf(String str) {
            return (StopType) Enum.valueOf(StopType.class, str);
        }

        public StopType(String str, int i) {
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJI() {
        super.LJI();
        LJIIJJI(null);
        ((ArrayList) this.l).clear();
    }

    public void LJIIJ() {
        LJIIIIZZ(OnMiniAppLifecycleChangeListener.MiniAppLifecycle.OnDestroy);
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJI();
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJFF() {
        Pair pairLIZ;
        if (LIZLLL()) {
            pairLIZ = C183P.LIZ(AFLambdaS328S0000000_30.get$arr$(357));
        } else {
            pairLIZ = C183P.LIZ(AFLambdaS328S0000000_30.get$arr$(358));
        }
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C183Q.LIZ(c1627510sLS.getClass(), c1627510sLS);
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.LIZ(disposable);
    }

    public final void LJIIJJI(InterfaceC1459970nzE interfaceC1459970nzE) {
        if (interfaceC1459970nzE != null) {
            this.i = interfaceC1459970nzE;
            LJIIIZ(interfaceC1459970nzE);
        } else {
            LJIIJ();
            this.i = null;
            this.j = false;
            this.k = false;
        }
    }

    public final void LJIIL(StopType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1468910oDe.LIZIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.k = true;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.j = true;
        }
        if (this.j && this.k) {
            LJIIJJI(null);
        }
    }

    public final void LJIIIIZZ(OnMiniAppLifecycleChangeListener.MiniAppLifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        for (OnMiniAppLifecycleChangeListener onMiniAppLifecycleChangeListener : this.l) {
            int i = C1468910oDe.LIZ[lifecycle.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            onMiniAppLifecycleChangeListener.LIZJ();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        onMiniAppLifecycleChangeListener.LIZLLL();
                    }
                } else {
                    onMiniAppLifecycleChangeListener.LIZIZ();
                }
            } else {
                onMiniAppLifecycleChangeListener.LIZ();
            }
        }
    }

    public void LJIIIZ(InterfaceC1459970nzE instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        LJIIIIZZ(OnMiniAppLifecycleChangeListener.MiniAppLifecycle.OnCreate);
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_click_more", new AbstractC1468760oDP(this) { // from class: X.0oDk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "miniAppContext");
            }

            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                ((AbstractC1469250oEC) this.LIZ.LIZIZ(AbstractC1469250oEC.class)).clickMiniAppMoreButton();
                ((AbstractC1469250oEC) this.LIZ.LIZIZ(AbstractC1469250oEC.class)).miniAppMoreDialogShow();
                return null;
            }
        });
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_mini_app_resume", new C1468890oDc(this));
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_mini_app_stop", new C1468900oDd(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppContext(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new ArrayList();
    }
}
