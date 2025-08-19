package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0tKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1665450tKe extends C1665490tKi {
    public abstract void LJIJI(InteractStickerParams interactStickerParams);

    public abstract void LJIJJ(List<? extends InteractStickerStruct> list, List<? extends InteractStickerStruct> list2);

    public abstract void LJIJJLI();

    public abstract InteractStickerParams LJJ();

    public abstract C09BB LJJI();

    public /* synthetic */ void LJJIFFI() {
    }

    public /* synthetic */ void LJJII() {
    }

    public void LJJIII(boolean z) {
    }

    public void LJJIIJ(boolean z) {
    }

    public void LJJIIJZLJL(String str) {
    }

    public abstract void LJJIIZ(Function0<Unit> function0);

    public abstract void LJJIIZI(Aweme aweme);

    public abstract void LJJIJ(int[] iArr, int i, Integer num, Aweme aweme);

    public abstract void LJJIJIIJI(boolean z);

    public abstract void LJJIJIIJIL(String str, boolean z);

    @Override // X.C1665490tKi, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }
}
