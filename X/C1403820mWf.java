package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403820mWf extends AbstractC1403370mVw implements Observer<Pair<? extends String, ? extends InterfaceC1403920mWp<C1402430mUQ>>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403820mWf(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LIZ().LJIJJ().observe(lifecycleOwner, this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1403920mWp interfaceC1403920mWp;
        String authorUid;
        boolean z;
        Pair pair = (Pair) obj;
        if (pair != null && (interfaceC1403920mWp = (InterfaceC1403920mWp) pair.getSecond()) != null) {
            if (interfaceC1403920mWp.getReason() == DataNodeMutationType.REQUEST || interfaceC1403920mWp.getReason() == DataNodeMutationType.CACHE) {
                String str = GaussianBlurManager.LIZ;
                List dataList = interfaceC1403920mWp.getDataList();
                if (dataList != null) {
                    Iterator it = dataList.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = ((C1402430mUQ) it.next()).LIZ;
                        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                            if (!GaussianBlurManager.LJII(authorUid) && GaussianBlurManager.LIZ(authorUid)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            GaussianBlurManager.LIZJ().put(authorUid, Boolean.valueOf(z));
                        }
                    }
                }
            }
        }
    }
}
