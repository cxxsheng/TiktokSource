package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.components.base.resourceview.DownloadState;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListAdapter;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726390SUo implements InterfaceC2318321Fi7 {
    public final /* synthetic */ ResourceListView LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ C0SV0 LIZJ;
    public final /* synthetic */ int LIZLLL;
    public final /* synthetic */ C0SV0 LJ;

    @Override // X.InterfaceC2318321Fi7
    public final void LJLJLLL(int i, String resourceId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        C0SV0 c0sv0 = this.LJ;
        DownloadState downloadState = DownloadState.LOADING;
        c0sv0.getClass();
        Intrinsics.checkNotNullParameter(downloadState, "<set-?>");
        c0sv0.LIZIZ = downloadState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress::progress=");
        sb.append(i);
        C721270SAw.LIZ(StringBuilderCache.release(sb));
        C0SV0 c0sv02 = this.LJ;
        c0sv02.LIZLLL = i;
        ResourceListAdapter resourceListAdapter = this.LIZ.f;
        if (resourceListAdapter != null) {
            resourceListAdapter.notifyItemChanged(resourceListAdapter.e.indexOf(c0sv02));
        }
    }

    @Override // X.InterfaceC2318321Fi7
    public final void LIZ(String resourceId, C0SV4 exceptionResult) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        C0SV0 c0sv0 = this.LJ;
        DownloadState downloadState = DownloadState.INIT;
        c0sv0.getClass();
        Intrinsics.checkNotNullParameter(downloadState, "<set-?>");
        c0sv0.LIZIZ = downloadState;
        ResourceListAdapter resourceListAdapter = this.LIZ.f;
        if (resourceListAdapter != null) {
            resourceListAdapter.notifyItemChanged(resourceListAdapter.e.indexOf(this.LJ));
        }
        C0SU7.LIZJ("资源下载失败，请重试");
        C0SV8 c0sv8 = this.LIZ.i;
        if (c0sv8 != null) {
            c0sv8.LIZ(false, System.currentTimeMillis() - this.LIZIZ, resourceId, exceptionResult.LIZ, Integer.valueOf(exceptionResult.LIZIZ));
        }
    }

    @Override // X.InterfaceC2318321Fi7
    public final void onSuccess(String resourceId, String filePath) {
        ArrayList<C0SV0> arrayList;
        C0SV0 next;
        ArrayList<C0SV0> arrayList2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ResourceListView resourceListView = this.LIZ;
        String str = resourceListView.j;
        if (str != null) {
            long j = this.LIZIZ;
            C0SV0 c0sv0 = this.LIZJ;
            int i = this.LIZLLL;
            ResourceListAdapter resourceListAdapter = resourceListView.f;
            if (resourceListAdapter != null && (arrayList = resourceListAdapter.e) != null) {
                Iterator<C0SV0> it = arrayList.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!Intrinsics.areEqual(next.LIZ.getResourceId(), resourceId));
                C0SV0 c0sv02 = next;
                if (c0sv02 != null) {
                    DownloadState downloadState = DownloadState.SUCCESS;
                    Intrinsics.checkNotNullParameter(downloadState, "<set-?>");
                    c0sv02.LIZIZ = downloadState;
                    ResourceListAdapter resourceListAdapter2 = resourceListView.f;
                    if (resourceListAdapter2 != null && (arrayList2 = resourceListAdapter2.e) != null && (numValueOf = Integer.valueOf(arrayList2.indexOf(c0sv02))) != null) {
                        numValueOf.intValue();
                        ResourceListAdapter resourceListAdapter3 = resourceListView.f;
                        if (resourceListAdapter3 != null) {
                            resourceListAdapter3.notifyItemChanged(numValueOf.intValue());
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(str, resourceId) && (!StringsKt__StringsKt.isBlank(resourceId))) {
                C0SV8 c0sv8 = resourceListView.i;
                if (c0sv8 != null) {
                    c0sv8.LIZ(true, System.currentTimeMillis() - j, resourceId, null, null);
                }
                C0SV9 c0sv9 = resourceListView.h;
                if (c0sv9 != null) {
                    c0sv9.LIZ(c0sv0.LIZ, i);
                }
            }
        }
    }

    public C726390SUo(ResourceListView resourceListView, long j, C0SV0 c0sv0, int i, C0SV0 c0sv02) {
        this.LIZ = resourceListView;
        this.LIZIZ = j;
        this.LIZJ = c0sv0;
        this.LIZLLL = i;
        this.LJ = c0sv02;
    }
}
