package com.bytedance.android.live.openplatform.impl.minigamecommon.context;

import X.AbstractC1468040oCF;
import X.C1467830oBu;
import X.C1469050oDs;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.InterfaceC1459970nzE;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener;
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
public abstract class MiniGameContext extends OpenPlatformContext {
    public final ViewGroup i;
    public InterfaceC1459970nzE j;
    public final List<OnMiniGameLifecycleChangeListener> k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StopType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StopType[] $VALUES;
        public static final StopType ON_GAME_EXIT;
        public static final StopType ON_MINI_GAME_STOP;

        public static EnumEntries<StopType> getEntries() {
            return $ENTRIES;
        }

        public static StopType[] values() {
            return (StopType[]) $VALUES.clone();
        }

        static {
            StopType stopType = new StopType("ON_GAME_EXIT", 0);
            ON_GAME_EXIT = stopType;
            StopType stopType2 = new StopType("ON_MINI_GAME_STOP", 1);
            ON_MINI_GAME_STOP = stopType2;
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
        LJIIJ(null);
        ((ArrayList) this.k).clear();
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJFF() {
        Pair pairLIZ;
        if (LIZLLL()) {
            pairLIZ = C183P.LIZ(AFLambdaS328S0000000_30.get$arr$(362));
        } else {
            pairLIZ = C183P.LIZ(AFLambdaS328S0000000_30.get$arr$(363));
        }
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C183Q.LIZ(c1627510sLS.getClass(), c1627510sLS);
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.LIZ(disposable);
    }

    public final void LJIIJJI(StopType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1469050oDs.LIZIZ[type.ordinal()];
        if (i != 1 && i != 2) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public void LJIIIZ(InterfaceC1459970nzE instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        LJIIIIZZ(OnMiniGameLifecycleChangeListener.MiniGameLifecycle.OnCreate);
        ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_mini_game_interrupt", new AbstractC1468040oCF(this) { // from class: X.0oDt
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "miniGameContext");
            }

            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                if (bundle != null && bundle.containsKey("game_interrupt")) {
                    if (bundle.getBoolean("game_interrupt")) {
                        this.LIZ.LJIIIIZZ(OnMiniGameLifecycleChangeListener.MiniGameLifecycle.OnStop);
                        this.LIZ.LJIIJJI(MiniGameContext.StopType.ON_MINI_GAME_STOP);
                        return null;
                    }
                    this.LIZ.LJIIIIZZ(OnMiniGameLifecycleChangeListener.MiniGameLifecycle.OnResume);
                    return null;
                }
                return null;
            }
        });
        ((C1467830oBu) LIZIZ(C1467830oBu.class)).LJIIIIZZ("on_mini_game_exit", new AbstractC1468040oCF(this) { // from class: X.0oDv
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "miniGameContext");
            }

            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                this.LIZ.LJIIIIZZ(OnMiniGameLifecycleChangeListener.MiniGameLifecycle.OnExit);
                return null;
            }
        });
    }

    public final void LJIIIIZZ(OnMiniGameLifecycleChangeListener.MiniGameLifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        for (OnMiniGameLifecycleChangeListener onMiniGameLifecycleChangeListener : this.k) {
            int i = C1469050oDs.LIZ[lifecycle.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                onMiniGameLifecycleChangeListener.LIZLLL();
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            onMiniGameLifecycleChangeListener.LJ();
                        }
                    } else {
                        onMiniGameLifecycleChangeListener.LIZ();
                    }
                } else {
                    onMiniGameLifecycleChangeListener.LIZIZ();
                }
            } else {
                onMiniGameLifecycleChangeListener.LIZJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.InterfaceC1459970nzE r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L8
            r3.j = r4
            r3.LJIIIZ(r4)
            return
        L8:
            com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener$MiniGameLifecycle r0 = com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener.MiniGameLifecycle.OnDestroy
            r3.LJIIIIZZ(r0)
            java.lang.Class<X.0oBu> r0 = X.C1467830oBu.class
            X.0o7w r0 = r3.LIZIZ(r0)
            X.0oBu r0 = (X.C1467830oBu) r0
            r0.LJI()
            java.util.List<com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener> r0 = r3.k
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            boolean r0 = r3.LIZLLL()
            r2 = 0
            if (r0 != 0) goto L42
            org.json.JSONObject r0 = com.bytedance.android.live.openplatform.api.utils.SchemaInfo.LJIILL
            X.0nzE r0 = r3.j
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.getSchema()
        L30:
            com.bytedance.android.live.openplatform.api.utils.SchemaInfo r0 = X.C1469740oEz.LIZ(r0)
            if (r0 == 0) goto L52
            java.lang.String r1 = r0.LIZLLL()
        L3a:
            java.lang.String r0 = "smallrocker_exp"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4f
        L42:
            java.lang.Class<X.0oBu> r0 = X.C1467830oBu.class
            X.0o7w r1 = r3.LIZIZ(r0)
            X.0oBu r1 = (X.C1467830oBu) r1
            java.lang.String r0 = "command_kill_minigame"
            r1.LJII(r2, r0)
        L4f:
            r3.j = r2
            return
        L52:
            r1 = r2
            goto L3a
        L54:
            r0 = r2
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext.LJIIJ(X.0nzE):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameContext(Context context, ViewGroup viewGroup, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = viewGroup;
        this.k = new ArrayList();
    }
}
