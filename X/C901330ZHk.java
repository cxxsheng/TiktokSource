package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901330ZHk {
    public static final /* synthetic */ int LJIJ = 0;
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final FragmentActivity LIZJ;
    public final C0ZIA LIZLLL;
    public final InterfaceC872300Y3t LJ;
    public View LJFF;
    public C1183850gns<?> LJI;
    public C1196770h8i<C0ZJ2> LJII;
    public C1196770h8i<C0ZJ6<?>> LJIIIIZZ;
    public Object LJIIIZ;
    public Object LJIIJ;
    public C776510URi LJIIJJI;
    public Object LJIIL;
    public a0 LJIILIIL;
    public C0ZF3 LJIILJJIL;
    public final HashMap<Class<?>, Object> LJIILL;
    public String LJIILLIIL;
    public TabFeedModel LJIIZILJ;

    public C901330ZHk(Context context, Fragment fragment, FragmentActivity fragmentActivity, C0ZIA containerController, InterfaceC872300Y3t containerStatusProvider, C0ZHO c0zho, int i) {
        HashMap<Class<?>, Object> businessData;
        String moduleId;
        if ((32768 & i) != 0) {
            businessData = new HashMap<>();
        } else {
            businessData = null;
        }
        if ((131072 & i) != 0) {
            moduleId = "";
        } else {
            moduleId = null;
        }
        String searchSource = (i & 262144) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(containerController, "containerController");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        Intrinsics.checkNotNullParameter(businessData, "businessData");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = containerController;
        this.LJ = containerStatusProvider;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = businessData;
        this.LJIILLIIL = moduleId;
        this.LJIIZILJ = null;
    }
}
