package X;

import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Yji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886710Yji extends AbstractC886220Yiv {
    public final /* synthetic */ AbstractC886750Yjm LIZ;

    @Override // X.InterfaceC886530YjQ
    public final AbstractC886750Yjm LJJJJJL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC886530YjQ
    public final boolean LIZ() {
        return this.LIZ.LJFF;
    }

    @Override // X.InterfaceC886530YjQ
    public final FeedStructModel LJJJJI() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC886530YjQ
    public final InterfaceC886880Yjz LJJJJJ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC886530YjQ
    public final InterfaceC886490YjM LJJJJL() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC886530YjQ
    public final InterfaceC886910Yk2 LJJJJLI() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC886530YjQ
    public final InterfaceC886480YjL LJJJLZIJ() {
        return this.LIZ.LJI();
    }

    @Override // X.InterfaceC886530YjQ
    public final InterfaceC886860Yjx LJJLIIIJILLIZJL() {
        return this.LIZ.LJIIJ();
    }

    @Override // X.InterfaceC886530YjQ
    public final NextLiveData<C886180Yir> LJJLIIIJJI() {
        return this.LIZ.LJ;
    }

    @Override // X.InterfaceC886530YjQ
    public final FragmentActivity getActivity() {
        return this.LIZ.LIZ.LIZJ;
    }

    @Override // X.InterfaceC886530YjQ
    public final Context getContext() {
        return this.LIZ.LIZ.LIZ;
    }

    @Override // X.InterfaceC886530YjQ
    public final Object getData() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC886530YjQ
    public final Fragment getFragment() {
        return this.LIZ.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC886530YjQ
    public final C0ZHL getModuleContext() {
        return this.LIZ.LIZ;
    }

    public final InterfaceC869950Xxm LIZIZ() {
        return this.LIZ.LIZIZ.LJJJLIIL();
    }

    @Override // X.InterfaceC886530YjQ
    public final ItemMobParam LJJJIL() {
        return this.LIZ.LIZIZ.LJJJLIIL().LJJJIL();
    }

    @Override // X.InterfaceC886530YjQ
    public final InterfaceC887030YkE LJLJI() {
        return this.LIZ.LIZIZ.LJJJJZI();
    }

    @Override // X.InterfaceC886530YjQ
    public final C887370Ykm getParentView() {
        return this.LIZ.LIZIZ.LJJJLL();
    }

    @Override // X.InterfaceC886530YjQ
    public final int getPosition() {
        return this.LIZ.LIZIZ.LJIIZILJ();
    }

    @Override // X.InterfaceC886530YjQ
    public final boolean isAttached() {
        return this.LIZ.LIZIZ.LJJJLZIJ();
    }

    @Override // X.InterfaceC886530YjQ
    public final SearchResultParam LJJJZ() {
        InterfaceC897950Z4k interfaceC897950Z4k;
        ActivityResultCaller activityResultCaller = this.LIZ.LIZ.LIZIZ;
        if (!(activityResultCaller instanceof InterfaceC897950Z4k) || (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) == null) {
            return null;
        }
        return interfaceC897950Z4k.UT();
    }

    @Override // X.InterfaceC886530YjQ
    public final RecyclerView LJJJJZI() {
        Object next;
        View viewLJJIJL;
        Iterator<T> it = this.LIZ.LIZ.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof CachalotFeedViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotFeedViewModule)) {
            next = null;
        }
        CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) next;
        if (cachalotFeedViewModule != null) {
            viewLJJIJL = cachalotFeedViewModule.LJJIJL();
        } else {
            viewLJJIJL = null;
        }
        if (!(viewLJJIJL instanceof RecyclerView)) {
            return null;
        }
        return (RecyclerView) viewLJJIJL;
    }

    @Override // X.InterfaceC886530YjQ
    public final List<FeedStructModel> LJJLIIIIJ() {
        Object next;
        C898510Z6o c898510Z6oH;
        Iterator<T> it = this.LIZ.LIZ.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof CachalotMixRepoModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotMixRepoModule)) {
            next = null;
        }
        AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) next;
        if (abstractC887860YlZ == null || (c898510Z6oH = abstractC887860YlZ.h()) == null) {
            return null;
        }
        return c898510Z6oH.getFlatList();
    }

    public C886710Yji(AbstractC886750Yjm abstractC886750Yjm) {
        this.LIZ = abstractC886750Yjm;
    }
}
