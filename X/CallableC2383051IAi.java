package X;

import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class CallableC2383051IAi<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Long b;
    public final /* synthetic */ C2383091IAm c;

    public CallableC2383051IAi(String str, Long l, C2383091IAm c2383091IAm) {
        this.a = str;
        this.b = l;
        this.c = c2383091IAm;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.a != null && this.b != null) {
            C2383161IAt<C2383171IAu> c2383161IAt = new C2383161IAt<C2383171IAu>() { // from class: X.1IAu
                @Override // X.C2383161IAt
                public final void LIZIZ() {
                    super.LIZIZ();
                    LIZ("search_session_id", C1IUN.LIZJ.getSearchSessionId());
                }
            };
            C1168200gOd c1168200gOd = C2383091IAm.x;
            String str = this.a;
            c1168200gOd.getClass();
            c2383161IAt.LIZLLL(C1168200gOd.LIZ(str));
            long j = 1000;
            c2383161IAt.LJFF(Long.valueOf((System.currentTimeMillis() - (this.b.longValue() * j)) / j));
            c2383161IAt.LJ();
        } else {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            List<BdMediaItem> images = BdMediaFileSystem.getImages(appContextManager.getApplicationContext(), null, null, "_id DESC", 1, 0);
            Intrinsics.checkNotNull(images);
            if (!images.isEmpty()) {
                BdMediaItem bdMediaItem = images.get(0);
                C2383091IAm c2383091IAm = this.c;
                Intrinsics.checkNotNull(bdMediaItem);
                c2383091IAm.getClass();
                String strConvertUriToPath = BdFileUtils.convertUriToPath(appContextManager.getApplicationContext(), bdMediaItem.getUri());
                if (FileUtils.LIZ(strConvertUriToPath) && strConvertUriToPath != null) {
                    C2383161IAt<C2383171IAu> c2383161IAt2 = new C2383161IAt<C2383171IAu>() { // from class: X.1IAu
                        @Override // X.C2383161IAt
                        public final void LIZIZ() {
                            super.LIZIZ();
                            LIZ("search_session_id", C1IUN.LIZJ.getSearchSessionId());
                        }
                    };
                    C2383091IAm.x.getClass();
                    c2383161IAt2.LIZLLL(C1168200gOd.LIZ(strConvertUriToPath));
                    long j2 = 1000;
                    c2383161IAt2.LJFF(Long.valueOf((System.currentTimeMillis() - (bdMediaItem.getDateAdded() * j2)) / j2));
                    c2383161IAt2.LJ();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
