package X;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.MiraPluginEventListener;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hrn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458560Hrn extends C458590Hrq implements ByteXGenericLifecycleObserver {
    public boolean d;
    public Context e;
    public final Lazy f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.d && SettingsManager.getInstance().getIntValue("search_add_other_plugin_resources", 0) != 0) {
            Object value = this.f.getValue();
            C457700HqP c457700HqPLIZ = C457700HqP.LIZ();
            List<MiraPluginEventListener> list = c457700HqPLIZ.LJII;
            if (list != null && list.contains(value)) {
                c457700HqPLIZ.LJII.remove(value);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        if (this.d && SettingsManager.getInstance().getIntValue("search_add_other_plugin_resources", 0) != 0) {
            Mira.registerPluginEventListener((MiraPluginEventListener) this.f.getValue());
        }
        MiraResourcesManager.LJ().getClass();
        List<String> listLIZ = C458540Hrl.LIZ(MiraResourcesManager.LIZJ().getAssets());
        Intrinsics.checkNotNullExpressionValue(listLIZ, "getAssetPaths(...)");
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(listLIZ);
        List<String> listLIZ2 = C458540Hrl.LIZ(this.a.getResources().getAssets());
        Intrinsics.checkNotNullExpressionValue(listLIZ2, "getAssetPaths(...)");
        HashSet hashSet2 = CollectionsKt___CollectionsKt.toHashSet(listLIZ2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getClass().getCanonicalName());
        sb.append(", ");
        sb.append(this.a.getResources().getClass().getCanonicalName());
        sb.append(": \nonCreate: resources paths is same: ");
        sb.append(Intrinsics.areEqual(hashSet, hashSet2));
        sb.append("\nAppResources: AssetManager=");
        MiraResourcesManager.LJ().getClass();
        sb.append(MiraResourcesManager.LIZJ().getAssets());
        sb.append(",\nActivityResources: AssetManager=");
        sb.append(this.a.getResources().getAssets());
        sb.append(",\n paths: ");
        sb.append(hashSet2);
        C1181120gjT.LIZLLL("AssignUiModeDelegate", StringBuilderCache.release(sb));
    }

    @Override // X.C458590Hrq, X.InterfaceC1180920gj9
    public final Context LIZIZ(Context originContext) {
        Intrinsics.checkNotNullParameter(originContext, "originContext");
        Context contextLIZIZ = super.LIZIZ(originContext);
        this.e = contextLIZIZ;
        return contextLIZIZ;
    }

    @Override // X.C458590Hrq, X.InterfaceC1180920gj9
    public final void LIZJ(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Set<String> hashSet = CollectionsKt___CollectionsKt.toHashSet(C458540Hrl.LIZ(Mira.LIZ.getAssets()));
        if (hashSet == null) {
            hashSet = new LinkedHashSet<>();
        }
        this.d = LJ(newBase, hashSet);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set splitResDirs status: ");
        sb.append(this.d);
        C1181120gjT.LIZLLL("AssignUiModeDelegate", StringBuilderCache.release(sb));
        super.LIZJ(newBase);
    }

    @Override // X.C458590Hrq, X.InterfaceC1180920gj9
    public final void LIZ(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.LIZ(newBase);
        if (!this.d) {
            if (TiktokSkinHelper.isNightMode()) {
                this.a.getDelegate().setLocalNightMode(2);
            } else {
                this.a.getDelegate().setLocalNightMode(1);
            }
            C458460Hrd c458460Hrd = C458460Hrd.LIZ;
            AppCompatActivity activity = this.a;
            Resources resources = Mira.LIZ.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            synchronized (c458460Hrd) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Resources resources2 = activity.getResources();
                try {
                    C02TL.LJ(activity.getBaseContext(), "mResources", resources);
                    C1181120gjT.LJFF("mira/activity", "SearchMiraResourceManager updateActivityResources, activity.mBase.mResources=" + resources + ", " + activity);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea19", "uacres8", "java/lang/Exception", ProfileManager.VERSION);
                    C1181120gjT.LIZJ("mira/activity", "SearchMiraResourceManager updateActivityResources, update activity.mBase.mResources failed.", e);
                }
                C1181120gjT.LJFF("mira/activity", "SearchMiraResourceManager updateActivityResources, activity.mResources=null, " + activity);
                C458460Hrd.LIZ(activity, null);
                Resources resources3 = activity.getResources();
                if (Intrinsics.areEqual(resources3.getClass().getName(), "android.support.v7.widget.VectorEnabledTintResources")) {
                    MiraResourcesWrapper miraResourcesWrapper = new MiraResourcesWrapper(resources3);
                    C1181120gjT.LJFF("mira/activity", "SearchMiraResourceManager updateActivityResources, VectorEnabledTintResources activity.mResources=" + miraResourcesWrapper + ", " + activity);
                    C458460Hrd.LIZ(activity, miraResourcesWrapper);
                }
                C1181120gjT.LJFF("mira/activity", "SearchMiraResourceManager updateActivityResources, updateTheme, " + activity);
                c458460Hrd.LIZJ(activity);
                if (C457930Hqm.LIZ() && Intrinsics.areEqual(resources.getClass().getName(), "android.content.res.HwResources") && !resources2.getDisplayMetrics().equals(resources.getDisplayMetrics())) {
                    try {
                        C02TL.LJ(activity.getBaseContext(), "mDisplay", null);
                        C1181120gjT.LJFF("mira/activity", "SearchMiraResourceManager updateActivityResources, activity.mBase.mDisplay=null, " + activity);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.h.sea19", "uacres8", "java/lang/Exception", ProfileManager.VERSION);
                        C1181120gjT.LIZJ("mira/activity", "SearchMiraResourceManager updateActivityResources, set activity.mBase.mDisplay=null failed.", e2);
                    }
                }
            }
        }
    }

    public final boolean LJ(Context context, Set<String> set) {
        HashSet hashSet;
        String[] strArr;
        try {
            Object objLIZIZ = C02TL.LIZIZ(context, "mPackageInfo");
            Object objLIZIZ2 = C02TL.LIZIZ(objLIZIZ, "mSplitResDirs");
            if (!(objLIZIZ2 instanceof String[]) || (strArr = (String[]) objLIZIZ2) == null || (hashSet = ArraysKt___ArraysKt.toHashSet(strArr)) == null) {
                hashSet = new HashSet();
            }
            LIZLLL(context, hashSet, set);
            String[] strArr2 = (String[]) hashSet.toArray(new String[0]);
            C02TL.LJ(objLIZIZ, "mSplitResDirs", strArr2);
            context.getApplicationInfo().splitSourceDirs = strArr2;
            context.getApplicationInfo().splitPublicSourceDirs = strArr2;
            C1181120gjT.LIZLLL("AssignUiModeDelegate", "updateSplitResDirs success: " + strArr2);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.uiMode.lit11", "usplres4dir4", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("AssignUiModeDelegate", "updateSplitResDirs failed(exception): " + set, e);
            EnsureManager.ensureNotReachHere(e, "updateSplitResDirs failed(exception): " + set);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C458560Hrn(AmeSSActivity activity, int i, int i2) {
        super(activity, i, i2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS535S0200000_10(this, activity, 13));
        activity.getLifecycle().addObserver(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Context context, Set<String> set, Set<String> set2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Plugin> listLIZJ = Mira.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "listPlugins(...)");
        for (Plugin plugin : listLIZJ) {
            if (!plugin.x) {
                plugin.LJIIJJI();
            }
            String strLJIIL = C458640Hrv.LJIIL(plugin.c, plugin.a);
            Intrinsics.checkNotNullExpressionValue(strLJIIL, "getSourceFile(...)");
            linkedHashSet.add(strLJIIL);
        }
        for (Object obj : set2) {
            if (!set.contains(obj) && (linkedHashSet.contains(obj) || Intrinsics.areEqual(obj, Mira.LIZ.getApplicationInfo().sourceDir))) {
                set.add(obj);
            }
        }
        set.remove(context.getApplicationInfo().sourceDir);
    }
}
