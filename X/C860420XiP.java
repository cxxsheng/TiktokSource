package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860420XiP extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public Integer a;
    public Integer b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a = null;
        this.b = null;
    }

    public final int Yk1(Function0<Integer> screenHeightProvider) {
        Intrinsics.checkNotNullParameter(screenHeightProvider, "screenHeightProvider");
        if (this.b == null) {
            this.b = screenHeightProvider.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set screenHeight: ");
            sb.append(this.b);
            C1181120gjT.LIZ("SearchMixScreenSizeVM", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get screenHeight: ");
        sb2.append(this.b);
        C1181120gjT.LIZ("SearchMixScreenSizeVM", StringBuilderCache.release(sb2));
        Integer num = this.b;
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    public final int Zk1(Function0<Integer> screenWidthProvider) {
        Intrinsics.checkNotNullParameter(screenWidthProvider, "screenWidthProvider");
        if (this.a == null) {
            this.a = screenWidthProvider.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set screenWidth: ");
            sb.append(this.a);
            C1181120gjT.LIZ("SearchMixScreenSizeVM", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get screenWidth: ");
        sb2.append(this.a);
        C1181120gjT.LIZ("SearchMixScreenSizeVM", StringBuilderCache.release(sb2));
        Integer num = this.a;
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }
}
