package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740860vIH extends AbstractC1740950vIQ {
    public Context LIZJ;
    public Observer<Integer> LIZLLL;
    public Observer<String> LJ;

    @Override // X.AbstractC1740950vIQ
    public final String LIZIZ() {
        return "AVATAR";
    }

    @Override // X.AbstractC1740950vIQ
    public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        return null;
    }

    @Override // X.AbstractC1740950vIQ
    public final List<Emoji> LIZ() {
        CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
        String str = this.LIZ.otherSecUid;
        cloneXEmojiManager.getClass();
        return CloneXEmojiManager.LIZIZ(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740860vIH(EmojiChooseParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJI(AbstractC1741360vJ5 fetchReason) {
        Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
        if (!Intrinsics.areEqual(fetchReason, C0LTS.LIZ) && !Intrinsics.areEqual(fetchReason, C1741990vK6.LIZ)) {
            if (Intrinsics.areEqual(fetchReason, C1741950vK2.LIZ) || Intrinsics.areEqual(fetchReason, C1741960vK3.LIZ) || Intrinsics.areEqual(fetchReason, C1742000vK7.LIZ)) {
                CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
                String str = this.LIZ.otherSecUid;
                cloneXEmojiManager.getClass();
                CloneXEmojiManager.LIZLLL(str, false, false);
                return;
            }
            return;
        }
        CloneXEmojiManager cloneXEmojiManager2 = CloneXEmojiManager.a;
        String str2 = this.LIZ.otherSecUid;
        cloneXEmojiManager2.getClass();
        CloneXEmojiManager.LIZLLL(str2, false, true);
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJFF(C1742290vKa reason) {
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, C1742290vKa.LIZ)) {
            Context context = this.LIZJ;
            if (context != null) {
                Observer<String> observer = this.LJ;
                if (observer != null) {
                    CloneXEmojiManager.a.getClass();
                    LifecycleOwner lifecycleOwnerLIZ = C1740940vIP.LIZ(context);
                    if (lifecycleOwnerLIZ != null) {
                        MutableLiveData<String> mutableLiveData = CloneXEmojiManager.g;
                        mutableLiveData.removeObservers(lifecycleOwnerLIZ);
                        mutableLiveData.removeObserver(observer);
                    }
                }
                if (this.LIZLLL != null) {
                    CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
                    if (this.LIZ.otherSecUid.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cloneXEmojiManager.getClass();
                    LifecycleOwner lifecycleOwnerLIZ2 = C1740940vIP.LIZ(context);
                    if (lifecycleOwnerLIZ2 != null) {
                        if (z) {
                            CloneXEmojiManager.e.removeObservers(lifecycleOwnerLIZ2);
                        } else {
                            CloneXEmojiManager.f.removeObservers(lifecycleOwnerLIZ2);
                        }
                        CloneXEmojiManager.d--;
                        lifecycleOwnerLIZ2.getLifecycle().removeObserver(cloneXEmojiManager);
                    }
                }
            }
            C1740880vIJ c1740880vIJ = null;
            this.LIZJ = null;
            this.LJ = null;
            this.LIZLLL = null;
            IMLog.i("EmoticonSourceManager", "清理仔仔表情的cache");
            CloneXEmojiManager cloneXEmojiManager2 = CloneXEmojiManager.a;
            String secUid = this.LIZ.otherSecUid;
            cloneXEmojiManager2.getClass();
            Intrinsics.checkNotNullParameter(secUid, "secUid");
            C1740900vIL c1740900vIL = CloneXEmojiManager.j;
            if (c1740900vIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                c1740900vIL = null;
            }
            c1740900vIL.getClass();
            IMLog.i("EmoticonSourceManager", "仔仔表情数据清理");
            c1740900vIL.LIZJ.getClass();
            C1743240vM7 c1743240vM7 = c1740900vIL.LIZLLL;
            if (c1743240vM7.LIZJ == State.RUNNING) {
                c1743240vM7.LIZJ = State.FINISH;
            }
            c1740900vIL.LIZIZ.postValue(null);
            C1740880vIJ c1740880vIJ2 = CloneXEmojiManager.k;
            if (c1740880vIJ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
            } else {
                c1740880vIJ = c1740880vIJ2;
            }
            c1740880vIJ.getClass();
            c1740880vIJ.LJFF(secUid);
            c1740880vIJ.LIZIZ.remove(secUid);
            return;
        }
        if (Intrinsics.areEqual(reason, C1742270vKY.LIZ)) {
            CloneXEmojiManager.a.getClass();
            CloneXEmojiManager.LIZ();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
