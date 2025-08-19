package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

@ABKey("video_view_holder_preload")
/* renamed from: X.0t2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654410t2q {
    public static boolean LIZ = true;
    public static final ThreadLocal<Boolean> LIZIZ = new ThreadLocal<>();
    public static boolean LIZJ = true;

    public static int LIZ() {
        if (!C1IIL.LJ() && !C1IIL.LJFF()) {
            return ABManager.getInstance().getIntValue(true, "video_view_holder_preload", 31744, 0);
        }
        return 2;
    }

    public static void LIZIZ(final C1025120cfr c1025120cfr, final AsyncQUIManager uiManager, final QUIModule module, final Context context) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(context, "context");
        if ((LIZ && ABManager.getInstance().getBooleanValue(true, "async_execute_quick_init", 31744, false)) || Intrinsics.areEqual(LIZIZ.get(), Boolean.TRUE)) {
            C1237890iD2.LIZIZ(1, 100L).execute(new Runnable() { // from class: X.0t2k
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean e = false;

                @Override // java.lang.Runnable
                public final void run() {
                    System.currentTimeMillis();
                    AsyncQUIManager asyncQUIManager = uiManager;
                    QUIModule root = module;
                    Context context2 = context;
                    Fragment fragment = c1025120cfr;
                    boolean z = this.e;
                    synchronized (asyncQUIManager) {
                        Intrinsics.checkNotNullParameter(root, "root");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        if (asyncQUIManager.LJIIIIZZ) {
                            return;
                        }
                        asyncQUIManager.LJIIIIZZ = true;
                        asyncQUIManager.LJFF(root, context2, fragment, z);
                    }
                }
            });
            uiManager.LIZIZ = new Runnable() { // from class: X.0t2l
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean e = false;

                @Override // java.lang.Runnable
                public final void run() {
                    System.currentTimeMillis();
                    AsyncQUIManager asyncQUIManager = uiManager;
                    QUIModule root = module;
                    Context context2 = context;
                    Fragment fragment = c1025120cfr;
                    boolean z = this.e;
                    synchronized (asyncQUIManager) {
                        Intrinsics.checkNotNullParameter(root, "root");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        if (asyncQUIManager.LJIIIIZZ) {
                            return;
                        }
                        asyncQUIManager.LJIIIIZZ = true;
                        asyncQUIManager.LJFF(root, context2, fragment, z);
                    }
                }
            };
        } else {
            uiManager.LJFF(module, context, c1025120cfr, false);
        }
    }
}
