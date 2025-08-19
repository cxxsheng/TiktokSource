package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321390Cc2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Query query, final Function1 function1) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        final String str = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        query.clickListener(new AbstractViewOnClickListenerC324150CgU(str, objArr) { // from class: X.0Cb2
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                function1.invoke(v);
            }
        });
    }

    public static final void LIZIZ(View view, final Long l, final String str, final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC324150CgU(str, l) { // from class: X.0Cb1
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                listener.invoke(v);
            }
        });
    }
}
