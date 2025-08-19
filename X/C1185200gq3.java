package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.FoldFEBugFix;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185200gq3 {
    public final int LIZ = DimensUtilKt.getPx2Dp(Integer.valueOf(ScreenUtils.getStatusBarHeight()));
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public int LIZLLL = -1;
    public int LJ = -1;
    public WeakReference<FragmentActivity> LJFF;
    public Observer<BreakPointUpdate> LJI;

    public final void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJFF = new WeakReference<>(activity);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        if (!(activity instanceof LifecycleOwner)) {
            activity = null;
        }
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) activity);
        breakPointConfig.setOrientation(3);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0gq4
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                int i;
                DefaultXReadableMapImpl defaultXReadableMapImpl;
                FragmentActivity fragmentActivity;
                Resources resources;
                Configuration configuration;
                WeakReference<FragmentActivity> weakReference;
                FragmentActivity fragmentActivity2;
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                int width = (int) windowSizeWithPageSize.getPageSize().getWidth();
                int height = (int) windowSizeWithPageSize.getPageSize().getHeight();
                if (Build.VERSION.SDK_INT >= 24 && (weakReference = this.a.LJFF) != null && (fragmentActivity2 = weakReference.get()) != null && fragmentActivity2.isInMultiWindowMode()) {
                    i = height;
                } else {
                    i = height - this.a.LIZ;
                }
                C1185200gq3 c1185200gq3 = this.a;
                if (c1185200gq3.LIZIZ != width || c1185200gq3.LIZLLL != i || c1185200gq3.LIZJ != height) {
                    HashMap map = new HashMap();
                    map.put("newScreenWidth", Integer.valueOf(width));
                    map.put("newScreenHeight", Integer.valueOf(height));
                    map.put("newContainerHeight", Integer.valueOf(i));
                    WeakReference<FragmentActivity> weakReference2 = this.a.LJFF;
                    if (weakReference2 != null && (fragmentActivity = weakReference2.get()) != null && (resources = fragmentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                        map.put("orientation", Integer.valueOf(configuration.orientation));
                    }
                    JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(map);
                    if (jSONObjectMap2Json != null) {
                        defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
                    } else {
                        defaultXReadableMapImpl = null;
                    }
                    EventCenter.enqueueEvent(new Event("onWindowConfigurationChanged", System.currentTimeMillis(), defaultXReadableMapImpl));
                    if (FoldFEBugFix.LIZ()) {
                        Iterator<Map.Entry<Integer, C1185220gq5>> it = C893230YuE.LIZ.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().LIZJ = true;
                        }
                    }
                    C1185200gq3 c1185200gq32 = this.a;
                    c1185200gq32.LIZIZ = width;
                    c1185200gq32.LIZLLL = i;
                    c1185200gq32.LIZJ = height;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onChange: width:");
                    sb.append(width);
                    sb.append("  screenheight:");
                    sb.append(height);
                    sb.append("    containerheight:");
                    sb.append(i);
                    sb.append("    other:  ");
                    sb.append(windowSizeWithPageSize.getHorizontalBreakPoint());
                    StringBuilderCache.release(sb);
                }
            }
        };
        duxWindowAdaptManager.getClass();
        this.LJI = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
    }

    public final void LIZIZ(boolean z, Configuration newConfig) {
        int i;
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i2 = newConfig.screenHeightDp;
        if (Build.VERSION.SDK_INT >= 24 && !z) {
            i = this.LIZ + i2;
        } else {
            i = i2;
        }
        if (this.LJ != newConfig.orientation || this.LIZIZ != newConfig.screenWidthDp || this.LIZLLL != i2 || this.LIZJ != i) {
            HashMap map = new HashMap();
            map.put("newScreenWidth", Integer.valueOf(newConfig.screenWidthDp));
            map.put("newScreenHeight", Integer.valueOf(i));
            map.put("newContainerHeight", Integer.valueOf(newConfig.screenHeightDp));
            map.put("orientation", Integer.valueOf(newConfig.orientation));
            JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(map);
            if (jSONObjectMap2Json != null) {
                defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
            } else {
                defaultXReadableMapImpl = null;
            }
            EventCenter.enqueueEvent(new Event("onWindowConfigurationChanged", System.currentTimeMillis(), defaultXReadableMapImpl));
            this.LJ = newConfig.orientation;
            this.LIZIZ = newConfig.screenWidthDp;
            this.LIZLLL = newConfig.screenHeightDp;
            this.LIZJ = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConfigurationChanged: width:");
            sb.append(newConfig.screenWidthDp);
            sb.append("    screenheight:");
            sb.append(i);
            sb.append("   containerheight:");
            sb.append(newConfig.screenHeightDp);
            StringBuilderCache.release(sb);
        }
    }
}
