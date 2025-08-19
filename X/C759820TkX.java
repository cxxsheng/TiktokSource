package X;

import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.ToolOptiSaveDraftFinish;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SCPublishRootScene;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759820TkX {
    public final Activity LIZ;
    public final SCPublishRootScene LIZIZ;
    public final SparseArray<InterfaceC761520TnH> LIZJ;
    public final SparseArray<InterfaceC760040Tkt> LIZLLL;
    public final HashSet<C0TCU> LJ;
    public final HashSet<InterfaceC729890SdM> LJFF;
    public C0TCU LJI;

    public final boolean LIZJ() {
        HashSet<C0TCU> hashSet = this.LJ;
        if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
            Iterator<C0TCU> it = hashSet.iterator();
            while (it.hasNext()) {
                if (it.next().onBackPressed()) {
                    return true;
                }
            }
        }
        C0TCU c0tcu = this.LJI;
        if (c0tcu != null && c0tcu.onBackPressed()) {
            return true;
        }
        return false;
    }

    public final void LIZ(boolean z) {
        if (((Boolean) ToolOptiSaveDraftFinish.LIZ.getValue()).booleanValue() && z) {
            this.LIZ.finish();
            return;
        }
        SCPublishRootScene sCPublishRootScene = this.LIZIZ;
        if (sCPublishRootScene != null) {
            sCPublishRootScene.finish();
        } else {
            this.LIZ.finish();
        }
    }

    public final void LIZLLL(PublishData publishData, AbstractC759960Tkl from) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(from, "from");
        Iterator<InterfaceC729890SdM> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZ(publishData, from);
        }
    }

    public final void LJ(RequestToken token, InterfaceC761520TnH processor) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(processor, "processor");
        if (this.LIZJ.get(token.getUniqueCode()) == null) {
            this.LIZJ.put(token.getUniqueCode(), processor);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(token);
        sb.append('(');
        sb.append(token.getUniqueCode());
        sb.append(") 已经被注册");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C759820TkX(FragmentActivity activity, SCPublishRootScene sCPublishRootScene, int i) {
        sCPublishRootScene = (i & 4) != 0 ? null : sCPublishRootScene;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = sCPublishRootScene;
        this.LIZJ = new SparseArray<>();
        this.LIZLLL = new SparseArray<>();
        this.LJ = new HashSet<>();
        this.LJFF = new HashSet<>();
    }

    public final void LIZIZ(boolean z, Intent intent, int i) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        SCPublishRootScene sCPublishRootScene = this.LIZIZ;
        if (sCPublishRootScene != null) {
            sCPublishRootScene.LLLFF(i, intent);
            this.LIZIZ.finish();
            return;
        }
        if (EnableLargeTransaction.LIZ() && z && !CreationModelExperiment.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Activity activity = this.LIZ;
            largeTransaction.getClass();
            LargeTransaction.LJII(activity, i, intent);
        } else {
            this.LIZ.setResult(i, intent);
        }
        this.LIZ.finish();
    }
}
