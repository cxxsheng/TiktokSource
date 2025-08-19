package X;

import android.app.Activity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0hul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226560hul extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final ConcurrentHashMap<Integer, AnnieXLynxModel> a = new ConcurrentHashMap<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public final Map<String, Object> Yk1(Activity activity) {
        DuxWindowAdaptManager.INSTANCE.getClass();
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isInMultiWindowMode", Boolean.valueOf(DuxWindowAdaptManager.LJIILLIIL(activity))));
        Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(activity);
        if (pageGlobalPropsByActivity != null) {
            mapMutableMapOf.putAll(pageGlobalPropsByActivity);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anniex.model.AnnieXLynxModel Zk1(com.ss.android.ugc.aweme.feed.model.VideoItemParams r51) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1226560hul.Zk1(com.ss.android.ugc.aweme.feed.model.VideoItemParams):com.bytedance.android.anniex.model.AnnieXLynxModel");
    }
}
