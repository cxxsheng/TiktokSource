package X;

import O.O;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C863303Iu {
    public static final void LIZ(LifecycleOwner owner, LiveData liveData, final Function1 onChange) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        liveData.observe(owner, new C863203It(new Function1<Object, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabViewModelKt$safeObserve$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                try {
                    onChange.invoke(obj);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.tab14.MallCategoryTabViewModelKt$safeObserve$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Log.INSTANCE.d("lzw111", O.C("safeObserver exception: ", e.getMessage()));
                }
                return Unit.INSTANCE;
            }
        }));
    }
}
