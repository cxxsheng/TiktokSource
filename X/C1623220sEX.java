package X;

import android.util.SparseArray;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623220sEX implements InterfaceC1623330sEi {
    public final HashSet<Integer> LIZIZ = new HashSet<>();
    public final SparseArray<ToolbarComponentCheckInterface> LIZJ = new SparseArray<>();
    public final HashMap<C1623260sEb, Runnable> LIZLLL = new HashMap<>();
    public final String LJ = "NewToolbarLogV2";

    @Override // X.InterfaceC1623330sEi
    public final void LIZLLL() {
        ALogger.i(this.LJ, "CheckManager clear check list");
        this.LIZJ.clear();
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC1623330sEi
    public final void clear() {
        ALogger.i(this.LJ, "CheckManager clear");
        this.LIZJ.clear();
        this.LIZIZ.clear();
    }

    public final void LJII(NewToolbarButtonConstants model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZIZ.add(Integer.valueOf(model.getId()));
    }

    @Override // X.InterfaceC1623330sEi
    public final boolean LIZIZ(int i) {
        Set<C1623260sEb> setKeySet = this.LIZLLL.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Object obj : setKeySet) {
            if (((C1623260sEb) obj).LIZ == i) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1623330sEi
    public final void LIZJ(NewToolbarButtonConstants toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Map.Entry<C1623260sEb, Runnable> entryLJI = LJI(toolbarButton.getId());
        if (entryLJI != null) {
            this.LIZLLL.remove(entryLJI.getKey());
        }
        this.LIZJ.remove(toolbarButton.getId());
    }

    public final Map.Entry<C1623260sEb, Runnable> LJI(int i) {
        for (Map.Entry<C1623260sEb, Runnable> entry : this.LIZLLL.entrySet()) {
            if (entry.getKey().LIZ == i) {
                return entry;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1623330sEi
    public final void LIZ(NewToolbarButtonConstants toolbarButton, ToolbarComponentCheckInterface service) {
        Runnable runnableRemove;
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(service, "service");
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register filter - ");
        sb.append(toolbarButton);
        ALogger.i(str, StringBuilderCache.release(sb));
        this.LIZJ.put(toolbarButton.getId(), service);
        Map.Entry<C1623260sEb, Runnable> entryLJI = LJI(toolbarButton.getId());
        if (entryLJI != null && (runnableRemove = this.LIZLLL.remove(entryLJI.getKey())) != null) {
            runnableRemove.run();
        }
    }

    public final void LJ(C1888507Lc c1888507Lc, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        Boolean boolValueOf;
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = this.LIZJ.get(c1888507Lc.LIZ);
        if (toolbarComponentCheckInterface != null) {
            boolValueOf = Boolean.valueOf(toolbarComponentCheckInterface.LIZ(c1888507Lc, function0, function1));
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            function0.invoke();
        }
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component handle! - ");
            sb.append(c1888507Lc);
            ALogger.i(str, StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            String str2 = this.LJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("component don't handle! - ");
            sb2.append(c1888507Lc);
            ALogger.i(str2, StringBuilderCache.release(sb2));
            return;
        }
        if (boolValueOf == null) {
            String str3 = this.LJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("no component filter - ");
            sb3.append(c1888507Lc);
            ALogger.i(str3, StringBuilderCache.release(sb3));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LJFF(String actionName, final C1888507Lc model, final Function0<Unit> loadButton, final Function1<? super String, Unit> stopLoadCallback) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
        if (LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN.INSTANCE.getValue().booleanValue()) {
            int i = model.LJFF;
            Set<C1623260sEb> setKeySet = this.LIZLLL.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1623260sEb c1623260sEb = (C1623260sEb) it.next();
                if (i == c1623260sEb.LIZIZ) {
                    this.LIZLLL.remove(c1623260sEb);
                    break;
                }
            }
        }
        if (this.LIZIZ.contains(Integer.valueOf(model.LIZ)) && this.LIZJ.get(model.LIZ) == null) {
            Set<C1623260sEb> setKeySet2 = this.LIZLLL.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            Iterator<T> it2 = setKeySet2.iterator();
            while (it2.hasNext()) {
                if (((C1623260sEb) it2.next()).LIZIZ == model.LJFF) {
                    ALogger.e(this.LJ, "delayListNew same groupId is error");
                }
            }
            if (Intrinsics.areEqual(actionName, "refresh") && new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_NO_CREATE_DELAY_RUNNABLE_WHEN_REFRESH
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                C1623260sEb c1623260sEb2 = new C1623260sEb(model.LIZ, model.LJFF);
                if (this.LIZLLL.containsKey(c1623260sEb2)) {
                    String str = this.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refresh but no register, model: ");
                    sb.append(model);
                    ALogger.i(str, StringBuilderCache.release(sb));
                    return;
                }
                String str2 = this.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refresh, put ");
                sb2.append(model);
                sb2.append(" to delay list");
                ALogger.i(str2, StringBuilderCache.release(sb2));
                this.LIZLLL.put(c1623260sEb2, new Runnable() { // from class: X.0sEg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ(model, loadButton, stopLoadCallback);
                    }
                });
                return;
            }
            this.LIZLLL.put(new C1623260sEb(model.LIZ, model.LJFF), new Runnable() { // from class: X.0sEh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ(model, loadButton, stopLoadCallback);
                }
            });
            String str3 = this.LJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("put ");
            sb3.append(model);
            sb3.append(" to delay list");
            ALogger.i(str3, StringBuilderCache.release(sb3));
            return;
        }
        LJ(model, loadButton, stopLoadCallback);
    }
}
