package X;

import android.view.View;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0syz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1652020syz extends C1652030sz0 {
    public final CompositeDisposable e;

    public abstract C1603160riB j2();

    public abstract GiftIconMaskView k2();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m2() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1652020syz.m2():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1652020syz(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l2(long j) {
        Preference preference = C1649330sue.LJIILL;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        HashSet hashSet = (HashSet) preference.getValue(null, kPropertyArr[14]);
        hashSet.add(String.valueOf(j));
        preference.setValue(null, kPropertyArr[14], hashSet);
    }
}
