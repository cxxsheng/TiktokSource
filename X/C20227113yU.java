package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.13yU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20227113yU {
    public final ArrayList<C20228813yl> LIZ = new ArrayList<>();
    public b LIZIZ;
    public RecyclerView LIZJ;
    public boolean LIZLLL;

    public final void LJ() {
        if (this.LIZLLL) {
            this.LIZ.clear();
            this.LIZ.add(b.k);
            b bVar = this.LIZIZ;
            if (bVar != null) {
                bVar.notifyDataSetChanged();
            }
        }
    }

    public final boolean LIZIZ(int i) {
        if (i >= 0 && i < this.LIZ.size()) {
            return true;
        }
        return false;
    }

    public final void LJII(final int i) {
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = this.LIZJ;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable(this, i) { // from class: X.13ya
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
                return;
            }
            return;
        }
        b bVar = this.LIZIZ;
        if (bVar == null) {
            return;
        }
        bVar.notifyItemChanged(i);
    }

    public final void LJIIIIZZ(final int i) {
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = this.LIZJ;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable(this, i) { // from class: X.13yb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
                return;
            }
            return;
        }
        b bVar = this.LIZIZ;
        if (bVar == null) {
            return;
        }
        bVar.notifyItemRemoved(i);
    }

    public final C20228813yl LIZJ(int i) {
        if (!LIZIZ(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findItem,indexOutOfBounds,position = ");
            sb.append(i);
            sb.append(" , size = ");
            sb.append(this.LIZ.size());
            BdpLogger.e("MiniAppMorePageModel", StringBuilderCache.release(sb));
            return null;
        }
        return this.LIZ.get(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r2 == (-1)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        LJIIIIZZ(r2);
        r1 = r4.LIZ.get(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "get(...)");
        LIZLLL(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJI(com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "miniAppInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList<X.13yl> r0 = r4.LIZ     // Catch: java.lang.Throwable -> L3d
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L3d
            r2 = 0
        Ld:
            r1 = -1
            if (r2 >= r3) goto L3b
            java.util.ArrayList<X.13yl> r0 = r4.LIZ     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L3d
            X.13yl r0 = (X.C20228813yl) r0     // Catch: java.lang.Throwable -> L3d
            com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L3d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L21
            goto L24
        L21:
            int r2 = r2 + 1
            goto Ld
        L24:
            if (r2 == r1) goto L3b
            r4.LJIIIIZZ(r2)     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList<X.13yl> r0 = r4.LIZ     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r1 = r0.get(r2)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L3d
            X.13yl r1 = (X.C20228813yl) r1     // Catch: java.lang.Throwable -> L3d
            r4.LIZLLL(r1)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r4)
            return
        L3b:
            monitor-exit(r4)
            return
        L3d:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20227113yU.LJI(com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo):void");
    }

    public final synchronized void LIZ(int i) {
        if (!LIZIZ(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addToCollect,indexOutOfBounds,position = ");
            sb.append(i);
            sb.append(" , size = ");
            sb.append(this.LIZ.size());
            BdpLogger.e("MiniAppMorePageModel", StringBuilderCache.release(sb));
            return;
        }
        C20228813yl c20228813yl = this.LIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(c20228813yl, "get(...)");
        LandingPageMiniAppInfo landingPageMiniAppInfo = c20228813yl.LIZIZ;
        if (landingPageMiniAppInfo != null) {
            landingPageMiniAppInfo.setCollected(true);
        }
        LJII(i);
    }

    public final void LIZLLL(C20228813yl item) {
        String appId;
        Intrinsics.checkNotNullParameter(item, "item");
        int size = this.LIZ.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            C20228813yl c20228813yl = this.LIZ.get(i);
            if (c20228813yl == null) {
                item.getClass();
            } else {
                LandingPageMiniAppInfo landingPageMiniAppInfo = item.LIZIZ;
                String appId2 = null;
                if (landingPageMiniAppInfo != null) {
                    appId = landingPageMiniAppInfo.getAppId();
                } else {
                    appId = null;
                }
                LandingPageMiniAppInfo landingPageMiniAppInfo2 = c20228813yl.LIZIZ;
                if (landingPageMiniAppInfo2 != null) {
                    appId2 = landingPageMiniAppInfo2.getAppId();
                }
                if (Intrinsics.areEqual(appId, appId2)) {
                    if (i >= 0 && i < this.LIZ.size()) {
                        this.LIZ.remove(i);
                    }
                }
            }
            i++;
        }
        if (this.LIZ.isEmpty()) {
            LJ();
        }
    }

    public final synchronized void LJFF(int i) {
        if (!LIZIZ(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeFromCollect,indexOutOfBounds,position = ");
            sb.append(i);
            sb.append(" , size = ");
            sb.append(this.LIZ.size());
            BdpLogger.e("MiniAppMorePageModel", StringBuilderCache.release(sb));
            return;
        }
        C20228813yl c20228813yl = this.LIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(c20228813yl, "get(...)");
        LandingPageMiniAppInfo landingPageMiniAppInfo = c20228813yl.LIZIZ;
        if (landingPageMiniAppInfo != null) {
            landingPageMiniAppInfo.setCollected(false);
        }
        LJII(i);
    }

    public final synchronized void LJIIIZ(ArrayList<C20228813yl> arrayList) {
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                LJ();
                return;
            }
            this.LIZ.clear();
            Iterator<C20228813yl> it = arrayList.iterator();
            while (it.hasNext()) {
                this.LIZ.add(it.next());
            }
            RecyclerView recyclerView = this.LIZJ;
            if (recyclerView != null && recyclerView.isComputingLayout()) {
                RecyclerView recyclerView2 = this.LIZJ;
                if (recyclerView2 != null) {
                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable(this) { // from class: X.13yc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                }
            } else {
                b bVar = this.LIZIZ;
                if (bVar != null) {
                    bVar.notifyDataSetChanged();
                }
            }
        }
    }
}
