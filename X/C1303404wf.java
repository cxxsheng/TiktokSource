package X;

import Y.ACListenerS4S0300000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.04wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1303404wf {
    public static final void LIZ(View view, Function1<? super View, Unit> onClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = LivePhotoEditExperiments.DEFAULT;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(longRef, intRef, onClick, 2));
    }
}
