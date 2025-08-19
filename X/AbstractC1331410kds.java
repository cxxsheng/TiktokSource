package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.HashMap;

/* renamed from: X.0kds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1331410kds<T> extends RecyclerView.ViewHolder implements InterfaceC1332560kfj {
    public static final /* synthetic */ int e = 0;
    public T a;
    public SmartImageView b;
    public boolean c;
    public boolean d;

    public boolean k() {
        return this.c;
    }

    public void LJJLJ() {
        this.b.stopAnimation();
    }

    public void LJLLI() {
        this.b.startAnimation();
    }

    public boolean h2() {
        if ((!NetworkUtils.isNetworkAvailable(this.itemView.getContext()) || C1326220kVV.LIZIZ(this.itemView.getContext())) && C1331430kdu.LIZLLL()) {
            return true;
        }
        return false;
    }

    public void w0() {
        SmartImageView smartImageView = this.b;
        if (smartImageView == null || smartImageView.getController() == null || this.b.getController().getAnimatable() == null) {
            return;
        }
        Animatable animatable = this.b.getController().getAnimatable();
        if (animatable instanceof InterfaceC1331420kdt) {
            ((InterfaceC1331420kdt) animatable).dropCaches();
        }
    }

    public final boolean i2() {
        if (C464000I1j.LIZIZ()) {
            return false;
        }
        if (C1326220kVV.LIZ(this.itemView.getContext())) {
            Context context = this.itemView.getContext();
            if (C1326220kVV.LIZIZ == null) {
                C1326220kVV.LIZIZ = com.ss.android.ugc.aweme.utils.NetworkUtils.LIZ(context);
            }
            if (C1326220kVV.LIZIZ != NetworkUtils.NetworkType.WIFI) {
                return false;
            }
        }
        if (C1331430kdu.LIZ("aweme_app", "use_dynamic_cover")) {
            return true;
        }
        String strLJ = C1331430kdu.LJ("aweme_app", "use_dynamic_cover");
        HashMap<String, Boolean> map = C1331430kdu.LIZ;
        if (map.containsKey(strLJ)) {
            return map.get(strLJ).booleanValue();
        }
        boolean z = KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), "aweme_app", 0).getBoolean("use_dynamic_cover", true);
        map.put(strLJ, Boolean.valueOf(z));
        return z;
    }

    public AbstractC1331410kds(View view) {
        super(view);
        this.d = true;
    }

    public void setAttached(boolean z) {
        this.b.setAttached(z);
    }

    public void setUserVisibleHint(boolean z) {
        this.b.setUserVisibleHint(z);
    }

    public final void bind(T t2, int i) {
        this.b.setUserVisibleHint(false);
    }
}
